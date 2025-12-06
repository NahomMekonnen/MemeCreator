package com.example.memecreator.meme_editor.data

import androidx.compose.ui.unit.IntSize
import com.example.memecreator.meme_editor.domain.MemeExporter
import com.example.memecreator.meme_editor.domain.SaveToStorageStrategy
import com.example.memecreator.meme_editor.presentation.MemeText
import memecreator.composeapp.generated.resources.Res

expect class PlatformMemeExporter : MemeExporter {
    override suspend fun exportMeme(
        backgroundImageBytes: ByteArray,
        memeTexts: List<MemeText>,
        templateSize: IntSize,
        saveToStorageStrategy: SaveToStorageStrategy,
        fileName: String
    ) : Result<String>

}