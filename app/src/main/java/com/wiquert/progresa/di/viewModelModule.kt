package com.wiquert.progresa.di

import com.wiquert.progresa.ui.student.detail.StudentDetailViewModel
import com.wiquert.progresa.ui.student.form.StudentFormViewModel
import com.wiquert.progresa.ui.student.list.StudentListViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModelOf(::StudentListViewModel)
    viewModelOf(::StudentFormViewModel)
    viewModelOf(::StudentDetailViewModel)
}