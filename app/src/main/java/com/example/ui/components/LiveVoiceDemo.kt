package com.example.ui.components

import android.content.Context
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.TranscriptItem
import com.example.service.AIService
import com.example.service.VoiceService
import com.example.ui.theme.VaaniEmeraldSecondary
import com.example.ui.theme.VaaniPurplePrimary
import kotlinx.coroutines.launch

@Composable
fun LiveVoiceDemo(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val keyboardController = LocalSoftwareKeyboardController.current

    val voiceService = remember { VoiceService(context) }
    DisposableEffect(Unit) {
        onDispose {
            voiceService.destroy()
        }
    }

    var isActive by remember { mutableStateOf(false) }
    var isListening by remember { mutableStateOf(false) }
    var isSpeaking by remember { mutableStateOf(false) }
    var inputText by remember { mutableStateOf("") }

    val messages = remember {
        mutableStateListOf(
            TranscriptItem("agent", "Namaste! How can I help you today?", "10:00 AM")
        )
    }

    val listState = rememberLazyListState()

    fun speakAgentMessage(text: String) {
        isSpeaking = true
        voiceService.speak(text) {
            isSpeaking = false
        }
    }

    fun handleUserMessage(userMsg: String) {
        if (userMsg.isBlank()) return
        messages.add(TranscriptItem("user", userMsg, "Now"))
        inputText = ""
        keyboardController?.hide()

        coroutineScope.launch {
            listState.animateScrollToItem(messages.size - 1)
            val history = messages.map { Pair(it.sender, it.text) }
            val response = AIService.generateAgentResponse(
                systemInstructions = "You are VaaniFlow AI voice receptionist. Speak in friendly Hinglish, keep responses brief under 2 sentences, and invite appointment booking.",
                userMessage = userMsg,
                language = "Hinglish",
                history = history
            )
            messages.add(TranscriptItem("agent", response, "Now"))
            listState.animateScrollToItem(messages.size - 1)
            speakAgentMessage(response)
        }
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("live_voice_demo_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF111827)),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            // Header Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(if (isActive) VaaniEmeraldSecondary else Color(0xFF64748B))
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isActive) "AGENT ONLINE — HINDI/HINGLISH" else "INTERACTIVE VOICE DEMO",
                        color = Color(0xFF94A3B8),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.labelSmall
                    )
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFF1E293B)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = "Gemini AI",
                            tint = VaaniEmeraldSecondary,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (AIService.isGeminiConfigured()) "Gemini Live AI" else "Interactive Demo",
                            color = VaaniEmeraldSecondary,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Waveform Visualizer
            WaveformVisualizer(
                isSpeaking = isSpeaking,
                isListening = isListening
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Conversation Transcript Area
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFF0F172A))
                    .border(1.dp, Color(0xFF1E293B), RoundedCornerShape(12.dp))
                    .padding(12.dp)
            ) {
                LazyColumn(
                    state = listState,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(messages) { msg ->
                        val isAgent = msg.sender == "agent"
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = if (isAgent) Arrangement.Start else Arrangement.End
                        ) {
                            Surface(
                                shape = RoundedCornerShape(
                                    topStart = 12.dp,
                                    topEnd = 12.dp,
                                    bottomStart = if (isAgent) 2.dp else 12.dp,
                                    bottomEnd = if (isAgent) 12.dp else 2.dp
                                ),
                                color = if (isAgent) Color(0xFF1E293B) else VaaniPurplePrimary,
                                modifier = Modifier.widthIn(max = 260.dp)
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Text(
                                        text = if (isAgent) "VaaniFlow AI" else "You",
                                        color = if (isAgent) Color(0xFF94A3B8) else Color(0xFFE2E8F0),
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = msg.text,
                                        color = Color.White,
                                        fontSize = 13.sp,
                                        lineHeight = 18.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Text Fallback Input
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    placeholder = { Text("Or type a response...", color = Color(0xFF64748B), fontSize = 13.sp) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("demo_input_field"),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFF0F172A),
                        unfocusedContainerColor = Color(0xFF0F172A),
                        focusedBorderColor = VaaniPurplePrimary,
                        unfocusedBorderColor = Color(0xFF1E293B),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                    keyboardActions = KeyboardActions(onSend = { handleUserMessage(inputText) })
                )

                Spacer(modifier = Modifier.width(8.dp))

                IconButton(
                    onClick = { handleUserMessage(inputText) },
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(VaaniPurplePrimary)
                        .testTag("send_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Send,
                        contentDescription = "Send",
                        tint = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Main Interactive Action Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (!isActive) {
                    Button(
                        onClick = {
                            isActive = true
                            speakAgentMessage("Namaste! How can I help you today?")
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("start_demo_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = VaaniPurplePrimary)
                    ) {
                        Icon(imageVector = Icons.Default.PlayArrow, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Start Interactive Demo", fontWeight = FontWeight.Bold)
                    }
                } else {
                    Button(
                        onClick = {
                            if (isListening) {
                                voiceService.stopListening()
                                isListening = false
                            } else {
                                isListening = true
                                voiceService.startListening(
                                    onResult = { recognizedText ->
                                        isListening = false
                                        handleUserMessage(recognizedText)
                                    },
                                    onError = { err ->
                                        isListening = false
                                    }
                                )
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("mic_toggle_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isListening) Color(0xFFFF7675) else VaaniEmeraldSecondary
                        )
                    ) {
                        Icon(
                            imageVector = if (isListening) Icons.Default.MicOff else Icons.Default.Mic,
                            contentDescription = "Mic"
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (isListening) "Listening..." else "Speak Now")
                    }

                    OutlinedButton(
                        onClick = {
                            voiceService.stopSpeaking()
                            voiceService.stopListening()
                            isListening = false
                            isSpeaking = false
                            messages.clear()
                            messages.add(TranscriptItem("agent", "Namaste! How can I help you today?", "10:00 AM"))
                        },
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("reset_demo_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFCBD5E1)),
                        border = ButtonDefaults.outlinedButtonBorder.copy(brush = androidx.compose.ui.graphics.SolidColor(Color(0xFF334155)))
                    ) {
                        Icon(imageVector = Icons.Default.Refresh, contentDescription = "Reset")
                    }
                }
            }
        }
    }
}
