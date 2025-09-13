package com.ltz.scheduleassist.common

import android.content.Intent
import android.os.Bundle

import androidx.annotation.Nullable
import androidx.appcompat.app.AppCompatActivity
import com.ltz.scheduleassist.entity.EventEntity
import com.ltz.scheduleassist.service.CommonService
import com.ltz.scheduleassist.service.RemindService
import com.ltz.scheduleassist.service.TodayWidgetService

/**
 * Base App Activity
 */
abstract class BaseActivity : AppCompatActivity() {

    override fun onCreate(@Nullable savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        startService(Intent(this, CommonService::class.java))
        startService(Intent(this, RemindService::class.java))
        startService(Intent(this, TodayWidgetService::class.java))
    }

    /**
     * 消息事件
     *
     * @param eventEntity what
     */
    abstract fun onMessageEvent(eventEntity: EventEntity)
}
