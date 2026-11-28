package com.example.tp_univ;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // Déclaration des composants
    private Button btnEditProfile;

    private TextView txtNomProfile;
    private TextView txtSpecialiteNiveau;
    private TextView txtMatriculeProfile;
    private TextView txtEmailProfile;

    private ImageView imgProfile;
    private ImageView imgHeaderProfile;

    // Informations de l'étudiant
    private String nom = "Selma Benali";
    private String matricule = "2026-1045";
    private String email = "ahmed@campus.dz";
    private String specialite = "Informatique";
    private String niveau = "Master 2";
    private String image = "";

    private static final int REQUEST_EDIT_PROFILE = 200;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Initialisation des composants
        btnEditProfile = findViewById(R.id.btnEditProfile);

        txtNomProfile = findViewById(R.id.txtNomProfile);
        txtSpecialiteNiveau = findViewById(R.id.txtSpecialiteNiveau);
        txtMatriculeProfile = findViewById(R.id.txtMatriculeProfile);
        txtEmailProfile = findViewById(R.id.txtEmailProfile);

        imgProfile = findViewById(R.id.imgProfile);
        imgHeaderProfile = findViewById(R.id.imgHeaderProfile);

        // Afficher les informations initiales
        afficherProfil();

        // Bouton Modifier mon profil
        btnEditProfile.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    EditProfile.class
            );

            // Envoyer les informations à EditProfile
            intent.putExtra("nom", nom);
            intent.putExtra("matricule", matricule);
            intent.putExtra("email", email);
            intent.putExtra("specialite", specialite);
            intent.putExtra("niveau", niveau);
            intent.putExtra("image", image);

            startActivityForResult(
                    intent,
                    REQUEST_EDIT_PROFILE
            );
        });

        // Gestion des marges système
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                }
        );
    }

    // Afficher les informations du profil
    private void afficherProfil() {

        txtNomProfile.setText(nom);

        txtSpecialiteNiveau.setText(
                niveau + " " + specialite
        );

        txtMatriculeProfile.setText(
                "Matricule : " + matricule
        );

        txtEmailProfile.setText(email);

        // Afficher la photo si elle existe
        if (image != null && !image.isEmpty()) {

            Uri imageUri = Uri.parse(image);

            imgProfile.setImageURI(imageUri);

            if (imgHeaderProfile != null) {
                imgHeaderProfile.setImageURI(imageUri);
            }
        }
    }

    // Récupérer les informations modifiées
    @Override
    protected void onActivityResult(
            int requestCode,
            int resultCode,
            Intent data
    ) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_EDIT_PROFILE
                && resultCode == RESULT_OK
                && data != null) {

            nom = data.getStringExtra("nom");
            matricule = data.getStringExtra("matricule");
            email = data.getStringExtra("email");
            specialite = data.getStringExtra("specialite");
            niveau = data.getStringExtra("niveau");
            image = data.getStringExtra("image");

            // Actualiser l'affichage
            afficherProfil();
        }
    }
}