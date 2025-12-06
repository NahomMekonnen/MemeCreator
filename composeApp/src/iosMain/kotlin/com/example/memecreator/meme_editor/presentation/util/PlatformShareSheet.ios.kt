package com.example.memecreator.meme_editor.presentation.util

import platform.Foundation.NSURL
import platform.UIKit.UIActivityViewController
import platform.UIKit.UIApplication

@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
actual class PlatformShareSheet {
    actual fun shareFile(filePath: String) {
        val fileUrl = NSURL.fileURLWithPath(filePath)
        val itemsToShare = listOf(fileUrl)

        val activityViewController = UIActivityViewController(
            activityItems = itemsToShare,
            applicationActivities = null
        )
        val rootViewController = UIApplication. sharedApplication.keyWindow?.rootViewController
            ?:  throw IllegalStateException("No root view controller found.")

        rootViewController.presentViewController(
            viewControllerToPresent = activityViewController,
            animated = true,
            completion = null
        )
    }
}