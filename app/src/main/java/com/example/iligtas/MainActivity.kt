package com.example.iligtas

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.iligtas.databinding.ActivityMainBinding
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firebaseAuth = FirebaseAuth.getInstance()

        // select default the bulletin button
        binding.menuButton.selectedItemId = R.id.bulletin

        fun logout_exit_session() {
            firebaseAuth.signOut()

            val intent = Intent(this, Login::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()

        }

        val buttonNavigate = findViewById<BottomNavigationView>(R.id.menu_button)

        buttonNavigate.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.bulletin -> {
                    true
                }

                R.id.donate -> {
                    val intent = Intent(this, Donate::class.java)
                    startActivity(intent)
                    true
                }

                R.id.request -> {
                    val intent = Intent(this, Request::class.java)
                    startActivity(intent)
                    true
                }

                R.id.profile -> {
                    val intent = Intent(this, Profile::class.java)
                    startActivity(intent)
                    true
                }

                else -> false
            }
        }

        binding.logout.setOnClickListener {
            logout_exit_session()
        }

    }

    // Re-highlight the bulletin button when the activity is resumed
    override fun onResume() {
        super.onResume()

        val nav = findViewById<BottomNavigationView>(R.id.menu_button)
        nav.selectedItemId = R.id.bulletin
    }


}