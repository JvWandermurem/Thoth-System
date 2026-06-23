package com.thoth.app

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.thoth.app.presentation.navigation.ThothNavGraph
import com.thoth.app.presentation.theme.ThothTheme
import com.thoth.app.service.LembreteReceiver
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        agendarLembretes()
        setContent {
            ThothTheme {
                ThothNavGraph()
            }
        }
    }

    private fun agendarLembretes() {
        val alarmManager = getSystemService(ALARM_SERVICE) as AlarmManager
        val intent = Intent(this, LembreteReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            this, 0, intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
        // Intervalo em milissegundos — 1 minuto para testes (60_000)
        // Para produção, trocar por: AlarmManager.INTERVAL_HALF_DAY (12h) ou similar
        val intervalo = 60_000L
        alarmManager.setRepeating(
            AlarmManager.RTC_WAKEUP,
            System.currentTimeMillis() + intervalo,
            intervalo,
            pendingIntent
        )
    }
}
