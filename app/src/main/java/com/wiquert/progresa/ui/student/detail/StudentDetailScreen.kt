package com.wiquert.progresa.ui.student.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.wiquert.progresa.data.StudentEntity
import org.koin.androidx.compose.koinViewModel

@Composable
fun StudentDetailScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: StudentDetailViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(modifier = modifier.fillMaxSize()) {
        StudentDetailHeader(onBack = onBack)
        Box(modifier = Modifier.weight(1f)) {
            when (val state = uiState) {
                is StudentDetailUiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                is StudentDetailUiState.Success -> StudentDetailContent(state.student)
                is StudentDetailUiState.Error -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(state.message)
                    }
                }
            }
        }

    }
}

// Шапка
@Composable
private fun StudentDetailHeader(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Об ученике", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.weight(1f))
        IconButton(onClick = onBack) {
            Text("✕")
        }
    }
}

// Карточка – детальная информация о самом ученике
@Composable
private fun StudentDetailContent(
    student: StudentEntity,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(student.name, style = MaterialTheme.typography.headlineSmall)
        DetailRow("Предмет", student.subject)
        DetailRow("Класс", student.grade)
        DetailRow("Формат", student.lessonFormat)
        DetailRow("Стоимость", "${student.lessonPrice} ₽")
        DetailRow("Телефон", student.phoneNumber.ifBlank { "—" })
    }
}

//Подпись - значение
@Composable
private fun DetailRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier.fillMaxWidth()) {
        Text(label, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.weight(1f))
        Text(value)
    }
}