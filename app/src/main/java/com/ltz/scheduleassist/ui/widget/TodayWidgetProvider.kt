package com.ltz.scheduleassist.ui.widget

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.util.Log
import android.widget.RemoteViews

/**
 * 今天课程小部件
 */
class TodayWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context?, appWidgetManager: AppWidgetManager?, appWidgetIds: IntArray?) {
        Log.d(TAG, "onUpdate")
        appWidgetIds?.forEach {
            val remoteViews = RemoteViews(context?.packageName, com.ltz.scheduleassist.R.layout.widget_layout_today)
            val intent = Intent(context, TodayRemoteViewsService::class.java)
            intent.putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, it)
            intent.data = Uri.parse(intent.toUri(Intent.URI_INTENT_SCHEME))
            remoteViews.setRemoteAdapter(com.ltz.scheduleassist.R.id.lv, intent)
            remoteViews.setEmptyView(com.ltz.scheduleassist.R.id.lv, com.ltz.scheduleassist.R.id.empty_view)
            appWidgetManager?.updateAppWidget(it, remoteViews)
        }
        super.onUpdate(context, appWidgetManager, appWidgetIds)
    }

    override fun onDisabled(context: Context?) {
        Log.d(TAG, "onDisabled")
        super.onDisabled(context)
    }

    companion object {
        private const val TAG = "TodayWidgetProvider"
    }
}