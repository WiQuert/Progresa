package com.wiquert.progresa.ui.student_form

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wiquert.progresa.data.StudentEntity
import com.wiquert.progresa.domain.repository.StudentRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch

class StudentFormViewModel(private val repository: StudentRepository) : ViewModel() {
    private val _saved = MutableSharedFlow<Unit>()
    val saved: SharedFlow<Unit> = _saved


    fun addStudent(
        name: String,
        grade: String,
        subject: String,
        lessonFormat: String,
        lessonPrice: String,
        phoneNumber: String
    ) {
        viewModelScope.launch {
            repository.insertStudent(
                StudentEntity(
                    name = name,
                    grade = grade,
                    subject = subject,
                    lessonFormat = lessonFormat,
                    lessonPrice = lessonPrice.toIntOrNull() ?: 0,
                    phoneNumber = phoneNumber
                )
            )
            _saved.emit(Unit)
        }
    }
}