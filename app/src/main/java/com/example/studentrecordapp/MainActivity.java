package com.example.studentrecordapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText etName, etFather, etDob, etRoll;
    Button btnAdd, btnUpdate;
    RecyclerView recyclerView;

    DBHelper db;
    ArrayList<Student> list;
    StudentAdapter adapter;

    int selectedId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bind views
        etName = findViewById(R.id.etName);
        etFather = findViewById(R.id.etFather);
        etDob = findViewById(R.id.etDob);
        etRoll = findViewById(R.id.etRoll);
        btnAdd = findViewById(R.id.btnAdd);
        btnUpdate = findViewById(R.id.btnUpdate);
        recyclerView = findViewById(R.id.recyclerView);

        // Database
        db = new DBHelper(this);

        // Load data
        list = db.getAllStudents();

        // Adapter
        adapter = new StudentAdapter(list, new StudentAdapter.OnItemClick() {
            @Override
            public void onClick(Student s) {
                // Select for update
                selectedId = s.getId();
                etName.setText(s.getName());
                etFather.setText(s.getFather());
                etDob.setText(s.getDob());
                etRoll.setText(s.getRoll());
            }

            @Override
            public void onLongClick(Student s) {
                // Delete record
                db.deleteStudent(s.getId());
                refresh();
                Toast.makeText(MainActivity.this,
                        "Record Deleted", Toast.LENGTH_SHORT).show();
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // ADD
        btnAdd.setOnClickListener(v -> {
            db.insertStudent(
                    etName.getText().toString(),
                    etFather.getText().toString(),
                    etDob.getText().toString(),
                    etRoll.getText().toString()
            );
            refresh();
        });

        // UPDATE
        btnUpdate.setOnClickListener(v -> {
            if (selectedId != -1) {
                db.updateStudent(
                        selectedId,
                        etName.getText().toString(),
                        etFather.getText().toString(),
                        etDob.getText().toString(),
                        etRoll.getText().toString()
                );
                refresh();
                selectedId = -1;
                Toast.makeText(this,
                        "Record Updated", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Refresh RecyclerView
    void refresh() {
        list.clear();
        list.addAll(db.getAllStudents());
        adapter.notifyDataSetChanged();

        etName.setText("");
        etFather.setText("");
        etDob.setText("");
        etRoll.setText("");
    }
}
