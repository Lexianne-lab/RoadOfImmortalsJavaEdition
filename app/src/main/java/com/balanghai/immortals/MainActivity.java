package com.balanghai.immortals;
import android.app.*;
import android.content.*;
import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.os.*;
import android.view.*;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class MainActivity extends Activity {
  static final String[] ROLES={"EXP","Jungle","Mid","Gold","Roam"}, RAR={"Base","R","SR","SSR"};
  static final int[] COL={0xFF4B5563,0xFF2563EB,0xFF8A00C4,0xFFB8860B}, OPP={82,86,88,90,94,96,98};
  static final String[] OPPN={"Urian Vanguards (82)","UP Maroons (86)","UST Teletigers (88)","ADMU Loyola (90)","NU Bulldogs (94)","DLSU Viridis (96)","Blacklist Intl (98)"};
  static final String[] IGNS={"Shadow","Vortex","Kael","Zephyr","Nova","Echo","Phantom","Aegis","Valkyrie","Athena","Luna","Freya","Raven","Talon","Zenith"};
  static final String[] TEAMS={"UST Teletigers","UP Maroons","ADMU Loyola","DLSU Viridis","NU Bulldogs","FEU Tamaraws","UE Warriors","Adamson Falcons","Blacklist Intl","ECHO","AP Bren","ONIC PH","RSG PH"};
  static final String M="Balanghai Esports", W="Balanghai Empress";
  static final String[][] STARS={{"Reizuu","Gold",M},{"Kaldryx.","EXP",M},{"Niiicxzz","Mid",M},{"Truk","Roam",M},{"METANOIA","Jungle",M},{"Akashii","EXP",M},
    {"RIESHA","Roam",W},{"REESEIIY.","Gold",W},{"VYXÉN.","Jungle",W},{"ZHILIAN IX.","EXP",W},{"SAIZA.","Mid",W},{"KYUUU.","Gold",W}};
  static final String[] GOOD={"First blood secured","Turtle taken","Lord push breaks their base"}, BAD={"Gank punishes your lane","Turtle lost","Lord push hits your base"};
  static final String[] MID={"scout","play","win","big","giant","bal","emp"};
  static final String[] MT={"Daily: scout once","Daily: play 1 scrim series","Daily: win 2 scrim series","Daily: beat DLSU or Blacklist","Giant Slayer: beat Blacklist in a Bo5","Balanghai Pride: SR+ Esports five, right roles","Empress Reign: SR+ Empress five, right roles"};
  static final int[] MG={1,1,2,1,1,1,1}, MP={500,500,400,500,3000,5000,5000};

  static class Card { String n,r,t; int ovr,rar,stars,slot=-1;
    Card(String n,String r,String t,int ovr,int rar){this.n=n;this.r=r;this.t=t;this.ovr=ovr;this.rar=rar;} }

  final List<Card> cards=new ArrayList<>(), last=new ArrayList<>();
  final Random rng=new Random();
  SharedPreferences p; int gems,pity; boolean busy;
  LinearLayout body; TextView header,log;

  @Override protected void onCreate(Bundle b){
    super.onCreate(b); p=getSharedPreferences("roi",0); load();
    LinearLayout root=new LinearLayout(this), nav=new LinearLayout(this);
    root.setOrientation(1); root.setBackgroundColor(0xFF07080D);
    header=new TextView(this); header.setTextSize(18); header.setTextColor(Color.WHITE); header.setPadding(32,32,32,24); root.addView(header);
    ScrollView sv=new ScrollView(this); body=new LinearLayout(this); body.setOrientation(1); body.setPadding(24,8,24,24); sv.addView(body);
    root.addView(sv,new LinearLayout.LayoutParams(-1,0,1));
    String[] tabs={"Scout","Roster","Arena","Missions"};
    for(int i=0;i<4;i++){int k=i; btn(nav,tabs[i],()->show(k)).setLayoutParams(new LinearLayout.LayoutParams(0,-2,1));}
    root.addView(nav); setContentView(root);
    if(cards.isEmpty()) new AlertDialog.Builder(this).setTitle("Choose your starting roster").setCancelable(false)
      .setPositiveButton(M,(d,i)->start(0)).setNegativeButton(W,(d,i)->start(6)).show();
    else show(0);
  }
  void start(int from){
    for(int i=0;i<6;i++){String[] s=STARS[from+i]; Card c=new Card(s[0],s[1],s[2],80,0); if(i<5)c.slot=Arrays.asList(ROLES).indexOf(s[1]); cards.add(c);}
    save(); show(0);
  }
  void load(){
    gems=p.getInt("gems",6000); pity=p.getInt("pity",0);
    for(String line:p.getString("cards","").split("\n")){String[] a=line.split("\\|"); if(a.length<7)continue;
      Card c=new Card(a[0],a[1],a[2],Integer.parseInt(a[3]),Integer.parseInt(a[4])); c.stars=Integer.parseInt(a[5]); c.slot=Integer.parseInt(a[6]); cards.add(c);}
  }
  void save(){
    StringBuilder s=new StringBuilder();
    for(Card c:cards)s.append(c.n+"|"+c.r+"|"+c.t+"|"+c.ovr+"|"+c.rar+"|"+c.stars+"|"+c.slot+"\n");
    p.edit().putString("cards",s.toString()).putInt("gems",gems).putInt("pity",pity).apply();
  }
  void roll(){
    String d=new SimpleDateFormat("yyyyMMdd",Locale.US).format(new Date());
    if(d.equals(p.getString("day","")))return;
    SharedPreferences.Editor e=p.edit().putString("day",d);
    for(int i=0;i<4;i++)e.remove("m_"+MID[i]).remove("c_"+MID[i]);
    e.apply(); gems+=500; save(); toast("Daily login +500 💎");
  }
  void inc(String k){p.edit().putInt("m_"+k,p.getInt("m_"+k,0)+1).apply();}
  void toast(String m){Toast.makeText(this,m,Toast.LENGTH_SHORT).show();}
  String pick(String[] a){return a[rng.nextInt(a.length)];}
  Button btn(ViewGroup g,String t,Runnable r){Button b=new Button(this); b.setText(t); b.setAllCaps(false); b.setOnClickListener(v->r.run()); g.addView(b); return b;}
  TextView text(String t,int size,int color){TextView v=new TextView(this); v.setText(t); v.setTextSize(size); v.setTextColor(color); body.addView(v,new LinearLayout.LayoutParams(-1,-2)); return v;}
  Spinner spin(String... items){Spinner s=new Spinner(this); s.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,items)); body.addView(s); return s;}
  void card(Card c,String prefix,Runnable tap){
    TextView v=text(prefix+c.ovr+"  "+c.n+(c.stars>0?" ★"+c.stars:"")+"\n"+RAR[c.rar]+" · "+c.r+" · "+c.t,15,Color.WHITE);
    GradientDrawable g=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{COL[c.rar],0xFF11131C}); g.setCornerRadius(28);
    v.setBackground(g); v.setPadding(32,24,32,24); ((LinearLayout.LayoutParams)v.getLayoutParams()).setMargins(0,8,0,8);
    if(tap!=null)v.setOnClickListener(x->tap.run());
  }
  int power(){
    int sum=0,n=0,top=0; Map<String,Integer> m=new HashMap<>();
    for(Card c:cards)if(c.slot>=0){n++; sum+=c.ovr-(c.r.equals(ROLES[c.slot])?0:5); int k=m.merge(c.t,1,Integer::sum); top=Math.max(top,k);}
    return n<5?0:Math.round(sum/5f)+(top==5?4:top>=3?2:0);
  }
  boolean allFive(String team){int n=0; for(Card c:cards)if(c.slot>=0&&c.rar>=2&&c.t.equals(team)&&c.r.equals(ROLES[c.slot]))n++; return n==5;}
  void head(){header.setText("💎 "+gems+"      Team OVR "+power());}

  void show(int tab){
    body.removeAllViews(); roll();
    if(tab==0){
      text("Guaranteed SSR within "+(50-pity)+" pulls",14,Color.LTGRAY);
      btn(body,"1x Scout · 💎300",()->pull(1)); btn(body,"10x Scout · 💎3000",()->pull(10));
      for(Card c:last)card(c,"",null);
    }else if(tab==1){
      for(int i=0;i<5;i++){Card found=null; for(Card c:cards)if(c.slot==i)found=c;
        if(found==null)text(ROLES[i]+": empty",15,Color.GRAY); else{Card c=found; card(c,ROLES[i]+":  ",()->manage(c));}}
      text("Reserves (tap a player to manage)",14,Color.LTGRAY);
      List<Card> r=new ArrayList<>(cards); r.sort((a,b)->b.ovr-a.ovr);
      for(Card c:r)if(c.slot<0)card(c,"",()->manage(c));
    }else if(tab==2){
      Spinner o=spin(OPPN), b=spin("Best of 1","Best of 3","Best of 5"), st=spin("Balanced","Early aggression","Objective control","Late game"); b.setSelection(1);
      btn(body,"Play scrim",()->play(o.getSelectedItemPosition(),1+2*b.getSelectedItemPosition(),st.getSelectedItemPosition()));
      btn(body,"Enter Collegiate Cup · 💎500",this::cup);
      log=text("",15,Color.LTGRAY);
    }else for(int i=0;i<MID.length;i++){
      int k=i; boolean done=p.getBoolean("c_"+MID[i],false);
      int cur=i==5?(allFive(M)?1:0):i==6?(allFive(W)?1:0):p.getInt("m_"+MID[i],0);
      btn(body,MT[i]+"\n"+(done?"Claimed":cur>=MG[i]?"Claim 💎"+MP[i]:cur+"/"+MG[i]),()->{p.edit().putBoolean("c_"+MID[k],true).apply(); gems+=MP[k]; save(); show(3);}).setEnabled(!done&&cur>=MG[i]);
    }
    head();
  }
  void pull(int n){
    int cost=n==10?3000:300; if(gems<cost){toast("Not enough diamonds");return;}
    gems-=cost; last.clear(); List<Card> hits=new ArrayList<>();
    for(int i=0;i<n;i++){
      boolean sure=n==10&&i==9; int x=rng.nextInt(100);
      int rar=sure?2+rng.nextInt(2):x<1?3:x<15?2:x<50?1:0;
      if(++pity>=50)rar=3; if(rar==3)pity=0;
      String[] s=sure||rng.nextInt(4)==0?STARS[rng.nextInt(STARS.length)]:new String[]{pick(IGNS),pick(ROLES),pick(TEAMS)};
      Card c=add(new Card(s[0],s[1],s[2],80+rar*5+rng.nextInt(5),rar)); last.add(c); if(rar==3)hits.add(c);
    }
    inc("scout"); save(); show(0); ssr(hits);
  }
  Card add(Card c){
    for(Card o:cards)if(o.n.equals(c.n)&&o.r.equals(c.r)&&o.t.equals(c.t)&&o.stars<5){o.ovr=Math.max(o.ovr,c.ovr)+1; o.rar=Math.max(o.rar,c.rar); o.stars++; return o;}
    cards.add(c); return c;
  }
  void manage(Card c){
    int val=c.rar==3?1500:c.rar==2?500:c.ovr>=85?30:15;
    String[] o={"Play EXP","Play Jungle","Play Mid","Play Gold","Play Roam","Bench","Sell for 💎"+val};
    new AlertDialog.Builder(this).setTitle(c.n).setItems(o,(d,i)->{
      if(i<5){for(Card x:cards)if(x.slot==i)x.slot=-1; c.slot=i;}
      else if(i==5)c.slot=-1;
      else if(c.slot<0){cards.remove(c); last.remove(c); gems+=val;}
      else toast("Bench the player first");
      save(); show(1);
    }).show();
  }
  void play(int o,int bo,int st){
    if(busy)return; int me=power(); if(me==0){toast("Fill all five roles first");return;}
    int opp=OPP[o],w=0,l=0; int[][] S={{0,0,0},{5,0,-4},{-4,5,0},{0,-4,5}}; List<String> out=new ArrayList<>();
    while(w<=bo/2&&l<=bo/2){
      int won=0;
      for(int i=0;i<3;i++){boolean good=me+S[st][i]+rng.nextFloat()*22>opp+rng.nextFloat()*22; if(good)won++; out.add((good?"✔ ":"✖ ")+(good?GOOD:BAD)[i]);}
      if(won>=2)w++; else l++;
      out.add("Game "+(w+l)+(won>=2?" won":" lost")+"  ("+w+"-"+l+")\n");
    }
    boolean win=w>l; int prize=win?(bo==5?300:bo==3?150:50):0;
    inc("play"); if(win){inc("win"); if(opp>=96)inc("big"); if(bo==5&&opp==98)inc("giant");}
    out.add(win?"Series victory! +"+prize+" 💎":"Series defeat."); reveal(out,prize);
  }
  void cup(){
    if(busy)return; int me=power(); if(me==0){toast("Fill all five roles first");return;}
    if(gems<500){toast("Entry costs 500 💎");return;}
    gems-=500; save(); head();
    String[] rounds={"Quarter-final","Semi-final","Grand final"}; List<String> out=new ArrayList<>(); boolean alive=true;
    for(int i=0;i<3&&alive;i++){int o=85+rng.nextInt(12); alive=me+rng.nextFloat()*20>o+rng.nextFloat()*20; out.add(rounds[i]+" vs "+pick(TEAMS)+" ("+o+"): "+(alive?"won":"lost"));}
    out.add(alive?"Champion! +3000 💎":"Eliminated."); reveal(out,alive?3000:0);
  }
  void reveal(List<String> lines,int prize){
    busy=true; TextView view=log; view.setText(""); Handler h=new Handler(Looper.getMainLooper());
    for(int i=0;i<lines.size();i++){String line=lines.get(i); h.postDelayed(()->view.append(line+"\n"),i*400L);}
    h.postDelayed(()->{gems+=prize; busy=false; save(); head();},lines.size()*400L);
  }
  void ssr(List<Card> q){
    if(q.isEmpty())return; Ssr v=new Ssr(q.remove(0));
    v.setOnClickListener(x->{if(v.age()<1.6f)return; ((ViewGroup)v.getParent()).removeView(v); ssr(q);});
    addContentView(v,new ViewGroup.LayoutParams(-1,-1));
    v.postDelayed(()->((Vibrator)getSystemService(VIBRATOR_SERVICE)).vibrate(new long[]{0,60,40,220},-1),900);
  }
  class Ssr extends View {
    final Card c; final long t0=SystemClock.uptimeMillis(); final Paint pt=new Paint(Paint.ANTI_ALIAS_FLAG);
    final float[] vx=new float[140], vy=new float[140];
    Ssr(Card card){super(MainActivity.this); c=card;
      for(int i=0;i<140;i++){double a=rng.nextDouble()*6.283; float s=.2f+rng.nextFloat()*.9f; vx[i]=(float)Math.cos(a)*s; vy[i]=(float)Math.sin(a)*s;}}
    float age(){return (SystemClock.uptimeMillis()-t0)/1000f;}
    void line(Canvas g,String s,float size,float x,float y){pt.setTextSize(size); g.drawText(s,x,y,pt);}
    @Override protected void onDraw(Canvas g){
      float t=age(), w=getWidth(), h=getHeight(), x=w/2, y=h/2;
      g.drawColor(0xFF05030A); pt.setTextAlign(Paint.Align.CENTER); pt.setFakeBoldText(true);
      if(t<.9f){float r=w*(.1f+.5f*t*t); pt.setShader(new RadialGradient(x,y,r,new int[]{Color.WHITE,0xFFB538EB,0},null,Shader.TileMode.CLAMP)); g.drawCircle(x,y,r,pt); pt.setShader(null);}
      else{
        float u=t-.9f; g.save(); if(u<.45f)g.translate(rng.nextInt(31)-15,rng.nextInt(31)-15);
        pt.setColor(0x44FFD700); for(int i=0;i<18;i++)g.drawArc(x-h,y-h,x+h,y+h,i*20+u*25,8,true,pt);
        pt.setColor(0xFFFFD700); for(int i=0;i<140;i++)g.drawCircle(x+vx[i]*w*u*1.5f,y+vy[i]*w*u*1.5f+w*u*u*.6f,w*.008f,pt);
        line(g,"SSR",w*.22f*(1+3*Math.max(0,.3f-u)),x,y-w*.45f);
        float k=Math.min(1,u/.7f); g.save(); g.scale((float)Math.abs(Math.cos((1-k)*Math.PI*1.5)),1,x,y);
        pt.setColor(0xFFB8860B); g.drawRoundRect(x-w*.32f,y-w*.35f,x+w*.32f,y+w*.45f,40,40,pt);
        pt.setColor(Color.WHITE); line(g,""+c.ovr,w*.22f,x,y); line(g,c.n,w*.08f,x,y+w*.17f); line(g,c.r+" · "+c.t,w*.04f,x,y+w*.27f);
        g.restore(); if(u>.7f)line(g,"Tap to continue",w*.04f,x,y+w*.6f); g.restore();
        if(u<.5f)g.drawColor(Color.argb((int)(255*(1-u*2)),255,255,255));
      }
      postInvalidateOnAnimation();
    }
  }
}
