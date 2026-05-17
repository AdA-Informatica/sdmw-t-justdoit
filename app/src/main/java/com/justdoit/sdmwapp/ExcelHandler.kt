package com.justdoit.sdmwapp

import android.content.Context
import android.net.Uri
import java.io.ByteArrayInputStream
import org.xmlpull.v1.XmlPullParser
import org.xmlpull.v1.XmlPullParserFactory
import java.io.OutputStream
import java.util.zip.ZipInputStream

class ExcelHandler(private val context: Context) {

    data class ImportedUser(
        val username: String,
        val isBegeleider: Boolean
    )

    fun copyTemplateTo(destination: Uri) {
        context.assets.open("SDMW_Group_Template.xlsx").use { input ->
            context.contentResolver.openOutputStream(destination)?.use { output: OutputStream ->
                input.copyTo(output)
            } ?: throw IllegalStateException("Kan bestand niet opslaan")
        }
    }

    fun readUsersFromXlsx(uri: Uri): MutableList<ImportedUser> {
        val importedUsers = mutableListOf<ImportedUser>()
        val sharedStrings = mutableListOf<String>()
        val entries = mutableMapOf<String, ByteArray>()

        context.contentResolver.openInputStream(uri)?.use { inputStream ->
            ZipInputStream(inputStream).use { zip ->
                var entry = zip.nextEntry
                while (entry != null) {
                    entries[entry.name] = zip.readBytes()
                    zip.closeEntry()
                    entry = zip.nextEntry
                }
            }
        }

        entries["xl/sharedStrings.xml"]?.let { sharedStringBytes ->
            sharedStrings.clear()
            sharedStrings.addAll(parseSharedStrings(ByteArrayInputStream(sharedStringBytes)))
        }

        entries
            .filterKeys { it.startsWith("xl/worksheets/") && it.endsWith(".xml") }
            .toSortedMap()
            .forEach { (_, sheetBytes) ->
                val rows = parseSheet(ByteArrayInputStream(sheetBytes), sharedStrings)
                rows.drop(1).forEach { row ->
                    val username = row.getOrNull(0).orEmpty().trim()
                    if (username.isBlank()) return@forEach

                    val isBegeleider = row.getOrNull(1)
                        ?.trim()
                        ?.lowercase()
                        ?.let { value ->
                            value == "1" || value == "true" || value == "x" || value == "ja" || value == "yes"
                        }
                        ?: false

                    importedUsers.add(ImportedUser(username, isBegeleider))
                }
            }

        return importedUsers
    }

    private fun parseSharedStrings(input: ByteArrayInputStream): List<String> {
        val parser = newParser()
        parser.setInput(input, null)

        val values = mutableListOf<String>()
        var eventType = parser.eventType
        var collecting = false
        val current = StringBuilder()

        while (eventType != XmlPullParser.END_DOCUMENT) {
            when (eventType) {
                XmlPullParser.START_TAG -> {
                    if (parser.name == "si") {
                        collecting = true
                        current.clear()
                    }
                    if (collecting && parser.name == "t") {
                        current.append(parser.nextText())
                    }
                }
                XmlPullParser.END_TAG -> {
                    if (parser.name == "si") {
                        values.add(current.toString())
                        collecting = false
                    }
                }
            }
            eventType = parser.next()
        }

        return values
    }

    private fun parseSheet(input: ByteArrayInputStream, sharedStrings: List<String>): List<List<String>> {
        val parser = newParser()
        parser.setInput(input, null)

        val rows = mutableListOf<MutableMap<String, String>>()
        var currentRow = mutableMapOf<String, String>()
        var currentCellRef: String? = null
        var currentCellType: String? = null
        var currentValue: String? = null
        var eventType = parser.eventType

        while (eventType != XmlPullParser.END_DOCUMENT) {
            when (eventType) {
                XmlPullParser.START_TAG -> when (parser.name) {
                    "row" -> currentRow = mutableMapOf()
                    "c" -> {
                        currentCellRef = parser.getAttributeValue(null, "r")
                        currentCellType = parser.getAttributeValue(null, "t")
                        currentValue = null
                    }
                    "v" -> currentValue = parser.nextText()
                    "is" -> currentValue = null
                    "t" -> if (currentCellType == "inlineStr") currentValue = parser.nextText()
                }

                XmlPullParser.END_TAG -> when (parser.name) {
                    "c" -> {
                        val column = (currentCellRef ?: "").takeWhile { it.isLetter() }
                        val resolvedValue = when (currentCellType) {
                            "s" -> currentValue?.toIntOrNull()?.let { index -> sharedStrings.getOrNull(index) }.orEmpty()
                            "b" -> if (currentValue == "1") "true" else "false"
                            "inlineStr" -> currentValue.orEmpty()
                            else -> currentValue.orEmpty()
                        }
                        currentRow[column] = resolvedValue
                    }
                    "row" -> rows.add(currentRow)
                }
            }
            eventType = parser.next()
        }

        return rows.map { rowMap ->
            val maxColumn = rowMap.keys
                .map { columnLettersToIndex(it) }
                .maxOrNull() ?: -1

            val rowList = MutableList(maxColumn + 1) { "" }
            rowMap.forEach { (column, value) ->
                val index = columnLettersToIndex(column)
                if (index in rowList.indices) {
                    rowList[index] = value
                }
            }
            rowList
        }
    }

    private fun columnLettersToIndex(columnLetters: String): Int {
        var result = 0
        columnLetters.uppercase().forEach { ch ->
            if (ch !in 'A'..'Z') return@forEach
            result = result * 26 + (ch - 'A' + 1)
        }
        return result - 1
    }

    private fun newParser(): XmlPullParser {
        return XmlPullParserFactory.newInstance().newPullParser()
    }
}