package com.example.sec_3_listview_app;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.sec_3_listview_app.dataaccess.Drink;
import com.example.sec_3_listview_app.dataaccess.DrinkDA;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ListView lstDrinks;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        lstDrinks = findViewById(R.id.lstDrinks);
        DrinkDA da =new DrinkDA();
        List<Drink> drinks = da.getDrinks();

        ArrayAdapter<Drink> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, drinks);

        lstDrinks.setAdapter(adapter);


    }
}