package com.example.myapplication

import java.text.NumberFormat
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.annotation.VisibleForTesting
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.myapplication.model.Affirmation
import androidx.compose.ui.platform.LocalLayoutDirection
import com.example.myapplication.data.Datasource
import com.example.myapplication.model.Course
import com.example.myapplication.model.Doge
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.IconButton
import androidx.compose.ui.draw.clip


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
//                        .statusBarsPadding()
                ) {
                    DogeApp()
                }
            }
        }
    }
}

@Composable
fun DogeApp() {
    Scaffold(
        topBar = {
            WoofTopAppBar()
        }
    ) { it ->
        LazyColumn(contentPadding = it) {
            val doges = Datasource().loadDogs()
            items(doges) {
                DogeCard(
                    doge = it,
                    modifier = Modifier.padding(dimensionResource(R.dimen.padding_small))
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WoofTopAppBar(modifier: Modifier = Modifier) {
    CenterAlignedTopAppBar(
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    modifier = Modifier
                        .size(dimensionResource(R.dimen.image_size))
                        .padding(dimensionResource(R.dimen.padding_small)),
                    painter = painterResource(R.drawable.ic_woof_logo),
                    contentDescription = null
                )
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.displayLarge
                )
            }
        },
        modifier = modifier
    )
}

@Composable
fun DogeCard(doge: Doge, modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false) }
    val color by animateColorAsState(
        targetValue = if (expanded) MaterialTheme.colorScheme.tertiaryContainer
        else MaterialTheme.colorScheme.primaryContainer,
        label = "Color animate"
    )

    Card(
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .animateContentSize(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioNoBouncy,
                        stiffness = Spring.StiffnessMedium
                    )
                )
                .background(color)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(dimensionResource(R.dimen.padding_small))
            ) {
                Image(
                    painter = painterResource(doge.imageResourceId),
                    contentDescription = null,
                    modifier = modifier
                        .size(
                            dimensionResource(R.dimen.image_size)
                        )
                        .padding(dimensionResource(R.dimen.padding_small))
                        .clip(MaterialTheme.shapes.small),
                    contentScale = ContentScale.Crop
                )

                Column(modifier = modifier) {
                    Text(
                        text = stringResource(doge.name),
                        modifier = Modifier.padding(top = dimensionResource(R.dimen.padding_small)),
                        style = MaterialTheme.typography.displayMedium,
                    )
                    Text(
                        text = stringResource(R.string.years_old, doge.age),
                        style = MaterialTheme.typography.bodyLarge,
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                DogItemButton(
                    expanded = expanded,
                    onClick = { expanded = !expanded }
                )
            }
            if (expanded)
                DogHobby(
                    doge.hobbies,
                    modifier = Modifier.padding(
                        start = dimensionResource(R.dimen.padding_medium),
                        top = dimensionResource(R.dimen.padding_small),
                        end = dimensionResource(R.dimen.padding_medium),
                        bottom = dimensionResource(R.dimen.padding_medium)
                    )
                )
        }

    }
}


@Composable
private fun DogItemButton(
    expanded: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
            contentDescription = stringResource(R.string.expand_button_content_description),
            tint = MaterialTheme.colorScheme.secondary
        )
    }
}

@Composable
fun DogHobby(
    @StringRes dogHobby: Int,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(text = stringResource(R.string.about), style = MaterialTheme.typography.labelSmall)
        Text(text = stringResource(dogHobby), style = MaterialTheme.typography.bodyLarge)
    }
}


// CROUCE APP
//@Composable
//fun CourseApp() {
//    val layoutDirection = LocalLayoutDirection.current
//    Surface(
//        modifier = Modifier
//            .fillMaxSize()
//            .statusBarsPadding()
//            .padding(
//                start = WindowInsets.safeDrawing
//                    .asPaddingValues()
//                    .calculateEndPadding(layoutDirection),
//                end = WindowInsets.safeDrawing
//                    .asPaddingValues()
//                    .calculateEndPadding(layoutDirection),
//            ),
//    ) {
//        CoursesList(
//            coursesList = Datasource().loadCourses(),
//        )
//    }
//}
//
//@Composable
//fun CoursesList(
//    coursesList: List<Course>,
//    modifier: Modifier = Modifier
//) {
//    LazyVerticalGrid(
//        columns = GridCells.Fixed(2),
//        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small)),
//        horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small)),
//        modifier = modifier
//    ) {
//        items(coursesList) { course ->
//            CourseCard(
//                course,
//                modifier = Modifier.padding(8.dp)
//            )
//        }
//    }
//}
//
//@Composable
//fun CourseCard(
//    course: Course,
//    modifier: Modifier = Modifier
//) {
//    Card(modifier = modifier) {
//        Row {
//            Box {
//                Image(
//                    painter = painterResource(course.imageResource),
//                    contentDescription = stringResource(course.stringResource),
//                    modifier = modifier
//                        .size(width = 68.dp, height = 68.dp)
//                        .aspectRatio(1f),
//                    contentScale = ContentScale.Crop
//                )
//            }
//
//            Column {
//                Text(
//                    text = stringResource(course.stringResource),
//                    modifier = Modifier.padding(
//                        start = dimensionResource(R.dimen.padding_medium),
//                        top = dimensionResource(R.dimen.padding_medium),
//                        end = dimensionResource(R.dimen.padding_medium),
//                        bottom = dimensionResource(R.dimen.padding_small)
//                    ),
//                    style = MaterialTheme.typography.bodyMedium
//                )
//
//                Row(verticalAlignment = Alignment.Bottom) {
//                    Icon(
//                        painter = painterResource(R.drawable.ic_grain),
//                        contentDescription = null,
//                        modifier = Modifier.padding(
//                            start = dimensionResource(R.dimen.padding_small)
//                        )
//                    )
//
//                    Text(
//                        text = course.availableCourse.toString(),
//                        style = MaterialTheme.typography.labelMedium,
//                        modifier = Modifier.padding(
//                            start = dimensionResource(R.dimen.padding_small)
//                        )
//                    )
//                }
//            }
//        }
//
//    }
//}
//
//@Preview
//@Composable
//private fun AffirmationCardPreview() {
//    CourseCard(Course(R.string.biology, 59, R.drawable.image1))
//}


// Affirmation APP
//@Composable
//fun AffirmationApp() {
//    val layoutDirection = LocalLayoutDirection.current
//    Surface(
//        modifier = Modifier
//            .fillMaxSize()
//            .statusBarsPadding()
//            .padding(
//                start = WindowInsets.safeDrawing
//                    .asPaddingValues()
//                    .calculateEndPadding(layoutDirection),
//                end = WindowInsets.safeDrawing
//                    .asPaddingValues()
//                    .calculateEndPadding(layoutDirection),
//            ),
//    ) {
//        AffirmationsList(
//            affirmationList = Datasource().loadAffirmations(),
//        )
//    }
//}
//
//@Composable
//fun AffirmationsList(
//    affirmationList: List<Affirmation>,
//    modifier: Modifier = Modifier
//) {
//    LazyColumn(modifier = modifier) {
//        items(affirmationList) { affirmation ->
//            AffirmationCard(
//                affirmation,
//                modifier = Modifier.padding(8.dp)
//            )
//        }
//    }
//}
//
//@Composable
//fun AffirmationCard(
//    affirmation: Affirmation,
//    modifier: Modifier = Modifier
//) {
//    Card(modifier = modifier) {
//        Column {
//            Image(
//                painter = painterResource(affirmation.imageResource),
//                contentDescription = stringResource(affirmation.stringResource),
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(194.dp),
//                contentScale = ContentScale.Crop
//            )
//            Text(
//                text = LocalContext.current.getString(affirmation.stringResource),
//                modifier = Modifier.padding(16.dp),
//                style = MaterialTheme.typography.headlineSmall
//            )
//        }
//    }
//}
//
//@Preview
//@Composable
//private fun AffirmationCardPreview() {
//    AffirmationCard(Affirmation(R.string.affirmation1, R.drawable.image1))
//}


// ARTWORK
//@Composable
//fun ArtworkLayout() {
//    var id by remember { mutableStateOf(1) }
//    var artImage by remember { mutableStateOf(R.drawable.android_logo) }
//    var artTitle by remember { mutableStateOf(R.string.artwork_title_001) }
//    var artDescription by remember { mutableStateOf(R.string.artwork_des_001) }
//
//    val handleController: (Boolean) -> Unit = { isPrevious ->
//        when (id) {
//            1 -> {
//                if (isPrevious) {
//                    artImage = R.drawable.ic_task_completed
//                    artTitle = R.string.artwork_title_003
//                    artDescription = R.string.artwork_des_003
//                    id = 3
//                } else {
//                    artImage = R.drawable.androidparty
//                    artTitle = R.string.artwork_title_002
//                    artDescription = R.string.artwork_des_002
//                    id = 2
//                }
//            }
//
//            2 -> {
//                if (isPrevious) {
//                    artImage = R.drawable.android_logo
//                    artTitle = R.string.artwork_title_001
//                    artDescription = R.string.artwork_des_001
//                    id = 1
//                } else {
//                    artImage = R.drawable.ic_task_completed
//                    artTitle = R.string.artwork_title_003
//                    artDescription = R.string.artwork_des_003
//                    id = 3
//                }
//            }
//
//            3 -> {
//                if (isPrevious) {
//                    artImage = R.drawable.androidparty
//                    artTitle = R.string.artwork_title_002
//                    artDescription = R.string.artwork_des_002
//                    id = 2
//                } else {
//                    artImage = R.drawable.android_logo
//                    artTitle = R.string.artwork_title_001
//                    artDescription = R.string.artwork_des_001
//                    id = 1
//                }
//            }
//        }
//    }
//
//    Column(modifier = Modifier.padding(16.dp)) {
//        ArtworkWall(artImage = artImage)
//        ArtworkDescriptor(artTitle = artTitle, artDescription = artDescription)
//        ArtworkController(handleController = handleController)
//    }
//}
//
//@Composable
//fun ArtworkWall(
//    @DrawableRes artImage: Int,
//    modifier: Modifier = Modifier
//) {
//    Card(
//        modifier = modifier
//            .padding(16.dp)
//            .fillMaxWidth()
//            .wrapContentHeight(),
//        elevation = CardDefaults.cardElevation(8.dp), // đổ bóng
//        shape = RoundedCornerShape(8.dp) // bo góc
//    ) {
//        Image(
//            painter = painterResource(id = artImage),
//            contentDescription = null,
//            contentScale = ContentScale.Fit, // giữ tỉ lệ ảnh
//            modifier = Modifier
//                .fillMaxWidth()
//                .height(300.dp)               // chiều cao cố định
//                .padding(24.dp)
//        )
//    }
//}
//
//@Composable
//fun ArtworkDescriptor(
//    @StringRes artTitle: Int,
//    @StringRes artDescription: Int,
//    modifier: Modifier = Modifier
//) {
//    Column(
//        modifier = modifier
//            .fillMaxWidth(),
//        horizontalAlignment = Alignment.CenterHorizontally,
//    ) {
//        Text(
//            text = stringResource(artTitle),
//            fontSize = 26.sp,
//            fontWeight = FontWeight.SemiBold
//        )
//        Text(
//            text = stringResource(artDescription),
//        )
//    }
//}
//
//@Composable
//fun ArtworkController(
//    handleController: (isPrevious: Boolean) -> Unit,
//    modifier: Modifier = Modifier
//) {
//    Row(
//        modifier = modifier.fillMaxWidth(),
//        horizontalArrangement = Arrangement.spacedBy(8.dp)
//    ) {
//        Button(
//            onClick = { handleController(true) },
//            modifier = Modifier.weight(1f)
//        ) {
//            Text(text = stringResource(R.string.previous))
//        }
//
//        Button(
//            onClick = { handleController(false) },
//            modifier = Modifier.weight(1f)
//        ) {
//            Text(text = stringResource(R.string.next))
//        }
//    }
//}
//
//@Preview(showBackground = true)
//@Composable
//fun ArtworkPreView() {
//    ArtworkLayout()
//}


//@Composable
//fun TipTimeLayout() {
//    var amountInput by remember { mutableStateOf("") }
//    var tipInput by remember { mutableStateOf("") }
//    var roundUp by remember { mutableStateOf(false) }
//
//    val amount = amountInput.toDoubleOrNull() ?: 0.0
//    val tipPercent = tipInput.toDoubleOrNull() ?: 0.0
//    val tip = calculatorTip(amount, tipPercent, roundUp)
//
//    Column(
//        modifier = Modifier
//            .statusBarsPadding()
//            .padding(horizontal = 40.dp)
//            .verticalScroll(rememberScrollState())
//            .safeDrawingPadding(),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//    ) {
//        Text(
//            text = stringResource(R.string.calculate_tip),
//            modifier = Modifier
//                .padding(bottom = 16.dp, top = 40.dp)
//                .align(alignment = Alignment.Start)
//        )
//        EditNumberField(
//            label = R.string.bill_amount,
//            leadingIcon = R.drawable.money,
//            value = amountInput,
//            onValueChange = { amountInput = it },
//            modifier = Modifier
//                .padding(bottom = 32.dp)
//                .fillMaxWidth(),
//            keyboardOptions = KeyboardOptions.Default.copy(
//                keyboardType = KeyboardType.Number,
//                imeAction = ImeAction.Next
//            )
//        )
//        EditNumberField(
//            label = R.string.how_was_the_service,
//            leadingIcon = R.drawable.percent,
//            value = tipInput,
//            onValueChange = { tipInput = it },
//            modifier = Modifier
//                .padding(bottom = 32.dp)
//                .fillMaxWidth(),
//            keyboardOptions = KeyboardOptions.Default.copy(
//                keyboardType = KeyboardType.Number,
//                imeAction = ImeAction.Done
//            )
//        )
//        RoundTheTipRow(
//            roundUp = roundUp,
//            onRoundChanged = { roundUp = it }
//        )
//        Text(
//            text = stringResource(R.string.tip_amount, tip),
//            style = MaterialTheme.typography.displaySmall
//        )
//        Spacer(modifier = Modifier.height(150.dp))
//    }
//}
//
//@Composable
//fun EditNumberField(
//    @StringRes label: Int,
//    @DrawableRes leadingIcon: Int,
//    value: String,
//    onValueChange: (String) -> Unit,
//    modifier: Modifier = Modifier,
//    keyboardOptions: KeyboardOptions
//) {
//    TextField(
//        value = value,
//        leadingIcon = { Icon(painter = painterResource(id = leadingIcon), null) },
//        onValueChange = onValueChange,
//        singleLine = true,
//        label = { Text(stringResource(label)) },
//        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
//        modifier = modifier
//    )
//}
//
//
//@Composable
//fun RoundTheTipRow(
//    roundUp: Boolean,
//    onRoundChanged: (Boolean) -> Unit,
//    modifier: Modifier = Modifier
//) {
//    Row(
//        modifier = modifier.fillMaxWidth(),
//        verticalAlignment = Alignment.CenterVertically
//    ) {
//        Text(text = stringResource(R.string.round_up_tip))
//        Switch(
//            modifier = Modifier
//                .fillMaxWidth()
//                .wrapContentWidth(Alignment.End),
//            checked = roundUp,
//            onCheckedChange = onRoundChanged
//        )
//    }
//}
//
//@VisibleForTesting
//internal fun calculatorTip(amount: Double, tipPercent: Double = 15.0, roundUp: Boolean): String {
//    var tip = tipPercent / 100 * amount
//    if (roundUp) {
//        tip = kotlin.math.ceil(tip)
//    }
//    return NumberFormat.getCurrencyInstance().format(tip)
//}
//
//@Preview(showBackground = true)
//@Composable
//fun TipTimeLayoutPreview() {
//    MyApplicationTheme {
//        TipTimeLayout()
//    }
//}

// Lemonade App
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun LemonadeApp() {
//    var currentStep by remember { mutableStateOf(1) }
//    var squeezeCount by remember { mutableStateOf(0) }
//
//    Scaffold(
//        topBar = {
//            CenterAlignedTopAppBar(
//                title = {
//                    Text(
//                        text = "Lemonade HMK",
//                        fontWeight = FontWeight.Bold
//                    )
//                },
//                colors = TopAppBarDefaults.largeTopAppBarColors(
//                    containerColor = MaterialTheme.colorScheme.background
//                )
//            )
//        }
//    ) { innerPadding ->
//        Surface(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(innerPadding)
//                .background(MaterialTheme.colorScheme.tertiaryContainer),
//            color = MaterialTheme.colorScheme.background
//        ) {
//            when (currentStep) {
//                1 -> LemonTextAndImage(
//                    textLabelResourceId = R.string.lemon_select,
//                    drawableResourceId = R.drawable.lemon_tree,
//                    contentDescriptionResourceId = R.string.lemonade_content_description,
//                    onImageClick = {
//                        currentStep = 2
//                        squeezeCount = (2..4).random()
//                    }
//                )
//
//                2 -> LemonTextAndImage(
//                    textLabelResourceId = R.string.lemon_squeeze,
//                    drawableResourceId = R.drawable.lemon_squeeze,
//                    contentDescriptionResourceId = R.string.lemonade_content_description,
//                    onImageClick = {
//                        squeezeCount--
//                        if (squeezeCount == 0) {
//                            currentStep = 3
//                        }
//                    }
//                )
//
//                3 -> LemonTextAndImage(
//                    textLabelResourceId = R.string.lemon_drink,
//                    drawableResourceId = R.drawable.lemon_drink,
//                    contentDescriptionResourceId = R.string.lemonade_content_description,
//                    onImageClick = {
//                        currentStep = 4
//                    }
//                )
//
//                4 -> LemonTextAndImage(
//                    textLabelResourceId = R.string.lemon_empty_glass,
//                    drawableResourceId = R.drawable.lemon_restart,
//                    contentDescriptionResourceId = R.string.lemonade_content_description,
//                    onImageClick = {
//                        currentStep = 1
//                    }
//                )
//            }
//        }
//    }
//}
//
//@Composable
//fun LemonTextAndImage(
//    textLabelResourceId: Int,
//    drawableResourceId: Int,
//    contentDescriptionResourceId: Int,
//    onImageClick: () -> Unit,
//    modifier: Modifier = Modifier
//) {
//    Box(modifier = modifier) {
//        Column(
//            modifier = Modifier.fillMaxSize(),
//            horizontalAlignment = Alignment.CenterHorizontally,
//            verticalArrangement = Arrangement.Center
//        ) {
//            Button(
//                onClick = onImageClick,
//                shape = RoundedCornerShape(dimensionResource(R.dimen.button_corner_radius)),
//                colors = ButtonDefaults.buttonColors(
//                    containerColor = MaterialTheme.colorScheme.tertiaryContainer
//                )
//            ) {
//                Image(
//                    painter = painterResource(drawableResourceId),
//                    contentDescription = stringResource(contentDescriptionResourceId),
//                    modifier = Modifier
//                        .width(dimensionResource(R.dimen.button_image_width))
//                        .height(dimensionResource(R.dimen.button_image_height))
//                        .padding(dimensionResource(R.dimen.button_interior_padding))
//                )
//            }
//            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_vertical)))
//            Text(
//                text = stringResource(textLabelResourceId),
//                style = MaterialTheme.typography.bodyLarge
//            )
//        }
//    }
//}


// DICE APP
//@Preview
//@Composable
//fun DiceRollerApp() {
//    DiceWithButtonAndImage(
//        modifier = Modifier
//            .fillMaxSize()
//            .wrapContentSize(Alignment.Center)
//    )
//}
//
//@Composable
//fun DiceWithButtonAndImage(modifier: Modifier = Modifier) {
//    var result by remember { mutableStateOf(1) }
//    val imageResource = when (result) {
//        1 -> R.drawable.dice_1
//        2 -> R.drawable.dice_2
//        3 -> R.drawable.dice_3
//        4 -> R.drawable.dice_4
//        5 -> R.drawable.dice_5
//        else -> R.drawable.dice_6
//    }
//    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
//        Image(
//            painter = painterResource(imageResource), contentDescription = result.toString()
//        )
//
//        Button(
//            onClick = { result = (1..6).random() }
//        ) {
//            Text(
//                text = stringResource(R.string.roll),
//                fontSize = 24.sp
//            )
//        }
//    }
//}


// BASIC COMPOSE
//@Composable
//fun GreetingText(message: String, from: String, modifier: Modifier = Modifier) {
//    Column(verticalArrangement = Arrangement.Center, modifier = modifier) {
//        Text(
//            text = message,
//            fontSize = 100.sp,
//            lineHeight = 116.sp,
//            textAlign = TextAlign.Center
//        )
//        Text(
//            text = from,
//            fontSize = 36.sp,
//            modifier = Modifier
//                .padding(16.dp)
//                .align(alignment = Alignment.CenterHorizontally)
//        )
//    }
//}
//
//@Composable
//fun GreetingImage(message: String, from: String, modifier: Modifier = Modifier) {
//    val image = painterResource(R.drawable.androidparty)
//    Box(modifier) {
//        Image(
//            painter = image,
//            contentDescription = null,
//            contentScale = ContentScale.Crop,
//            alpha = 0.5F
//        )
//        GreetingText(
//            message = message,
//            from = from,
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(8.dp)
//        )
//    }
//}
//
//@Composable
//fun ArticleCard(modifier: Modifier = Modifier) {
//    val image = painterResource(R.drawable.bg_compose_background)
//    Column(modifier = modifier) {
//        Image(
//            painter = image,
//            contentDescription = null,
//        )
//        Text(
//            text = stringResource(R.string.article_title),
//            modifier = Modifier.padding(16.dp),
//            fontSize = 24.sp
//        )
//        Text(
//            text = stringResource(R.string.article_paragraph_01),
//            modifier = Modifier.padding(
//                start = 16.dp,
//                end = 16.dp
//            ),
//            textAlign = TextAlign.Justify
//        )
//        Text(
//            text = stringResource(R.string.article_paragraph_02),
//            modifier = Modifier.padding(16.dp),
//            textAlign = TextAlign.Justify
//        )
//    }
//
//}
//
//@Composable
//fun TaskManager(title: String, description: String, modifier: Modifier = Modifier) {
//    val image = painterResource(R.drawable.ic_task_completed)
//
//    Column(
//        modifier = modifier
//            .fillMaxWidth()
//            .fillMaxHeight(),
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        Image(
//            painter = image,
//            contentDescription = null
//        )
//        Text(
//            text = title,
//            fontWeight = FontWeight.Bold,
//            modifier = Modifier.padding(top = 24.dp, bottom = 8.dp)
//        )
//        Text(
//            text = description,
//            fontSize = 16.sp
//        )
//    }
//}
//
//@Composable
//fun QuadrantApp() {
//    Column(Modifier.fillMaxWidth()) {
//        Row(Modifier.weight(1f)) {
//            QuadrantCard(
//                title = "Text composable",
//                desc = "Displays text and follows the recommended Material Design guidelines.",
//                backgroundColor = Color(0xFFEADDFF),
//                modifier = Modifier.weight(1f)
//            )
//            QuadrantCard(
//                title = "Image composable",
//                desc = "Creates a composable that lays out and draws a given Painter class object.",
//                backgroundColor = Color(0xFFD0BCFF),
//                modifier = Modifier.weight(1f)
//            )
//        }
//
//        Row(Modifier.weight(1f)) {
//            QuadrantCard(
//                title = "Row composable",
//                desc = "A layout composable that places its children in a horizontal sequence.",
//                backgroundColor = Color(0xFFB69DF8),
//                modifier = Modifier.weight(1f)
//            )
//            QuadrantCard(
//                title = "Column composable",
//                desc = "A layout composable that places its children in a vertical sequence.",
//                backgroundColor = Color(0xFFF6EDFF),
//                modifier = Modifier.weight(1f)
//            )
//        }
//    }
//}
//
//@Composable
//fun QuadrantCard(
//    title: String,
//    desc: String,
//    backgroundColor: Color,
//    modifier: Modifier = Modifier
//) {
//    Column(
//        modifier = modifier
//            .fillMaxSize()
//            .background(backgroundColor)
//            .padding(16.dp),
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        Text(
//            text = title,
//            modifier = Modifier.padding(bottom = 16.dp),
//            fontWeight = FontWeight.Bold
//        )
//        Text(
//            text = desc,
//            textAlign = TextAlign.Justify
//        )
//    }
//}
//
//@Composable
//fun BusinessApp() {
//    BusinessCard(
//        "Hoang Khoi",
//        "Software Developer",
//        "84868266558",
//        "@manh_long245",
//        "hoangkhoi@email.com.vn"
//    )
//}
//
//@Composable
//fun BusinessCard(
//    fullName: String,
//    title: String,
//    phoneNumber: String,
//    twitterHandle: String,
//    email: String,
//    modifier: Modifier = Modifier
//) {
//    val image = painterResource(R.drawable.android_logo)
//
//    Column(
//        modifier = modifier
//            .fillMaxWidth()
//            .fillMaxHeight()
//            .background(Color(0xFF073042)),
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        Image(
//            painter = image,
//            contentDescription = null
//        )
//        Text(
//            text = fullName,
//            fontWeight = FontWeight.Medium,
//            fontSize = 40.sp,
//            color = Color.White
//        )
//        Text(
//            text = title,
//            fontSize = 25.sp,
//            color = Color.Green
//        )
//
//        Spacer(modifier = Modifier.padding(bottom = 200.dp))
//
//        ContactElement(Icons.Rounded.Phone, phoneNumber)
//        ContactElement(Icons.Rounded.AccountCircle, twitterHandle)
//        ContactElement(Icons.Rounded.Email, email)
//    }
//
//}
//
//@Composable
//fun ContactElement(icon: ImageVector, text: String) {
//    Row(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(10.dp),
//        verticalAlignment = Alignment.CenterVertically,
//        horizontalArrangement = Arrangement.Center
//    ) {
//        Icon(
//            imageVector = icon,
//            contentDescription = null,
//            tint = Color.White,
//            modifier = Modifier.weight(1f)
//        )
//        Text(text = text, color = Color.White, modifier = Modifier.weight(3f))
//    }
//}
//
//@Preview(showBackground = true)
//@Composable
//fun BirthdayCardPreview() {
//    MyApplicationTheme {
//        BusinessApp()
//    }
//}