
package com.example.tp_univ;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class Sport2 extends AppCompatActivity {

    // Spinners
    private Spinner spinnerSport, spinnerNiveau;

    // Boutons
    private Button btnStartQuiz, btnValider;

    // Questionnaire
    private View quizContainer;
    private RadioGroup quiz1, quiz2, quiz3;

    // Confirmation et progression
    private CheckBox checkConfirm;
    private ProgressBar progressQuiz;

    private static final int NOMBRE_QUESTIONS = 3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sport2);

        // Récupération des composants XML
        spinnerSport = findViewById(R.id.spSport);
        spinnerNiveau = findViewById(R.id.spNiveau);

        btnStartQuiz = findViewById(R.id.btnCommencer);
        btnValider = findViewById(R.id.btnValider);

        quizContainer = findViewById(R.id.layoutQuestions);

        quiz1 = findViewById(R.id.rgQuestion1);
        quiz2 = findViewById(R.id.rgQuestion2);
        quiz3 = findViewById(R.id.rgQuestion3);

        checkConfirm = findViewById(R.id.cbConfirmer);
        progressQuiz = findViewById(R.id.progressQuiz);

        // Initialisation
        initialiserSpinners();

        progressQuiz.setMax(NOMBRE_QUESTIONS);
        progressQuiz.setProgress(0);

        // État initial
        quizContainer.setVisibility(View.GONE);
        checkConfirm.setVisibility(View.GONE);
        btnValider.setVisibility(View.GONE);

        // Bouton commencer
        btnStartQuiz.setOnClickListener(v -> commencerQuiz());

        // Bouton valider
        btnValider.setOnClickListener(v -> validerQuiz());

        // Écouter les changements des réponses
        quiz1.setOnCheckedChangeListener((group, checkedId) ->
                mettreAJourProgression());

        quiz2.setOnCheckedChangeListener((group, checkedId) ->
                mettreAJourProgression());

        quiz3.setOnCheckedChangeListener((group, checkedId) ->
                mettreAJourProgression());
    }

    // Remplir les deux Spinner
    private void initialiserSpinners() {

        String[] sports = {
                "Football",
                "Basketball",
                "Tennis",
                "Natation",
                "Athlétisme"
        };

        ArrayAdapter<String> adapterSport = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                sports
        );

        adapterSport.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerSport.setAdapter(adapterSport);
        spinnerSport.setSelection(1);

        String[] niveaux = {
                "Débutant",
                "Intermédiaire",
                "Confirmé"
        };

        ArrayAdapter<String> adapterNiveau = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                niveaux
        );

        adapterNiveau.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerNiveau.setAdapter(adapterNiveau);
        spinnerNiveau.setSelection(1);
    }

    // Commencer le quiz
    private void commencerQuiz() {

        quiz1.clearCheck();
        quiz2.clearCheck();
        quiz3.clearCheck();

        checkConfirm.setChecked(false);
        progressQuiz.setProgress(0);

        quizContainer.setVisibility(View.VISIBLE);
        checkConfirm.setVisibility(View.VISIBLE);
        btnValider.setVisibility(View.VISIBLE);

        btnStartQuiz.setEnabled(false);

        Toast.makeText(
                this,
                "Le quiz commence ! Bonne chance.",
                Toast.LENGTH_SHORT
        ).show();
    }

    // Mettre à jour la barre de progression
    private void mettreAJourProgression() {

        int nombreReponses = 0;

        if (quiz1.getCheckedRadioButtonId() != -1) {
            nombreReponses++;
        }

        if (quiz2.getCheckedRadioButtonId() != -1) {
            nombreReponses++;
        }

        if (quiz3.getCheckedRadioButtonId() != -1) {
            nombreReponses++;
        }

        progressQuiz.setProgress(nombreReponses);
    }

    // Calculer le score
    private int calculerScore() {

        int score = 0;

        // Question 1 : Football
        if (quiz1.getCheckedRadioButtonId() == R.id.rbQ1R1) {
            score++;
        }

        // Question 2 : Tennis
        if (quiz2.getCheckedRadioButtonId() == R.id.rbQ2R1) {
            score++;
        }

        // Question 3 : Athlétisme
        if (quiz3.getCheckedRadioButtonId() == R.id.rbQ3R1) {
            score++;
        }

        return score;
    }

    // Valider les réponses
    private void validerQuiz() {

        if (quiz1.getCheckedRadioButtonId() == -1 ||
                quiz2.getCheckedRadioButtonId() == -1 ||
                quiz3.getCheckedRadioButtonId() == -1) {

            Toast.makeText(
                    this,
                    "Veuillez répondre aux trois questions.",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        if (!checkConfirm.isChecked()) {

            Toast.makeText(
                    this,
                    "Veuillez confirmer vos réponses.",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        int score = calculerScore();

        int pourcentage =
                (score * 100) / NOMBRE_QUESTIONS;

        String sport =
                spinnerSport.getSelectedItem().toString();

        String niveau =
                spinnerNiveau.getSelectedItem().toString();

        String resultat =
                "Sport choisi : " + sport +
                        "\nNiveau : " + niveau +
                        "\nScore : " + score + "/" + NOMBRE_QUESTIONS +
                        "\nPourcentage : " + pourcentage + "%";

        afficherResultat(resultat);
    }

    // Afficher le résultat
    private void afficherResultat(String resultat) {

        new AlertDialog.Builder(this)
                .setTitle("Résultat du quiz")
                .setMessage(resultat)
                .setPositiveButton("Terminer", (dialog, which) -> {
                    dialog.dismiss();
                })
                .setNegativeButton("Recommencer", (dialog, which) -> {
                    recommencerQuiz();
                })
                .setCancelable(false)
                .show();
    }

    // Recommencer le quiz
    private void recommencerQuiz() {

        quiz1.clearCheck();
        quiz2.clearCheck();
        quiz3.clearCheck();

        checkConfirm.setChecked(false);

        progressQuiz.setProgress(0);

        quizContainer.setVisibility(View.GONE);
        checkConfirm.setVisibility(View.GONE);
        btnValider.setVisibility(View.GONE);

        btnStartQuiz.setEnabled(true);

        Toast.makeText(
                this,
                "Le quiz a été réinitialisé.",
                Toast.LENGTH_SHORT
        ).show();
    }
}
