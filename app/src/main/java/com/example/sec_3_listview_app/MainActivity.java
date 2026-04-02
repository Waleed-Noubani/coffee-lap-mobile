package com.example.sec_3_listview_app;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.sec_3_listview_app.dataaccess.Drink;
import com.example.sec_3_listview_app.dataaccess.DrinkDA;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ListView lstDrinks;
    private EditText etText;
    private RadioGroup radioGroup;
    private List<Drink> drinks;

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
        etText = findViewById(R.id.etSearch);
        radioGroup = findViewById(R.id.radioGroup);

        DrinkDA da = new DrinkDA();
        drinks = da.getDrinks();

        showDrinks();

        //  هاد الجديد: بيعيد الفلتر لما تغير الراديو
        radioGroup.setOnCheckedChangeListener((group, checkedId) -> showDrinks());
    }

    private void showDrinks() {
        int selectedGenderId = radioGroup.getCheckedRadioButtonId();
        String serBy = "All";
        if (selectedGenderId != -1) {
            RadioButton rbSelected = findViewById(selectedGenderId);
            serBy = rbSelected.getText().toString();
        }

        if (serBy.equals("Hot")) {
            List<Drink> hotDrinks = new ArrayList<>();
            for (Drink d : drinks) {
                if (d.getState().equals("hot")) {
                    hotDrinks.add(d);
                }
            }
            ArrayAdapter<Drink> adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1, hotDrinks);
            lstDrinks.setAdapter(adapter);

        } else if (serBy.equals("Cold")) {
            List<Drink> coldDrinks = new ArrayList<>();
            for (Drink d : drinks) {
                if (d.getState().equals("cold")) {
                    coldDrinks.add(d);
                }
            }
            ArrayAdapter<Drink> adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1, coldDrinks);
            lstDrinks.setAdapter(adapter);

        } else {
            ArrayAdapter<Drink> adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1, drinks);
            lstDrinks.setAdapter(adapter);
        }
    }
}