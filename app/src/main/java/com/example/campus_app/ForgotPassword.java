package com.example.campus_app;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ForgotPassword extends AppCompatActivity {

    private boolean isSending = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_forgot_password);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            int paddingSide = (int) (24 * v.getResources().getDisplayMetrics().density);
            v.setPadding(systemBars.left + paddingSide, systemBars.top, systemBars.right + paddingSide, systemBars.bottom);
            return insets;
        });

        EditText etForgotEmail = findViewById(R.id.etForgotEmail);
        Button btnResetPassword = findViewById(R.id.btnResetPassword);
        TextView tvBackToLogin = findViewById(R.id.tvBackToLogin);
        ProgressBar progressBar = findViewById(R.id.progressBar);

        btnResetPassword.setOnClickListener(v -> {
            if (isSending) return;

            String email = etForgotEmail.getText().toString().trim();

            if (email.isEmpty()) {
                etForgotEmail.setError("Email address is required");
                etForgotEmail.requestFocus();
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etForgotEmail.setError("Please enter a valid email address");
                etForgotEmail.requestFocus();
                return;
            }

            // Initiate simulated password recovery
            isSending = true;
            btnResetPassword.setEnabled(false);
            btnResetPassword.setText(R.string.msg_sending_link);
            if (progressBar != null) {
                progressBar.setVisibility(View.VISIBLE);
            }

            // Simulate network request delay (1.5 seconds)
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                isSending = false;
                btnResetPassword.setEnabled(true);
                btnResetPassword.setText(R.string.send_reset);
                if (progressBar != null) {
                    progressBar.setVisibility(View.GONE);
                }

                // Show recovery confirmation dialog
                new AlertDialog.Builder(ForgotPassword.this)
                        .setTitle("Recovery Link Sent")
                        .setMessage("A password reset link has been sent to:\n\n" + email + "\n\nPlease check your inbox to reset your password.")
                        .setPositiveButton("Back to Login", (dialog, which) -> finish())
                        .setCancelable(false)
                        .show();

            }, 1500);
        });

        if (tvBackToLogin != null) {
            tvBackToLogin.setOnClickListener(v -> finish());
        }
    }
}