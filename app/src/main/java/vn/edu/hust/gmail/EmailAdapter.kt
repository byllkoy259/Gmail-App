package vn.edu.hust.gmail

import android.annotation.SuppressLint
import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class EmailAdapter(private val emailList: List<EmailModel>) : RecyclerView.Adapter<EmailAdapter.EmailViewHolder>() {

    class EmailViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvAvatar: TextView = itemView.findViewById(R.id.tvAvatar)
        val tvSender: TextView = itemView.findViewById(R.id.tvSender)
        val tvContent: TextView = itemView.findViewById(R.id.tvContent)
        val tvTime: TextView = itemView.findViewById(R.id.tvTime)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmailViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_email, parent, false)
        return EmailViewHolder(view)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: EmailViewHolder, position: Int) {
        val email = emailList[position]

        holder.tvSender.text = email.senderName
        holder.tvContent.text = "${email.subject} - ${email.content}"
        holder.tvTime.text = email.time

        // Lấy chữ cái đầu tiên của tên để hiển thị trong avatar
        holder.tvAvatar.text = email.senderName.first().toString().uppercase()

        // Đổi màu nền của hình tròn Avatar
        val background = holder.tvAvatar.background as GradientDrawable
        background.setColor(email.color)
    }

    override fun getItemCount(): Int = emailList.size
}