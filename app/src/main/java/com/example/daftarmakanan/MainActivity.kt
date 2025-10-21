package com.example.daftarmakanan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    KulinerNusantaraScreen()
                }
            }
        }
    }
}

data class Makanan(
    val nama: String,
    val harga: String,

)

@Composable
fun KulinerNusantaraScreen() {
    var isGrid by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    val daftarMakanan = listOf(
        Makanan("Sate Ayam Madura",  "Rp 25.000"),
        Makanan("Bakso Malang", "Rp 12.000"),
        Makanan("Rendang Padang", "Rp 30.000"),
        Makanan("Coto Makassar",  "Rp 20.000"),
        Makanan("Pempek Palembang",  "Rp 15.000"),
        Makanan("Gudeg Jogja",  "Rp 18.000")
    )

    val filteredMakanan = daftarMakanan.filter {
        it.nama.contains(searchQuery, ignoreCase = true)
    }

    val gradient = Brush.verticalGradient(
        listOf(Color(0xFFF14900), Color(0xFFEF0000))
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .padding(16.dp)
    ) {
        Text(
            text = "Kuliner Nusantara",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Text(
            text = "Makanan Khas Indonesia",
            fontSize = 14.sp,
            color = Color.White.copy(alpha = 0.85f),
            modifier = Modifier.padding(bottom = 20.dp)
        )


        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        ) {
            ToggleButton("List", Icons.Default.List, !isGrid) { isGrid = false }
            Spacer(modifier = Modifier.width(12.dp))
            ToggleButton("Grid", Icons.Default.GridView, isGrid) { isGrid = true }
        }


        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(20.dp))
                .background(Color.White)
                .padding(16.dp)
        ) {
            if (isGrid) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredMakanan.size) { idx ->
                        MakananCard(filteredMakanan[idx], true)
                    }
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(filteredMakanan) { makanan ->
                        MakananCard(makanan, false)
                    }
                }
            }
        }
    }
}

@Composable
fun ToggleButton(
    text: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    active: Boolean,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (active) Color.White else Color.Transparent
        ),
        shape = RoundedCornerShape(10.dp)
    ) {
        Icon(icon, contentDescription = null, tint = if (active) Color(0xFF2575FC) else Color.White)
        Spacer(Modifier.width(6.dp))
        Text(text, color = if (active) Color(0xFF2575FC) else Color.White)
    }
}

@Composable
fun MakananCard(makanan: Makanan, isGrid: Boolean) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF7F8FA)),
        elevation = CardDefaults.cardElevation(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        if (isGrid) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(12.dp)
            ) {
                Image(
                    painter = painterResource(id = android.R.drawable.ic_menu_gallery),
                    contentDescription = makanan.nama,
                    modifier = Modifier
                        .size(100.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = makanan.nama,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF212121),
                    fontSize = 15.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = makanan.harga,
                    color = Color(0xFF4CAF50),
                    fontWeight = FontWeight.Medium
                )
            }
        } else {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(10.dp)
            ) {
                Image(
                    painter = painterResource(id = android.R.drawable.ic_menu_gallery),
                    contentDescription = makanan.nama,
                    modifier = Modifier
                        .size(70.dp)
                        .clip(RoundedCornerShape(10.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = makanan.nama,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF212121)
                    )
                    Text(
                        text = makanan.harga,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF4CAF50)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewKulinerNusantara() {
    MaterialTheme {
        KulinerNusantaraScreen()
    }
}
