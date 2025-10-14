package com.anonymous.portfolio;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        RecyclerView list = findViewById(R.id.recycle_view_project_list);
        list.setLayoutManager(new LinearLayoutManager(this));

        Project[] projects = {
                new Project("First Project","This is my first project where I learn about setup in Android Studio",R.drawable.calculator),
                new Project("BMI Calculator","This is my first project where I learn about setup in Android Studio",R.drawable.getting_started),
                new Project("Height Convertor","This is my first project where I learn about setup in Android Studio",R.drawable.hungry_developer),
                new Project("Your Hunger","This is my first project where I learn about setup in Android Studio",R.drawable.tape),
                new Project("Hungry Developer","This is my first project where I learn about setup in Android Studio",R.drawable.quote)
        };

        ProjectAdapter adapter = new ProjectAdapter(projects);
        list.setAdapter(adapter);
    }
}