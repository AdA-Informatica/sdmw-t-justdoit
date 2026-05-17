package com.justdoit.sdmwapp.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.justdoit.sdmwapp.R
import com.justdoit.sdmwapp.models.Event
import java.lang.String.format

class GroupAdapter(
    private val context: Context,
    private val groups: HashMap<Int, String> // map van groepId -> begeleider
) : BaseAdapter() {
    override fun getCount() : Int = groups.size

    override fun getItem(position : Int) : Int = groups[groups.keys.elementAt(position)]?.toInt() ?: 0

    override fun getItemId(position : Int) : Long = position.toLong()

    override fun getView(
        position : Int,
        baseView : View?,
        parrent : ViewGroup?
    ): View {
        var view : View

        if (baseView == null) {
            view = LayoutInflater
                .from(context)
                .inflate( R.layout.list_item_event, parrent, false)
        } else {
            view = baseView
        }

        view.findViewById<TextView>(R.id.tv_group_item).text = context.getString(
            R.string.group_item,
            groups.keys.elementAt(position),
            groups.values.elementAt(position)
        )

        return view
    }
}