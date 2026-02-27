package com.example.a30daysoffitnesstips

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a30daysoffitnesstips.data.Datasource
import com.example.a30daysoffitnesstips.model.Exercise
import com.example.a30daysoffitnesstips.ui.theme._30DaysOfFitnessTipsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _30DaysOfFitnessTipsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ExerciseApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

//button to show more or less information about an exercise
@Composable
private fun ExerciseItemButton(
    expanded: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            imageVector = if (expanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
            contentDescription = stringResource(R.string.expand_more_or_less_button_description),
            tint = MaterialTheme.colorScheme.surfaceVariant
        )
    }
}

//list item for the list of exercises
@Composable
fun ExerciseCard(exercise: Exercise, modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false) }
    Card(modifier = modifier
        .animateContentSize(
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioNoBouncy,
                stiffness = Spring.StiffnessMedium
            )
        ),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primary
        )) {
        Column(modifier = Modifier
            .padding(16.dp)) {
            Row {
                Text(
                    text = stringResource(exercise.dayRes),
                    style = MaterialTheme.typography.headlineSmall
                )
                Spacer(modifier = Modifier.weight(1f))
                ExerciseItemButton(
                    expanded = expanded,
                    onClick = { expanded = !expanded }
                )
            }

            Text(
                text = stringResource(exercise.nameRes),
                style = MaterialTheme.typography.displayMedium
            )
            Image(
                painter = painterResource(exercise.imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop
            )
            if (expanded) {
                Text(
                    text = stringResource(exercise.descriptionRes),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

//complete list of exercises
@Composable
fun ExerciseList(exerciseList: List<Exercise>, paddingValues: PaddingValues,
                 modifier: Modifier = Modifier) {
    LazyColumn(contentPadding = paddingValues, modifier = modifier) {
        items(items = exerciseList) { exercise ->
            ExerciseCard(
                exercise = exercise,
                modifier = Modifier.padding(8.dp)
            )

        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExerciseTopAppBar(modifier: Modifier = Modifier) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = "30 Days Of Fitness Tips",
                style = MaterialTheme.typography.headlineMedium
            )
        },
        modifier = modifier
    )
}

//shows the list of exercises from the Datasource file
@Composable
fun ExerciseApp(modifier: Modifier = Modifier) {
    Scaffold(
        topBar = {
            ExerciseTopAppBar()
        },
        modifier = modifier.fillMaxSize()
    ) { it ->
        ExerciseList(exerciseList = Datasource().loadExercises(), paddingValues = it,
            modifier = modifier)
    }

}

@Preview
@Composable
fun ExerciseCardPreview() {
    ExerciseCard(Exercise(nameRes = R.string.lunge_name, descriptionRes = R.string.lunge_description,
        imageRes = R.drawable.lunge, dayRes = R.string.day_1))
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    _30DaysOfFitnessTipsTheme {
        ExerciseApp()
    }
}