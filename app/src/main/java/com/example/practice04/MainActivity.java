package com.example.practice04;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private Button lastimg;
    private Button nextimg;
    private ImageView img;
    private TextView textView;
    private int[] p = {R.drawable.a, R.drawable.b, R.drawable.c, R.drawable.d, R.drawable.e};
    private int Index = 0;
    private int count = p.length - 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        init();
    }

    private void init() {
        lastimg = (Button) findViewById(R.id.lastimg);
        lastimg.setOnClickListener(this);
        nextimg = (Button) findViewById(R.id.nextimg);
        nextimg.setOnClickListener(this);
        img = (ImageView) findViewById(R.id.img);
        textView = (TextView) findViewById(R.id.textView);
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.lastimg) {
            if (Index == 0) {
                Index = count;
            } else {
                Index = Index - 1;
            }
        } else if (view.getId() == R.id.nextimg) {
            if (Index == count) {
                Index = 0;
            } else {
                Index = Index + 1;
            }
        }

        img.setImageResource(p[Index]);
        textView.setText(Integer.toString(Index + 1) + "/" + p.length);
    }
}





