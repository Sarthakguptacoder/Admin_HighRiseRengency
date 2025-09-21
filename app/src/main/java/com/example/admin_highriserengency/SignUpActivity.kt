package com.example.admin_highriserengency

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Toast

import androidx.appcompat.app.AppCompatActivity
import com.example.admin_highriserengency.databinding.ActivitySignUpBinding
import com.example.admin_highriserengency.model.UserModel

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.ktx.database
import com.google.firebase.ktx.Firebase

class SignUpActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var email: String
    private lateinit var password: String
    private lateinit var userName: String
    private lateinit var nameOfRestaurant: String
    private lateinit var database: DatabaseReference
    private val binding: ActivitySignUpBinding by lazy {
        ActivitySignUpBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(binding.root)

        // initialize Firebase Authentication - FIXED
        auth = FirebaseAuth.getInstance()
        // Initialize Firebase Database
        database = Firebase.database.reference

        binding.CreateAccount.setOnClickListener {

            //get text from edit text
            userName = binding.Name.text.toString().trim()
            nameOfRestaurant = binding.RestroName.text.toString().trim()
            email = binding.email.text.toString().trim()
            password = binding.passWord.text.toString().trim()

            if (userName.isBlank() || nameOfRestaurant.isBlank() || email.isBlank() || password.isBlank()) {
                Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_SHORT).show()
            } else {
                createAccount(email, password)
            }
        }
        binding.AlreadyHaveAnAccount.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
        val locationList = arrayOf("Burhanpur")
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, locationList)
        val autoCompleteTextView = binding.ListOfLocation
        autoCompleteTextView.setAdapter(adapter)
    }

    private fun createAccount(email: String, password: String) {
        auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Toast.makeText(this, "Account Created Successfully", Toast.LENGTH_SHORT).show()
                saveUserData()
                val intent = Intent(this, LoginActivity::class.java)
                startActivity(intent)
                finish()
            }
            else {
                Toast.makeText(this, "Account Creation Failed", Toast.LENGTH_SHORT).show()
                Log.d("Account", "createAccount:Failure", task.exception)
            }
        }
    }
    //save data into database
    private fun saveUserData() {
        //get text from edit text
        userName = binding.Name.text.toString().trim()
        nameOfRestaurant = binding.RestroName.text.toString().trim()
        email = binding.email.text.toString().trim()
        password = binding.passWord.text.toString().trim()
        val user = UserModel(userName, nameOfRestaurant, email, password)
        val userID = FirebaseAuth.getInstance().currentUser!!.uid
        database.child("user").child(userID).setValue(user)
    }
}