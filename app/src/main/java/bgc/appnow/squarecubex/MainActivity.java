package bgc.appnow.squarecubex;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextNumber;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextNumber = findViewById(R.id.editTextNumber);
        btnCalculate = findViewById(R.id.btnCalculateSquareCube);
        btnCopy = findViewById(R.id.btnCopySquareCube);
        btnShare = findViewById(R.id.btnShareSquareCube);
        btnReset = findViewById(R.id.btnResetSquareCube);
        resultCard = findViewById(R.id.resultCardSquareCubeX);
        textResult = findViewById(R.id.textSquareCubeXResult);

        resultCard.setVisibility(View.VISIBLE);
        textResult.setText("Square and cube will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(v -> calculateSquareCube());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateSquareCube() {
        String numStr = editTextNumber.getText().toString().trim();

        if (numStr.isEmpty()) {
            Toast.makeText(this, "Enter a number.", Toast.LENGTH_SHORT).show();
            return;
        }

        double num;
        try {
            num = Double.parseDouble(numStr.replaceAll("[^0-9.\\-]", ""));
        } catch (Exception e) {
            Toast.makeText(this, "Enter a valid number.", Toast.LENGTH_SHORT).show();
            return;
        }

        double square = num * num;
        double cube = num * num * num;
        double diff = square - cube;
        DecimalFormat df = new DecimalFormat("#.######");
        resultText = "Square: " + df.format(square)
                + "\nCube: " + df.format(cube)
                + "\nSquare–Cube diff: " + df.format(diff);

        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("SquareCubeX Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextNumber.setText("");
        resultText = "";
        textResult.setText("Square and cube will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}