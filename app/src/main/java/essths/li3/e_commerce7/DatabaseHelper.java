package essths.li3.e_commerce7;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;



import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "fripapp_db";
    private static final int DATABASE_VERSION = 2;

    // Tables
    private static final String TABLE_UTILISATEUR = "Utilisateur";
    private static final String TABLE_ARTICLE = "Article";

    // Colonnes Article
    private static final String KEY_ID = "id_article";
    private static final String KEY_TITRE = "titre";
    private static final String KEY_PRIX = "prix";
    private static final String KEY_ETAT = "etat";
    private static final String KEY_STATUT = "statut";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String CREATE_USER_TABLE = "CREATE TABLE " + TABLE_UTILISATEUR + " (" +
                "id_utilisateur INTEGER PRIMARY KEY AUTOINCREMENT," +
                "email TEXT UNIQUE NOT NULL," +
                "mot_de_passe TEXT NOT NULL," +
                "date_inscription TEXT" +
                ");";
        db.execSQL(CREATE_USER_TABLE);

        String CREATE_ARTICLE_TABLE = "CREATE TABLE " + TABLE_ARTICLE + " (" +
                KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                KEY_TITRE + " TEXT NOT NULL," +
                KEY_PRIX + " REAL NOT NULL," +
                KEY_ETAT + " TEXT NOT NULL," +
                KEY_STATUT + " TEXT NOT NULL DEFAULT 'Disponible'" +
                ");";

        db.execSQL(CREATE_ARTICLE_TABLE);



        String CREATE_PANIER_TABLE = "CREATE TABLE Panier (" +
                "id_panier INTEGER PRIMARY KEY AUTOINCREMENT," +
                "id_utilisateur INTEGER NOT NULL," +
                "id_article INTEGER NOT NULL," +
                "quantite INTEGER NOT NULL DEFAULT 1" +
                ");";
        db.execSQL(CREATE_PANIER_TABLE);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ARTICLE);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_UTILISATEUR);
        db.execSQL("DROP TABLE IF EXISTS Panier");
        onCreate(db);
    }

    // ===== Utilisateur =====

    public long registerUser(String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("email", email);
        values.put("mot_de_passe", password);
        String date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        values.put("date_inscription", date);

        long newUserId = db.insert(TABLE_UTILISATEUR, null, values);
        db.close();
        return newUserId;
    }

    public int loginUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        int userId = -1;

        String selectQuery = "SELECT id_utilisateur FROM " + TABLE_UTILISATEUR +
                " WHERE email = ? AND mot_de_passe = ?";
        String[] args = { email, password };

        Cursor cursor = db.rawQuery(selectQuery, args);

        if (cursor.moveToFirst()) {
            userId = cursor.getInt(cursor.getColumnIndexOrThrow("id_utilisateur"));
        }

        cursor.close();
        db.close();
        return userId;
    }

    // ===== Article (catalogue simple) =====

    public long ajouterArticleSimple(String titre, double prix, String etat, String imageUri) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("titre", titre);
        values.put("prix", prix);
        values.put("etat", etat);
        values.put("statut", "Disponible");
        values.put("image_uri", imageUri);

        long newId = db.insert("Article", null, values);
        db.close();
        return newId;
    }


    // Supprimer un article par son ID
    public int deleteArticle(int idArticle) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete("Article", "id_article = ?", new String[]{ String.valueOf(idArticle) });
        db.close();
        return rows;
    }

    public Article lireArticleById(int idArticle) {
        SQLiteDatabase db = this.getReadableDatabase();
        Article article = null;

        String sql = "SELECT * FROM " + TABLE_ARTICLE + " WHERE " + KEY_ID + " = ?";
        Cursor c = db.rawQuery(sql, new String[]{ String.valueOf(idArticle) });

        if (c.moveToFirst()) {
            article = new Article();
            article.setId_article(c.getInt(c.getColumnIndexOrThrow(KEY_ID)));
            article.setTitre(c.getString(c.getColumnIndexOrThrow(KEY_TITRE)));
            article.setPrix(c.getDouble(c.getColumnIndexOrThrow(KEY_PRIX)));
            article.setEtat(c.getString(c.getColumnIndexOrThrow(KEY_ETAT)));
        }

        c.close();
        db.close();
        return article;
    }
    public long ajouterAuPanier(int idUtilisateur, int idArticle, int quantite) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("id_utilisateur", idUtilisateur);
        values.put("id_article", idArticle);
        values.put("quantite", quantite);

        long newId = db.insert("Panier", null, values);
        db.close();
        return newId;
    }


    public int updateArticle(int idArticle, String nouveauTitre, double nouveauPrix, String nouvelEtat) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_TITRE, nouveauTitre);
        values.put(KEY_PRIX, nouveauPrix);
        values.put(KEY_ETAT, nouvelEtat);

        int rows = db.update(TABLE_ARTICLE, values, KEY_ID + " = ?", new String[]{ String.valueOf(idArticle) });
        db.close();
        return rows;
    }
    public int viderPanier(int idUtilisateur) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete("Panier", "id_utilisateur = ?", new String[]{ String.valueOf(idUtilisateur) });
        db.close();
        return rows;
    }


    public List<Article> lireTousLesArticles() {
        List<Article> list = new ArrayList<>();

        String selectQuery = "SELECT * FROM Article WHERE statut = 'Disponible'";

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Article a = new Article();
                a.setId_article(cursor.getInt(cursor.getColumnIndexOrThrow("id_article")));
                a.setTitre(cursor.getString(cursor.getColumnIndexOrThrow("titre")));
                a.setPrix(cursor.getDouble(cursor.getColumnIndexOrThrow("prix")));
                a.setEtat(cursor.getString(cursor.getColumnIndexOrThrow("etat")));

                list.add(a);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return list;
    }
    public List<Article> lirePanier(int idUtilisateur) {
        List<Article> panierList = new ArrayList<>();

        String selectQuery =
                "SELECT A.id_article, A.titre, A.prix, A.etat " +
                        "FROM Panier P INNER JOIN Article A " +
                        "ON P.id_article = A.id_article " +
                        "WHERE P.id_utilisateur = ?";

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{ String.valueOf(idUtilisateur) });

        if (cursor.moveToFirst()) {
            do {
                Article a = new Article();
                a.setId_article(cursor.getInt(cursor.getColumnIndexOrThrow("id_article")));
                a.setTitre(cursor.getString(cursor.getColumnIndexOrThrow("titre")));
                a.setPrix(cursor.getDouble(cursor.getColumnIndexOrThrow("prix")));
                a.setEtat(cursor.getString(cursor.getColumnIndexOrThrow("etat")));
                panierList.add(a);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return panierList;
    }



}

