package com.justdoit.sdmwapp

import android.content.Context
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import com.google.gson.JsonArray
import com.google.gson.reflect.TypeToken
import org.json.JSONObject

// API class om gemeenten op te halen
// Reference on data.overheid.nl: https://data.overheid.nl/en/community/organization/pdok
// Docs: https://api.pdok.nl/bzk/locatieserver/search/v3_1/ui/
// PDOK Locatieserver (example): https://api.pdok.nl/bzk/locatieserver/search/v3_1/free?q=Roosendaal&fq=type:gemeente

class Api(
    // context meegeven voor de request queue
    context: Context,
    // callback functie die wordt aangeroepen wanneer de gemeenten zijn geladen
    private val onGemeentenLoaded: (List<String>) -> Unit
) {
    val gemeenten = mutableListOf<String>()

    private val queue: RequestQueue = Volley.newRequestQueue(context)

    init {
        requestGemeenten()
    }

    private fun requestGemeenten(offset: Int = 0) {
        val url = "https://api.pdok.nl/bzk/locatieserver/search/v3_1/free" +
                "?fq=type:gemeente&fl=gemeentenaam&rows=100&start=$offset"

        val request = StringRequest(
            Request.Method.GET,
            url,
            { response ->
                val docs = JSONObject(response)
                    .getJSONObject("response")
                    .getJSONArray("docs")

                val gemeentenArray = Array(docs.length()) { index ->
                    docs.getJSONObject(index).getString("gemeentenaam")
                }

                gemeenten.addAll(gemeentenArray)

                if (gemeentenArray.size == 100) {
                    requestGemeenten(offset + 100)
                } else {
                    onGemeentenLoaded(gemeenten)
                }
            },
            { error ->
                println(error)
                onGemeentenLoaded(gemeenten)
            }
        )

        queue.add(request)
    }
}