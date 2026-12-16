package com.securityalert.app

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.google.android.gms.location.Geofence
import com.google.android.gms.location.GeofencingEvent
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class GeofenceBroadcastReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val event = GeofencingEvent.fromIntent(intent) ?: return
        if (event.hasError()) return
        if (event.geofenceTransition != Geofence.GEOFENCE_TRANSITION_ENTER) return

        val prefs = context.getSharedPreferences("security_alert_prefs", Context.MODE_PRIVATE)
        val rawJson = prefs.getString("settings_json", null) ?: return

        try {
            val settings = JSONObject(rawJson)
            if (!settings.optBoolean("alertEnabled", true)) return

            val now = Calendar.getInstance()
            val todayStr = SimpleDateFormat("yyyy-MM-dd", Locale.KOREA).format(Date())

            // 쉬는 날 제외
            val holidays = settings.optJSONArray("holidays") ?: JSONArray()
            for (i in 0 until holidays.length()) {
                if (holidays.optString(i) == todayStr) return
            }

            // 요일 조건 확인 (평일 / 매일)
            val alertDays = settings.optString("alertDays", "평일")
            val dow = now.get(Calendar.DAY_OF_WEEK)
            if (alertDays == "평일" && (dow == Calendar.SATURDAY || dow == Calendar.SUNDAY)) {
                return
            }

            // 알림 시간대 확인
            val startParts = settings.optString("alertStart", "08:00").split(":")
            val endParts = settings.optString("alertEnd", "09:30").split(":")
            val curMin = now.get(Calendar.HOUR_OF_DAY) * 60 + now.get(Calendar.MINUTE)
            val startMin = startParts[0].toInt() * 60 + startParts[1].toInt()
            val endMin = endParts[0].toInt() * 60 + endParts[1].toInt()
            if (curMin < startMin || curMin > endMin) return

            NotificationHelper.showNotification(
                context,
                "회사 도착 · 보안수칙 확인",
                "회사 반경에 도착했습니다. 출근 기록과 보안수칙을 확인해 주세요."
            )
        } catch (_: Exception) {
        }
    }
}