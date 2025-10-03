package com.nguyen.jetweather.screens.settings

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nguyen.jetweather.model.Unite
import com.nguyen.jetweather.repository.WeatherDbRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(private val repository: WeatherDbRepository) : ViewModel() {
    private val _units = MutableStateFlow<List<Unite>>(emptyList())
    val units = _units.asStateFlow()

    init {
        viewModelScope.launch(Dispatchers.IO) {
            repository.getAllUnits().distinctUntilChanged().collect { list ->
                if (list.isEmpty()) {
                    Log.d("TAGG", "Empty units")
                } else {
                    _units.value = list
                    Log.d("TAGG", "Units: ${units.value}")
                }
            }
        }
    }

    fun insertUnit(unit: Unite) = viewModelScope.launch {
        Log.d("TAGG", "insertUnit: $unit")
        repository.insertUnit(unit)
    }

    fun updateUnit(unit: Unite) = viewModelScope.launch { repository.updateUnit(unit) }

    fun deleteUnit(unit: Unite) = viewModelScope.launch { repository.deleteUnit(unit) }

    fun deleteAllUnits() = viewModelScope.launch { repository.deleteAllUnits() }
}