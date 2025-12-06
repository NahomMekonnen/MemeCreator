package com.example.memecreator.meme_editor.data

import android.content.Context
import com.example.memecreator.meme_editor.domain.SaveToStorageStrategy
import java.io.File

@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
actual class CacheStorageStrategy (
    private val context: Context
) :
    SaveToStorageStrategy {
    actual override fun getFilePath(fileName: String): String {
        return File(context.cacheDir, fileName).absolutePath
    }
}