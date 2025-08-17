package com.example.calulator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calulator.ui.theme.CalulatorTheme
import kotlin.math.pow

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalulatorTheme {
                CalculatorApp()
            }
        }
    }
}

@Composable
fun CalculatorApp() {
    var selectedTab by remember { mutableStateOf(0) }
    var currentInput by remember { mutableStateOf("") }
    var previousCalculation by remember { mutableStateOf("") }
    var currentResult by remember { mutableStateOf("") }
    var grandTotal by remember { mutableStateOf(0.0) }
    var lastOperation by remember { mutableStateOf("") }
    var waitingForOperand by remember { mutableStateOf(false) }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1A1A1A))
    ) {
        // Navigation Tabs
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            TabButton(
                text = "Calculator",
                isSelected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(16.dp))
            TabButton(
                text = "Converter",
                isSelected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                modifier = Modifier.weight(1f)
            )
        }
        
        if (selectedTab == 0) {
            // Calculator Display
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                if (previousCalculation.isNotEmpty()) {
                    Text(
                        text = previousCalculation,
                        color = Color.Gray,
                        fontSize = 16.sp,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.End
                    )
                }
                if (currentInput.isNotEmpty()) {
                    Text(
                        text = currentInput,
                        color = Color.White,
                        fontSize = 24.sp,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.End
                    )
                }
                if (currentResult.isNotEmpty()) {
                    Text(
                        text = currentResult,
                        color = Color.White,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.End
                    )
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Calculator Keypad
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                // Top row: C, ±, %, ÷
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CalculatorButton(
                        text = "C",
                        onClick = {
                            currentInput = ""
                            currentResult = ""
                            previousCalculation = ""
                            lastOperation = ""
                            waitingForOperand = false
                        },
                        backgroundColor = Color(0xFF404040),
                        textColor = Color(0xFF1A1A1A),
                        modifier = Modifier.weight(1f)
                    )
                    CalculatorButton(
                        text = "±",
                        onClick = {
                            if (currentInput.isNotEmpty()) {
                                currentInput = if (currentInput.startsWith("-")) {
                                    currentInput.substring(1)
                                } else {
                                    "-$currentInput"
                                }
                            }
                        },
                        modifier = Modifier.weight(1f)
                    )
                    CalculatorButton(
                        text = "%",
                        onClick = {
                            if (currentInput.isNotEmpty()) {
                                val value = currentInput.toDoubleOrNull() ?: 0.0
                                currentInput = (value / 100).toString()
                            }
                        },
                        modifier = Modifier.weight(1f)
                    )
                    CalculatorButton(
                        text = "÷",
                        onClick = {
                            performOperation("÷", currentInput, previousCalculation, currentResult) { newInput, newPrevious, newResult ->
                                currentInput = newInput
                                previousCalculation = newPrevious
                                currentResult = newResult
                                lastOperation = "÷"
                                waitingForOperand = true
                            }
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                // Number pad and operations
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Left side - Number pad (3 columns)
                    Column(
                        modifier = Modifier.weight(3f),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Row 7, 8, 9
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            NumberButton("7", onClick = { appendNumber("7", currentInput, waitingForOperand) { currentInput = it; waitingForOperand = false } }, modifier = Modifier.weight(1f))
                            NumberButton("8", onClick = { appendNumber("8", currentInput, waitingForOperand) { currentInput = it; waitingForOperand = false } }, modifier = Modifier.weight(1f))
                            NumberButton("9", onClick = { appendNumber("9", currentInput, waitingForOperand) { currentInput = it; waitingForOperand = false } }, modifier = Modifier.weight(1f))
                        }
                        
                        // Row 4, 5, 6
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            NumberButton("4", onClick = { appendNumber("4", currentInput, waitingForOperand) { currentInput = it; waitingForOperand = false } }, modifier = Modifier.weight(1f))
                            NumberButton("5", onClick = { appendNumber("5", currentInput, waitingForOperand) { currentInput = it; waitingForOperand = false } }, modifier = Modifier.weight(1f))
                            NumberButton("6", onClick = { appendNumber("6", currentInput, waitingForOperand) { currentInput = it; waitingForOperand = false } }, modifier = Modifier.weight(1f))
                        }
                        
                        // Row 1, 2, 3
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            NumberButton("1", onClick = { appendNumber("1", currentInput, waitingForOperand) { currentInput = it; waitingForOperand = false } }, modifier = Modifier.weight(1f))
                            NumberButton("2", onClick = { appendNumber("2", currentInput, waitingForOperand) { currentInput = it; waitingForOperand = false } }, modifier = Modifier.weight(1f))
                            NumberButton("3", onClick = { appendNumber("3", currentInput, waitingForOperand) { currentInput = it; waitingForOperand = false } }, modifier = Modifier.weight(1f))
                        }
                        
                        // Bottom row: GT, 0, .
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CalculatorButton(
                                text = "GT",
                                onClick = {
                                    currentInput = grandTotal.toString()
                                    currentResult = ""
                                    waitingForOperand = false
                                },
                                modifier = Modifier.weight(1f)
                            )
                            NumberButton("0", onClick = { appendNumber("0", currentInput, waitingForOperand) { currentInput = it; waitingForOperand = false } }, modifier = Modifier.weight(1f))
                            NumberButton(".", onClick = { 
                                if (!currentInput.contains(".")) {
                                    appendNumber(".", currentInput, waitingForOperand) { currentInput = it; waitingForOperand = false }
                                }
                            }, modifier = Modifier.weight(1f))
                        }
                    }
                    
                    // Right side - Operations (1 column)
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CalculatorButton(
                            text = "×",
                            onClick = {
                                performOperation("×", currentInput, previousCalculation, currentResult) { newInput, newPrevious, newResult ->
                                    currentInput = newInput
                                    previousCalculation = newPrevious
                                    currentResult = newResult
                                    lastOperation = "×"
                                    waitingForOperand = true
                                }
                            }
                        )
                        CalculatorButton(
                            text = "−",
                            onClick = {
                                performOperation("−", currentInput, previousCalculation, currentResult) { newInput, newPrevious, newResult ->
                                    currentInput = newInput
                                    previousCalculation = newPrevious
                                    currentResult = newResult
                                    lastOperation = "−"
                                    waitingForOperand = true
                                }
                            }
                        )
                        CalculatorButton(
                            text = "+",
                            onClick = {
                                performOperation("+", currentInput, previousCalculation, currentResult) { newInput, newPrevious, newResult ->
                                    currentInput = newInput
                                    previousCalculation = newPrevious
                                    currentResult = newResult
                                    lastOperation = "+"
                                    waitingForOperand = true
                                }
                            }
                        )
                        CalculatorButton(
                            text = "=",
                            onClick = {
                                if (lastOperation.isNotEmpty() && currentInput.isNotEmpty()) {
                                    val result = calculateResult(previousCalculation, currentInput, lastOperation)
                                    grandTotal += result
                                    previousCalculation = "$previousCalculation $currentInput = $result"
                                    currentInput = ""
                                    currentResult = result.toString()
                                    lastOperation = ""
                                    waitingForOperand = true
                                }
                            },
                            backgroundColor = Color(0xFFFF9500)
                        )
                    }
                }
            }
        } else {
            // Converter tab (placeholder)
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Converter Coming Soon",
                    color = Color.White,
                    fontSize = 24.sp
                )
            }
        }
    }
}

@Composable
fun TabButton(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clickable { onClick() }
            .padding(vertical = 8.dp)
    ) {
        Text(
            text = text,
            color = if (isSelected) Color(0xFFFF9500) else Color.Gray,
            fontSize = 18.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
        if (isSelected) {
            Spacer(modifier = Modifier.height(4.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(2.dp)
                    .background(Color(0xFFFF9500))
            )
        }
    }
}

@Composable
fun CalculatorButton(
    text: String,
    onClick: () -> Unit,
    backgroundColor: Color = Color(0xFF404040),
    textColor: Color = Color.White,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .clip(CircleShape)
            .background(backgroundColor)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = textColor,
            fontSize = 24.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun NumberButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    CalculatorButton(
        text = text,
        onClick = onClick,
        modifier = modifier
    )
}

fun appendNumber(number: String, currentInput: String, waitingForOperand: Boolean, onUpdate: (String) -> Unit) {
    if (waitingForOperand) {
        onUpdate(number)
    } else {
        onUpdate(currentInput + number)
    }
}

fun performOperation(
    operation: String,
    currentInput: String,
    previousCalculation: String,
    currentResult: String,
    onUpdate: (String, String, String) -> Unit
) {
    val input = if (currentInput.isEmpty()) currentResult else currentInput
    if (input.isNotEmpty()) {
        val newPrevious = if (previousCalculation.isEmpty()) {
            "$input $operation"
        } else {
            "$previousCalculation $input $operation"
        }
        onUpdate("", newPrevious, "")
    }
}

fun calculateResult(previousCalculation: String, currentInput: String, operation: String): Double {
    val parts = previousCalculation.split(" ")
    val firstNumber = parts.firstOrNull()?.toDoubleOrNull() ?: 0.0
    val secondNumber = currentInput.toDoubleOrNull() ?: 0.0
    
    return when (operation) {
        "+" -> firstNumber + secondNumber
        "−" -> firstNumber - secondNumber
        "×" -> firstNumber * secondNumber
        "÷" -> if (secondNumber != 0.0) firstNumber / secondNumber else 0.0
        else -> secondNumber
    }
}

@Preview(showBackground = true)
@Composable
fun CalculatorPreview() {
    CalulatorTheme {
        CalculatorApp()
    }
}