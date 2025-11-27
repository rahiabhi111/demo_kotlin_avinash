package com.example.demo_avinash.presentation.UI

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.demo_avinash.R
import com.example.demo_avinash.presentation.UI.common.DrawerMenuItem
import kotlinx.coroutines.launch


@Composable
fun HomeScreen(paddingValues: PaddingValues , navHostController: NavHostController) {
    Scaffold(
        containerColor = Color(0xFF18192B)
    ) { paddingValues ->
        SlideMenuScreen(paddingValues ,navHostController, onMenuClick = {

        })


    }

}




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SlideMenuScreen(paddingValues: PaddingValues, navHostController: NavHostController, onMenuClick: () -> Unit) {

    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                modifier = Modifier
                    .fillMaxHeight()
                    .verticalScroll(rememberScrollState())
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF131321),
                                Color(0xF7131321),
                                Color(0xFC141526),
                                Color(0xFF17182C),
                                Color(0xFF17182C),
                                Color(0xF318192B),
                                Color(0xEB2F2D44)
                            )
                        )
                    ),
                drawerContainerColor = Color.Transparent
            ) {
                Column(
                    modifier = Modifier
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0x1B0F55E8),
                                    Color(0x0D0F55E8),
                                    Color(0xC618192B),
                                    Color(0x00393750)
                                )
                            )
                        ),

                ) {
                Spacer(modifier = Modifier.height(20.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Spacer(modifier = Modifier.width(12.dp))
                    Image(
                        painter = painterResource(id = R.drawable.profile_icon),
                        contentDescription = null,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column() {
                        Text("Alice Portman", color = Color.White, fontSize = 16.sp)
                        Text("Show Profile", color = Color.Gray, fontSize = 12.sp)

                    }
                    Spacer(modifier = Modifier.width(98.dp))
                    Image(
                        painter = painterResource(id = R.drawable.close_button),
                        contentDescription = null,
                        modifier = Modifier.size(58.dp).clickable{
                            scope.launch {
                                drawerState.close()
                            }
                        }


                    )

                }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text("Account Setting", color = Color.Gray, fontSize = 16.sp,fontWeight = FontWeight.W600 , modifier = Modifier.padding(start = 30.dp))
                    Spacer(modifier = Modifier.height(10.dp))
                }
                DrawerMenuItem(
                    R.drawable.noti,
                    "Notification",
                    badgeCount = 4,
                    isSelected = false,
                    onClick = {
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )
                Divider()

                DrawerMenuItem(
                    R.drawable.payment,
                    "Payment",
                    badgeCount = 4,
                    isSelected = false,
                    onClick = {
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )
                Divider()

                DrawerMenuItem(
                    R.drawable.translate,
                    "Translate",
                    badgeCount = null,
                    isSelected = false,
                    onClick = {
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )
                Divider()

                DrawerMenuItem(
                    R.drawable.three_line,
                    "Privacy",
                    badgeCount = null,
                    isSelected = false,
                    onClick = {
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )
                Divider()

                Spacer(Modifier.height(80.dp))

                Text("Hosting", color = Color.Gray, fontSize = 16.sp ,fontWeight = FontWeight.W600, modifier = Modifier.padding(start = 30.dp))
                DrawerMenuItem(
                    R.drawable.three_line,
                    "Listing",
                    badgeCount = null,
                    isSelected = false,
                    onClick = {
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )
                Divider()
                DrawerMenuItem(
                    R.drawable.three_line,
                    "Listing",
                    badgeCount = null,
                    isSelected = false,
                    onClick = {
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )
                Spacer(Modifier.height(80.dp))
                Text("More", color = Color.Gray, fontSize = 16.sp ,fontWeight = FontWeight.W600
                    , modifier = Modifier.padding(start = 30.dp))


                DrawerMenuItem(
                    R.drawable.three_line,
                    "Dark Mode",
                    badgeCount = null,
                    isSelected = false,
                    onClick = {
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )

                Divider()
                DrawerMenuItem(
                    R.drawable.three_line,
                    "Update",
                    badgeCount = null,
                    isSelected = false,
                    onClick = {
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )

            }
        }
    ) {
        Column(
            modifier = Modifier.padding(all = 20.dp)

        ) {
            SearchBar(
                onMenuClick = {
                    scope.launch { drawerState.open() }
                }
            )
            Spacer(modifier = Modifier.height(16.dp))
            BookingList(navHostController)
        }
    }
}

@Composable
fun SearchBar(onMenuClick: () -> Unit) {

    var text by remember { mutableStateOf("") }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            painter = painterResource(id = R.drawable.three_line),
            contentDescription = "Menu",
            tint = Color.White,
            modifier = Modifier
                .size(48.dp)
                .clickable { onMenuClick() }
        )

        Spacer(modifier = Modifier.width(8.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp),
        ) {
            Image(
                painter = painterResource(id = R.drawable.searchfield),
                modifier = Modifier.matchParentSize(),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
            )
            TextField(
                value = text,
                onValueChange = { text = it },
                placeholder = {
                    Text(
                        "Where to?",
                        color = Color.Gray
                    )
                },
                textStyle = LocalTextStyle.current.copy(color = Color.White),

                leadingIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.search_icon),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                        tint = Color.Gray
                    )
                },

                trailingIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.microphone),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                        tint = Color.Gray
                    )
                },

                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color.Transparent,
                    focusedContainerColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    cursorColor = Color.White
                ),

                modifier = Modifier
                    .fillMaxWidth()
                   /// .height(60.dp)
                    .padding(horizontal = 15.dp )
                    .align(Alignment.Center)
            )
        }
    }
}

@Composable
fun BookingList(navHostController: NavHostController) {
    val list = listOf("abhi", "rahi" ,"abhi", "rahi","abhi", "rahi")
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(list) {
            PropertyList(
                onItemClick = {
                    navHostController.navigate("details")
                }
            )
        }
    }
}
