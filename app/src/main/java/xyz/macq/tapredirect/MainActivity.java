package xyz.macq.tapredirect;

import android.app.*;
import android.os.*;
import android.content.*;
import android.content.pm.*;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
    static final String PREF = "settings", KEY = "target";
    private int bg, surface, ink, muted, accent;
    private TextView target, detail, last, voiceStatus;
    private ImageView appIcon;
    private Button test;

    static boolean launch(Activity a) {
        String p = a.getSharedPreferences(PREF, 0).getString(KEY, "");
        if (p.isEmpty() || p.equals(a.getPackageName())) return false;
        try {
            Intent i = a.getPackageManager().getLaunchIntentForPackage(p);
            if (i == null) return false;
            a.startActivity(i);
            return true;
        } catch (RuntimeException e) { return false; }
    }

    @Override protected void attachBaseContext(Context base) {
        if (Build.VERSION.SDK_INT < 33) {
            String lang=base.getSharedPreferences(PREF,0).getString("language","");
            if (!lang.isEmpty()) {
                Configuration c=new Configuration(base.getResources().getConfiguration());
                c.setLocale(Locale.forLanguageTag(lang));
                base=base.createConfigurationContext(c);
            }
        }
        super.attachBaseContext(base);
    }
    private void chooseLanguage(){
        String[] tags={"","en","fr"};
        String current;
        if(Build.VERSION.SDK_INT>=33){
            android.app.LocaleManager lm=getSystemService(android.app.LocaleManager.class);
            LocaleList locales=lm.getApplicationLocales();
            current=locales.isEmpty()?"":locales.get(0).getLanguage();
        }else current=getSharedPreferences(PREF,0).getString("language","");
        int selected=Arrays.asList(tags).indexOf(current);
        new AlertDialog.Builder(this).setTitle(R.string.language)
            .setSingleChoiceItems(new String[]{getString(R.string.system_language),"English","Français"},selected,(d,n)->{
                d.dismiss();
                if(Build.VERSION.SDK_INT>=33){
                    getSystemService(android.app.LocaleManager.class).setApplicationLocales(LocaleList.forLanguageTags(tags[n]));
                }else{
                    getSharedPreferences(PREF,0).edit().putString("language",tags[n]).apply();
                    recreate();
                }
            }).setNegativeButton(R.string.cancel,null).show();
    }
    private int dp(int n) { return Math.round(n * getResources().getDisplayMetrics().density); }
    private GradientDrawable rounded(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color); d.setCornerRadius(dp(radius)); return d;
    }
    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }
    private LinearLayout column() {
        LinearLayout l = new LinearLayout(this); l.setOrientation(LinearLayout.VERTICAL); return l;
    }
    private void add(LinearLayout parent, View child, int top) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = dp(top); parent.addView(child, p);
    }
    private LinearLayout panel() {
        LinearLayout l = column(); l.setPadding(dp(20),dp(20),dp(20),dp(20));
        l.setBackground(rounded(surface, 22)); return l;
    }
    private Button button(String label, boolean primary, View.OnClickListener action) {
        Button b = new Button(this); b.setText(label); b.setAllCaps(false);
        b.setTextSize(15); b.setTextColor(primary ? Color.WHITE : ink);
        b.setBackground(new android.graphics.drawable.RippleDrawable(
            android.content.res.ColorStateList.valueOf(0x337F8FAF),
            rounded(primary ? accent : bg, 14), null));
        b.setMinHeight(dp(52)); b.setMinimumHeight(dp(52));
        b.setPadding(dp(12),dp(10),dp(12),dp(10)); b.setOnClickListener(action); return b;
    }

    @Override public void onCreate(Bundle state) {
        boolean dark = (getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK)
                == Configuration.UI_MODE_NIGHT_YES;
        setTheme(dark ? android.R.style.Theme_Material_NoActionBar : android.R.style.Theme_Material_Light_NoActionBar);
        super.onCreate(state);
        bg = Color.parseColor(dark ? "#101525" : "#F0F3FA");
        surface = Color.parseColor(dark ? "#20283B" : "#FFFFFF");
        ink = Color.parseColor(dark ? "#F2F5FF" : "#17213A");
        muted = Color.parseColor(dark ? "#B4C0D8" : "#52617A");
        accent = Color.parseColor("#4054C7");
        Window w = getWindow();
        w.setStatusBarColor(Color.TRANSPARENT); w.setNavigationBarColor(Color.TRANSPARENT);
        w.getDecorView().setSystemUiVisibility(dark ? 0 : View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
        ScrollView scroll = new ScrollView(this); scroll.setFillViewport(true); scroll.setBackgroundColor(bg);
        LinearLayout root = column(); root.setPadding(dp(20),dp(20),dp(20),dp(24));
        scroll.addView(root); scroll.setOnApplyWindowInsetsListener((v,i)->{
            v.setPadding(i.getSystemWindowInsetLeft(),i.getSystemWindowInsetTop(),
                i.getSystemWindowInsetRight(),i.getSystemWindowInsetBottom()); return i.consumeSystemWindowInsets();
        });
        add(root,text("TAPREDIRECT   /   1.2",13,muted,true),0);
        add(root,button(getString(R.string.language),false,v->chooseLanguage()),8);
        add(root,text(getString(R.string.headline),32,ink,true),14);
        add(root,text(getString(R.string.tagline),16,muted,false),6);
        LinearLayout card = panel(); add(root,card,24);
        add(card,text(getString(R.string.target),12,muted,true),0);
        LinearLayout row = new LinearLayout(this); row.setGravity(Gravity.CENTER_VERTICAL);
        appIcon = new ImageView(this); appIcon.setContentDescription(null);
        row.addView(appIcon,new LinearLayout.LayoutParams(dp(54),dp(54)));
        LinearLayout labels = column(); LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0,-2,1); lp.leftMargin=dp(14); row.addView(labels,lp);
        target=text("",23,ink,true); detail=text("",13,muted,false); add(labels,target,0); add(labels,detail,4); add(card,row,16);
        add(card,button(getString(R.string.choose),true,v->choose()),20);
        test=button(getString(R.string.test),false,v->{if(!launch(this)) Toast.makeText(this,getString(R.string.unavailable),Toast.LENGTH_SHORT).show();}); add(card,test,10);
        LinearLayout setup=panel(); add(root,setup,16);
        add(setup,text(getString(R.string.setup),20,ink,true),0);
        add(setup,text(getString(R.string.steps),15,muted,false),12);
        add(setup,button(getString(R.string.defaults),false,v->{try{startActivity(new Intent(android.provider.Settings.ACTION_MANAGE_DEFAULT_APPS_SETTINGS));}catch(RuntimeException e){Toast.makeText(this,getString(R.string.settings_error),Toast.LENGTH_SHORT).show();}}),16);
        add(setup,button(getString(R.string.configure),true,v->{
            try { startActivity(new Intent(Intent.ACTION_VOICE_COMMAND).addCategory(Intent.CATEGORY_DEFAULT)); }
            catch (RuntimeException e) { Toast.makeText(this,getString(R.string.no_handler),Toast.LENGTH_SHORT).show(); }
        }),10);
        add(setup,button(getString(R.string.diagnostics),false,v->voiceDiagnostics()),10);
        voiceStatus=text("",14,muted,true); add(setup,voiceStatus,12);
        add(setup,button(getString(R.string.missing),false,v->new AlertDialog.Builder(this)
            .setTitle(getString(R.string.troubleshoot))
            .setMessage(getString(R.string.reset_help))
            .setPositiveButton(getString(R.string.understood),null)
            .setNeutralButton(getString(R.string.open_settings),(d,n)->{
                try { startActivity(new Intent(android.provider.Settings.ACTION_APPLICATION_SETTINGS)); }
                catch(RuntimeException e){Toast.makeText(this,getString(R.string.settings_error),Toast.LENGTH_SHORT).show();}
            }).show()),10);
        LinearLayout diag=panel(); add(root,diag,16);
        add(diag,text(getString(R.string.last),18,ink,true),0);
        last=text("",14,muted,false); last.setTextIsSelectable(true); add(diag,last,10);
        add(diag,button(getString(R.string.clear),false,v->{getSharedPreferences(PREF,0).edit().remove("last").apply();refresh();}),12);
        add(root,text(getString(R.string.privacy),13,muted,false),22);
        add(root,text(getString(R.string.about),13,muted,false),8);
        setContentView(scroll); scroll.requestApplyInsets(); refresh();
    }
    @Override protected void onResume(){super.onResume(); if(target!=null) refresh();}
    private void refresh(){
        String p=getSharedPreferences(PREF,0).getString(KEY,"");
        String label=getString(R.string.not_configured); boolean available=false;
        appIcon.setImageResource(android.R.drawable.ic_menu_preferences);
        if(!p.isEmpty()){
            try{ApplicationInfo a=getPackageManager().getApplicationInfo(p,0);
                label=getPackageManager().getApplicationLabel(a).toString();
                appIcon.setImageDrawable(getPackageManager().getApplicationIcon(a));
                available=getPackageManager().getLaunchIntentForPackage(p)!=null;
            }catch(PackageManager.NameNotFoundException e){label=getString(R.string.unavailable);}
        }
        target.setText(label); detail.setText(available?p:getString(R.string.choose_installed));
        test.setEnabled(available); test.setAlpha(available?1f:0.5f);
        String action=getSharedPreferences(PREF,0).getString("last","");
        last.setText(action.isEmpty()?getString(R.string.no_command):action);
        ResolveInfo resolved=getPackageManager().resolveActivity(new Intent(Intent.ACTION_VOICE_COMMAND).addCategory(Intent.CATEGORY_DEFAULT),PackageManager.MATCH_DEFAULT_ONLY);
        if(resolved==null || resolved.activityInfo==null) voiceStatus.setText(getString(R.string.status_none));
        else if(getPackageName().equals(resolved.activityInfo.packageName)) voiceStatus.setText(getString(R.string.status_ours));
        else if("android".equals(resolved.activityInfo.packageName)) voiceStatus.setText(getString(R.string.status_choice));
        else voiceStatus.setText(getString(R.string.status_other)+resolved.loadLabel(getPackageManager()));
    }
    private void voiceDiagnostics(){
        Intent intent=new Intent(Intent.ACTION_VOICE_COMMAND).addCategory(Intent.CATEGORY_DEFAULT);
        PackageManager pm=getPackageManager();
        List<ResolveInfo> handlers=pm.queryIntentActivities(intent,PackageManager.MATCH_DEFAULT_ONLY);
        ResolveInfo resolved=pm.resolveActivity(intent,PackageManager.MATCH_DEFAULT_ONLY);
        StringBuilder report=new StringBuilder("Android API "+Build.VERSION.SDK_INT+"\n");
        report.append(getString(R.string.resolution));
        if(resolved==null || resolved.activityInfo==null) report.append(getString(R.string.none));
        else report.append(resolved.activityInfo.packageName).append("/").append(resolved.activityInfo.name);
        report.append(getString(R.string.visible)).append(handlers.size());
        for(ResolveInfo ri:handlers){
            report.append("\n\n").append(ri.loadLabel(pm)).append("\n")
                .append(ri.activityInfo.packageName).append("/").append(ri.activityInfo.name)
                .append(getString(R.string.priority)).append(ri.priority)
                .append(getString(R.string.order)).append(ri.preferredOrder)
                .append(" · match : 0x").append(Integer.toHexString(ri.match));
        }
        String message=report.toString();
        new AlertDialog.Builder(this).setTitle(getString(R.string.voice_title)).setMessage(message)
            .setPositiveButton(getString(R.string.close),null).setNeutralButton(getString(R.string.copy),(d,w)->{
                android.content.ClipboardManager clipboard=(android.content.ClipboardManager)getSystemService(CLIPBOARD_SERVICE);
                if(clipboard!=null)clipboard.setPrimaryClip(ClipData.newPlainText("TapRedirect diagnostic",message));
            }).show();
    }
    private void choose(){
        Intent q=new Intent(Intent.ACTION_MAIN); q.addCategory(Intent.CATEGORY_LAUNCHER);
        List<ResolveInfo> list=getPackageManager().queryIntentActivities(q,0);
        list.sort(new ResolveInfo.DisplayNameComparator(getPackageManager()));
        ArrayList<ResolveInfo> apps=new ArrayList<>(); HashSet<String> seen=new HashSet<>();
        for(ResolveInfo a:list){String p=a.activityInfo.packageName;if(!p.equals(getPackageName())&&seen.add(p))apps.add(a);}
        LinearLayout body=column(); body.setPadding(dp(16),dp(8),dp(16),0);
        EditText search=new EditText(this);search.setSingleLine(true);search.setHint(getString(R.string.search));body.addView(search);
        ListView results=new ListView(this); body.addView(results,new LinearLayout.LayoutParams(-1,dp(360)));
        ArrayList<ResolveInfo> filtered=new ArrayList<>(apps);
        BaseAdapter adapter=new BaseAdapter(){
            public int getCount(){return filtered.size();}
            public Object getItem(int i){return filtered.get(i);}
            public long getItemId(int i){return i;}
            public View getView(int i, View old, ViewGroup parent){
                ResolveInfo a=filtered.get(i);LinearLayout row=new LinearLayout(MainActivity.this);
                row.setGravity(Gravity.CENTER_VERTICAL);row.setPadding(dp(8),dp(8),dp(8),dp(8));
                ImageView icon=new ImageView(MainActivity.this);icon.setImageDrawable(a.loadIcon(getPackageManager()));row.addView(icon,new LinearLayout.LayoutParams(dp(36),dp(36)));
                TextView name=text(a.loadLabel(getPackageManager()).toString(),16,ink,false);
                LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,-2,1);p.leftMargin=dp(12);row.addView(name,p);return row;
            }
        };
        results.setAdapter(adapter);
        search.addTextChangedListener(new android.text.TextWatcher(){
            public void beforeTextChanged(CharSequence s,int start,int count,int after){}
            public void onTextChanged(CharSequence s,int start,int before,int count){
                String term=s.toString().toLowerCase(Locale.ROOT);filtered.clear();
                for(ResolveInfo a:apps)if(a.loadLabel(getPackageManager()).toString().toLowerCase(Locale.ROOT).contains(term)||a.activityInfo.packageName.toLowerCase(Locale.ROOT).contains(term))filtered.add(a);
                adapter.notifyDataSetChanged();
            }
            public void afterTextChanged(android.text.Editable e){}
        });
        AlertDialog dialog=new AlertDialog.Builder(this).setTitle(getString(R.string.target_title)).setView(body)
            .setNegativeButton(getString(R.string.cancel),null).setNeutralButton(getString(R.string.remove),(d,n)->{getSharedPreferences(PREF,0).edit().remove(KEY).apply();refresh();}).create();
        results.setOnItemClickListener((p,v,i,id)->{getSharedPreferences(PREF,0).edit().putString(KEY,filtered.get(i).activityInfo.packageName).apply();refresh();dialog.dismiss();});
        dialog.show();
    }
}
