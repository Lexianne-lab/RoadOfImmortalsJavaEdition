package com.balanghai.immortals;
import android.app.*;
import android.content.*;
import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.os.*;
import android.view.*;
import android.widget.*;
import android.content.res.ColorStateList;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import java.text.SimpleDateFormat;
import java.util.*;

public class MainActivity extends Activity {
  static final String[] ROLES={"EXP","Jungle","Mid","Gold","Roam"}, RAR={"Base","R","SR","SSR"};
  static final int[] COL={0xFF4B5563,0xFF2563EB,0xFF8A00C4,0xFFB8860B}, OPP={82,86,88,90,94,96,98};
  static final String[] OPPN={"Agusan Defenders (82)","Diliman Crimson (86)","España Telecats (88)","Katipunan Blues (90)","Sampaloc Hounds (94)","Taft Verdes (96)","Blackbook Intl (98)"};
  static final String[] IGNS={"Shadow","Vortex","Kael","Zephyr","Nova","Echo","Phantom","Aegis","Valkyrie","Athena","Luna","Freya","Raven","Talon","Zenith"};
  static final String[] TEAMS={"España Telecats","Diliman Crimson","Katipunan Blues","Taft Verdes","Sampaloc Hounds","Morayta Carabaos","Recto Gladiators","Ermita Hawks","Blackbook Intl","REVERB","Apex Bryn","IONIC PH","Regis PH"};
  static final String M="Balanghai Esports", W="Balanghai Empress";
  static final String[][] STARS={{"Reizuu","Gold",M},{"Kaldryx.","EXP",M},{"Niiicxzz","Mid",M},{"Truk","Roam",M},{"METANOIA","Jungle",M},{"Akashii","EXP",M},
    {"RIESHA","Roam",W},{"REESEIIY.","Gold",W},{"VYXÉN.","Jungle",W},{"ZHILIAN IX.","EXP",W},{"SAIZA.","Mid",W},{"KYUUU.","Gold",W}};
  static final String[] GOOD={"First blood secured","Turtle taken","Lord push breaks their base"}, BAD={"Gank punishes your lane","Turtle lost","Lord push hits your base"};
  static final String[] MID={"scout","play","win","big","giant","bal","emp"};
  static final String[] MT={"Daily: scout once","Daily: play 1 scrim series","Daily: win 2 scrim series","Daily: beat DLSU or Blacklist","Giant Slayer: beat Blackbook in a Bo5","Balanghai Pride: SR+ Esports five, right roles","Empress Reign: SR+ Empress five, right roles"};
  static final int[] MG={1,1,2,1,1,1,1}, MP={500,500,400,500,3000,5000,5000};

  static class Card { String n,r,t; int ovr,rar,stars,slot=-1;
    Card(String n,String r,String t,int ovr,int rar){this.n=n;this.r=r;this.t=t;this.ovr=ovr;this.rar=rar;} }

  final List<Card> cards=new ArrayList<>(), last=new ArrayList<>();
  final Random rng=new Random();
  SharedPreferences p; int gems,pity; boolean busy;
  LinearLayout body; TextView gemPill,ovrPill,score,log; ScrollView scroll;
  final Button[] tabs=new Button[4]; final int[] sel={0,1,0};
  static final int BG=0xFF07080D,SURF=0xFF11131C,SURF2=0xFF181B28,LINE=0xFF2A2440,VIOLET=0xFF8A00C4,BRIGHT=0xFFC764F5,GOLD=0xFFFFD700,MUTED=0xFF9AA0B8,GREEN=0xFF4ADE80,RED=0xFFFF6B78;
  static final Typeface FONT=Typeface.create("sans-serif-condensed",Typeface.BOLD);

  @Override protected void onCreate(Bundle b){
    super.onCreate(b); p=getSharedPreferences("roi",0); load(); getWindow().setStatusBarColor(BG);
    LinearLayout root=new LinearLayout(this), top=new LinearLayout(this), nav=new LinearLayout(this);
    root.setOrientation(1); root.setBackgroundColor(BG);
    top.setGravity(Gravity.CENTER_VERTICAL); top.setPadding(dp(14),dp(12),dp(14),dp(12)); top.setBackgroundColor(SURF);
    label(top,"Road of Immortals",17,BRIGHT).setLayoutParams(new LinearLayout.LayoutParams(0,-2,1));
    gemPill=pill(top); ovrPill=pill(top); root.addView(top);
    scroll=new ScrollView(this); body=new LinearLayout(this); body.setOrientation(1); body.setPadding(dp(10),dp(8),dp(10),dp(16)); scroll.addView(body);
    root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
    String[] names={"🎫\nScout","👥\nRoster","⚔️\nArena","📋\nMissions"}; nav.setBackgroundColor(SURF);
    for(int i=0;i<4;i++){int k=i; tabs[i]=btn(nav,names[i],()->show(k)); wide(tabs[i]);}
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
  int dp(float v){return (int)(v*getResources().getDisplayMetrics().density+.5f);}
  GradientDrawable box(int fill,int radius,int stroke){GradientDrawable d=new GradientDrawable(); d.setColor(fill); d.setCornerRadius(dp(radius)); d.setStroke(dp(1),stroke); return d;}
  void paint(Button b,boolean on){b.setBackground(box(on?VIOLET:SURF2,14,on?BRIGHT:LINE)); b.setTextColor(on?Color.WHITE:MUTED);}
  void wide(View v){LinearLayout.LayoutParams l=new LinearLayout.LayoutParams(0,-2,1); l.setMargins(dp(3),dp(3),dp(3),dp(3)); v.setLayoutParams(l);}
  Button btn(ViewGroup g,String t,Runnable r){
    Button b=new Button(this); b.setText(t); b.setAllCaps(false); b.setTypeface(FONT); b.setTextSize(14); b.setStateListAnimator(null);
    b.setMinWidth(0); b.setMinimumWidth(0); b.setPadding(dp(14),dp(8),dp(14),dp(8)); paint(b,true);
    b.setOnClickListener(v->r.run()); g.addView(b); ((ViewGroup.MarginLayoutParams)b.getLayoutParams()).setMargins(dp(3),dp(3),dp(3),dp(3)); return b;
  }
  TextView label(ViewGroup g,String t,float size,int color){TextView v=new TextView(this); v.setText(t); v.setTextSize(size); v.setTextColor(color); v.setTypeface(FONT); g.addView(v); return v;}
  TextView pill(ViewGroup g){TextView v=label(g,"",15,Color.WHITE); v.setBackground(box(SURF2,20,LINE)); v.setPadding(dp(10),dp(4),dp(10),dp(4)); ((LinearLayout.LayoutParams)v.getLayoutParams()).leftMargin=dp(6); return v;}
  LinearLayout panel(){LinearLayout l=new LinearLayout(this); l.setOrientation(1); l.setBackground(box(SURF,16,LINE)); l.setPadding(dp(14),dp(12),dp(14),dp(12));
    LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.setMargins(0,dp(5),0,dp(5)); body.addView(l,lp); return l;}
  void bar(ViewGroup g,int value,int max){ProgressBar b=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal); b.setMax(max); b.setProgress(value); b.setProgressTintList(ColorStateList.valueOf(BRIGHT)); g.addView(b,new LinearLayout.LayoutParams(-1,-2));}
  void chips(int k,String... items){
    HorizontalScrollView h=new HorizontalScrollView(this); LinearLayout row=new LinearLayout(this); h.addView(row); body.addView(h);
    Button[] bs=new Button[items.length];
    for(int i=0;i<items.length;i++){int n=i; bs[i]=btn(row,items[i],()->{sel[k]=n; for(int j=0;j<bs.length;j++)paint(bs[j],j==n);}); paint(bs[i],i==sel[k]);}
  }
  void grid(List<Card> list,int cols,String[] empty,boolean tap){
    LinearLayout row=null;
    for(int i=0;i<list.size()||i%cols!=0;i++){
      if(i%cols==0){row=new LinearLayout(this); body.addView(row);}
      Card c=i<list.size()?list.get(i):null;
      View v=i<list.size()?new Face(c,empty==null?"":empty[i]):new Space(this);
      row.addView(v); wide(v);
      if(tap&&c!=null)v.setOnClickListener(x->manage(c));
    }
  }
  void logLine(TextView view,String line){
    int c=line.contains("✔")||line.contains(" won")||line.contains("victory")||line.contains("Champion")?GREEN:line.contains("✖")||line.contains(" lost")||line.contains("defeat")||line.contains("Eliminated")?RED:Color.WHITE;
    SpannableString s=new SpannableString(line+"\n"); s.setSpan(new ForegroundColorSpan(c),0,s.length(),0); view.append(s);
    if(line.startsWith("Game"))score.setText(line.substring(line.indexOf('(')+1,line.indexOf(')')).replace("-"," : "));
    if(view.isAttachedToWindow())scroll.post(()->scroll.fullScroll(View.FOCUS_DOWN));
  }
  int power(){
    int sum=0,n=0,top=0; Map<String,Integer> m=new HashMap<>();
    for(Card c:cards)if(c.slot>=0){n++; sum+=c.ovr-(c.r.equals(ROLES[c.slot])?0:5); int k=m.merge(c.t,1,Integer::sum); top=Math.max(top,k);}
    return n<5?0:Math.round(sum/5f)+(top==5?4:top>=3?2:0);
  }
  boolean allFive(String team){int n=0; for(Card c:cards)if(c.slot>=0&&c.rar>=2&&c.t.equals(team)&&c.r.equals(ROLES[c.slot]))n++; return n==5;}
  void head(){gemPill.setText("💎 "+String.format(Locale.US,"%,d",gems)); ovrPill.setText("⭐ "+power());}

  void show(int tab){
    body.removeAllViews(); roll(); scroll.scrollTo(0,0);
    for(int i=0;i<4;i++)paint(tabs[i],i==tab);
    if(tab==0){
      LinearLayout ban=panel(); label(ban,"Balanghai & UAPL banner",21,GOLD);
      label(ban,"Guaranteed SSR within "+(50-pity)+" pulls",13,Color.WHITE); bar(ban,pity,50);
      LinearLayout row=new LinearLayout(this); ban.addView(row);
      wide(btn(row,"1x scout\n💎 300",()->pull(1))); wide(btn(row,"10x scout\n💎 3,000",()->pull(10)));
      if(last.isEmpty())label(body,"Your new players appear here.",14,MUTED); else grid(last,3,null,false);
    }else if(tab==1){
      LinearLayout heads=new LinearLayout(this); body.addView(heads);
      List<Card> five=new ArrayList<>();
      for(int i=0;i<5;i++){Card found=null; for(Card c:cards)if(c.slot==i)found=c; five.add(found);
        TextView v=label(heads,ROLES[i],13,found!=null&&!found.r.equals(ROLES[i])?RED:MUTED); v.setGravity(Gravity.CENTER); wide(v);}
      grid(five,5,ROLES,true);
      label(body,"A red role means off-role (−5 OVR). Tap a card to manage it.",12,MUTED);
      List<Card> r=new ArrayList<>(cards); r.removeIf(c->c.slot>=0); r.sort((a,b)->b.ovr-a.ovr);
      label(body,"Reserves ("+r.size()+")",17,Color.WHITE); grid(r,3,null,true);
    }else if(tab==2){
      score=label(body,"0 : 0",44,Color.WHITE); score.setGravity(Gravity.CENTER);
      label(body,"Opponent",13,MUTED); chips(0,OPPN);
      label(body,"Series",13,MUTED); chips(1,"Best of 1","Best of 3","Best of 5");
      label(body,"Strategy",13,MUTED); chips(2,"Balanced","Early aggression","Objective control","Late game");
      LinearLayout row=new LinearLayout(this); body.addView(row);
      wide(btn(row,"Play scrim\nfree",()->play(sel[0],1+2*sel[1],sel[2]))); wide(btn(row,"Collegiate Cup\n💎 500",this::cup));
      log=label(panel(),"Pick your match, then play.",14,MUTED);
    }else for(int i=0;i<MID.length;i++){
      int k=i; boolean done=p.getBoolean("c_"+MID[i],false);
      int cur=i==5?(allFive(M)?1:0):i==6?(allFive(W)?1:0):p.getInt("m_"+MID[i],0);
      LinearLayout pn=panel(); label(pn,MT[i],15,Color.WHITE); bar(pn,Math.min(cur,MG[i]),MG[i]);
      boolean ready=!done&&cur>=MG[i];
      Button b=btn(pn,done?"Claimed":ready?"Claim 💎 "+MP[i]:Math.min(cur,MG[i])+" of "+MG[i]+"  •  💎 "+MP[i],()->{p.edit().putBoolean("c_"+MID[k],true).apply(); gems+=MP[k]; save(); show(3);});
      paint(b,ready); b.setEnabled(ready);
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
    busy=true; TextView view=log; view.setText(""); score.setText("0 : 0"); Handler h=new Handler(Looper.getMainLooper());
    for(int i=0;i<lines.size();i++){String line=lines.get(i); h.postDelayed(()->logLine(view,line),i*400L);}
    h.postDelayed(()->{gems+=prize; busy=false; save(); head();},lines.size()*400L);
  }
  void ssr(List<Card> q){
    if(q.isEmpty())return; Ssr v=new Ssr(q.remove(0));
    v.setOnClickListener(x->{if(v.age()<1.6f)return; ((ViewGroup)v.getParent()).removeView(v); ssr(q);});
    addContentView(v,new ViewGroup.LayoutParams(-1,-1));
    v.postDelayed(()->((Vibrator)getSystemService(VIBRATOR_SERVICE)).vibrate(new long[]{0,60,40,220},-1),900);
  }
  class Face extends View {
    final Card c; final String empty; final Paint pt=new Paint(1);
    Face(Card c,String empty){super(MainActivity.this); this.c=c; this.empty=empty;}
    @Override protected void onMeasure(int w,int h){int x=MeasureSpec.getSize(w); setMeasuredDimension(x,(int)(x*1.45f));}
    void say(Canvas g,String s,float size,int color,float x,float y,float max){pt.setColor(color); pt.setTextSize(size); float n=pt.measureText(s); if(n>max)pt.setTextSize(size*max/n); g.drawText(s,x,y,pt);}
    @Override protected void onDraw(Canvas g){
      float w=getWidth(), h=getHeight(), r=w*.1f; pt.setTextAlign(Paint.Align.CENTER); pt.setTypeface(FONT);
      pt.setColor(Color.WHITE); pt.setShader(new LinearGradient(0,0,w,h,c==null?SURF2:COL[c.rar],BG,Shader.TileMode.CLAMP)); g.drawRoundRect(2,2,w-2,h-2,r,r,pt); pt.setShader(null);
      pt.setStyle(Paint.Style.STROKE); pt.setStrokeWidth(dp(c!=null&&c.rar==3?3:1)); pt.setColor(c==null?LINE:c.rar==3?GOLD:COL[c.rar]); g.drawRoundRect(2,2,w-2,h-2,r,r,pt); pt.setStyle(Paint.Style.FILL);
      if(c==null){say(g,empty,w*.18f,MUTED,w/2,h/2,w*.85f); return;}
      Path q=new Path();
      if(c.t.startsWith("Balanghai")){ q.moveTo(w*.54f,h*.24f); q.lineTo(w*.54f,h*.52f); q.lineTo(w*.24f,h*.52f); q.close(); q.moveTo(w*.12f,h*.56f); q.quadTo(w*.5f,h*.74f,w*.88f,h*.5f); q.quadTo(w*.5f,h*.62f,w*.12f,h*.56f); }
      else { q.addCircle(w*.5f,h*.36f,w*.14f,Path.Direction.CW); q.moveTo(w*.2f,h*.66f); q.quadTo(w*.5f,h*.36f,w*.8f,h*.66f); q.close(); }
      pt.setColor(0x44FFFFFF); g.drawPath(q,pt);
      pt.setColor(0xB0000000); g.drawRect(3,h*.69f,w-3,h*.89f,pt);
      say(g,""+c.ovr,w*.25f,Color.WHITE,w*.23f,h*.18f,w*.4f);
      say(g,c.r,w*.13f,Color.WHITE,w*.72f,h*.15f,w*.46f);
      say(g,c.n,w*.16f,Color.WHITE,w/2,h*.79f,w*.88f);
      say(g,c.t,w*.1f,0xFFD0D3E0,w/2,h*.86f,w*.88f);
      say(g,RAR[c.rar]+(c.stars>0?"  ★"+c.stars:""),w*.11f,c.rar==3?GOLD:Color.WHITE,w/2,h*.96f,w*.88f);
    }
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
