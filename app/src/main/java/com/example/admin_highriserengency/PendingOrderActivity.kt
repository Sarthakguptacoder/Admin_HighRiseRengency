package com.example.admin_highriserengency

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.admin_highriserengency.adapter.DeliveryAdapter
import com.example.admin_highriserengency.adapter.PendingOrderAdapter
import com.example.admin_highriserengency.databinding.ActivityPendingOrderBinding

class PendingOrderActivity : AppCompatActivity() {
    private val binding : ActivityPendingOrderBinding by lazy {
        ActivityPendingOrderBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(binding.root)

        binding.BackButton.setOnClickListener {
            finish()
        }
        val orderedCustomerName = arrayListOf(
            "Sarthak Gupta",
            "Chitwan Keer",
            "Piyush Pareek",
        )
        val orderedQuantity = arrayListOf(
            "8",
            "6",
            "4",
        )
        val orderedFoodImage = arrayListOf(
            R.drawable.menuphoto1,
            R.drawable.menuphoto2,
            R.drawable.menuphoto3,
        )
        val adapter = PendingOrderAdapter(orderedCustomerName,orderedQuantity,orderedFoodImage,this)
        binding.pendingOrderRecyclerView.adapter = adapter
        binding.pendingOrderRecyclerView.layoutManager = LinearLayoutManager(this)

    }
}