package com.example.mobileprojectmanga.presentation

import android.widget.ImageView
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavKey
import coil3.compose.AsyncImage
import com.example.mobileprojectmanga.components.AppButton
import com.example.mobileprojectmanga.components.Filter
import com.example.mobileprojectmanga.presentation.viewmodels.HomeViewModel

@Composable
fun HomeListPage(onItemClick: Any,
    homeViewModel: HomeViewModel =viewModel()
) {
    val uiState=homeViewModel.uiState.collectAsStateWithLifecycle()

    val filter : Filter = Filter()
    var page = 1

    LaunchedEffect(true) {
        homeViewModel.fetchMangaList(filter)
    }

    Column (
        modifier = Modifier.fillMaxWidth().padding(bottom = 100.dp).verticalScroll(rememberScrollState())
    ) {
        if (uiState.value.isLoading){
            Text(
                text = "Chargement en cours"
            )
        }else{
            uiState.value.error?.let{ error ->
                Text(
                    color = Color.Red,
                    text ="erreur: $error"
                )
            }
            val count=uiState.value.mangaList.count()
            Text(
                text = "Nombre de manga $count"
            )
            AppButton(
                text = "Recharger les manga",
                modifier = Modifier.padding(top=30.dp)
            ){
                homeViewModel.fetchMangaList(filter)
            }
            uiState.value.mangaList.forEach { manga ->
                Divider(thickness = 5.dp, color = Color.Transparent)
                Row (modifier = Modifier.fillMaxWidth().height(110.dp).background(color = Color.Black)) {
                    AsyncImage(
                        model = manga.coverUrl,
                        contentDescription = null,
                        modifier = Modifier.height(110.dp)
                    )
                    Column (modifier = Modifier.weight(1f).padding(vertical=5.dp, horizontal = 10.dp), verticalArrangement = Arrangement.Center) {
                        Text(
                            text = manga.title,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        val writers: String = manga.writers?.let { ", $it" } ?: ""
                        Text(
                            text = "${manga.artists}${writers}",
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${manga.publisher}",
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${manga.volumes} tomes",
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
            Row {
//                AppButton(
//                    text = "Page précédente",
//                    modifier = Modifier.padding(top=30.dp)
//                ) {
//                    page--
//                    homeViewModel.fetchMangaList(filter, page)
//                }
                AppButton(
                    text = "Page suivante",
                    modifier = Modifier.padding(30.dp)
                ){
                    page ++
                    homeViewModel.fetchMangaList(filter, page)
                }
            }

        }
    }

}

@Composable
fun HomeDetailPage(id: String, onBack: () -> NavKey?) {
    Column {
        Text(
            text = "Hello HomeDetailPage"
        )
    }
}