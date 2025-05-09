package com.example.iligtas

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore

class Profile : AppCompatActivity() {

    private lateinit var fullnameText: TextView
    private lateinit var ageText: TextView
    private lateinit var bloodTypeText: TextView
    private lateinit var contactText: TextView
    private lateinit var addressText: TextView
    private lateinit var courseYearText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.profile_view)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        FirebaseApp.initializeApp(this);

        fullnameText = findViewById(R.id.fullname)
        ageText = findViewById(R.id.age)
        bloodTypeText = findViewById(R.id.blood_type)
        contactText = findViewById(R.id.contact)
        addressText = findViewById(R.id.address)
        courseYearText = findViewById(R.id.yyyy_course)

        fetchUserInfo()

    }

    private fun fetchUserInfo() {
        val db = Firebase.firestore
        val userRef = db.collection("users").document("def")

        userRef.addSnapshotListener { document, error ->

            if (error != null) {
                Log.w("Profile", "Listen failed", error)
                return@addSnapshotListener
            }

            if (document != null && document.exists()) {
                val fname = document.getString("fname") ?: ""
                val lname = document.getString("lname") ?: ""
                val age = document.getLong("age") ?: ""
                val bloodType = document.getString("blood type") ?: ""
                val contact = document.getString("contact") ?: ""
                val address = document.getString("address") ?: ""
                val course = document.getString("course") ?: ""
                val year = document.getLong("year") ?: ""

                fullnameText.text = "$lname, $fname"
                ageText.text = age.toString()
                bloodTypeText.text = bloodType
                contactText.text = contact
                addressText.text = address
                courseYearText.text = "$course $year"
            } else {
                Log.d("Profile", "No such document")
            }

        }

    }
}