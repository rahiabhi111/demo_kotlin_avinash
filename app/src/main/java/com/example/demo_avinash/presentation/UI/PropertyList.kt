package com.example.demo_avinash.presentation.UI

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.demo_avinash.R

@Composable
fun PropertyList(
    modifier: Modifier = Modifier,
    onItemClick : ()-> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp)
            .clip(RoundedCornerShape(20.dp))
            .clickable{
                onItemClick()
            }
            .background(Color(0xC81C1D2E))
    ) {
        Column() {
            Box(
                modifier = modifier
                    .fillMaxWidth()
                    .height(288.dp)
                    .clip(RoundedCornerShape(20.dp))

            ) {
                Image(
                    painter = painterResource(id = R.drawable.frame__1_),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                Box(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 0.dp)
                        .clip(RoundedCornerShape(1.dp))
                        .background(Color(0x59272B45))
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = Color(0xFF00D7C6),
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "4.1 (1,648)",
                            color = Color.White,
                            fontSize = 14.sp
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 16.dp)
                        .clip(RoundedCornerShape(1.dp))
                        .background(Color(0x59272B45))
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
//                    Image(
//                        painter = painterResource(id = R.drawable.favorite),
//                        contentDescription = "Favorite",
//                        modifier = Modifier
//                            .size(60.dp)
//                            .padding(4.dp)
//                            .background(Color(0x00272B45))
//                    )
                }

                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .offset(y = 15.dp)
                        .padding(top = 16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .blur(
                                radiusX = 40.dp,
                                radiusY = 40.dp,
                                edgeTreatment = BlurredEdgeTreatment(RoundedCornerShape(16.dp))
                            )
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color(0xA92A2D46))
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .padding(vertical = 16.dp)
                    ) {
                        Text(
                            text = "Toronto, Canada",
                            color = Color.White,
                            fontSize = 20.sp,
                            modifier = Modifier.padding(start = 16.dp, end = 16.dp),
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFF21273D)),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(Modifier.padding(horizontal = 16.dp)) {
                                Text("COST", color = Color.Gray, fontSize = 12.sp)
                                Text("$200 CAD / night", color = Color.White, fontSize = 14.sp)
                            }

                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.background(Color(0xFF21273D))
                            ) {
                                Text("DISTANCE", color = Color.Gray, fontSize = 12.sp)
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Image(
                                        painter = painterResource(id = R.drawable.location),
                                        contentDescription = null,
                                        modifier = Modifier.size(12.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("257 km", color = Color.White, fontSize = 14.sp)
                                }
                            }

                            Column {
                                Text("AVAILABLE", color = Color.Gray, fontSize = 12.sp)
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Image(
                                        painter = painterResource(id = R.drawable.calender),
                                        contentDescription = null,
                                        modifier = Modifier.size(13.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Oct 24 - 26", color = Color.White, fontSize = 12.sp)
                                }

                            }
                        }
                    }
                }


            }

        }

    }
}