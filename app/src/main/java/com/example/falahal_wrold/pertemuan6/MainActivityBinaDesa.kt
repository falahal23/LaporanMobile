package com.example.falahal_wrold.pertemuan6

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.falahal_wrold.AuthActivity
import com.example.falahal_wrold.MainActivity
import com.example.falahal_wrold.databinding.ActivityMainBinaDesaBinding
import com.example.falahal_wrold.pertemuan4.Dashboard
import com.example.falahal_wrold.pertemuan4.Dashbord2

class MainActivityBinaDesa : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinaDesaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinaDesaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            setDisplayHomeAsUpEnabled(true)
            title = "Dashboard"
        }
        // Back
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
        //  Padding
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val bar = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bar.left, bar.top, bar.right, bar.bottom)
            insets
        }

        binding.apply {
            btnMenu1.setOnClickListener {
                startActivity(Intent(this@MainActivityBinaDesa, MainActivity::class.java))
            }
            btnMenu2.setOnClickListener {
                startActivity(Intent(this@MainActivityBinaDesa, Dashboard::class.java))
            }
            btnMenu3.setOnClickListener {
                startActivity(Intent(this@MainActivityBinaDesa, Dashbord2::class.java))
            }
            btnMenu4.setOnClickListener {
                showLogoutDialog()
            }
            btnWebView.setOnClickListener {
                val intent = Intent(this@MainActivityBinaDesa, WebViewActivity::class.java)
                intent.putExtra("url", "https://falahal.alwaysdata.net/")
                startActivity(intent)
            }
        }
    }

    private fun showLogoutDialog() {
        AlertDialog.Builder(this)
            .setTitle("Konfirmasi Logout")
            .setMessage("Apakah kamu yakin ingin logout?")
            .setPositiveButton("Ya") { _, _ ->
                startActivity(Intent(this, AuthActivity::class.java))
                finish()
            }
            .setNegativeButton("Tidak", null)
            .show()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}