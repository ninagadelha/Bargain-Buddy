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

    private List<String> messageList;
    private Context context;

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
        String message = messageList.get(position);
        holder.messageText.setText(message);

        if (isSentMessage(message) || isSentMessage1(message) || isSentMessage4(message)) {
            holder.messageText.setBackgroundResource(R.drawable.sent_message_background);
            holder.messageText.setGravity(Gravity.RIGHT);
        } else if(isSentMessage2(message) || isSentMessage3(message)) {
            holder.messageText.setBackgroundResource(R.drawable.server_message_background);
            holder.messageText.setGravity(Gravity.LEFT);
        } else{
            holder.messageText.setBackgroundResource(R.drawable.received_message_background);
            holder.messageText.setGravity(Gravity.LEFT);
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

    private boolean isSentMessage(String message) {
        return message.startsWith("Nina:");
    }

    private boolean isSentMessage1(String message) {
        return message.startsWith("nina:");
    }

    private boolean isSentMessage2(String message) {
        return message.startsWith("*");
    }

    private boolean isSentMessage3(String message) {
        return message.startsWith("User:");
    }

    private boolean isSentMessage4(String message) {
        return message.startsWith("you:");
    }
}