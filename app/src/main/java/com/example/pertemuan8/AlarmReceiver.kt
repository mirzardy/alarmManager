package com.example.pertemuan8

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import android.widget.Toast

class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        // Logika memunculkan notifikasi
        val channelId = "alarm_channel"
        val channelName = "Alarm Channel"
        val message = intent.getStringExtra("extra_message") ?: "Alarm!"
        Toast.makeText(context, message, Toast.LENGTH_LONG).show()

        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Buat Channel (Wajib untuk Android O+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(channelId, channelName, NotificationManager.IMPORTANCE_HIGH)
            notificationManager.createNotificationChannel(channel)
        }

        // Builder Notifikasi
        val builder = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.drawable.ic_launcher_foreground) // Ganti dengan ikon anda
            .setContentTitle("Alarm Berbunyi!")
            .setContentText("Waktunya untuk melakukan aktivitas Anda.")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)

        // Tampilkan
        notificationManager.notify(123, builder.build())
    }
}
