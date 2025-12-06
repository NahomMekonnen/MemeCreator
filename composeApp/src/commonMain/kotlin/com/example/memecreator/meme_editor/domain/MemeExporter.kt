package com.example.memecreator.meme_editor.domain

import androidx.compose.ui.unit.IntSize
import com.example.memecreator.meme_editor.presentation.MemeText
import memecreator.composeapp.generated.resources.Res
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface MemeExporter {
    @OptIn(ExperimentalUuidApi::class)
    suspend fun exportMeme(
        backgroundImageBytes: ByteArray,
        memeTexts: List<MemeText>,
        templateSize: IntSize,
        saveToStorageStrategy: SaveToStorageStrategy,
        fileName: String = "meme_${Uuid.random().toString()}.jpg"
    ) : Result<String>
}