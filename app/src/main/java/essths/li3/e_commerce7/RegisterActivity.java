package essths.li3.e_commerce7;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class RegisterActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private EditText emailEditText, passwordEditText;
    private Button registerButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        dbHelper = new DatabaseHelper(this);

        emailEditText = findViewById(R.id.edit_email_register);
        passwordEditText = findViewById(R.id.edit_password_register);
        registerButton = findViewById(R.id.btn_register);

        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                attemptRegistration();
            }
        });
    }

    private void attemptRegistration() {
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Veuillez remplir tous les champs.", Toast.LENGTH_SHORT).show();
            return;
        }

        long userId = dbHelper.registerUser(email, password);

        if (userId > 0) {
            Toast.makeText(this, "Inscription réussie !", Toast.LENGTH_LONG).show();
            finish(); // revenir à l'écran précédent (Login)
        } else {
            Toast.makeText(this, "Échec de l'inscription. Email déjà utilisé.", Toast.LENGTH_LONG).show();
        }
    }
}
