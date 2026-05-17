package com.justdoit.sdmwapp.fragments

import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.justdoit.sdmwapp.Database
import com.justdoit.sdmwapp.R
import com.justdoit.sdmwapp.ExcelHandler
import com.justdoit.sdmwapp.models.User
import android.util.Log
import android.widget.TextView
import android.widget.Toast
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class NewGroupFragment : Fragment() {
    private var importedUserNames: MutableList<String> = mutableListOf()
    private var importedBegeleiderFlags: MutableList<Boolean> = mutableListOf()
    private var importedUsers: MutableList<User> = mutableListOf()
    private lateinit var excelHandler: ExcelHandler

    private val importExcelLauncher = registerForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri == null) return@registerForActivityResult

        lifecycleScope.launch {
            try {
                // Read the file on the IO dispatcher and avoid shadowing the class property
                val usersFromFile = withContext(Dispatchers.IO) { excelHandler.readUsersFromXlsx(uri) }
                importedUserNames = usersFromFile.map { it.username }.toMutableList()
                importedBegeleiderFlags = usersFromFile.map { it.isBegeleider }.toMutableList()

                var groupId = withContext(Dispatchers.IO) {
                    Database().getNewGroupId()
                }

                // Use first imported name as seed when available; otherwise fall back to random letters
                val seed = importedUserNames.firstOrNull().orEmpty()
                val uniqueCode = "UQ" + seed.toCharArray().toList().shuffled().joinToString("")
                val groupCode = "GP" + seed.toCharArray().toList().shuffled().joinToString("")

                // populate the fragment-level importedUsers list
                this@NewGroupFragment.importedUsers = mutableListOf()
                for (i in importedUserNames.indices) {
                    if (importedBegeleiderFlags.getOrNull(i) == true) {
                        this@NewGroupFragment.importedUsers.add(User(0, importedUserNames[i], uniqueCode, "begeleider", groupId))
                    } else {
                        this@NewGroupFragment.importedUsers.add(User(0, importedUserNames[i], groupCode, null, groupId))
                    }
                }

                // Update the on-screen TextViews with the generated codes (if the fragment view exists)
                try {
                    val root = this@NewGroupFragment.view
                    root?.findViewById<TextView>(R.id.tvGroupCode)?.text = groupCode
                    root?.findViewById<TextView>(R.id.tvUniqueCode)?.text = uniqueCode
                    Toast.makeText(requireContext(),
                        "${importedUsers.size} Gebruikers gevonden",
                        Toast.LENGTH_LONG).show()
                } catch (e: Exception) {
                    Log.w("NewGroupFragment", "Unable to update code TextViews: ${e.message}")
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private val createTemplateDocument = registerForActivityResult(
        ActivityResultContracts.CreateDocument(
            "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
        )
    ) { uri: Uri? ->
        if (uri == null) return@registerForActivityResult

        lifecycleScope.launch {
            try {
                excelHandler.copyTemplateTo(uri)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        excelHandler = ExcelHandler(context.applicationContext)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view:View = inflater.inflate(R.layout.fragment_new_group, container, false)

        val btnDownloadFile = view.findViewById<Button>(R.id.btnDownloadTemplate)
        val btnImportFile = view.findViewById<Button>(R.id.btnImportTemplate)
        val btnSaveGroup = view.findViewById<Button>(R.id.btnSaveGroup)

        btnDownloadFile.setOnClickListener {
            createTemplateDocument.launch("SDMW_Group_Template.xlsx")
        }

        btnImportFile.setOnClickListener {
            importExcelLauncher.launch(
                arrayOf("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
            )


        }

        btnSaveGroup.setOnClickListener {
            // make sure users have actually been imported (import runs asynchronously)
            if (!importedUsers.isEmpty()) {
                lifecycleScope.launch(Dispatchers.IO) {
                    // gebruikers opslaan in database
                    Database().addGroup(importedUsers)

                    // melding maken van de succesvolle opslag en terug navigeren naar het overzicht van groepen
                    withContext(Dispatchers.Main) {
                        // melding weergeven dat de groep succesvol is opgeslagen
                        Toast.makeText(requireContext(),
                            "Groep succesvol opgeslagen!",
                            Toast.LENGTH_LONG).show()

                        // navigeren naar het overzicht van groepen
                        parentFragmentManager.beginTransaction()
                            .replace(R.id.fl_fragment_container, GroupsFragment())
                            .commit()
                    }
                }
            }
        }

        return view
    }
}
