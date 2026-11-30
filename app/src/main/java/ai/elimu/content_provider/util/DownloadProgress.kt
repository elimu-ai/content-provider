package ai.elimu.content_provider.util

import ai.elimu.content_provider.R
import ai.elimu.content_provider.databinding.LayoutDownloadProgressBinding

/**
 * Displays the percentage of items that have been downloaded and stored. Must be called on the
 * main thread.
 */
fun LayoutDownloadProgressBinding.showProgress(completedCount: Int, totalCount: Int) {
    if (totalCount <= 0) return

    val percentage = completedCount * 100 / totalCount
    progressBar.isIndeterminate = false
    progressBar.progress = percentage
    textPercentage.text = root.context.getString(R.string.percentage_value, percentage)
}
