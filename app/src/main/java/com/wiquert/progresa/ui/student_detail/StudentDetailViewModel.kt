package com.wiquert.progresa.ui.student_detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wiquert.progresa.data.StudentEntity
import com.wiquert.progresa.domain.repository.StudentRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class StudentDetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repository: StudentRepository
) : ViewModel() {

    private val studentId: Int = checkNotNull(savedStateHandle["studentId"])

    val uiState: StateFlow<StudentDetailUiState> = repository.getStudentById(studentId)
        .map<StudentEntity?, StudentDetailUiState> { student ->
            if (student == null) StudentDetailUiState.Error("Ученик не найден")
            else StudentDetailUiState.Success(student)
        }
        .catch { emit(StudentDetailUiState.Error(it.message ?: "Не удалось загрузить ученика")) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = StudentDetailUiState.Loading
        )
}