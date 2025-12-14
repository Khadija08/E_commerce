package essths.li3.e_commerce7;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.GridLayoutManager;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private RecyclerView recyclerView;
    private List<Article> articles;
    private ArticleAdapter articleAdapter;
    private Button btnAddArticle;
    private Button btnCart;               // déclaration ici
    private static final int REQ_ADD_ARTICLE = 100;
    private static final int REQ_EDIT_ARTICLE = 200;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);

        // Insertion de quelques articles de test une seule fois
        if (dbHelper.lireTousLesArticles().isEmpty()) {
            dbHelper.ajouterArticleSimple("T-shirt noir", 25.0, "Très bon état", null);
            dbHelper.ajouterArticleSimple("Veste jean", 45.0, "Bon état", null);
        }

        recyclerView = findViewById(R.id.recyclerViewArticles);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        btnAddArticle = findViewById(R.id.btn_add_article);
        btnAddArticle.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddArticleActivity.class);
            startActivityForResult(intent, REQ_ADD_ARTICLE);
        });

        // initialisation du bouton panier DANS onCreate
        btnCart = findViewById(R.id.btn_cart);
        btnCart.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CartActivity.class);
            intent.putExtra("USER_ID", 1); // provisoire
            startActivity(intent);
        });

        loadArticles();
    }

        private void loadArticles() {
            articles = dbHelper.lireTousLesArticles();

            // ✅ la boucle DOIT être ici, dans la méthode
            for (Article a : articles) {
                if (a.getTitre().contains("T-shirt")) {
                    a.setImageResId(R.drawable.tshirt);
                } else if (a.getTitre().contains("Veste")) {
                    a.setImageResId(R.drawable.veste);
                } else {
                    a.setImageResId(R.drawable.default_product);
                }
            }

            articleAdapter = new ArticleAdapter(this, articles);
            recyclerView.setAdapter(articleAdapter);
        }




    public void modifierArticle(int position) {
        Article a = articles.get(position);
        Intent intent = new Intent(MainActivity.this, EditArticleActivity.class);
        intent.putExtra("ARTICLE_ID", a.getId_article());
        startActivityForResult(intent, REQ_EDIT_ARTICLE);
    }

    public void supprimerArticle(int position) {
        Article a = articles.get(position);

        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Supprimer l'article")
                .setMessage("Voulez-vous vraiment supprimer \"" + a.getTitre() + "\" ?")
                .setPositiveButton("Supprimer", (dialog, which) -> {
                    int rows = dbHelper.deleteArticle(a.getId_article());
                    if (rows > 0) {
                        articles.remove(position);
                        articleAdapter.notifyItemRemoved(position);
                        Toast.makeText(this, "Article supprimé", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(this, "Erreur de suppression", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Annuler", (dialog, which) -> dialog.dismiss())
                .show();
    }

    public void ajouterAuPanier(int position) {
        Article a = articles.get(position);
        int userId = 1; // en attendant le vrai login
        long id = dbHelper.ajouterAuPanier(userId, a.getId_article(), 1);
        if (id > 0) {
            Toast.makeText(this, "Ajouté au panier", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Erreur d'ajout au panier", Toast.LENGTH_SHORT).show();
        }
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if ((requestCode == REQ_ADD_ARTICLE || requestCode == REQ_EDIT_ARTICLE)
                && resultCode == RESULT_OK) {
            loadArticles();
        }
    }
}

