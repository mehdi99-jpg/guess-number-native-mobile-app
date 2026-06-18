package net.bdcc.jeuandroidapp;

import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private Button buttonOK;
    private EditText editTextNumber;
    private ListView listViewHisto;
    private TextView textViewIndication;
    private ProgressBar progressBarScore;
    private TextView textViewScore;
    private TextView textViewScoreCumul;

    private int secret;
    private int nombreEssais = 1;
    private final int nombreMaxEssais = 6;
    private List<String> historique = new ArrayList<>();
    private ArrayAdapter<String> adapter;
    private int scoreCumule = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Link UI components
        editTextNumber = findViewById(R.id.editTextNumber);
        listViewHisto = findViewById(R.id.lisViewHisto);
        textViewIndication = findViewById(R.id.textViewIndication);
        textViewScore = findViewById(R.id.textViewScore);
        progressBarScore = findViewById(R.id.progressBarScore);
        buttonOK = findViewById(R.id.buttonOK);
        textViewScoreCumul = findViewById(R.id.textViewScoreCumul);

        // 2. Set up History List View and Adapter
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, historique);
        listViewHisto.setAdapter(adapter);

        // 3. Initialize game variables
        initialisation();

        // 4. Click Listener to process guess attempts
        buttonOK.setOnClickListener((evt) -> {
            String str = editTextNumber.getText().toString().trim();
            int number = 0;
            try {
                number = Integer.parseInt(str);
            } catch (NumberFormatException ex) {
                Toast.makeText(this, "Enter a valid number", Toast.LENGTH_SHORT).show();
                return;
            }

            // Add attempt to list history
            historique.add(nombreEssais + " => Guess: " + number);
            adapter.notifyDataSetChanged();

            Log.i("MyInfos", getString(R.string.essai_numero) + " " + nombreEssais + " => " + number);

            textViewScore.setText(String.valueOf(nombreEssais));
            progressBarScore.setProgress(nombreEssais);

            if (number > secret) {
                textViewIndication.setText(getString(R.string.nombre_plus_grand));
            } else if (number < secret) {
                textViewIndication.setText(getString(R.string.nombre_plus_petit));
            } else {
                textViewIndication.setText(R.string.bravo);
                scoreCumule += 5;
                retry("You won!");
                return;
            }

            editTextNumber.setText("");

            if (nombreEssais >= nombreMaxEssais) {
                retry("Game Over! The number was " + secret);
            } else {
                nombreEssais++;
            }
        });
    }

    private void retry(String message) {
        AlertDialog alertDialog = new AlertDialog.Builder(this).create();
        alertDialog.setTitle(message);
        alertDialog.setMessage(getString(R.string.str_nouvel_essai));
        alertDialog.setButton(AlertDialog.BUTTON_POSITIVE, "OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                initialisation();
            }
        });
        alertDialog.setButton(AlertDialog.BUTTON_NEGATIVE, "Finish", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                finish();
            }
        });
        alertDialog.show();
    }

    private void initialisation() {
        this.nombreEssais = 1;
        this.secret = 1 + ((int)(Math.random() * 100));
        this.editTextNumber.requestFocus();
        this.progressBarScore.setProgress(nombreEssais);
        this.textViewIndication.setText("");
        this.editTextNumber.setText("");
        this.textViewScore.setText(String.valueOf(nombreEssais));
        this.textViewScoreCumul.setText(String.valueOf(scoreCumule));
        this.historique.clear();
        this.adapter.notifyDataSetChanged();
    }
}
