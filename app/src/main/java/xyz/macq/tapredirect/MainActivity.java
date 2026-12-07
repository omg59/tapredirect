package xyz.macq.tapredirect;
import android.app.*; import android.os.*; import android.content.*; import android.content.pm.*; import android.widget.*; import android.view.*; import java.util.*;
public class MainActivity extends Activity {
 static final String PREF="settings", KEY="target";
 static boolean launch(Activity a) {
  String p=a.getSharedPreferences(PREF,0).getString(KEY,"");
  if(p.isEmpty()) return false;
  Intent i=a.getPackageManager().getLaunchIntentForPackage(p);
  if(i==null) return false;
  try { a.startActivity(i); return true; } catch(RuntimeException e){return false;}
 }
 @Override public void onCreate(Bundle b){super.onCreate(b);
 LinearLayout root=new LinearLayout(this); root.setOrientation(1); int pad=(int)(24*getResources().getDisplayMetrics().density); root.setPadding(pad,pad*2,pad,pad); root.setFitsSystemWindows(true);
 TextView title=new TextView(this); title.setText("TapRedirect"); title.setTextSize(30); root.addView(title);
 TextView info=new TextView(this); info.setText("Choisis l’application à ouvrir avec la commande vocale de tes écouteurs.\n\n"); root.addView(info);
 TextView current=new TextView(this); root.addView(current);
 Runnable refresh=()->{String p=getSharedPreferences(PREF,0).getString(KEY,""); String label=p; try{label=getPackageManager().getApplicationLabel(getPackageManager().getApplicationInfo(p,0)).toString();}catch(Exception ignored){} current.setText("Application : "+(p.isEmpty()?"aucune":label));}; refresh.run();
 Button choose=new Button(this); choose.setText("Choisir une application"); root.addView(choose);
 choose.setOnClickListener(v->{Intent q=new Intent(Intent.ACTION_MAIN); q.addCategory(Intent.CATEGORY_LAUNCHER); List<ResolveInfo> list=getPackageManager().queryIntentActivities(q,0); list.sort(new ResolveInfo.DisplayNameComparator(getPackageManager())); ArrayList<String> names=new ArrayList<>(), packages=new ArrayList<>(); for(ResolveInfo r:list){String p=r.activityInfo.packageName; if(p.equals(getPackageName())||packages.contains(p))continue; packages.add(p); names.add(r.loadLabel(getPackageManager()).toString());} new AlertDialog.Builder(this).setTitle("Application cible").setItems(names.toArray(new String[0]),(d,n)->{getSharedPreferences(PREF,0).edit().putString(KEY,packages.get(n)).apply();refresh.run();}).setNegativeButton("Annuler",null).show();});
 Button test=new Button(this);test.setText("Tester le lancement");root.addView(test);test.setOnClickListener(v->{if(!launch(this))Toast.makeText(this,"Choisis une application disponible",Toast.LENGTH_LONG).show();});
 Button settings=new Button(this);settings.setText("Paramètres des applications par défaut");root.addView(settings);settings.setOnClickListener(v->{try{startActivity(new Intent(android.provider.Settings.ACTION_MANAGE_DEFAULT_APPS_SETTINGS));}catch(Exception e){startActivity(new Intent(android.provider.Settings.ACTION_SETTINGS));}});
 TextView help=new TextView(this);help.setText("\nDouble tape sur ton écouteur, puis sélectionne TapRedirect et Toujours si Android le propose.\n\nDernière commande reçue : "+getSharedPreferences(PREF,0).getString("last","aucune"));root.addView(help);
 ScrollView scroll=new ScrollView(this);scroll.addView(root);setContentView(scroll);
 }
}