package com.project.auratextai.ui.screens

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.project.auratextai.data.model.ToneType
import com.project.auratextai.ui.components.ResultCard
import com.project.auratextai.ui.components.ToneButtonGrid
import com.project.auratextai.ui.viewmodel.RewriteViewModel

@Composable
fun HomeScreen(
    viewModel: RewriteViewModel
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        //1️⃣ Input Section
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Your Message",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = uiState.inputText,
                    onValueChange = { viewModel.updateInputText(it) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    placeholder = { Text("Type or paste your message here...") },
                    maxLines = Int.MAX_VALUE
                )

                Text(
                    text = "${uiState.inputText.length} characters",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.align(Alignment.End)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        //2️⃣ Tone Selection Grid
        Text(
            text = "Choose Your Tone",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))


        ToneButtonGrid(
            selectedTone = uiState.lastToneUsed,
            enabled = uiState.inputText.isNotBlank() && !uiState.isLoading,
            onToneSelected = { tone -> viewModel.rewriteText(tone) }
        )


        Spacer(modifier = Modifier.height(16.dp))

        //3️⃣ Result Section
        if (uiState.isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else
            if (uiState.rewrittenText.isNotBlank()) {
                ResultCard(
                    text = uiState.rewrittenText,
                    usedTone = uiState.lastToneUsed,
                    onCopy = { viewModel.copyToClipboard(context) },
                    onShare = { /* Share implementation */ },
                    onTryAnotherTone = {
                        viewModel.clearResult()
                        // or scroll back to tone selection
                    },
                    modifier = Modifier.weight(1f)
                )
            }

        //4️⃣ Error Display
        LaunchedEffect(uiState.error) {
            uiState.error?.let {
                Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
                viewModel.clearError()
            }
        }
    }
}



