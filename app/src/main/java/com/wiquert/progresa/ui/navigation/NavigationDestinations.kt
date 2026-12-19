package com.wiquert.progresa.ui.navigation

object NavigationDestinations {
    const val STUDENT_LIST = "student_list"
    const val STUDENT_FORM = "student_form"
    const val STUDENT_DETAIL = "student_detail/{studentId}"

    fun studentDetail(studentId: Int): String = "student_detail/$studentId"
}