package com.example.admin_highriserengency

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.admin_highriserengency.adapter.DeliveryAdapter
import com.example.admin_highriserengency.databinding.ActivityOutForDeliveryBinding

class Out_For_Delivery_Activity : AppCompatActivity() {
    private val binding : ActivityOutForDeliveryBinding by lazy {
        ActivityOutForDeliveryBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(binding.root)
        binding.BackButton.setOnClickListener {
            finish()
        }
        val customerName = arrayListOf(
            "Sarthak Gupta",
            "Chitwan Keer",
            "Piyush Pareek",
        )
        val moneyStatus = arrayListOf(
            "received",
            "notReceived",
            "pending",
        )
        val adapter = DeliveryAdapter(customerName,moneyStatus)
        binding.DeliveryRecyclerView.adapter = adapter
        binding.DeliveryRecyclerView.layoutManager = LinearLayoutManager(this)

    }
}