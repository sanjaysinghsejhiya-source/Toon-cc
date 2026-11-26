
package com.tooncc.animation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ToonCCApp()
        }
    }
}

val bg = Color(0xFF17191E)
val panel = Color(0xFF22252D)
val accent = Color(0xFFFFA726)
val white = Color(0xFFECEFF4)

@Composable
fun ToonCCApp() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
    ) {
        // Top Menu
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(panel)
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Toon CC", color = accent,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold)
            Text("File   Edit   View   Insert   Modify",
                color = white, fontSize = 12.sp)
            Text("▶  Save", color = accent)
        }

        // Toolbar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(panel)
                .padding(10.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            listOf("Select", "Brush", "Pen",
                "Eraser", "Text", "Shape", "Fill")
                .forEach {
                    Text(it, color = white,
                        fontSize = 12.sp)
                }
        }

        // Work Area
        Row(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .width(90.dp)
                    .fillMaxHeight()
                    .background(panel)
                    .padding(8.dp)
            ) {
                Text("TOOLS", color = accent,
                    fontWeight = FontWeight.Bold)
                listOf("Move", "Brush", "Pencil",
                    "Line", "Oval", "Rectangle",
                    "Text", "Eraser", "Zoom")
                    .forEach {
                        Text(it, color = white,
                            modifier = Modifier.padding(8.dp),
                            fontSize = 12.sp)
                    }
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(12.dp)
                    .background(
                        Color(0xFF30343D),
                        RoundedCornerShape(6.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.85f)
                        .aspectRatio(16f / 9f)
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Animation Stage",
                        color = Color.DarkGray,
                        fontSize = 18.sp)
                }
            }
        }

        // Timeline
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(155.dp)
                .background(panel)
                .padding(10.dp)
        ) {
            Text("TIMELINE",
                color = accent,
                fontWeight = FontWeight.Bold)

            Row(
                modifier = Modifier.padding(top = 12.dp),
                horizontalArrangement =
                    Arrangement.spacedBy(5.dp)
            ) {
                listOf("Layer 1", "Layer 2", "Layer 3")
                    .forEach {
                        Text(it,
                            color = white,
                            modifier = Modifier
                                .background(bg)
                                .padding(10.dp),
                            fontSize = 11.sp)
                    }
            }

            Text("Frames:  1    5    10    15    20    25    30",
                color = white,
                modifier = Modifier.padding(top = 20.dp),
                fontSize = 12.sp)
        }
    }
}
