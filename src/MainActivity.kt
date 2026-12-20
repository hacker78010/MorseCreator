package com.example.morsecreator 

/*
 * =========================================================================
 *  Morse Code Creator
 *  Created by: hacker78010 (https://github.com)
 *  Copyright © 2026 hacker78010. All rights reserved.
 * =========================================================================
 */

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


val textToMorseMap = mapOf(
    'A' to ".-",   'B' to "-...", 'C' to "-.-.", 'D' to "-..",  'E' to ".",
    'F' to "..-.", 'G' to "--.",  'H' to "....", 'I' to "..",   'J' to ".---",
    'K' to "-.-",  'L' to ".-..", 'M' to "--",   'N' to "-.",   'O' to "---",
    'P' to ".--.", 'Q' to "--.-", 'R' to ".-.",  'S' to "...",  'T' to "-",
    'U' to "..-",  'V' to "...-", 'W' to ".--",  'X' to "-..-", 'Y' to "-.--",
    'Z' to "--..", '1' to ".----",'2' to "..---",'3' to "...--",'4' to "....-",
    '5' to ".....",'6' to "-....",'7' to "--...",'8' to "---..",'9' to "----.",
    '0' to "-----",' ' to "/"
)


val morseToTextMap = textToMorseMap.entries.associate { (k, v) -> v to k }

fun encodeToMorse(input: String): String {
    return input.uppercase().mapNotNull { textToMorseMap[it] }.joinToString(" ")
}

fun decodeFromMorse(morse: String): String {
    return morse.trim().split(" ").map { code ->
        if (code == "/") " " else morseToTextMap[code] ?: "?"
    }.joinToString("")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MorseTranslatorScreen()
                }
            }
        }
    }
}

@Composable
fun MorseTranslatorScreen() {
    val clipboardManager = LocalClipboardManager.current
    var inputText by remember { mutableStateOf("") }
    var isMorseToText by remember { mutableStateOf(false) }
    var copiedMessage by remember { mutableStateOf(false) }

    val result = if (isMorseToText) {
        decodeFromMorse(inputText)
    } else {
        encodeToMorse(inputText)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "📡 Morse Code Creator",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

                OutlinedButton(onClick = {
                isMorseToText = !isMorseToText
                inputText = ""
                copiedMessage = false
            }) {
                Text(if (isMorseToText) "Λειτουργία: Μορς ➔ Κείμενο" else "Λειτουργία: Κείμενο ➔ Μορς")
            }

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = inputText,
                onValueChange = {
                    inputText = it
                    copiedMessage = false
                },
                label = {
                    Text(if (isMorseToText) "Γράψε Μορς (π.χ. ... --- ...)" else "Γράψε μήνυμα (π.χ. SOS)")
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(text = "Αποτέλεσμα:", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)

            Text(
                text = result.ifEmpty { "..." },
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(vertical = 12.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

        
            Button(
                onClick = {
                    if (result.isNotEmpty()) {
                        clipboardManager.setText(AnnotatedString(result))
                        copiedMessage = true
                    }
                },
                enabled = result.isNotEmpty(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text(if (copiedMessage) "Αντιγράφηκε! ✅" else "Αντιγραφή Αποτελέσματος 📋")
            }
        }

        
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(bottom = 8.dp)
        ) {
            Text(
                text = "Developed by hacker78010",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "github.com/hacker78010",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Copyright © 2026 hacker78010. All rights reserved.",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
