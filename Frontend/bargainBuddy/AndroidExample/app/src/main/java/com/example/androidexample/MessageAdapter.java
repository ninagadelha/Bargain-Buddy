package com.example.androidexample;
import android.content.Context;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MessageAdapter extends RecyclerView.Adapter<MessageAdapter.MessageViewHolder> {

    private List<String> messageList; // Replace String with your message model class if needed
    private Context context;

    // Constructor
    public MessageAdapter(Context context, List<String> messageList) {
        this.context = context;
        this.messageList = messageList;
    }

    @NonNull
    @Override
    public MessageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_message, parent, false);
        return new MessageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MessageViewHolder holder, int position) {
        String message = messageList.get(position);  // Get the message at the current position
        holder.messageText.setText(message);  // Set the message text

        // Example of how to align messages to the left or right:
        if (isSentMessage(message)) {  // Define a method to check if a message is sent by the user
            holder.messageText.setBackgroundResource(R.drawable.sent_message_background);
            holder.messageText.setGravity(Gravity.END);
        } else {
            holder.messageText.setBackgroundResource(R.drawable.received_message_background);
            holder.messageText.setGravity(Gravity.START);
        }
    }

    @Override
    public int getItemCount() {
        return messageList.size();
    }

    public static class MessageViewHolder extends RecyclerView.ViewHolder {
        TextView messageText;

        public MessageViewHolder(@NonNull View itemView) {
            super(itemView);
            messageText = itemView.findViewById(R.id.messageText);
        }
    }

    // Helper function to determine if a message is sent or received
    private boolean isSentMessage(String message) {
        // Replace this logic with your own
        return message.startsWith("You:");  // Example: assumes messages from the user start with "You:"
    }
}