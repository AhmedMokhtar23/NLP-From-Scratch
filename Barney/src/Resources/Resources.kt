package Resources

import java.sql.DriverManager
import java.sql.ResultSet

abstract class Database(val database: String, val user: String, val password: String) {

    val driver = "com.mysql.jdbc.Driver"
    val url = "jdbc:mysql://localhost/"

    fun execute_result(query: String): Table_Class {
        Class.forName(driver)
        val connection = DriverManager.getConnection(url + database, user, password)
        val statment = connection.createStatement()
        val result = Table_Class(statment.executeQuery(query))
        connection.close()
        return result
    }

    fun execute_query(query: String): Boolean {
        Class.forName(driver)
        val connection = DriverManager.getConnection(url + database, user, password)
        val statment = connection.createStatement()
        val result = statment.execute(query)
        connection.close()
        return result
    }

}

class Table_Class(result: ResultSet) {
    private val table: Array<Sorted_Map_Class<String, Any?>>
    val row_count: Int get() = table.size
    val column_count: Int get() = if (table.isNotEmpty()) table[0].size else 0
    val isEmpty: Boolean get() = row_count == 0
    val isNotEmoty: Boolean get() = row_count > 0

    init {
        val table_list = ArrayList<Sorted_Map_Class<String, Any?>>()
        while (result.next()) {
            val row = Sorted_Map_Class<String, Any?>()
            for (i in 1..result.metaData.columnCount) {
                row.put(result.metaData.getColumnLabel(i), result.getObject(i))
            }
            table_list.add(row)
        }
        table = table_list.toTypedArray()
    }

    fun <T> get(row: Int, column: Int) = table[row].get(column) as T?
    fun <T> get(row: Int, column: String) = table[row].get(column) as T?

    fun print() {
        for (row in table) {
            println("================")
            for (i in 0 until row.size) print("${row.getKey(i)} , ")
            println()
            for (i in 0 until row.size) {
                val cell = row.get(i)
                when (cell) {
                    is String -> print(cell)
                    is Boolean -> print(cell)
                    null -> print("null")
                }
                print(" , ")
            }
            println()
            println("================")
        }
    }
}

private class Sorted_Map_Class<K, O> {
    private var keys = HashMap<Int, K>()

    private var m = HashMap<K, O>()

    val size: Int get() = m.size

    fun getKey(index: Int): K? {
        return keys[index]
    }

    fun clear() {
        m.clear()
        keys.clear()
    }

    fun get(key: K) = m[key]

    fun get(index: Int) = m[keys[index]]

    fun put(key: K, value: O) {
        keys.put(m.size, key)
        m.put(key, value)
    }

    fun remove(key: K) {
        for (i in 0 until m.size) {
            if (keys[i] == key) {
                keys.remove(i)
            }
        }
        m.remove(key)
    }

    fun remove(index: Int) {
        m.remove(keys[index])
        keys.remove(index)
    }
}

class Resources_Exception(val msg: String) : Exception() {
    override val message: String?
        get() = msg
}
