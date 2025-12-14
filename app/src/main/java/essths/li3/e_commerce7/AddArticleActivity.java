package essths.li3.e_commerce7;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

public class AddArticleActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private EditText editTitre, editPrix, editEtat;
    private Button btnSave, btnChoisirPhoto;
    private ImageView imageView;

    private static final int REQ_PICK_IMAGE = 500;
    private Uri imageUri = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_article);

        dbHelper = new DatabaseHelper(this);

        editTitre = findViewById(R.id.edit_titre_article);
        editPrix  = findViewById(R.id.edit_prix_article);
        editEtat  = findViewById(R.id.edit_etat_article);
        btnSave   = findViewById(R.id.btn_save_article);
        imageView = findViewById(R.id.imageArticleAdd);
        btnChoisirPhoto = findViewById(R.id.btn_choose_image);

        btnChoisirPhoto.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.setType("image/*");
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            intent.addFlags(
                    Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION |
                            Intent.FLAG_GRANT_READ_URI_PERMISSION
            );
            startActivityForResult(intent, REQ_PICK_IMAGE);
        });

        btnSave.setOnClickListener(v -> saveArticle());
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQ_PICK_IMAGE && resultCode == RESULT_OK && data != null) {
            imageUri = data.getData();
            getContentResolver().takePersistableUriPermission(
                    imageUri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
            );
            imageView.setImageURI(imageUri);
        }
    }

    private void saveArticle() {
        String titre   = editTitre.getText().toString().trim();
        String prixStr = editPrix.getText().toString().trim();
        String etat    = editEtat.getText().toString().trim();

        if (titre.isEmpty() || prixStr.isEmpty() || etat.isEmpty()) {
            Toast.makeText(this, "Veuillez remplir tous les champs.", Toast.LENGTH_SHORT).show();
            return;
        }

        double prix;
        try {
            prix = Double.parseDouble(prixStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Prix invalide.", Toast.LENGTH_SHORT).show();
            return;
        }

        String uriString = (imageUri != null) ? imageUri.toString() : null;
        long id = dbHelper.ajouterArticleSimple(titre, prix, etat, uriString);

        if (id > 0) {
            setResult(RESULT_OK);
            finish();
        } else {
            Toast.makeText(this, "Erreur lors de l'enregistrement.", Toast.LENGTH_SHORT).show();
        }
    }
}

