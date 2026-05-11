package com.justdoit.sdmwapp

import com.justdoit.sdmwapp.models.Event
import java.sql.Connection
import java.sql.DriverManager

class Database {
    private val url = DatabaseConfig.URL
    private val username = DatabaseConfig.USERNAME
    private val password = DatabaseConfig.PASSWORD

    init {
        Class.forName("com.mysql.jdbc.Driver")
    }

    private fun getConnection(): Connection {
        return DriverManager.getConnection(url, username, password)
    }

    fun getEvents(limit: Int): List<Event> {
        val safeLimit = limit.coerceAtLeast(1)
        val query = "SELECT * FROM Events LIMIT $safeLimit"

        return getConnection().use { db ->
            db.prepareStatement(query).use { stmt ->
                stmt.executeQuery().use { rs ->
                    val events = mutableListOf<Event>()

                    while (rs.next()) {
                        events.add(
                            Event(
                                id = rs.getInt("ID"),
                                name = rs.getString("name"),
                                date = rs.getString("date"),
                                municipality = rs.getString("municipality"),
                                address = rs.getString("address"),
                                programInfo = rs.getString("pro_info"),
                                practicalInfo = rs.getString("pra_info"),
                                description = rs.getString("description")
                            )
                        )
                    }

                    events
                }
            }
        }
    }

    fun getEvent(id: Int): Event {
        val query = "SELECT * FROM Events WHERE ID = ?"

        return getConnection().use { db ->
            db.prepareStatement(query).use { stmt ->
                stmt.setInt(1, id)

                stmt.executeQuery().use { rs ->
                    if (rs.next()) {
                        Event(
                            id = rs.getInt("ID"),
                            name = rs.getString("name"),
                            date = rs.getString("date"),
                            municipality = rs.getString("municipality"),
                            address = rs.getString("address"),
                            programInfo = rs.getString("pro_info"),
                            practicalInfo = rs.getString("pra_info"),
                            description = rs.getString("description")
                        )
                    } else {
                        throw Exception("Event niet gevonden")
                    }
                }
            }
        }
    }
}