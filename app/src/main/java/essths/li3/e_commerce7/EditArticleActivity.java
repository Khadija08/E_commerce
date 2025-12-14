package essths.li3.e_commerce7;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class EditArticleActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private EditText editTitre, editPrix, editEtat;
    private Button btnUpdate;
    private int articleId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_article);

        dbHelper = new DatabaseHelper(this);

        editTitre = findViewById(R.id.edit_titre_article_edit);
        editPrix  = findViewById(R.id.edit_prix_article_edit);
        editEtat  = findViewById(R.id.edit_etat_article_edit);
        btnUpdate = findViewById(R.id.btn_update_article);

        articleId = getIntent().getIntExtra("ARTICLE_ID", -1);
        if (articleId == -1) {
            Toast.makeText(this, "Article introuvable", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Charger les données existantes
        Article a = dbHelper.lireArticleById(articleId);
        if (a != null) {
            editTitre.setText(a.getTitre());
            editPrix.setText(String.valueOf(a.getPrix()));
            editEtat.setText(a.getEtat());
        }

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateArticle();
            }
        });
    }

    private void updateArticle() {
        String titre = editTitre.getText().toString().trim();
        String prixStr = editPrix.getText().toString().trim();
        String etat = editEtat.getText().toString().trim();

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

        int rows = dbHelper.updateArticle(articleId, titre, prix, etat);
        if (rows > 0) {
            Toast.makeText(this, "Article mis à jour.", Toast.LENGTH_SHORT).show();
            setResult(RESULT_OK);
            finish();
        } else {
            Toast.makeText(this, "Erreur lors de la mise à jour.", Toast.LENGTH_SHORT).show();
        }
    }
}
