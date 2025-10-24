package com.example.responsi1mobileh1d023040.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.responsi1mobileh1d023040.api.RetrofitClient
import com.example.responsi1mobileh1d023040.model.TeamResponse
import kotlinx.coroutines.launch

class TeamViewModel : ViewModel() {

    private val API_KEY = "54a3371515ed4fd3aa5c63c6a178bbec"
    private val TEAM_ID = 532

    private val _teamData = MutableLiveData<TeamResponse?>()
    val teamData: LiveData<TeamResponse?> = _teamData

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    init {
        fetchTeamData()
    }

    fun fetchTeamData() {
        if (_isLoading.value == true) return

        _isLoading.value = true
        _errorMessage.value = null

        viewModelScope.launch {
            try {
                val response = RetrofitClient.api.getTeamData(API_KEY, TEAM_ID)

                if (response.isSuccessful) {
                    _teamData.value = response.body()
                } else {
                    _errorMessage.value = "Gagal memuat data: HTTP ${response.code()}"
                    _teamData.value = null
                }
            } catch (e: Exception) {
                _errorMessage.value = "Gagal koneksi: ${e.message}"
                _teamData.value = null
            } finally {
                _isLoading.value = false
            }
        }
    }
}