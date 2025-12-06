package com.example.memecreator.meme_editor.data

import com.example.memecreator.meme_editor.domain.SaveToStorageStrategy

expect class CacheStorageStrategy : SaveToStorageStrategy {
    override fun getFilePath(fileName: String): String
}