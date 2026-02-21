package com.example.brcexer4;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Spinner spinner;
    ImageView imageView;
    ScrollView scrollView;
    TextView textView1;

    TextView textView2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        spinner = findViewById(R.id.spinner);
        scrollView = findViewById(R.id.scrollView);
        imageView = findViewById(R.id.imageView);
        textView1 = findViewById(R.id.textView);
        textView2 =(TextView)findViewById(R.id.textView2);


        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) {
                    imageView.setImageResource(R.drawable.rose);
                    textView1.setText("Rose");
                    textView2.setText(getString(R.string.rose));
                } else if (position == 1) {
                    imageView.setImageResource(R.drawable.tulip);
                    textView1.setText("Tulips");
                    textView2.setText(getString(R.string.tulips));
                } else if (position == 2) {
                    imageView.setImageResource(R.drawable.sunflower);
                    textView1.setText("Sunflower");

                    textView2.setText(getString(R.string.sunflower));
                } else if (position == 3) {
                    imageView.setImageResource(R.drawable.alstroemeria);
                    textView1.setText("Alstroemeria");
                    textView2.setText(getString(R.string.alstroemeria));
                } else if (position == 4) {
                    imageView.setImageResource(R.drawable.lily);
                    textView1.setText("Lily");
                    textView2.setText(getString(R.string.lily)); // Add description in strings.xml
                } else if (position == 5) {
                    imageView.setImageResource(R.drawable.orchid);
                    textView1.setText("Orchid");
                    textView2.setText(getString(R.string.orchid)); // Add description in strings.xml
                } else if (position == 6) {
                    imageView.setImageResource(R.drawable.daisy);
                    textView1.setText("Daisy");
                    textView2.setText(getString(R.string.daisy)); // Add description in strings.xml
                } else if (position == 7) {
                    imageView.setImageResource(R.drawable.lavender);
                    textView1.setText("Lavender");
                    textView2.setText(getString(R.string.lavender)); // Add description in strings.xml
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}