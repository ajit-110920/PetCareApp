package com.example.petcare;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class chatbot extends AppCompatActivity {

    private EditText userInput;
    private Button sendButton;
    private LinearLayout chatContainer;
    private ScrollView chatScrollView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chatbot);

        userInput = findViewById(R.id.userInput);
        sendButton = findViewById(R.id.sendButton);
        chatContainer = findViewById(R.id.chatContainer);
        chatScrollView = findViewById(R.id.chatScrollView);

        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String message = userInput.getText().toString();
                if (!message.isEmpty()) {
                    // Display User Message
                    displayMessage("User: " + message);

                    // Get Chatbot Response
                    String botResponse = getChatBotResponse(message);

                    // Display Bot Response
                    displayMessage("Bot: " + botResponse);

                    // Clear user input
                    userInput.setText("");

                    // Scroll to the bottom
                    chatScrollView.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            chatScrollView.fullScroll(View.FOCUS_DOWN);
                        }
                    }, 100);
                }
            }
        });
    }

    private void displayMessage(String message) {
        TextView textView = new TextView(this);
        textView.setText(message);
        textView.setTextSize(16);
        chatContainer.addView(textView);
    }

    private String getChatBotResponse(String userMessage) {
        // Simple chatbot logic
        if (userMessage.toLowerCase().contains("hello")) {
            return "Hello! How can I assist you with your pet care today?";
        } else if (userMessage.toLowerCase().contains("pet")) {
            return "I can help you with all things related to your pet's health and well-being!";
        } else if (userMessage.toLowerCase().contains("name")) {
            return "I'm your pet care assistant bot!";
        } else {
            return "Sorry, I didn't understand that. Please try again.";
        }
    }
}
