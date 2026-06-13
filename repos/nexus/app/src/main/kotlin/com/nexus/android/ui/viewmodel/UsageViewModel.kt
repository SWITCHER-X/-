package com.nexus.android.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexus.android.data.local.dao.UsageDao
import com.nexus.android.data.local.entity.UsageEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class UsageViewModel @Inject constructor(
    private val usageDao: UsageDao
) : ViewModel() {

    val usageStats: StateFlow<List<UsageEntity>> = usageDao.getAllUsage()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
}
