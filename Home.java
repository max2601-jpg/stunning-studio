package com.example.base;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Home extends AppCompatActivity {

    TextView tvName, tvPhone, tvEmail, tvBio;
    Button btnCall, btnEmail, btnShare;

    String name, phone, email, bio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        tvName = findViewById(R.id.tvName);
        tvPhone = findViewById(R.id.tvPhone);
        tvEmail = findViewById(R.id.tvEmail);
        tvBio = findViewById(R.id.tvBio);

        btnCall = findViewById(R.id.btnCall);
        btnEmail = findViewById(R.id.btnEmail);
        btnShare = findViewById(R.id.btnShare);

        // Receive data
        Intent intent = getIntent();

        name = intent.getStringExtra("name");
        phone = intent.getStringExtra("phone");
        email = intent.getStringExtra("email");
        bio = intent.getStringExtra("bio");

        // Display data
        tvName.setText("Name: " + name);
        tvPhone.setText("Phone: " + phone);
        tvEmail.setText("Email: " + email);
        tvBio.setText("Bio: " + bio);

        // Dialer Intent
        btnCall.setOnClickListener(v -> {
            Intent dialIntent = new Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:" + phone)
            );
            startActivity(dialIntent);
        });

        // Email Intent
        btnEmail.setOnClickListener(v -> {
            Intent emailIntent = new Intent(
                    Intent.ACTION_SENDTO,
                    Uri.parse("mailto:" + email)
            );

            emailIntent.putExtra(Intent.EXTRA_SUBJECT,
                    "Hello " + name);

            startActivity(emailIntent);
        });

        // Share Intent using Chooser
        btnShare.setOnClickListener(v -> {

            String shareText =
                    "Name: " + name +
                            "\nBio: " + bio;

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);

            startActivity(
                    Intent.createChooser(
                            shareIntent,
                            "Share using"
                    )
            );
        });
    }
}
