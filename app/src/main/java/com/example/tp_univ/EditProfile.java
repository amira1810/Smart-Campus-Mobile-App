package com.example.tp_univ;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EditProfile extends AppCompatActivity {

    // Déclaration des composants
    private EditText edtNom;
    private EditText edtMatricule;
    private EditText edtEmail;

    private RadioGroup rgSpecialite;
    private RadioGroup rgNiveau;

    private ImageView imgEditProfile;

    private Button btnChoisirImage;
    private Button btnEnregistrer;

    // URI de la photo sélectionnée
    private Uri imageUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_profile);

        // Initialisation des composants
        edtNom = findViewById(R.id.edtNom);
        edtMatricule = findViewById(R.id.edtMatricule);
        edtEmail = findViewById(R.id.edtEmail);

        rgSpecialite = findViewById(R.id.rgSpecialite);
        rgNiveau = findViewById(R.id.rgNiveau);

        imgEditProfile = findViewById(R.id.imgEditProfile);

        btnChoisirImage = findViewById(R.id.btnChoisirImage);
        btnEnregistrer = findViewById(R.id.btnEnregistrer);

        // Récupérer les informations envoyées par MainActivity
        Intent intent = getIntent();

        String nom = intent.getStringExtra("nom");
        String matricule = intent.getStringExtra("matricule");
        String email = intent.getStringExtra("email");

        String specialite = intent.getStringExtra("specialite");
        String niveau = intent.getStringExtra("niveau");

        // Remplir les champs
        if (nom != null) {
            edtNom.setText(nom);
        }

        if (matricule != null) {
            edtMatricule.setText(matricule);
        }

        if (email != null) {
            edtEmail.setText(email);
        }

        // Vérifier la spécialité
        if ("Informatique".equals(specialite)) {

            rgSpecialite.check(R.id.rbInfo);

        } else if ("Réseaux et systèmes".equals(specialite)) {

            rgSpecialite.check(R.id.rbReseaux);

        } else if ("Intelligence artificielle".equals(specialite)) {

            rgSpecialite.check(R.id.rbIA);

        } else if ("Développement logiciel".equals(specialite)) {

            rgSpecialite.check(R.id.rbDev);
        }

        // Vérifier le niveau
        if ("Licence".equals(niveau)) {

            rgNiveau.check(R.id.rbLicence);

        } else if ("Master 2".equals(niveau)) {

            rgNiveau.check(R.id.rbMaster);
        }

        // Récupérer et afficher la photo existante
        String ancienneImage = intent.getStringExtra("image");

        if (ancienneImage != null && !ancienneImage.isEmpty()) {

            imageUri = Uri.parse(ancienneImage);

            imgEditProfile.setImageURI(imageUri);
        }

        // Bouton Choisir une photo
        btnChoisirImage.setOnClickListener(v -> {

            Intent choixImage = new Intent(
                    Intent.ACTION_OPEN_DOCUMENT
            );

            choixImage.addCategory(
                    Intent.CATEGORY_OPENABLE
            );

            choixImage.setType("image/*");

            choixImage.addFlags(
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
            );

            choixImage.addFlags(
                    Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION
            );

            startActivityForResult(
                    choixImage,
                    100
            );
        });

        // Bouton Enregistrer
        btnEnregistrer.setOnClickListener(v -> {
            enregistrerProfil();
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

    // Récupérer la photo sélectionnée
    @Override
    protected void onActivityResult(
            int requestCode,
            int resultCode,
            Intent data
    ) {
        super.onActivityResult(
                requestCode,
                resultCode,
                data
        );

        if (requestCode == 100
                && resultCode == Activity.RESULT_OK
                && data != null) {

            imageUri = data.getData();

            if (imageUri != null) {

                // Conserver l'autorisation d'accès à la photo
                try {

                    getContentResolver()
                            .takePersistableUriPermission(
                                    imageUri,
                                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                            );

                } catch (SecurityException e) {
                    // L'autorisation peut déjà être conservée
                }

                // Afficher la photo sélectionnée
                imgEditProfile.setImageURI(imageUri);
            }
        }
    }

    // Enregistrer les modifications du profil
    private void enregistrerProfil() {

        // A. Récupérer les informations saisies
        String nom = edtNom.getText().toString().trim();

        String matricule = edtMatricule.getText()
                .toString()
                .trim();

        String email = edtEmail.getText()
                .toString()
                .trim();

        // B. Vérifier les champs obligatoires
        if (nom.isEmpty()
                || matricule.isEmpty()
                || email.isEmpty()) {

            Toast.makeText(
                    this,
                    "Veuillez remplir tous les champs",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        // 9. Récupérer la spécialité
        int idSpecialite =
                rgSpecialite.getCheckedRadioButtonId();

        if (idSpecialite == -1) {

            Toast.makeText(
                    this,
                    "Veuillez choisir une spécialité",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        String specialite = "";

        if (idSpecialite == R.id.rbInfo) {

            specialite = "Informatique";

        } else if (idSpecialite == R.id.rbReseaux) {

            specialite = "Réseaux et systèmes";

        } else if (idSpecialite == R.id.rbIA) {

            specialite = "Intelligence artificielle";

        } else if (idSpecialite == R.id.rbDev) {

            specialite = "Développement logiciel";
        }

        // 10. Récupérer le niveau
        int idNiveau =
                rgNiveau.getCheckedRadioButtonId();

        if (idNiveau == -1) {

            Toast.makeText(
                    this,
                    "Veuillez choisir un niveau",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        String niveau = "";

        if (idNiveau == R.id.rbLicence) {

            niveau = "Licence";

        } else if (idNiveau == R.id.rbMaster) {

            niveau = "Master 2";
        }

        // 11. Transmettre les informations à MainActivity
        Intent resultat = new Intent();

        resultat.putExtra("nom", nom);
        resultat.putExtra("matricule", matricule);
        resultat.putExtra("email", email);

        resultat.putExtra("specialite", specialite);
        resultat.putExtra("niveau", niveau);

        // Transmettre la photo
        if (imageUri != null) {

            resultat.putExtra(
                    "image",
                    imageUri.toString()
            );

        } else {

            resultat.putExtra("image", "");
        }

        // Retourner le résultat à MainActivity
        setResult(
                Activity.RESULT_OK,
                resultat
        );

        Toast.makeText(
                this,
                "Profil modifié avec succès",
                Toast.LENGTH_SHORT
        ).show();

        finish();
    }
}