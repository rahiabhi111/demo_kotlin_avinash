package com.example.demo_avinash.presentation.UI.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.demo_avinash.R

@Composable
fun DrawerMenuItem(
    icon: Int,
    title: String,
    badgeCount: Int? = null,
    isSelected: Boolean = false,
    onClick: () -> Unit
) {
    val backgroundBrush = Brush.horizontalGradient(
        colors = if (isSelected) {
            listOf(Color(0xFF1E3C72), Color(0xFF2A5298))  // your blue gradient
        } else {
            listOf(Color.Transparent, Color.Transparent)
        }
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(backgroundBrush)
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .background(
                    color = Color(0x001E3C72),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = icon),
                contentDescription = null,
                modifier = Modifier.size(40.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = title,
            color = Color.White,
            fontSize = 16.sp,
            modifier = Modifier.weight(1f)
        )

        if (badgeCount != null) {
            Box(
                modifier = Modifier
                    .background(
                        color = Color(0xFF6AA8FF),
                        shape = androidx.compose.foundation.shape.CircleShape
                    )
                    .padding(horizontal = 12.dp, vertical = 3.dp)
            ) {
                Text(
                    text = badgeCount.toString(),
                    color = Color.White,
                    fontSize = 12.sp
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
        }

        Icon(
            painter = painterResource(id = R.drawable.chevron),
            contentDescription = null,
            tint = Color.White.copy(alpha = 0.7f),
            modifier = Modifier.size(16.dp)
        )
    }
}
