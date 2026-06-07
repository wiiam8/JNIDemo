package com.example.jnidemo;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    public native String helloFromJNI();

    public native int factorial(int n);

    public native String reverseString(String text);

    public native int sumArray(int[] values);

    static {
        System.loadLibrary("native-lib");
    }

    private TextView tvHello;
    private TextView tvFact;
    private TextView tvReverse;
    private TextView tvArray;
    private Button btnRunTests;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvHello = findViewById(R.id.tvHello);
        tvFact = findViewById(R.id.tvFact);
        tvReverse = findViewById(R.id.tvReverse);
        tvArray = findViewById(R.id.tvArray);
        btnRunTests = findViewById(R.id.btnRunTests);

        runJniTests();

        btnRunTests.setOnClickListener(v -> {
            runJniTests();
            Toast.makeText(
                    MainActivity.this,
                    "Tests JNI relances",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }

    private void runJniTests() {
        runHelloTest();
        runFactorialTest();
        runReverseStringTest();
        runArraySumTest();
    }

    private void runHelloTest() {
        String result = helloFromJNI();
        tvHello.setText(result);
    }

    private void runFactorialTest() {
        int fact10 = factorial(10);

        if (fact10 >= 0) {
            tvFact.setText("Factoriel de 10 = " + fact10);
        } else {
            tvFact.setText("Erreur factoriel, code = " + fact10);
        }
    }

    private void runReverseStringTest() {
        String original = "JNI is powerful!";
        String reversed = reverseString(original);

        tvReverse.setText("Texte original : " + original + "\nTexte inverse : " + reversed);
    }

    private void runArraySumTest() {
        int[] numbers = {10, 20, 30, 40, 50};
        int sum = sumArray(numbers);

        if (sum >= 0) {
            tvArray.setText("Tableau : 10, 20, 30, 40, 50\nSomme du tableau = " + sum);
        } else {
            tvArray.setText("Erreur somme tableau, code = " + sum);
        }
    }
}