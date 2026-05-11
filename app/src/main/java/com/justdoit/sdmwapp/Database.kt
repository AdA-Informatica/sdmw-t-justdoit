package com.justdoit.sdmwapp

import com.justdoit.sdmwapp.models.Event
import com.justdoit.sdmwapp.models.User
import java.sql.Connection
import java.sql.DriverManager

class Database {
    val url = "jdbc:mysql://db.adainforma.tk:3306/sdmw_justdoit_bp3"
    val username = "sdmw_justdoit_bp3"
    val password = "Axo5p7$9"


    init {
        Class.forName("com.mysql.jdbc.Driver")
    }

    private fun getConnection(): Connection {
        return DriverManager.getConnection(url, username, password)
    }

// events
    fun getEvents(limit: Int, filter1: String?, filter2: String?, filter3: String?): List<Event> {
        // limiet van het aantal evenementen dat wordt opgehaald, minimaal 1
        val safeLimit = limit.coerceAtLeast(1)

        // lege lijst met filters
        val listOfFilters = mutableListOf<String>()

        // filters toevoegen aan de lijst als ze niet null of leeg zijn
        if (!filter1.isNullOrEmpty()) { listOfFilters.add("municipality=?") }
        if (!filter2.isNullOrEmpty()) { listOfFilters.add("date=?") }
        if (!filter3.isNullOrEmpty()) { listOfFilters.add("name LIKE ?") }


        val filters = if (!listOfFilters.isEmpty()) {
            " WHERE " + listOfFilters.joinToString(" AND ")
        } else { "" }

        val query = "SELECT * FROM Events$filters ORDER BY ID DESC LIMIT $safeLimit"

        println(query)

        return getConnection().use { db ->
            db.prepareStatement(query).use { stmt ->
                var paramIndex = 1
                if (!filter1.isNullOrEmpty()) { stmt.setString(paramIndex++, filter1) }
                if (!filter2.isNullOrEmpty()) { stmt.setString(paramIndex++, filter2) }
                if (!filter3.isNullOrEmpty()) { stmt.setString(paramIndex++, "%$filter3%") }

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

// users
    fun loginUser(login: String, password: String): User {
        val query = "SELECT * FROM Users WHERE login = ? AND password = ?"

        return getConnection().use { db ->
            db.prepareStatement(query).use { stmt ->
                stmt.setString(1, login)
                stmt.setString(2, password)

                stmt.executeQuery().use { rs ->
                    if (rs.next()) {
                        val rawGroupId = rs.getInt("group_id")
                        User(
                            id = rs.getInt("id"),
                            login = rs.getString("login"),
                            password = rs.getString("password"),
                            permissions = rs.getString("permissions"),
                            groupId = if (rs.wasNull()) null else rawGroupId
                        )
                    } else {
                        throw Exception("User niet gevonden")
                    }
                }
            }
        }
    }

    fun newUser(user: User): User {
        try {
            loginUser(user.login, user.password)
            throw Exception("User bestaat al")
        } catch (e: Exception) {
            if (e.message != "User niet gevonden") {
                throw e
            }
        }

        val query = "INSERT INTO Users (login, password, permissions, group_id) VALUES (?, ?, ?, ?)"

        getConnection().use { db ->
            db.prepareStatement(query).use { stmt ->
                stmt.setString(1, user.login)
                stmt.setString(2, user.password)
                stmt.setString(3, user.permissions)
                if (user.groupId != null) {
                    stmt.setInt(4, user.groupId)
                } else {
                    stmt.setNull(4, java.sql.Types.INTEGER)
                }

                stmt.executeUpdate()
            }
        }
        return loginUser(user.login, user.password)
    }
}