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

class EventAdapter(
    private val context: Context,
    private val events: List<Event>
) : BaseAdapter() {
    override fun getCount() : Int = events.size

    override fun getItem(position : Int) : Event = events[position]

    override fun getItemId(position : Int) : Long = position.toLong()

    override fun getView(
        position : Int,
        baseView : View?,
        parrent : ViewGroup?
    ): View? {
        var view : View

        if (baseView == null) {
            view = LayoutInflater
                .from(context)
                .inflate( R.layout.list_item_event, parrent, false)
        } else {
            view = baseView
        }

        view.findViewById<TextView>(R.id.tv_contact_form_item).text = context.getString(
            R.string.event_item,
            events[position].name,
            events[position].date.split("-").let { format("%s-%s-%s", it[2], it[1], it[0]) },
            events[position].municipality
        )

        return view
    }
}