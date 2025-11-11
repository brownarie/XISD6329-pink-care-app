package com.example.pinkc2.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

object SimpleDataManager {
    private val _users = mutableListOf<User>()
    private val _periodRecords = mutableListOf<PeriodRecord>()

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser

    private val _userPeriodRecords = MutableStateFlow<List<PeriodRecord>>(emptyList())
    val userPeriodRecords: StateFlow<List<PeriodRecord>> = _userPeriodRecords

    fun login(email: String, password: String): User? {
        return _users.find { it.email == email && it.password == password }
    }

    fun register(user: User): Boolean {
        return if (_users.any { it.email == user.email }) {
            false // User already exists
        } else {
            _users.add(user.copy(id = (_users.size + 1).toLong()))
            true
        }
    }

    fun setCurrentUser(user: User?) {
        _currentUser.value = user
        if (user != null) {
            _userPeriodRecords.value = _periodRecords.filter { it.userId == user.id }
        }
    }

    fun addPeriodRecord(record: PeriodRecord): Boolean {
        _periodRecords.add(record.copy(id = (_periodRecords.size + 1).toLong()))
        _currentUser.value?.let { user ->
            _userPeriodRecords.value = _periodRecords.filter { it.userId == user.id }
        }
        return true
    }

    fun getPeriodRecords(userId: Long): List<PeriodRecord> {
        return _periodRecords.filter { it.userId == userId }
    }

    fun clearData() {
        _users.clear()
        _periodRecords.clear()
        _currentUser.value = null
        _userPeriodRecords.value = emptyList()
    }
}