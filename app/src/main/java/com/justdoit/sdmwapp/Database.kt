package com.justdoit.sdmwapp

import com.justdoit.sdmwapp.models.Event
import com.justdoit.sdmwapp.models.User
import java.sql.DriverManager

class Database() {
    // variablen voor het verbinden met de database
    private val url = "jdbc:mysql://10.0.2.2:3306/demo"
    private val username = "root"
    private val password = ""
    private val connection = DriverManager.getConnection(url, username, password)

// Users
    // gebruiker ophalen op id
    fun getUser(id: Int): User {
        val query = "SELECT * FROM user WHERE id = ?"

        // Open een nieuwe verbinding per query en zet de parameter in de PreparedStatement
        connection.use { db ->
            db.prepareStatement(query).use { stmt ->
                // Stel hier het id-parameter in (het eerste '?')
                stmt.setInt(1, id)
                stmt.executeQuery().use { rs ->
                    if (rs.next()) {
                        return User(
                            id = rs.getInt("id"),
                            login = rs.getString("login"),
                            password = rs.getString("password"),
                            permissions = rs.getString("permissions"),
                            groupId = rs.getInt("group_id")
                        )
                    } else {
                        throw Exception("User not found")
                    }
                }
            }
        }
    }

    // gebruiker ophalen op login + wachtwoord
    fun loginUser(login: String, passwordParam: String): User {
        val query = "SELECT * FROM user WHERE login = ? AND password = ?"

        connection.use { db ->
            db.prepareStatement(query).use { stmt ->
                // Stel hier de parameters in: login is eerste '?', wachtwoord is tweede '?'
                stmt.setString(1, login)
                stmt.setString(2, passwordParam)
                stmt.executeQuery().use { rs ->
                    if (rs.next()) {
                        return User(
                            id = rs.getInt("id"),
                            login = rs.getString("login"),
                            password = rs.getString("password"),
                            permissions = rs.getString("permissions"),
                            groupId = rs.getInt("group_id")
                        )
                    } else {
                        throw Exception("User not found")
                    }
                }
            }
        }
    }

    // gebruiker toevoegen aan de database
    fun addUser(login: String, passwordParam: String, permissions: String? = null, groupId: Int? = null) {
        if(permissions != null && groupId != null) {
            // query met alle parameters
            val query = "INSERT INTO user (login, password, permissions, group_id) VALUES (?, ?, ?, ?)"

            connection.use { db ->
                db.prepareStatement(query).use { stmt ->
                    stmt.setString(1, login)
                    stmt.setString(2, passwordParam)
                    stmt.setString(3, permissions)
                    stmt.setInt(4, groupId)
                    stmt.executeUpdate()
                }
            }
        }
        else if(permissions != null) {
            // query zonder permissions of groupId
            val query = "INSERT INTO user (login, password, permissions) VALUES (?, ?, ?)"

            connection.use { db ->
                db.prepareStatement(query).use { stmt ->
                    stmt.setString(1, login)
                    stmt.setString(2, passwordParam)
                    stmt.setString(3, permissions)
                    stmt.executeUpdate()
                }
            }
        }
        else if(groupId != null) {
            // query zonder permissions
            val query = "INSERT INTO user (login, password, group_id) VALUES (?, ?, ?)"

            connection.use { db ->
                db.prepareStatement(query).use { stmt ->
                    stmt.setString(1, login)
                    stmt.setString(2, passwordParam)
                    stmt.setInt(3, groupId)
                    stmt.executeUpdate()
                }
            }
        }
        else {
            // query zonder permissions en groupId
            val query = "INSERT INTO user (login, password) VALUES (?, ?)"

            connection.use { db ->
                db.prepareStatement(query).use { stmt ->
                    stmt.setString(1, login)
                    stmt.setString(2, passwordParam)
                    stmt.executeUpdate()
                }
            }
        }
    }

// Events
    // event ophalen op id
    fun getEvent(id: Int): Event {
        val query = "SELECT * FROM events WHERE id = ?"

        connection.use { db ->
            db.prepareStatement(query).use { stmt ->
                stmt.setInt(1, id)
                stmt.executeQuery().use { rs ->
                    if (rs.next()) {
                        return Event(
                            id = rs.getInt("id"),
                            name = rs.getString("name"),
                            date = rs.getString("date"),
                            municipality = rs.getString("municipality"),
                            address = rs.getString("address"),
                            programInfo = rs.getString("program_info"),
                            practicalInfo = rs.getString("practical_info")
                        )
                    } else {
                        throw Exception("Event not found")
                    }
                }
            }
        }
    }

    // meerdere events ophalen met limiet
    fun getEvents(limit: Int): List<Event> {
        val query = "SELECT * FROM events LIMIT ?"

        connection.use { db ->
            db.prepareStatement(query).use { stmt ->
                stmt.setInt(1, limit)
                stmt.executeQuery().use { rs ->
                    val events = mutableListOf<Event>()
                    while (rs.next()) {
                        events.add(
                            Event(
                                id = rs.getInt("id"),
                                name = rs.getString("name"),
                                date = rs.getString("date"),
                                municipality = rs.getString("municipality"),
                                address = rs.getString("address"),
                                programInfo = rs.getString("program_info"),
                                practicalInfo = rs.getString("practical_info")
                            )
                        )
                    }
                    return events
                }
            }
        }
    }

    // event toevoegen aan de database
    fun addEvent(event: Event) {

    }
}