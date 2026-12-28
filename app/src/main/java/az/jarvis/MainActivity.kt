package az.jarvis

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.text.InputType
import android.widget.*

class MainActivity : Activity() {
    private lateinit var log: TextView

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        val p = getSharedPreferences("j", MODE_PRIVATE)
        val box = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(40, 80, 40, 80) }
        val key = EditText(this).apply {
            hint = "Anthropic API açarı"
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            setText(p.getString("key", ""))
        }
        val vip = EditText(this).apply {
            hint = "Vacib adlar/sözlər (vergüllə)"
            setText(p.getString("vip", "təcili, urgent, bank"))
        }
        val on = Switch(this).apply {
            text = "Səsli xəbərdarlıq"
            isChecked = p.getBoolean("voice", true)
            setOnCheckedChangeListener { _, v -> p.edit().putBoolean("voice", v).apply() }
        }
        val save = Button(this).apply {
            text = "Yadda saxla"
            setOnClickListener {
                p.edit().putString("key", key.text.toString().trim()).putString("vip", vip.text.toString()).apply()
                Toast.makeText(context, "Saxlanıldı", Toast.LENGTH_SHORT).show()
            }
        }
        val access = Button(this).apply {
            text = "Bildiriş icazəsi ver"
            setOnClickListener { startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)) }
        }
        log = TextView(this)
        listOf(key, vip, save, access, on, log).forEach { box.addView(it) }
        setContentView(ScrollView(this).apply { addView(box) })
    }

    override fun onResume() {
        super.onResume()
        log.text = getSharedPreferences("j", MODE_PRIVATE).getString("log", "Hələ vacib bildiriş yoxdur")
    }
}
