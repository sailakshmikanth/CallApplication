package com.example.calllogapplication.views.adapter;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.example.calllogapplication.R;
import com.example.calllogapplication.Data.callView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class FullDetailAdapter extends BaseAdapter {

    private final int limit;
    private Context context;
    private String key;
    private HashMap<String, List<callView>> mp;
    View view;
    ImageView callTypeIcon;
    TextView nameView,numberView,timeView,durationView;
    ImageView info;
    List<callView> calls;

    public FullDetailAdapter(@NonNull Context context, HashMap<String, List<callView>> mp, String key, int limit) {
        this.context = context;
        this.mp = (mp != null) ? mp : new HashMap<>();
        this.key = key;
        this.limit = limit; // to show how many call logs to user at max
    }

    @Override
    public int getCount() {
        return Math.min(limit,mp.get(key).size());
    }

    @Override
    public Object getItem(int position) {
        List<callView> calls = mp.get(key);
        return (calls != null) ? calls.get(position) : null;
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        initializeAllViews(parent,position);  // initialising all viewsz
        filling_each_list_view(position); // filling details in each list view

        return view;
    }

    // filling details in each list view
    private void filling_each_list_view(int position) {

        if (calls != null && !calls.isEmpty()) {
            callView call = calls.get(position); // latest call

            setIconForList(call.getType()); // Set call type text and icon
            setNameForList(call.getName());  // Set name
            setNumberForList(call.getNumber()); // Set number
            setTimeForList(call.getDate());   // Set date and time
            setDurationForList(call.getDuration());  // Set duration

            info.setOnClickListener(v->{
                callingContactApp(); // contact app is another app by using intent we are calling a activity
            });
        }
    }


    // contact app is another app by using intent we are calling a activity
    private void callingContactApp() {
        Intent intent = new Intent();
        intent.setClassName("com.example.contactsapplication", "com.example.contactsapplication.ContactDetail");
        intent.putExtra("name", calls.get(0).getName());
        intent.putExtra("number", calls.get(0).getNumber());

        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(context, "App1 not found", Toast.LENGTH_SHORT).show();
        }
    }

    // Set duration
    private void setDurationForList(String duration) {
        int dur = safeParseInt(duration);
        durationView.setText(formatDuration(dur));
    }

    // Set date and time
    private void setTimeForList(String date) {
        long timestamp = safeParseLong(date);
        String formattedTime = new SimpleDateFormat("dd-MM-yyyy hh:mm a", Locale.getDefault()).format(new Date(timestamp));
        timeView.setText(formattedTime);
    }

    // Set number
    private void setNumberForList(String number) {
        numberView.setText(number != null ? number : "No Number");
    }

    // Set name
    private void setNameForList(String name) {
        nameView.setText((name != null && !name.isEmpty()) ? name : "Unknown");
    }


    // Set call type text and icon
    private void setIconForList(String type) {

        if ("1".equals(type) || "7".equals(type)) {
            callTypeIcon.setImageResource(R.drawable.incoming_call);
        }
        else if ("2".equals(type)) {
            callTypeIcon.setImageResource(R.drawable.outgoing_call);
        }
        else if ("3".equals(type) || "5".equals(type) || "6".equals(type)) {
            callTypeIcon.setImageResource(R.drawable.missed_call);
        }
        else {
            callTypeIcon.setImageResource(R.drawable.voicemail);
        }
    }


    // initialising all views
    private void initializeAllViews(ViewGroup parent,int position) {
        view = LayoutInflater.from(context).inflate(R.layout.single_list_row, parent, false);

        callTypeIcon = view.findViewById(R.id.call_icon);
        nameView = view.findViewById(R.id.contact_name);
        numberView = view.findViewById(R.id.contact_number);
        timeView = view.findViewById(R.id.DateAndTime);
        durationView = view.findViewById(R.id.Duration);
        info = view.findViewById(R.id.info);
        calls = mp.get(key);
    }

    // changing the format of time into hh:mm:ss
    private String formatDuration(int totalSeconds) {
        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;

        StringBuilder sb = new StringBuilder();
        if (hours > 0) sb.append(hours).append(" hr ");
        if (minutes > 0) sb.append(minutes).append(" min ");
        if (seconds > 0 || sb.length() == 0) sb.append(seconds).append(" sec");

        return sb.toString().trim();
    }

    // type casting to long
    private long safeParseLong(String s) {
        try {
            return Long.parseLong(s);
        } catch (Exception e) {
            return 0L;
        }
    }


    // type casting to int
    private int safeParseInt(String s) {
        try {
            return Integer.parseInt(s);
        } catch (Exception e) {
            return 0;
        }
    }
}
