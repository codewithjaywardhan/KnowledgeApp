
@file:OptIn(ExperimentalMaterial3Api::class)
package com.example.knowledgeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.compose.KnowledgeAppTheme
import com.example.knowledgeapp.data.CardItem
import com.example.knowledgeapp.data.discoveries


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KnowledgeAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    KnowledgeApp()
                }
            }
        }
    }
}

@Composable
fun KnowledgeApp() {
    Scaffold(
        topBar = {
            KnowledgeTopAppBar()
        }
    ) { it ->
        LazyColumn(contentPadding = it) {
            items(discoveries) {
                KnowledgeItem(
                    knowledge = it,
                    modifier = Modifier.padding(dimensionResource(R.dimen.padding_small))
                )
            }
        }
    }
}



@Composable
fun KnowledgeItem(
    knowledge: CardItem,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    Card(modifier = Modifier
        .clip(shape = MaterialTheme.shapes.medium)
        .padding(dimensionResource(R.dimen.padding_small))
    ) {
        Column(
            modifier = Modifier
                .animateContentSize(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioNoBouncy,
                        stiffness = Spring.StiffnessMedium
                    )
                )
        ) {
            Row(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(dimensionResource(R.dimen.padding_small))
            ) {
                KnowledgeCard(knowledge.dayNo, knowledge.title)
                Spacer(modifier = Modifier.weight(0.5f))
                KnowledgeButton(
                    expanded = expanded,
                    onClick = { expanded = !expanded }
                )
            }
            KnowledgeImage(knowledge.image, modifier = modifier)
            if(expanded) {
                KnowledgeInfo(
                    knowledge.description,
                    modifier = Modifier.padding(
                        start = dimensionResource(R.dimen.padding_medium),
                        top =   dimensionResource(R.dimen.padding_small),
                        end = dimensionResource(R.dimen.padding_medium),
                        bottom = dimensionResource(R.dimen.padding_medium),
                    )
                )
            }
        }
    }
}




@Composable
fun KnowledgeCard(
    @StringRes dayNumber: Int,
    @StringRes knowledgeTitle: Int,
    modifier: Modifier = Modifier
) {

        Column {
            Text(
                text = stringResource(dayNumber),
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding( start = dimensionResource(R.dimen.padding_small) ,
                    top = dimensionResource(R.dimen.padding_small)

                )

            )
            Text(
                text = stringResource(knowledgeTitle),
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier
                    .padding(dimensionResource(R.dimen.padding_small))

            )

        }
    }

@Composable
fun KnowledgeImage(
    @DrawableRes knowledgeImage: Int,
    modifier: Modifier
) {
    Image(
        painter = painterResource(knowledgeImage),
        contentDescription = null,
        modifier = Modifier
            .height(194.dp)
            .fillMaxSize()
            .padding( dimensionResource(R.dimen.padding_medium))
            .clip(shape = MaterialTheme.shapes.medium),
        contentScale = ContentScale.Crop
    )
}

@Composable
fun KnowledgeInfo(
    @StringRes knowledgeInfo: Int,
    modifier: Modifier = Modifier
) {
    Text(
        text = stringResource(knowledgeInfo),
        style = MaterialTheme.typography.bodyLarge,
        modifier = Modifier.padding(dimensionResource(R.dimen.padding_small))

    )
}

@Composable
fun KnowledgeButton(
    expanded: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            imageVector = if(expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
            contentDescription = stringResource(R.string.expand_button_content_description),
            tint = MaterialTheme.colorScheme.secondary
        )
    }
}

@Composable
fun KnowledgeTopAppBar(modifier: Modifier = Modifier) {
    CenterAlignedTopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.displayLarge
                )

            }
        } ,
        modifier = modifier
    )
}




@Preview(showBackground = true)
@Composable
fun KnowledgeAppPreview() {
    KnowledgeAppTheme {
        KnowledgeApp()
    }
}