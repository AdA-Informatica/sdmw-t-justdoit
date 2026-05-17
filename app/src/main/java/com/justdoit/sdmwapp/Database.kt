package com.justdoit.sdmwapp

import android.service.notification.Condition.newId
import com.justdoit.sdmwapp.models.Event
import com.justdoit.sdmwapp.models.User
import java.sql.Connection
import java.sql.DriverManager

class Database {
    val url = DatabaseConfig.URL
    val username = DatabaseConfig.USERNAME
    val password = DatabaseConfig.PASSWORD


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

    fun getUserEvents(userId: Int): List<Event> {
        val query = "SELECT * FROM Events WHERE id IN " +
                "(SELECT eid FROM Users_Events WHERE uid = ?) " +
                "ORDER BY date DESC LIMIT 6; "

        return getConnection().use { db ->
            db.prepareStatement(query).use { stmt ->
                stmt.setInt(1, userId)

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

    fun getUserBadges(userId: Int): HashMap<String, Int> {
        val query = "SELECT * FROM Badges WHERE id IN " +
                "(SELECT bid FROM Users_Badges WHERE uid = ?)"

        return getConnection().use { db ->
            db.prepareStatement(query).use { stmt ->
                stmt.setInt(1, userId)

                stmt.executeQuery().use { rs ->
                    val badges = hashMapOf<String, Int>()
                    while (rs.next()) {
                        badges[rs.getString("name")] = rs.getInt("id")
                    }
                    badges
                }
            }
        }
    }

    fun registerForEvent(userId: Int, eventId: Int) {
        val query = "INSERT INTO Users_Events (uid, eid) VALUES (?, ?)"

        getConnection().use { db ->
            db.prepareStatement(query).use { stmt ->
                stmt.setInt(1, userId)
                stmt.setInt(2, eventId)
                stmt.executeUpdate()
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
                    val groupId = if (rs.wasNull()) null else rawGroupId

                    User(
                        id = rs.getInt("id"),
                        login = rs.getString("login"),
                        password = rs.getString("password"),
                        permissions = rs.getString("permissions"),
                        groupId = groupId
                    )
                } else {
                    throw Exception("User niet gevonden")
                }
            }
        }
    }
}

    fun newUser(login: String, password: String, permissions: String? = null, groupId: Int? = null): User {
        try {
            loginUser(login, password)
            throw Exception("User bestaat al")
        } catch (e: Exception) {
            if (e.message != "User niet gevonden") {
                throw e
            }
        }

        val query = "INSERT INTO Users (login, password, permissions, group_id) VALUES (?, ?, ?, ?)"

        getConnection().use { db ->
            db.prepareStatement(query).use { stmt ->
                stmt.setString(1, login)
                stmt.setString(2, password)
                stmt.setString(3, permissions)
                if (groupId != null) {
                    stmt.setInt(4, groupId)
                } else {
                    stmt.setNull(4, java.sql.Types.INTEGER)
                }

                stmt.executeUpdate()
            }
        }
        return loginUser(login, password)
    }

    fun saveContactInfo(userId: Int, name: String, email: String) {
        val controlQuery = "SELECT COUNT(uid) FROM Contact WHERE uid = ?"

        getConnection().use { db ->
            db.prepareStatement(controlQuery).use { stmt ->
                stmt.setInt(1, userId)
                stmt.executeQuery().use { rs ->
                    if (rs.next()) {
                        if (rs.getInt(1) > 3) { throw Exception("Te vaak contactgegevens ingevuld") }
                    }
                }
            }
        }

        val insertQuery = "INSERT INTO Contact (uid, name, email) VALUES (?, ?, ?)"

        getConnection().use { db ->
            db.prepareStatement(insertQuery).use { stmt ->
                stmt.setInt(1, userId)
                stmt.setString(2, name)
                stmt.setString(3, email)
                stmt.executeUpdate()
            }
        }
    }

    // begeleider functies
    fun registerGroupForEvent(groupId: Int, eventId: Int) {
        val query = "INSERT IGNORE INTO Users_Events (uid, eid) " +
                "SELECT id, ? FROM Users WHERE group_id = ?"

        getConnection().use { db ->
            db.prepareStatement(query).use { stmt ->
                stmt.setInt(1, eventId)
                stmt.setInt(2, groupId)
                stmt.executeUpdate()
            }
        }
    }
    fun getMembers(groupId: Int): MutableList<User> {
        val query = "SELECT * FROM Users WHERE group_id = ?"

        return getConnection().use { db ->
            db.prepareStatement(query).use { stmt ->
                stmt.setInt(1, groupId)

                stmt.executeQuery().use { rs ->
                    val users = mutableListOf<User>()
                    while (rs.next()) {
                        val rawGroupId = rs.getInt("group_id")
                        val groupId = if (rs.wasNull()) null else rawGroupId

                        users.add(
                            User(
                                id = rs.getInt("id"),
                                login = rs.getString("login"),
                                password = rs.getString("password"),
                                permissions = rs.getString("permissions"),
                                groupId = groupId
                            )
                        )
                    }

                    users
                }
            }
        }
    }

    fun addUserBadge(badgeId: Int, userId: Int) {
        val query = "INSERT INTO Users_Badges (uid, bid) VALUES (?, ?)"

        getConnection().use { db ->
            db.prepareStatement(query).use { stmt ->
                stmt.setInt(1, userId)
                stmt.setInt(2, badgeId)
                stmt.executeUpdate()
            }
        }
    }

    // admin functies
    fun getEvent(eventId: Int): Event? {
        val query = "SELECT * FROM Events WHERE id = ?"
        var event: Event? = null

        return getConnection().use { db ->
            db.prepareStatement(query).use { stmt ->
                stmt.setInt(1, eventId)
                stmt.executeQuery().use { rs ->
                    if (rs.next()) {
                        event = Event(
                            id = rs.getInt("ID"),
                            name = rs.getString("name"),
                            date = rs.getString("date"),
                            municipality = rs.getString("municipality"),
                            address = rs.getString("address"),
                            programInfo = rs.getString("pro_info"),
                            practicalInfo = rs.getString("pra_info"),
                            description = rs.getString("description")
                        )
                    }
                    event
                }
            }
        }
    }

    fun addEvent(event: Event) {
        val query = "INSERT INTO Events (name, date, municipality, address, pro_info, pra_info, description) VALUES (?, ?, ?, ?, ?, ?, ?)"

        getConnection().use { db ->
            db.prepareStatement(query).use { stmt ->
                stmt.setString(1, event.name)
                stmt.setString(2, event.date)
                stmt.setString(3, event.municipality)
                stmt.setString(4, event.address)
                stmt.setString(5, event.programInfo)
                stmt.setString(6, event.practicalInfo)
                stmt.setString(7, event.description)
                stmt.executeUpdate()
            }
        }
    }

    fun updateEvent(event: Event) {
        val query = "UPDATE Events SET name = ?, date = ?, municipality = ?, address = ?, pro_info = ?, pra_info = ?, description = ? WHERE id = ?"

        getConnection().use { db ->
            db.prepareStatement(query).use { stmt ->
                stmt.setString(1, event.name)
                stmt.setString(2, event.date)
                stmt.setString(3, event.municipality)
                stmt.setString(4, event.address)
                stmt.setString(5, event.programInfo)
                stmt.setString(6, event.practicalInfo)
                stmt.setString(7, event.description)
                stmt.setInt(8, event.id)
                stmt.executeUpdate()
            }
        }
    }

    fun deleteEvent(eventId: Int) {
        val query = "DELETE FROM Events WHERE id = ?"

        getConnection().use { db ->
            db.prepareStatement(query).use { stmt ->
                stmt.setInt(1, eventId)
                stmt.executeUpdate()
            }
        }
    }

    fun getGroupLeaders(): HashMap<Int, String> {
        val query = "SELECT group_id, login FROM Users WHERE permissions='begeleider' GROUP BY group_id LIMIT 30;"

        return getConnection().use { db ->
            db.prepareStatement(query).use { stmt ->
                stmt.executeQuery().use { rs ->
                    val groups = hashMapOf<Int, String>()
                    while (rs.next()) {
                        groups[rs.getInt("group_id")] = rs.getString("login")
                    }
                    groups
                }
            }
        }
    }

    fun getNewGroupId(): Int {
        val query = "SELECT COALESCE(MAX(group_id), 0) + 1 AS id FROM Users"

        return getConnection().use { db ->
            db.prepareStatement(query).use { stmt ->
                stmt.executeQuery().use { rs ->
                    if (rs.next()) {
                        rs.getInt("id")
                    } else {
                        0
                    }
                }
            }
        }
    }

    fun addGroup(users: MutableList<User>) {
        users.forEach { user ->
            val query = "INSERT INTO Users (login, password, permissions, group_id) " +
                "VALUES (?, ?, ?, ?)"

            getConnection().use { db ->
                db.prepareStatement(query).use { stmt ->
                    stmt.setString(1, user.login)
                    stmt.setString(2, user.password)
                    stmt.setString(3, user.permissions)
                    stmt.setInt(4, user.groupId!!)
                    stmt.executeUpdate()
                }
            }
        }
    }
    fun deleteGroup(groupId: Int) {
        val query = "DELETE FROM Users WHERE group_id = ?"

        getConnection().use { db ->
            db.prepareStatement(query).use { stmt ->
                stmt.setInt(1, groupId)
                stmt.executeUpdate()
            }
        }
    }

    fun getContactForms(): MutableMap<String, String> {
        val query = "SELECT name, email FROM Contact"

        return getConnection().use { db ->
            db.prepareStatement(query).use { stmt ->
                stmt.executeQuery().use { rs ->
                    val forms = mutableMapOf<String, String>()
                    while (rs.next()) {
                        forms[rs.getString("name")] = rs.getString("email")
                    }
                    forms
                }
            }
        }
    }
}