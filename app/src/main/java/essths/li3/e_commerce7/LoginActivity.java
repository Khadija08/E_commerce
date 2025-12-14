package essths.li3.e_commerce7;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class  LoginActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private EditText emailEditText, passwordEditText;
    private Button loginButton, registerLinkButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        dbHelper = new DatabaseHelper(this);

        emailEditText = findViewById(R.id.edit_email_login);
        passwordEditText = findViewById(R.id.edit_password_login);
        loginButton = findViewById(R.id.btn_login);
        registerLinkButton = findViewById(R.id.btn_go_to_register);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                attemptLogin();
            }
        });

        registerLinkButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intent);
            }
        });
    }

    private void attemptLogin() {
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Veuillez entrer l'email et le mot de passe.", Toast.LENGTH_SHORT).show();
            return;
        }

        int userId = dbHelper.loginUser(email, password);

        if (userId != -1) {
            Toast.makeText(this, "Connexion réussie !", Toast.LENGTH_LONG).show();

            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
            intent.putExtra("USER_ID", userId);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Email ou mot de passe incorrect.", Toast.LENGTH_LONG).show();
        }
    }
}
