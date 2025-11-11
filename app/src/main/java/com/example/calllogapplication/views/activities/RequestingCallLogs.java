package com.example.calllogapplication.views.activities;

import static com.example.calllogapplication.Data.StoreMap.setData;
import static com.example.calllogapplication.Data.StoreMap.sortMap;

import android.Manifest;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.CallLog;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.example.calllogapplication.Data.StoreMap;
import com.example.calllogapplication.Data.callView;
import com.example.calllogapplication.R;
import com.example.calllogapplication.views.fragments.CallListFragment;
import com.example.calllogapplication.views.fragments.MissedCallList;

import java.util.ArrayList;

import java.util.HashMap;
import java.util.List;


public class RequestingCallLogs extends AppCompatActivity {

    HashMap<String, List<callView>> mycalls;
    Button all, missed;
    String number, name, type, date, duration;
    TextView txt;

    @Override
    protected void onResume() {
        super.onResume();
        Toast.makeText(this, "on resume", Toast.LENGTH_SHORT).show();
        workToDoOnCreate(); // works to done when app is opened
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Toast.makeText(this, "on restart", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_requesting_call_logs);
        Toast.makeText(this, "on create", Toast.LENGTH_SHORT).show();
        initializeMap();  // initialising map to store call logs data
        initializeAllViews(); // initialising all views
//        workToDoOnCreate(); // works to done when app is opened

        all.setOnClickListener(v -> {
            StoreMap.setData(mycalls);
            txt.setText("Call Logs");
            invokingCallListFragment(); // filling the fragment with all call logs
        });

        missed.setOnClickListener(v -> {
            txt.setText("Missed calls");
            invokingMissedCallListFragment(); // filling the fragment with only missed call logs
        });
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d("stoped","on stop clicked");
        Toast.makeText(this, "on stop", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onPause() {
        super.onPause();
       // Toast.makeText(this, "on pause", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    // filling the fragment with all call logs default
    private void invokingCallListFragment() {
        changeButtonModeToAll();
        getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, new CallListFragment()).commit();
    }

    // checking permission for call logs if not there then requested
    private boolean requestPermissionsForcallLogs() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_CALL_LOG) != PackageManager.PERMISSION_GRANTED) {
//            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_CALL_LOG}, 1);
            Toast.makeText(this, "Please allow permissions for call logs", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    // works to done default when app is opened
    private void workToDoOnCreate() {

        if(requestPermissionsForcallLogs()) { // checking call log permission if not there then requesting permission
            readCallLogs();
        }
        invokingCallListFragment(); // filling the fragment with all call logs default
    }


    // filling the fragment with only missed call logs
    private void invokingMissedCallListFragment() {
        changeButtonModeToMissed();
        getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container,new MissedCallList()).commit();
    }

    // changing button colors
    private void changeButtonModeToMissed() {
        missed.setBackground(getDrawable(R.drawable.button_shape));
        all.setBackground(getDrawable(R.drawable.cement_button_shape));
    }

    // changing button colors
    private void changeButtonModeToAll() {
        all.setBackground(getDrawable(R.drawable.button_shape));
        missed.setBackground(getDrawable(R.drawable.cement_button_shape));
    }

    // initialising all views
    private void initializeAllViews() {
        all = findViewById(R.id.all);
        missed = findViewById(R.id.missed);
        txt = findViewById(R.id.txt);
    }

    // initialising map to store call logs data
    private void initializeMap() {
        this.mycalls = new HashMap<>();
    }


    // fetching data from user and storing in map(key = phone number)
    private void readCallLogs() {

        Cursor cursor = getCursor(); // creating a cursor
        if (cursor != null) {
            while (cursor.moveToNext()) { // retrieving cursor for call logs data

                getrequiredComponents(cursor); // fetching cursor data, what we required from cursor
                storeInMap();
            }
            cursor.close();
        }
    }

    // storing all components into map
    private void storeInMap() {
        if (mycalls.containsKey(number)) {
            mycalls.get(number).add(new callView(name, number, type, date, duration));
           // Log.d("asl","mycalls = "+mycalls.get(number));
        } else {
            mycalls.put(number, new ArrayList<>());
            mycalls.get(number).add(new callView(name, number, type, date, duration));
        }
        setData(mycalls); // storing map in StoreMap class to make access esay
        sortMap(number); // since we inserted a new call log so sorting map
    }

    // fetching and storing required components from cursor
    private void getrequiredComponents(Cursor cursor) {
        name = cursor.getString(cursor.getColumnIndexOrThrow(CallLog.Calls.CACHED_NAME));
        type = cursor.getString(cursor.getColumnIndexOrThrow(CallLog.Calls.TYPE));
        date = cursor.getString(cursor.getColumnIndexOrThrow(CallLog.Calls.DATE));
        duration = cursor.getString(cursor.getColumnIndexOrThrow(CallLog.Calls.DURATION));
        number = cursor.getString(cursor.getColumnIndexOrThrow(CallLog.Calls.NUMBER));
        Log.d("asl","name = "+name);
        changeNumberTo10Digits();
    }

    // changing number to 10 digit standard format
    private void changeNumberTo10Digits() {
        if (number.length() > 10) {
            number = number.substring(3, number.length());
        }
        number = number.replaceAll("[^0-9]", "");
    }

    // for fetching call logs creating a cursor
    private Cursor getCursor() {
        return getContentResolver().query(CallLog.Calls.CONTENT_URI, null, null, null, CallLog.Calls.DATE + " DESC");
    }
}