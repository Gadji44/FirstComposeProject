package com.example.firstcomposeproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.firstcomposeproject.ui.theme.FirstComposeProjectTheme
import android.content.res.Configuration
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.material3.Icon
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.font.FontWeight
import android.widget.Toast
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.platform.LocalContext
import kotlin.random.Random






class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirstComposeProjectTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {innerPadding ->
                    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        Box(modifier = Modifier.padding(innerPadding)) {
                            ShoppingCartScreen()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Hello(name: String?, modifier: Modifier = Modifier) {
    Text(
        text = if (name != null) "Привет, $name!" else "Имя не задано",
        modifier = modifier
    )
}

@Preview(
    name = "portrait",
    showSystemUi = true,
    device = "spec:width=411dp,height=891dp,orientation=portrait"
)
@Preview(
    name = "landscape",
    showSystemUi = true,
    device = "spec:width=411dp,height=891dp,orientation=landscape"
)
@Preview(
    name = "round",
    showSystemUi = true,
    showBackground = true,
    backgroundColor = 0xFFFFFF00,
    device = "spec:width=200dp,height=200dp,isRound=true"
)
@Composable
fun HelloPreview() {
    FirstComposeProjectTheme {
        Hello("Гаджи")
    }
}

@Preview(name = "Task 3 Preview", showSystemUi = true)
@Composable
fun Task3Preview() {
    FirstComposeProjectTheme {
        val textFromRes = stringResource(id = R.string.compose_description)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                text = textFromRes,
                color = Color.Green,
                fontSize = 16.sp,
                fontStyle = FontStyle.Italic,
                textAlign = TextAlign.Center
            )

            Text(
                text = textFromRes,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = textFromRes,
                modifier = Modifier.background(Color.Green),
                color = Color.Black,
                fontSize = 24.sp,
                textDecoration = TextDecoration.Underline,
                style = TextStyle(
                    textIndent = TextIndent(firstLine = 48.sp)
                )
            )
        }
    }
}

@Preview(name = "ButtonPreview - portrait", showSystemUi = true)
@Composable
fun ButtonPreview() {
    FirstComposeProjectTheme {
        Button(
            onClick = { },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 8.dp),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(2.dp, Color.Gray),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.LightGray,
                contentColor = Color.Black
            )
        ) {
            Text(text = "Нажми на меня")
        }
    }
}

@Preview(name = "Task 5 Preview", showSystemUi = true)
@Composable
fun Task5Preview() {
    FirstComposeProjectTheme {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .background(Color.LightGray)
                .padding(vertical = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(68.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFFF5722)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "АБ",
                    color = Color.Black
                )
            }
        }
    }
}
@Composable
fun CircleTopRight() {
    Box(
        modifier = Modifier
            .size(width = 240.dp, height = 120.dp)
            .background(Color.Black)
    ) {
        Image(
            painter = painterResource(id = R.drawable.circle),
            contentDescription = "Orange circle",
            modifier = Modifier.align(Alignment.TopEnd)
        )
    }
}

@Composable
fun CircleStretchedPurple() {
    Box(
        modifier = Modifier
            .size(width = 240.dp, height = 120.dp)
            .background(Color.Blue),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.circle),
            contentDescription = "Purple stretched circle",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds,
            colorFilter = ColorFilter.tint(Color(0xFF7B1FA2))
        )
    }
}

@Preview(name = "Task 6 Preview", showSystemUi = true)
@Composable
fun Task6Preview() {
    FirstComposeProjectTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            CircleTopRight()
            CircleStretchedPurple()
        }
    }
}



data class Contact(
    val firstName: String,
    val middleName: String,
    val lastName: String,
    val phone: String,
    val address: String
)

val sampleContacts = listOf(
    Contact("Абдулкадиров", "Магомедгаджи", "Зайпулаевич", "+7 903 405 05 05", "Покровский бульвар, 6/20, стр. 1"),
    Contact("Раз", "Два", "Три", "---", "Ставрополь, дер. Ленина, д. 4"),
    Contact("Иван", "Иванов", "Иванович", "+7 495 788 78 78", "Москва, д. 8, кв. 362")
)

@Composable
fun ContactColumn(contact: Contact, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(text = "Имя: ${contact.firstName}")
        Text(text = "Отчество: ${contact.middleName}")
        Text(text = "Фамилия: ${contact.lastName}")
        Text(text = "Мобильный телефон: ${contact.phone}")
        Text(text = "Адрес: ${contact.address}")
    }
}

@Composable
fun ContactCardCenter(contact: Contact, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Имя: ${contact.firstName}")
        Text(text = "Отчество: ${contact.middleName}")
        Text(text = "Фамилия: ${contact.lastName}")
        Text(text = "Мобильный телефон: ${contact.phone}")
        Text(text = "Адрес: ${contact.address}", textAlign = TextAlign.Center)
    }
}

@Composable
fun ContactRow(contact: Contact, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Имя: ${contact.firstName}")
            Text(text = "Отчество: ${contact.middleName}")
            Text(text = "Фамилия: ${contact.lastName}")
            Text(text = "Мобильный телефон: ${contact.phone}")
            Text(text = "Адрес: ${contact.address}", textAlign = TextAlign.Center)
        }
        Image(
            painter = painterResource(id = android.R.drawable.btn_star_big_on),
            contentDescription = "Favorite",
            modifier = Modifier.size(32.dp)
        )
    }
}

@Preview(name = "Task 7 All In One", showSystemUi = true)
@Composable
fun Task7Preview() {
    FirstComposeProjectTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ContactColumn(contact = sampleContacts[0])

            sampleContacts.forEach { contact ->
                ContactCardCenter(contact = contact)
            }

            ContactRow(contact = sampleContacts[0])
        }
    }
}


@Composable
fun WaterTracker() {
    var waterCount by remember { mutableIntStateOf(0) }
    var daysStreak by remember { mutableIntStateOf(0) }

    val primaryColor = Color(0xFF3B5998)
    val secondaryColor = Color(0xFF5A6275)
    val buttonTextColor = Color.White

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Трекер воды",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = primaryColor
        )
        Spacer(modifier = Modifier.height(48.dp))
        Text(
            text = "$waterCount мл",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = secondaryColor
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
            onClick = { waterCount += 250 }
        ) {
            Text(
                text = "+250 мл",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = buttonTextColor
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            colors = ButtonDefaults.buttonColors(containerColor = secondaryColor),
            onClick = {
                if (waterCount >= 1500) {
                    daysStreak++
                } else {
                    daysStreak = 0
                }
                waterCount = 0
            }
        ) {
            Text(
                text = "Завершить день",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = buttonTextColor
            )
        }
        Spacer(modifier = Modifier.height(32.dp))
        Text(
            text = "Дней подряд (>= 1500 мл): $daysStreak",
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            color = primaryColor
        )
    }
}

@Preview(name = "WaterTracker Preview", showSystemUi = true)
@Composable
fun WaterTrackerPreview() {
    FirstComposeProjectTheme {
        WaterTracker()
    }
}

data class Cart(
    val products: List<Product>
)

data class Product(
    val id: Int,
    val name: String,
    val price: Int
)

@Composable
fun ShoppingCartScreen() {
    var products by remember {
        mutableStateOf(
            listOf(
                Product(0, "Товар #1", 100),
                Product(1, "Товар #2", 150),
                Product(2, "Товар #3", 56)
            )
        )
    }

    val totalSum = products.sumOf { it.price }
    val productSize = products.size

    Column(modifier = Modifier.padding(16.dp)) {
        for (product in products) {
            Text(text = "${product.name} - ${product.price} рублей")
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(text = "Товаров на сумму: $totalSum рублей")

        AddProductSection(
            totalSum = totalSum,
            onAdd = {
                products = products + Product(
                    id = products.size,
                    name = "Товар #${products.size + 1}",
                    price = Random.nextInt(1, 100)
                )
            }
        )

        RemoveProductSection(
            productSize = productSize,
            onRemove = {
                products = products.dropLast(1)
            }
        )
    }
}

@Composable
fun AddProductSection(
    totalSum: Int,
    onAdd: () -> Unit
) {
    val context = LocalContext.current
    val isFreeDelivery = totalSum > 500

    LaunchedEffect(isFreeDelivery) {
        if (isFreeDelivery) {
            Toast.makeText(context, "Доставка бесплатная!", Toast.LENGTH_SHORT).show()
        }
    }

    Button(onClick = onAdd) {
        Text(text = "Добавить товар")
    }
}

@Composable
fun RemoveProductSection(
    productSize: Int,
    onRemove: () -> Unit
) {
    if (productSize > 0) {
        Button(onClick = onRemove) {
            Text(text = "Удалить товар")
        }
    }
}

@Preview(name = "Task 10 ShoppingCart", showSystemUi = true)
@Composable
fun ShoppingCartPreview() {
    FirstComposeProjectTheme {
        ShoppingCartScreen()
    }
}




