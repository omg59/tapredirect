package xyz.macq.tapredirect;
import android.app.Activity; import android.os.Bundle; import android.content.Intent;
public class RedirectActivity extends Activity {
 @Override public void onCreate(Bundle b){super.onCreate(b); String action=getIntent().getAction(); if(Intent.ACTION_VOICE_COMMAND.equals(action)||Intent.ACTION_ASSIST.equals(action)){getSharedPreferences(MainActivity.PREF,0).edit().putString("last",action).apply(); if(!MainActivity.launch(this))startActivity(new Intent(this,MainActivity.class));} finish();}
}