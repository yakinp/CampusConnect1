package com.campusconnect.app.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.campusconnect.app.model.Note

@Composable
fun NoteCard(

    note: Note,

    onOpenPdf: () -> Unit

) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),

        elevation = CardDefaults.cardElevation(4.dp)

    ) {

        Column(

            modifier = Modifier.padding(16.dp)

        ) {

            Text(

                text = note.title,

                style = MaterialTheme.typography.titleLarge,

                fontWeight = FontWeight.Bold

            )

            Spacer(modifier = Modifier.height(6.dp))

            Text("📚 Subject : ${note.subject}")

            Spacer(modifier = Modifier.height(4.dp))

            Text("🏫 Branch : ${note.branch}")

            Spacer(modifier = Modifier.height(4.dp))

            Text("🎓 Semester : ${note.semester}")

            Spacer(modifier = Modifier.height(8.dp))

            Text(note.description)

            Spacer(modifier = Modifier.height(16.dp))

            Button(

                onClick = onOpenPdf,

                modifier = Modifier.fillMaxWidth()

            ) {

                Text("Open PDF")

            }

        }

    }

}