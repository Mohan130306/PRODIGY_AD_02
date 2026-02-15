package com.example.todolist

import android.app.AlertDialog
import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TaskAdapter(private val taskList: MutableList<Task>) :
    RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    class TaskViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {
        val tvTask: TextView = itemView.findViewById(R.id.tvTask)
        val checkBox: CheckBox = itemView.findViewById(R.id.checkBox)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {

        val task = taskList[position]

        holder.tvTask.text = task.title
        holder.checkBox.setOnCheckedChangeListener(null)
        holder.checkBox.isChecked = task.isCompleted

        if (task.isCompleted) {
            holder.tvTask.paintFlags =
                holder.tvTask.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        } else {
            holder.tvTask.paintFlags =
                holder.tvTask.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
        }

        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
            task.isCompleted = isChecked
        }

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val editText = EditText(context)
            editText.setText(task.title)

            AlertDialog.Builder(context)
                .setTitle("Edit Task")
                .setView(editText)
                .setPositiveButton("Update") { _, _ ->
                    val updatedText = editText.text.toString().trim()
                    if (updatedText.isNotEmpty()) {
                        task.title = updatedText
                        notifyItemChanged(holder.adapterPosition)
                    }
                }
                .setNegativeButton("Cancel", null)
                .show()
        }

        holder.itemView.setOnLongClickListener {
            val currentPosition = holder.adapterPosition
            taskList.removeAt(currentPosition)
            notifyItemRemoved(currentPosition)
            true
        }
    }

    override fun getItemCount(): Int = taskList.size
}
