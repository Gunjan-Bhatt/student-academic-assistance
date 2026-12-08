package com.gunjan.academicassistant;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Minimal starter screen for the Student Academic Assistance application. */
public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(40, 60, 40, 40);

        TextView title = new TextView(this);
        title.setText("Student Academic Assistance");
        title.setTextSize(24);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Choose your role to continue");
        subtitle.setTextSize(16);
        root.addView(subtitle);

        Button student = new Button(this);
        student.setText("Student");
        student.setOnClickListener(v -> showMessage("Student area - connect authentication and resources here."));
        root.addView(student);

        Button teacher = new Button(this);
        teacher.setText("Teacher");
        teacher.setOnClickListener(v -> showMessage("Teacher area - connect authentication and resource management here."));
        root.addView(teacher);

        setContentView(root);
    }

    private void showMessage(String message) {
        android.widget.Toast.makeText(this, message, android.widget.Toast.LENGTH_LONG).show();
    }
}
