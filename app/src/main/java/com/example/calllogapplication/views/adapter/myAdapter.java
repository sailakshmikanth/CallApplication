package com.example.calllogapplication.views.adapter;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.example.calllogapplication.Data.StoreMap;
import com.example.calllogapplication.R;
import com.example.calllogapplication.Data.callView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

public class myAdapter extends BaseAdapter {

    private Context context;
    private HashMap<String, List<callView>> mp;
    private List<String> contactKeys;
    private HashSet<String> selectedKeys;
    View view;
    ImageView callTypeIcon;
    TextView nameView,numberView,timeView,durationView;
    List<callView> calls;
    String contactKey;
    ImageView info;



    public myAdapter(Context context, HashMap<String,List<callView>> mpp) {
        this.context = context;
        this.mp = (mpp != null) ? mpp : new HashMap<>();
        Log.d("asl","inside myadapter");
        initialize(); // initializing all keys from map and sorting map
    }

    @Override
    public int getCount() {

        Log.d("asl","inside getcount = "+contactKeys.size());
        return contactKeys.size();
    }

    @Override
    public Object getItem(int position) {

        Log.d("asl","inside getitem");
        return mp.get(contactKeys.get(position));
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    // initializing all keys from map and sorting map
    private void initialize() {
        this.contactKeys = new ArrayList<>(this.mp.keySet());
        selectedKeys = new HashSet<>();
        sort(); // sorting map according to date and time
    }

    // Sort map by for each contact key by latest call date
    public void sort(){

        Collections.sort(this.contactKeys, (key1, key2) -> {
            long date1 = getLatestCallDate(mp.get(key1));
            long date2 = getLatestCallDate(mp.get(key2));
            return Long.compare(date2, date1);
        });
        notifyDataSetChanged();
    }

    // getting date for latest call of a particular user
    private long getLatestCallDate(List<callView> calls) {
        long maxDate = 0;
        if (calls != null) {
            for (callView c : calls)
            {
                long date = safeParseLong(c.getDate());
                if (date > maxDate) maxDate = date;
            }
        }
        return maxDate;
    }

    // return the number at that particular position
    public String getKey(int position) {
        return contactKeys.get(position);
    }

    // checking the key is in selected key list or not
    public void toggleSelection(int position) {
        String key = contactKeys.get(position);
        if (selectedKeys.contains(key)) {
            selectedKeys.remove(key);
        } else {
            selectedKeys.add(key);
        }
        notifyDataSetChanged();
    }

    // checking any key is selected or not
    public boolean isInSelectionMode() { return !selectedKeys.isEmpty(); }

    // deleting all highlighted/selected keys
    public void deleteSelected() {
        for (String key : selectedKeys) {
            mp.remove(key);
        }
        contactKeys = new ArrayList<>(mp.keySet()); // refresh keys
        contactKeys = new ArrayList<>(mp.keySet());
        Collections.sort(contactKeys, (key1, key2) -> {
            long date1 = getLatestCallDate(mp.get(key1));
            long date2 = getLatestCallDate(mp.get(key2));
            return Long.compare(date2, date1);
        });
        StoreMap.setData(mp); // saving data in store map class
        selectedKeys.clear();
        notifyDataSetChanged(); // recalls getCount(), getItem(), and getView() by informing data changed
    }



    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {

        Log.d("asl","inside getview");
        initializeAllViews(parent,position); // initialising all views
        filling_each_list_view(position); // filling details in each list view

        if (selectedKeys.contains(contactKey)) { // if any key is long pressed change color
            view.setBackgroundColor(ContextCompat.getColor(context, R.color.teal_200)); // or any highlight color
        }

        return view;
    }

    // filling details in each list view
    private void filling_each_list_view(int position) {

        Log.d("asl","inside filling_each_list_view");
        if (calls != null && !calls.isEmpty()) {
            Log.d("asl","inside filling_each_list_view if");
            callView call = calls.get(0); // latest call

            setIconForList(call.getType()); // Set call type text and icon
            setNameForList(call.getName());  // Set name
            setNumberForList(call.getNumber()); // Set number
            setTimeForList(call.getDate());   // Set date and time
            setDurationForList(call.getDuration());  // Set duration


            info.setOnClickListener(v->{
               callingContactApp(position); // contact app is another app by using intent we are calling a activity
            });
        }
    }

    // contact app is another app by using intent we are calling a activity
    private void callingContactApp(int position) {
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

        contactKey = contactKeys.get(position);
        calls = mp.get(contactKey);
    }

    private long safeParseLong(String s) {
        try {
            return Long.parseLong(s);
        } catch (Exception e) {
            return 0L;
        }
    }

    private int safeParseInt(String s) {
        try {
            return Integer.parseInt(s);
        } catch (Exception e) {
            return 0;
        }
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
}
