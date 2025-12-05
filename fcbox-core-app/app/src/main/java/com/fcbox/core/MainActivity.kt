package com.fcbox.core

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.CleaningServices
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material.icons.filled.LocalLaundryService
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.ShoppingBasket
import androidx.compose.material.icons.filled.Store
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fcbox.core.ui.theme.FcboxCoreTheme
import com.fcbox.core.ui.theme.FcBackground
import com.fcbox.core.ui.theme.FcYellow

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FcboxCoreTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HomeScreen()
                }
            }
        }
    }
}

@Composable
fun HomeScreen() {
    Scaffold(
        bottomBar = { CourierLoginBar() }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(FcBackground)
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            TopBar()
            PromoBanner()
            ServicesGrid()
            ExpressGrid()
            BottomNavGrid()
        }
    }
}

@Composable
fun TopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                text = "永新汇二号楼负二层物业中心对面",
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                maxLines = 1
            )
            Text(
                text = "FC123456 | 2022/09/09 16:38",
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5)),
            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
            modifier = Modifier.height(32.dp)
        ) {
            Text("ENG", fontSize = 12.sp)
        }
    }
}

@Composable
fun PromoBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFFE0F7FA), Color(0xFFB2EBF2))
                )
            )
            .padding(16.dp)
    ) {
        Column(modifier = Modifier.align(Alignment.TopStart)) {
            Text(
                text = "89元起",
                fontSize = 48.sp,
                fontWeight = FontWeight.Black,
                color = Color.Black
            )
            Text(
                text = "三件任意洗",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "扫码下单 | 衣物投柜 | 顺丰免费取送",
                fontSize = 12.sp,
                color = Color.DarkGray
            )
        }
        // Placeholder for image/graphics
        Icon(
            imageVector = Icons.Default.LocalLaundryService,
            contentDescription = null,
            modifier = Modifier
                .size(100.dp)
                .align(Alignment.TopEnd)
                .offset(x = (-20).dp, y = 40.dp),
            tint = Color.White.copy(alpha = 0.8f)
        )
        
        // QR Code placeholder
        Icon(
            imageVector = Icons.Default.QrCodeScanner,
            contentDescription = "Scan",
            modifier = Modifier
                .size(60.dp)
                .align(Alignment.BottomEnd)
                .padding(8.dp),
            tint = Color.Black
        )
    }
}

@Composable
fun ServicesGrid() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Storage Services
        Card(
            modifier = Modifier
                .weight(1f)
                .height(160.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(8.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("储物服务", fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))
                Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    ServiceItem(icon = Icons.Default.Inbox, label = "储物下单", color = Color(0xFF4CAF50))
                    ServiceItem(icon = Icons.Default.Store, label = "存放开门", color = Color(0xFFFF9800))
                }
            }
        }

        // Life Services
        Card(
            modifier = Modifier
                .weight(1f)
                .height(160.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(8.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("生活服务", fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.CleaningServices,
                        contentDescription = null,
                        tint = Color(0xFF03A9F4),
                        modifier = Modifier.size(40.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text("洗衣洗鞋", fontWeight = FontWeight.Bold)
                        Text("顺丰免费取送", fontSize = 10.sp, color = Color.Gray)
                    }
                }
            }
        }
    }
}

@Composable
fun ServiceItem(icon: ImageVector, label: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(color.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = color)
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(label, fontSize = 12.sp)
    }
}

@Composable
fun ExpressGrid() {
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Text("快递服务", fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Pick up
            Card(
                modifier = Modifier
                    .weight(1f)
                    .height(180.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1)), // Light Amber
                shape = RoundedCornerShape(8.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Column(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            Icons.Default.Archive,
                            contentDescription = null,
                            tint = Color(0xFFFF9800),
                            modifier = Modifier.size(64.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("取快递", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text("24小时服务", fontSize = 12.sp, color = Color.Gray)
                    }
                }
            }

            // Send
            Card(
                modifier = Modifier
                    .weight(1f)
                    .height(180.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)), // Light Green
                shape = RoundedCornerShape(8.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Column(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            Icons.Default.Send,
                            contentDescription = null,
                            tint = Color(0xFF4CAF50),
                            modifier = Modifier.size(64.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("寄快递", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        // Placeholder for courier icons
                        Row(
                            modifier = Modifier.padding(top = 4.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                             Box(modifier = Modifier.size(16.dp).background(Color.Blue, CircleShape))
                             Box(modifier = Modifier.size(16.dp).background(Color.Red, CircleShape))
                             Box(modifier = Modifier.size(16.dp).background(Color.Yellow, CircleShape))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BottomNavGrid() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        BottomNavItem(Icons.Default.ShoppingBasket, "鲜果上新", "农商直达", Color(0xFFFF7043))
        BottomNavItem(Icons.Default.MonetizationOn, "赚现金", "邀请有礼", Color(0xFFEF5350))
        BottomNavItem(Icons.Default.Download, "下载APP", "新人得好礼", Color(0xFF29B6F6))
    }
}

@Composable
fun BottomNavItem(icon: ImageVector, title: String, subtitle: String, color: Color) {
    Row(
        modifier = Modifier
            .background(Color.White, RoundedCornerShape(8.dp))
            .padding(8.dp)
            .width(100.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(title, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Text(subtitle, fontSize = 10.sp, color = Color.Gray)
        }
    }
}

@Composable
fun CourierLoginBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .background(Color(0xFF3f4461)),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.AccountCircle, contentDescription = null, tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Text("快递员/配送员登录", color = Color.White, fontWeight = FontWeight.Bold)
            Icon(Icons.Default.ArrowForward, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    FcboxCoreTheme {
        HomeScreen()
    }
}

