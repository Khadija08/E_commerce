package essths.li3.e_commerce7;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ArticleAdapter extends RecyclerView.Adapter<ArticleAdapter.ArticleViewHolder> {

    private Context context;
    private List<Article> articleList;

    public ArticleAdapter(Context context, List<Article> articleList) {
        this.context = context;
        this.articleList = articleList;
    }

    @NonNull
    @Override
    public ArticleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_article, parent, false);
        return new ArticleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ArticleViewHolder holder, int position) {
        Article article = articleList.get(position);

        holder.textTitre.setText(article.getTitre());
        holder.textEtat.setText(article.getEtat());
        holder.textPrix.setText(String.format("%.2f €", article.getPrix()));

        // Image MANUELLE : même image pour tous les articles
        holder.imageArticle.setImageResource(R.drawable.tshirt);
    }

    @Override
    public int getItemCount() {
        return articleList == null ? 0 : articleList.size();
    }

    public void updateList(List<Article> newList) {
        this.articleList = newList;
        notifyDataSetChanged();
    }

    public class ArticleViewHolder extends RecyclerView.ViewHolder {

        TextView textTitre, textEtat, textPrix;
        ImageButton btnEdit, btnDelete;
        Button btnAddToCart;
        ImageView imageArticle;

        public ArticleViewHolder(@NonNull View itemView) {
            super(itemView);

            textTitre    = itemView.findViewById(R.id.textTitre);
            textEtat     = itemView.findViewById(R.id.textEtat);
            textPrix     = itemView.findViewById(R.id.textPrix);
            btnEdit      = itemView.findViewById(R.id.btn_edit_article);
            btnDelete    = itemView.findViewById(R.id.btn_delete_article);
            btnAddToCart = itemView.findViewById(R.id.btn_add_to_cart);
            imageArticle = itemView.findViewById(R.id.imageArticle);
        }
    }
}
