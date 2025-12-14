package essths.li3.e_commerce7;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;

import java.util.List;

public class CartActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private RecyclerView recyclerViewCart;
    private ArticleAdapter cartAdapter;
    private List<Article> cartItems;
    private TextView textTotal;
    private Button btnClearCart;
    private int userId;
    private Button btnBackToShop;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        dbHelper = new DatabaseHelper(this);

        Intent intent = getIntent();
        userId = intent.getIntExtra("USER_ID", -1);
        if (userId == -1) {
            Toast.makeText(this, "Utilisateur non trouvé", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        textTotal = findViewById(R.id.text_total);
        btnClearCart = findViewById(R.id.btn_clear_cart);
        recyclerViewCart = findViewById(R.id.recyclerViewCart);
        recyclerViewCart.setLayoutManager(new LinearLayoutManager(this));
        btnBackToShop = findViewById(R.id.btn_back_to_shop);
        btnBackToShop.setOnClickListener(v -> finish());

        loadCartItems();

        btnClearCart.setOnClickListener(v -> {
            int rows = dbHelper.viderPanier(userId);
            if (rows > 0) {
                loadCartItems();
                Toast.makeText(this, "Panier vidé", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Panier déjà vide", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadCartItems() {
        cartItems = dbHelper.lirePanier(userId);

        // si tu veux une image dans le panier aussi
        for (Article a : cartItems) {
            a.setImageResId(R.drawable.tshirt);
        }

        cartAdapter = new ArticleAdapter(this, cartItems);
        recyclerViewCart.setAdapter(cartAdapter);

        double total = 0;
        for (Article a : cartItems) {
            total += a.getPrix(); // (× quantité plus tard)
        }
        textTotal.setText("Total: " + total + " €");
    }
}
