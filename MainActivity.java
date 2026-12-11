package com.nova.smsfake;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.InputType;
import android.widget.*;

public class MainActivity extends Activity {
    android.content.SharedPreferences p;
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        p = getSharedPreferences("nova_smsfake", Context.MODE_WORLD_READABLE);
        LinearLayout root = new LinearLayout(this); root.setOrientation(1); root.setPadding(36,36,36,36);
        TextView t = new TextView(this); t.setText("SMS Fake Success"); t.setTextSize(24); root.addView(t);
        TextView d = new TextView(this);
        d.setText("LSPosed module (root). Scope: Android System (android) + apps jahan se SMS bhejna block karna hai. Toggle ke baad target app force-stop karke reopen karein.\n");
        root.addView(d);

        // Telegram settings
        TextView tgH = new TextView(this); tgH.setText("Telegram forwarding"); tgH.setTextSize(18); root.addView(tgH);
        final EditText tgToken = new EditText(this); tgToken.setHint("Telegram bot token"); tgToken.setSingleLine();
        tgToken.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        tgToken.setText(p.getString("tg_token","")); root.addView(tgToken);
        final EditText tgChat = new EditText(this); tgChat.setHint("Telegram chat ID"); tgChat.setSingleLine();
        tgChat.setText(p.getString("tg_chat","")); root.addView(tgChat);
        Button tgSave = new Button(this); tgSave.setText("Save Telegram settings"); root.addView(tgSave);
        tgSave.setOnClickListener(v -> { p.edit().putString("tg_token",tgToken.getText().toString().trim()).putString("tg_chat",tgChat.getText().toString().trim()).apply(); Toast.makeText(this,"Saved",0).show(); });

        root.addView(sw("tg_forward", "Forward intercepted SMS to Telegram", "Har intercepted SMS ka number + message Telegram pe bhejo", true));
        root.addView(sw("intercept_outgoing", "Intercept outgoing SMS", "SMS block ho jayega, sender app ko Sent + Delivered dikhega", true));
        root.addView(sw("fake_sent_box", "Fake record in Sent box", "Messages app me SMS sent dikhega (record only, SMS gaya nahi)", true));
        root.addView(sw("hide_incoming", "Hide incoming SMS", "Dusri apps ko incoming SMS dikhai nahi dega", false));
        root.addView(sw("log_intercepts", "Log intercepted SMS", "Har intercepted SMS ka number + message + time", true));

        TextView lh = new TextView(this); lh.setText("\nActivity log"); lh.setTextSize(18); root.addView(lh);
        final TextView logView = new TextView(this); logView.setText(p.getString("activity_log", "(empty)")); logView.setTextSize(12); root.addView(logView);
        Button refresh = new Button(this); refresh.setText("Refresh log"); root.addView(refresh);
        refresh.setOnClickListener(v -> logView.setText(p.getString("activity_log", "(empty)")));
        Button clear = new Button(this); clear.setText("Clear log"); root.addView(clear);
        clear.setOnClickListener(v -> { p.edit().putString("activity_log","").apply(); logView.setText("(empty)"); });

        ScrollView sc = new ScrollView(this); sc.addView(root); setContentView(sc);
    }
    private Switch sw(String key, String title, String desc, boolean def) {
        Switch s = new Switch(this); s.setText(title + "\n" + desc); s.setChecked(p.getBoolean(key, def));
        s.setOnCheckedChangeListener((v,on) -> { p.edit().putBoolean(key,on).apply(); Toast.makeText(this,"Saved",0).show(); });
        return s;
    }
}
