package com.wiquert.progresa.ui.student.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import org.koin.androidx.compose.koinViewModel

@Composable
fun StudentListScreen(
    onAddClick: () -> Unit,
    onStudentClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: StudentListViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(modifier = modifier.fillMaxSize()) {

        // Шапка с добавлением ученика
        StudentListHeader(onAddClick = onAddClick)
        Box(Modifier.weight(1f)) {

            // Состояния загрузки экрана
            when (val state = uiState) {
                is StudentListUiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                is StudentListUiState.Success -> {
                    if (state.students.isEmpty()) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "Учеников пока нет")
                        }
                    } else {
                        LazyColumn(modifier = Modifier.fillMaxSize()) {
                            items(state.students, key = { it.id }) { student ->
                                Text(
                                    text = student.name,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { onStudentClick(student.id) }
                                        .padding(16.dp)
                                )
                            }
                        }
                    }
                }

                is StudentListUiState.Error -> {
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

//Шапка
@Composable
private fun StudentListHeader(
    onAddClick : () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth().padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Ученики", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.weight(1f))
        IconButton(onClick = onAddClick) {
            Text("+")
        }
    }

}
