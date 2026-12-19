package com.wiquert.progresa.ui.student.detail

import com.wiquert.progresa.data.StudentEntity

sealed interface StudentDetailUiState {
    object Loading : StudentDetailUiState
    data class Success(val student: StudentEntity) : StudentDetailUiState
    data class Error(val message: String) : StudentDetailUiState
}