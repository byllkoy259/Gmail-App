package vn.edu.hust.gmail

data class EmailModel(
    val senderName: String,
    val subject: String,
    val content: String,
    val time: String,
    val color: Int
)