package com.example.calllogapplication.views.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.calllogapplication.Data.StoreMap;
import com.example.calllogapplication.Data.callView;
import com.example.calllogapplication.R;
import com.example.calllogapplication.views.fragments.CallListFragment;
import com.example.calllogapplication.views.fragments.toViweAllContactsFragment;

import java.util.HashMap;
import java.util.List;


public class allHistoryAboutContact extends AppCompatActivity {
    String key;
    HashMap<String, List<callView>> callMap;
    ImageView img;
    Button btn;
    TextView txt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_history_about_contact);

        key = getKeyFromIntent(); // getting key from intent
        callMap = StoreMap.getData(); // fetching map data from store map class
        initializeAllViews();
        callingFragmentToViewAllCallLogsForSingleUser(callMap,key,5);  // replacing default fragment container by all call logs of a key(person)

        img.setOnClickListener(v -> {
            callingActivityToViewAllCallLogs(); // back to home page
        });

        btn.setOnClickListener(v -> {
            callingFragmentToViewAllCallLogsForSingleUser(callMap,key,callMap.get(key).size());  // replacing fragment container by all call logs of a key(person)
        });

    }

    // back to home page
    private void callingActivityToViewAllCallLogs() {
        Intent it = new Intent(this, RequestingCallLogs.class);
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, new CallListFragment())
                .commit();
        startActivity(it);
    }

    // initialising all views
    private void initializeAllViews() {
        img = findViewById(R.id.back);
        btn = findViewById(R.id.viewMore);
        txt = findViewById(R.id.phoneNumber);
        txt.setText(callMap.get(key).get(0).getNumber());
    }

    // replacing fragment container by all call logs of a key(person)
    private void callingFragmentToViewAllCallLogsForSingleUser(HashMap<String, List<callView>> callMap, String key,int size) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.allCalls, new toViweAllContactsFragment(StoreMap.getData(), key, size))
                .commit();
    }

    // getting key from intent
    private String getKeyFromIntent() {
        Intent intent = getIntent();
        return intent.getStringExtra("SelectedKey");
    }

}