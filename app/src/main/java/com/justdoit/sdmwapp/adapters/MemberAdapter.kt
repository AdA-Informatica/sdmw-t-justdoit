package com.justdoit.sdmwapp.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.justdoit.sdmwapp.R
import com.justdoit.sdmwapp.models.Event
import com.justdoit.sdmwapp.models.User
import java.lang.String.format

class MemberAdapter(
    private val context: Context,
    private val memebers: MutableList<User> // map van groepId -> begeleider
) : BaseAdapter() {
    override fun getCount() : Int = memebers.size

    override fun getItem(position : Int) : Int = memebers[position].id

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
                .inflate( R.layout.list_item_member, parrent, false)
        } else {
            view = baseView
        }

        view.findViewById<TextView>(R.id.tv_group_item).text = context.getString(
            R.string.member_item,
            memebers[position].login
        )

        return view
    }
}