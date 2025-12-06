package com.example.memecreator.meme_editor.presentation

import androidx.compose.ui.unit.IntSize
import com.example.memecreator.meme_editor.presentation.components.MemeTextBox

data class MemeEditorState(
    val templateSize: IntSize = IntSize.Zero,
    val isLeavingWithoutSaving: Boolean = false,
    val textBoxInteractionState: TextBoxInteractionState = TextBoxInteractionState.None,
    val memeTexts: List<MemeText> = listOf(),
    val hasLeftEditor: Boolean = false

)

sealed interface TextBoxInteractionState {
    data object None: TextBoxInteractionState
    data class Selected(val textBoxId: String) : TextBoxInteractionState
    data class Editing(val textBoxId: String): TextBoxInteractionState
}