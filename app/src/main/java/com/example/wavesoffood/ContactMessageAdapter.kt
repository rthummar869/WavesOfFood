package com.example.wavesoffood

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ContactMessageAdapter(
    private val messageList: List<Map<String, String>>
) : RecyclerView.Adapter<ContactMessageAdapter.MessageViewHolder>() {

    class MessageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtName: TextView = itemView.findViewById(R.id.txtAdminContactName)
        val txtEmail: TextView = itemView.findViewById(R.id.txtAdminContactEmail)
        val txtSubject: TextView = itemView.findViewById(R.id.txtAdminContactSubject)
        val txtMessage: TextView = itemView.findViewById(R.id.txtAdminContactMessage)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.admin_contact_item, parent, false)
        return MessageViewHolder(view)
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        val item = messageList[position]
        holder.txtName.text = item["name"]
        holder.txtEmail.text = item["email"]
        holder.txtSubject.text = "Subject: ${item["subject"]}"
        holder.txtMessage.text = item["message"]
    }

    override fun getItemCount(): Int = messageList.size
}
