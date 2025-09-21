package com.example.admin_highriserengency.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.admin_highriserengency.databinding.PendingOderItemsBinding

class PendingOrderAdapter(private val customerNames: ArrayList<String>, private val quantity: ArrayList<String>, private val foodImage: ArrayList<Int>,private val context: Context): RecyclerView.Adapter<PendingOrderAdapter.PendingOrderViewHolder>() {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PendingOrderViewHolder {
        val binding = PendingOderItemsBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PendingOrderViewHolder(binding)
    }



    override fun onBindViewHolder(holder: PendingOrderViewHolder, position: Int) {
        holder.bind(position)
    }

    inner class PendingOrderViewHolder(private val binding: PendingOderItemsBinding): RecyclerView.ViewHolder(binding.root) {
        private var isAccepted = false
        fun bind(position: Int) {
            binding.apply{
                customerName.text = customerNames[position]
                pendingOrderQuantity.text = quantity[position]
                orderFoodImage.setImageResource(foodImage[position])

                orderAcceptButton.apply{
                    if (!isAccepted) {
                        text = "Accept"
                    }else{
                        text = "Dispatch"
                    }
                    setOnClickListener{
                        if(!isAccepted){
                            text = "Dispatch"
                            isAccepted = true
                            showToast("Order Accepted")

                        }else{
                           customerNames.removeAt(adapterPosition)
                            notifyItemRemoved(adapterPosition)
                            showToast("Order Dispatched")
                        }
                    }
                }


            }

        }
        private fun showToast(message: String){
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }

    }
    override fun getItemCount(): Int = customerNames.size
}