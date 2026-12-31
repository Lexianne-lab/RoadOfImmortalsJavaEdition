package com.balanghai.immortals;

import android.app.*;
import android.content.*;
import android.content.res.ColorStateList;
import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.os.*;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.*;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class MainActivity extends Activity {
  static final String[] ROLES = {"EXP", "Jungle", "Mid", "Gold", "Roam"};
  static final String[] SHORT_ROLES = {"EXP", "JGL", "MID", "GLD", "ROAM"};
  static final String[] RAR = {"Base", "R", "SR", "SSR"};
  static final int[] COL = {0xFF4B5563, 0xFF2563EB, 0xFF8A00C4, 0xFFB8860B};
  static final int[] OPP = {82, 86, 88, 90, 94, 96, 98, 101, 105};
  static final String[] OPPN = {
    "Agusan Defenders (82)", "Diliman Crimson (86)", "España Telecats (88)",
    "Katipunan Blues (90)", "Sampaloc Hounds (94)", "Taft Verdes (96)",
    "Blackbook Intl (98)", "IONIC PH (101)", "Apex Bryn (105)"
  };
  static final String[] IGNS = {
    "Shadow", "Vortex", "Kael", "Zephyr", "Nova", "Echo", "Phantom",
    "Aegis", "Valkyrie", "Athena", "Luna", "Freya", "Raven", "Talon", "Zenith"
  };
  static final String[] TEAMS = {
    "España Telecats", "Diliman Crimson", "Katipunan Blues", "Taft Verdes",
    "Sampaloc Hounds", "Morayta Carabaos", "Recto Gladiators", "Ermita Hawks",
    "Blackbook Intl", "REVERB", "Apex Bryn", "IONIC PH", "Regis PH"
  };
  static final String[] CUP_R0 = {"Agusan Defenders", "Morayta Carabaos", "Recto Gladiators", "Ermita Hawks"};
  static final String[] CUP_R1 = {"Diliman Crimson", "España Telecats", "Katipunan Blues", "Sampaloc Hounds"};
  static final String[] CUP_R2 = {"Taft Verdes", "Blackbook Intl", "IONIC PH", "Apex Bryn", "REVERB", "Regis PH"};
  static final String[] STRATS = {"Balanced", "Early aggression", "Objective control", "Late game"};
  static final int[][] STRAT_MOD = {{0, 0, 0}, {5, 0, -4}, {-4, 5, 0}, {0, -4, 5}};
  static final String[] PHASES = {"Early", "Mid", "Late"};
  static final String[][] GOOD = {
    {"First blood secured at 2:10!", "Jungle invade steals blue buff", "Turtle secured with crisp Retribution", "Mid lane gank melts their mage"},
    {"Clean 3-for-0 clash at mid turret", "Second Turtle locked down effortlessly", "Outer turrets shattered across the map", "Smart pickoff forces enemy retreat"},
    {"Lord march breaks the base wide open!", "Wipeout at the Lord pit—straight to nexus!", "Split-push backdoor catches them off guard", "High-ground siege ends the game!"}
  };
  static final String[][] BAD = {
    {"Gank punishes your lane early", "Jungle invaded, buff stolen", "Enemy Retribution steals the Turtle", "First blood goes to their squad"},
    {"Overextension costs two picks at mid", "Lost teamfight hands over Turtle control", "Inner lane turret collapses under pressure", "Caught rotating through the river brush"},
    {"Lord push hammers your base defenses", "Enemy wipeout seals the throne", "Mispositioned clash loses the Lord dance", "Base falls after a brutal final siege"}
  };
  static final String M = "Balanghai Esports", W = "Balanghai Empress";
  static final String[][] STARS = {
    {"Reizuu", "Gold", M}, {"Kaldryx.", "EXP", M}, {"Niiicxzz", "Mid", M},
    {"Truk", "Roam", M}, {"METANOIA", "Jungle", M}, {"Akashii", "EXP", M},
    {"RIESHA", "Roam", W}, {"REESEIIY.", "Gold", W}, {"VYXÉN.", "Jungle", W},
    {"ZHILIAN IX.", "EXP", W}, {"SAIZA.", "Mid", W}, {"KYUUU.", "Gold", W}
  };

  static final int DAILY_COUNT = 4;
  static final String[] MID = {
    "scout", "play", "win", "big",
    "giant", "bal", "emp", "cup", "streak3", "train5", "ovr92", "pull30"
  };
  static final String[] MT = {
    "Daily: scout once",
    "Daily: play 1 scrim or cup",
    "Daily: win 2 series",
    "Daily: beat DLSU, Blacklist, ONIC, or Apex Bryn",
    "Giant Slayer: beat Blackbook+ in a Bo5",
    "Balanghai Pride: SR+ Esports five, right roles",
    "Empress Reign: SR+ Empress five, right roles",
    "Cup Champion: win a Collegiate Cup",
    "Hot Streak: reach a 3-win streak",
    "Rising Star: train any player to Lv.5",
    "Title Contender: reach Team OVR 92",
    "Scout Veteran: complete 30 pulls"
  };
  static final int[] MG = {1, 1, 2, 1, 1, 1, 1, 1, 3, 5, 92, 30};
  static final int[] MP = {500, 500, 400, 500, 3000, 5000, 5000, 2500, 800, 750, 1500, 1800};
  static final int[] MTP = {50, 50, 80, 120, 400, 600, 600, 500, 200, 250, 350, 300};

  static final int MAX_LVL = 10;
  static final int BG = 0xFF07080D, SURF = 0xFF11131C, SURF2 = 0xFF181B28, LINE = 0xFF2A2440;
  static final int VIOLET = 0xFF8A00C4, BRIGHT = 0xFFC764F5, GOLD = 0xFFFFD700, MUTED = 0xFF9AA0B8;
  static final int GREEN = 0xFF4ADE80, RED = 0xFFFF6B78, BLUE = 0xFF60A5FA;
  static final Typeface FONT = Typeface.create("sans-serif-condensed", Typeface.BOLD);

  static class Card {
    String n, r, t;
    int ovr, rar, stars, slot = -1, lvl = 1, mvps = 0;
    boolean locked = false;
    Card(String n, String r, String t, int ovr, int rar) {
      this.n = n; this.r = r; this.t = t; this.ovr = ovr; this.rar = rar;
    }
    int effOvr() { return ovr + (lvl - 1); }
    int trainCost() { return 40 + (lvl - 1) * 35 + rar * 10; }
    int sellGems() { return rar == 3 ? 1500 : rar == 2 ? 500 : effOvr() >= 88 ? 45 : 20; }
    int sellTp() { return (rar == 3 ? 120 : rar == 2 ? 50 : 15) + (lvl - 1) * 20; }
  }

  final List<Card> cards = new ArrayList<>();
  final List<Card> last = new ArrayList<>();
  final List<String> lastNotes = new ArrayList<>();
  final List<String> pullHist = new ArrayList<>();
  final List<String> logBuffer = new ArrayList<>();
  final List<String> pendingLines = new ArrayList<>();
  final Random rng = new Random();
  final Handler handler = new Handler(Looper.getMainLooper());

  SharedPreferences p;
  int gems, tp, pity, totalPulls, wins, losses, streak, bestStreak, cupsWon, bestOvr, loginStreak;
  boolean haptics = true, busy = false;
  int curTab = 0, pendingGems = 0, pendingTp = 0, pendingIdx = 0;
  String lastScoreText = "0 : 0", lastMatchSub = "Pick your match, then play.";

  LinearLayout body;
  TextView gemPill, tpPill, ovrPill, score, matchSub, log;
  Button skipBtn;
  ScrollView scroll;
  final Button[] tabs = new Button[4];
  // [0]=opp, [1]=series, [2]=strategy, [3]=speed, [4]=banner, [5]=resFilter, [6]=resSort
  final int[] sel = {0, 1, 0, 0, 0, 0, 0};

  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    p = getSharedPreferences("roi", 0);
    load();
    getWindow().setStatusBarColor(BG);
    getWindow().setNavigationBarColor(BG);

    LinearLayout root = new LinearLayout(this);
    root.setOrientation(LinearLayout.VERTICAL);
    root.setBackgroundColor(BG);

    LinearLayout top = new LinearLayout(this);
    top.setGravity(Gravity.CENTER_VERTICAL);
    top.setPadding(dp(10), dp(10), dp(8), dp(10));
    top.setBackgroundColor(SURF);
    TextView title = label(top, "Road of Immortals", 15, BRIGHT);
    title.setSingleLine(true);
    title.setEllipsize(TextUtils.TruncateAt.END);
    title.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1));
    gemPill = pill(top);
    tpPill = pill(top);
    ovrPill = pill(top);
    Button gear = btn(top, "⚙", this::showSettings);
    gear.setTextSize(13);
    gear.setPadding(dp(8), dp(4), dp(8), dp(4));
    paint(gear, false);
    root.addView(top);

    scroll = new ScrollView(this);
    body = new LinearLayout(this);
    body.setOrientation(LinearLayout.VERTICAL);
    body.setPadding(dp(10), dp(8), dp(10), dp(16));
    scroll.addView(body);
    root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

    LinearLayout nav = new LinearLayout(this);
    nav.setBackgroundColor(SURF);
    nav.setPadding(dp(4), dp(2), dp(4), dp(4));
    String[] names = {"🎫\nScout", "👥\nRoster", "⚔️\nArena", "📋\nMissions"};
    for (int i = 0; i < 4; i++) {
      int k = i;
      tabs[i] = btn(nav, names[i], () -> show(k));
      tabs[i].setTextSize(12);
      wide(tabs[i]);
    }
    root.addView(nav);
    setContentView(root);

    if (cards.isEmpty()) showStarterDialog();
    else show(0);
  }

  @Override protected void onPause() {
    super.onPause();
    flushPending();
  }

  @Override protected void onDestroy() {
    flushPending();
    super.onDestroy();
  }

  void showStarterDialog() {
    LinearLayout box = dialogShell("Choose your starting roster");
    label(box, "Start with a 6-player collegiate core (5 starters + 1 reserve) and climb to MPL glory.", 13, MUTED);
    spacer(box, 10);

    LinearLayout mCard = subPanel(box);
    label(mCard, M, 16, BRIGHT);
    label(mCard, "Reizuu (Gold) · Kaldryx. (EXP) · Niiicxzz (Mid) · Truk (Roam) · METANOIA (Jungle) + Akashii", 12, Color.WHITE);
    LinearLayout wCard = subPanel(box);
    label(wCard, W, 16, GOLD);
    label(wCard, "RIESHA (Roam) · REESEIIY. (Gold) · VYXÉN. (Jungle) · ZHILIAN IX. (EXP) · SAIZA. (Mid) + KYUUU.", 12, Color.WHITE);

    AlertDialog d = new AlertDialog.Builder(this).setView(box).setCancelable(false).create();
    if (d.getWindow() != null) d.getWindow().setBackgroundDrawable(box(SURF, 16, LINE));
    spacer(box, 8);
    LinearLayout row = new LinearLayout(this);
    box.addView(row);
    wide(btn(row, M, () -> { d.dismiss(); start(0); }));
    Button wb = btn(row, W, () -> { d.dismiss(); start(6); });
    wb.setBackground(box(0xFFB8860B, 14, GOLD));
    wb.setTextColor(Color.WHITE);
    wide(wb);
    d.show();
  }

  void start(int from) {
    for (int i = 0; i < 6; i++) {
      String[] s = STARS[from + i];
      Card c = new Card(s[0], s[1], s[2], 80, 0);
      if (i < 5) c.slot = roleIdx(s[1]);
      cards.add(c);
    }
    save();
    show(0);
  }

  void load() {
    gems = p.getInt("gems", 6000);
    tp = p.getInt("tp", 250);
    pity = p.getInt("pity", 0);
    totalPulls = p.getInt("totalPulls", 0);
    wins = p.getInt("wins", 0);
    losses = p.getInt("losses", 0);
    streak = p.getInt("streak", 0);
    bestStreak = p.getInt("bestStreak", 0);
    cupsWon = p.getInt("cups", 0);
    bestOvr = p.getInt("bestOvr", 0);
    loginStreak = p.getInt("loginStreak", 0);
    haptics = p.getBoolean("haptics", true);
    sel[3] = Math.max(0, Math.min(2, p.getInt("speed", 0)));

    cards.clear();
    for (String line : p.getString("cards", "").split("\n")) {
      String[] a = line.split("\\|");
      if (a.length < 7) continue;
      Card c = new Card(a[0], a[1], a[2], pi(a[3], 80), pi(a[4], 0));
      c.stars = Math.max(0, Math.min(5, pi(a[5], 0)));
      c.slot = pi(a[6], -1);
      c.lvl = a.length >= 8 ? Math.max(1, Math.min(MAX_LVL, pi(a[7], 1))) : 1;
      c.locked = a.length >= 9 && "1".equals(a[8]);
      c.mvps = a.length >= 10 ? Math.max(0, pi(a[9], 0)) : 0;
      cards.add(c);
    }
    pullHist.clear();
    String hRaw = p.getString("hist", "");
    if (!hRaw.isEmpty()) {
      for (String item : hRaw.split(";")) {
        if (!item.isEmpty()) pullHist.add(item);
      }
    }
  }

  void save() {
    int curOvr = power();
    if (curOvr > bestOvr) bestOvr = curOvr;
    StringBuilder s = new StringBuilder();
    for (Card c : cards) {
      s.append(clean(c.n)).append('|').append(clean(c.r)).append('|').append(clean(c.t)).append('|')
       .append(c.ovr).append('|').append(c.rar).append('|').append(c.stars).append('|')
       .append(c.slot).append('|').append(c.lvl).append('|').append(c.locked ? 1 : 0).append('|')
       .append(c.mvps).append('\n');
    }
    p.edit()
      .putString("cards", s.toString())
      .putInt("gems", gems)
      .putInt("tp", tp)
      .putInt("pity", pity)
      .putInt("totalPulls", totalPulls)
      .putInt("wins", wins)
      .putInt("losses", losses)
      .putInt("streak", streak)
      .putInt("bestStreak", bestStreak)
      .putInt("cups", cupsWon)
      .putInt("bestOvr", bestOvr)
      .putInt("loginStreak", loginStreak)
      .putBoolean("haptics", haptics)
      .putInt("speed", sel[3])
      .putString("hist", TextUtils.join(";", pullHist))
      .apply();
  }

  void roll() {
    SimpleDateFormat fmt = new SimpleDateFormat("yyyyMMdd", Locale.US);
    String today = fmt.format(new Date());
    String lastDay = p.getString("day", "");
    if (today.equals(lastDay)) return;
    Calendar cal = Calendar.getInstance();
    cal.add(Calendar.DAY_OF_YEAR, -1);
    String yest = fmt.format(cal.getTime());
    loginStreak = yest.equals(lastDay) ? loginStreak + 1 : 1;

    SharedPreferences.Editor e = p.edit().putString("day", today);
    for (int i = 0; i < DAILY_COUNT; i++) e.remove("m_" + MID[i]).remove("c_" + MID[i]);
    e.apply();

    int bonus = Math.min(loginStreak - 1, 10);
    int dg = 500 + bonus * 50;
    int dt = 100 + bonus * 20;
    gems += dg;
    tp += dt;
    save();
    toast("Day " + loginStreak + " login: +" + dg + "💎 +" + dt + "⚡");
  }

  int pi(String s, int def) {
    try { return Integer.parseInt(s.trim()); } catch (Exception e) { return def; }
  }
  String clean(String s) { return s == null ? "" : s.replace("|", "").replace("\n", "").replace(";", ""); }
  String compact(int v) {
    return v >= 100000 ? String.format(Locale.US, "%.1fk", v / 1000f) : String.format(Locale.US, "%,d", v);
  }
  int roleIdx(String role) { return Math.max(0, Arrays.asList(ROLES).indexOf(role)); }
  void inc(String k) { p.edit().putInt("m_" + k, p.getInt("m_" + k, 0) + 1).apply(); }
  void toast(String m) { Toast.makeText(this, m, Toast.LENGTH_SHORT).show(); }
  String pick(String[] a) { return a[rng.nextInt(a.length)]; }
  int dp(float v) { return (int) (v * getResources().getDisplayMetrics().density + 0.5f); }

  void buzz(long[] pattern) {
    if (!haptics) return;
    try {
      Vibrator v = (Vibrator) getSystemService(VIBRATOR_SERVICE);
      if (v == null || !v.hasVibrator()) return;
      if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) v.vibrate(VibrationEffect.createWaveform(pattern, -1));
      else v.vibrate(pattern, -1);
    } catch (Exception ignored) {}
  }

  GradientDrawable box(int fill, int radius, int stroke) {
    GradientDrawable d = new GradientDrawable();
    d.setColor(fill);
    d.setCornerRadius(dp(radius));
    d.setStroke(dp(1), stroke);
    return d;
  }

  void paint(Button b, boolean on) {
    b.setBackground(box(on ? VIOLET : SURF2, 12, on ? BRIGHT : LINE));
    b.setTextColor(on ? Color.WHITE : MUTED);
  }

  void wide(View v) {
    LinearLayout.LayoutParams l = new LinearLayout.LayoutParams(0, -2, 1);
    l.setMargins(dp(3), dp(3), dp(3), dp(3));
    v.setLayoutParams(l);
  }

  void spacer(ViewGroup g, int hDp) {
    Space s = new Space(this);
    g.addView(s, new LinearLayout.LayoutParams(-1, dp(hDp)));
  }

  Button btn(ViewGroup g, String t, Runnable r) {
    Button b = new Button(this);
    b.setText(t);
    b.setAllCaps(false);
    b.setTypeface(FONT);
    b.setTextSize(13);
    b.setStateListAnimator(null);
    b.setMinWidth(0);
    b.setMinimumWidth(0);
    b.setMinHeight(0);
    b.setMinimumHeight(0);
    b.setPadding(dp(12), dp(8), dp(12), dp(8));
    paint(b, true);
    b.setOnClickListener(v -> r.run());
    g.addView(b);
    ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).setMargins(dp(3), dp(3), dp(3), dp(3));
    return b;
  }

  TextView label(ViewGroup g, String t, float size, int color) {
    TextView v = new TextView(this);
    v.setText(t);
    v.setTextSize(size);
    v.setTextColor(color);
    v.setTypeface(FONT);
    g.addView(v);
    return v;
  }

  TextView pill(ViewGroup g) {
    TextView v = label(g, "", 12, Color.WHITE);
    v.setSingleLine(true);
    v.setBackground(box(SURF2, 18, LINE));
    v.setPadding(dp(7), dp(4), dp(7), dp(4));
    ((LinearLayout.LayoutParams) v.getLayoutParams()).leftMargin = dp(4);
    return v;
  }

  LinearLayout panel(ViewGroup parent) {
    LinearLayout l = new LinearLayout(this);
    l.setOrientation(LinearLayout.VERTICAL);
    l.setBackground(box(SURF, 16, LINE));
    l.setPadding(dp(12), dp(10), dp(12), dp(10));
    LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
    lp.setMargins(0, dp(4), 0, dp(4));
    parent.addView(l, lp);
    return l;
  }

  LinearLayout subPanel(ViewGroup parent) {
    LinearLayout l = new LinearLayout(this);
    l.setOrientation(LinearLayout.VERTICAL);
    l.setBackground(box(SURF2, 12, LINE));
    l.setPadding(dp(10), dp(8), dp(10), dp(8));
    LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
    lp.setMargins(0, dp(3), 0, dp(3));
    parent.addView(l, lp);
    return l;
  }

  LinearLayout dialogShell(String title) {
    LinearLayout root = new LinearLayout(this);
    root.setOrientation(LinearLayout.VERTICAL);
    root.setBackground(box(SURF, 16, LINE));
    root.setPadding(dp(14), dp(12), dp(14), dp(12));
    label(root, title, 18, GOLD);
    spacer(root, 4);
    return root;
  }

  void bar(ViewGroup g, int value, int max, int color) {
    ProgressBar b = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
    b.setMax(Math.max(1, max));
    b.setProgress(Math.min(value, Math.max(1, max)));
    b.setProgressTintList(ColorStateList.valueOf(color));
    b.setProgressBackgroundTintList(ColorStateList.valueOf(SURF2));
    g.addView(b, new LinearLayout.LayoutParams(-1, dp(10)));
  }

  void chips(ViewGroup parent, int k, Runnable onChange, String... items) {
    HorizontalScrollView h = new HorizontalScrollView(this);
    h.setHorizontalScrollBarEnabled(false);
    LinearLayout row = new LinearLayout(this);
    h.addView(row);
    parent.addView(h);
    Button[] bs = new Button[items.length];
    for (int i = 0; i < items.length; i++) {
      int n = i;
      bs[i] = btn(row, items[i], () -> {
        sel[k] = n;
        for (int j = 0; j < bs.length; j++) paint(bs[j], j == n);
        if (onChange != null) onChange.run();
      });
      bs[i].setTextSize(12);
      bs[i].setPadding(dp(10), dp(6), dp(10), dp(6));
      paint(bs[i], i == sel[k]);
    }
  }

  void grid(ViewGroup parent, List<Card> list, int cols, String[] empty, List<String> badges, boolean tap, int returnTab) {
    LinearLayout row = null;
    for (int i = 0; i < list.size() || i % cols != 0; i++) {
      if (i % cols == 0) {
        row = new LinearLayout(this);
        parent.addView(row);
      }
      Card c = i < list.size() ? list.get(i) : null;
      String badge = badges != null && i < badges.size() ? badges.get(i) : null;
      View v = i < list.size() ? new Face(c, empty == null ? "" : empty[i], badge) : new Space(this);
      row.addView(v);
      wide(v);
      if (tap && c != null) v.setOnClickListener(x -> manage(c, returnTab));
    }
  }

  int power() {
    int sum = 0, n = 0, top = 0;
    Map<String, Integer> m = new HashMap<>();
    for (Card c : cards) {
      if (c.slot >= 0) {
        n++;
        sum += c.effOvr() - (c.r.equals(ROLES[c.slot]) ? 0 : 5);
        int k = m.merge(c.t, 1, Integer::sum);
        top = Math.max(top, k);
      }
    }
    return n < 5 ? 0 : Math.round(sum / 5f) + (top == 5 ? 4 : top >= 3 ? 2 : 0);
  }

  String synergyText() {
    Map<String, Integer> m = new HashMap<>();
    int off = 0, n = 0;
    for (Card c : cards) {
      if (c.slot >= 0) {
        n++;
        m.merge(c.t, 1, Integer::sum);
        if (!c.r.equals(ROLES[c.slot])) off++;
      }
    }
    if (n < 5) return "Fill all 5 starting roles (" + n + "/5 filled)";
    String topTeam = "";
    int topCount = 0;
    for (Map.Entry<String, Integer> e : m.entrySet()) {
      if (e.getValue() > topCount) { topCount = e.getValue(); topTeam = e.getKey(); }
    }
    String syn = topCount == 5 ? "5/5 " + topTeam + " (+4 OVR)"
      : topCount >= 3 ? topCount + "/5 " + topTeam + " (+2 OVR)"
      : "Mixed squad (3+ same team for +2 OVR)";
    return off > 0 ? syn + "  •  " + off + " off-role (−5 each)" : syn + "  •  All on-role";
  }

  boolean allFive(String team) {
    int n = 0;
    for (Card c : cards) {
      if (c.slot >= 0 && c.rar >= 2 && c.t.equals(team) && c.r.equals(ROLES[c.slot])) n++;
    }
    return n == 5;
  }

  int maxCardLevel() {
    int m = 1;
    for (Card c : cards) if (c.lvl > m) m = c.lvl;
    return m;
  }

  int missionProgress(int i) {
    if (i == 5) return allFive(M) ? 1 : 0;
    if (i == 6) return allFive(W) ? 1 : 0;
    if (i == 7) return cupsWon >= 1 ? 1 : 0;
    if (i == 8) return bestStreak;
    if (i == 9) return maxCardLevel();
    if (i == 10) return Math.max(bestOvr, power());
    if (i == 11) return totalPulls;
    return p.getInt("m_" + MID[i], 0);
  }

  int claimableCount() {
    int c = 0;
    for (int i = 0; i < MID.length; i++) {
      if (!p.getBoolean("c_" + MID[i], false) && missionProgress(i) >= MG[i]) c++;
    }
    return c;
  }

  void head() {
    gemPill.setText("💎 " + compact(gems));
    tpPill.setText("⚡ " + compact(tp));
    ovrPill.setText("⭐ " + power());
    int ready = claimableCount();
    tabs[3].setText(ready > 0 ? "📋\nMissions •" + ready : "📋\nMissions");
  }

  void show(int tab) {
    if (tab != 2 && busy) flushPending();
    curTab = tab;
    body.removeAllViews();
    roll();
    scroll.scrollTo(0, 0);
    for (int i = 0; i < 4; i++) paint(tabs[i], i == tab);

    if (tab == 0) renderScout();
    else if (tab == 1) renderRoster();
    else if (tab == 2) renderArena();
    else renderMissions();
    head();
  }

  void renderScout() {
    chips(body, 4, () -> show(0), "Standard Banner", "Balanghai Spotlight");
    boolean spot = sel[4] == 1;
    int sCost = spot ? 350 : 300;
    int tenCost = spot ? 3500 : 3000;

    LinearLayout ban = panel(body);
    label(ban, spot ? "Balanghai Spotlight" : "Standard Collegiate & MPL", 20, spot ? BRIGHT : GOLD);
    label(ban, spot ? "Boosted 2% SSR & 60% Balanghai star rate on every pull."
                    : "Balanced pool of Balanghai stars, UAPL & MPL players.", 12, MUTED);
    spacer(ban, 4);
    label(ban, "Guaranteed SSR within " + (50 - pity) + " pulls (shared pity)", 13, Color.WHITE);
    bar(ban, pity, 50, spot ? BRIGHT : GOLD);
    spacer(ban, 6);

    LinearLayout row = new LinearLayout(this);
    ban.addView(row);
    wide(btn(row, "1x scout\n💎 " + sCost, () -> pull(1)));
    Button ten = btn(row, "10x scout\n💎 " + compact(tenCost), () -> pull(10));
    if (spot) { ten.setBackground(box(0xFF6B21A8, 12, BRIGHT)); ten.setTextColor(Color.WHITE); }
    wide(ten);

    LinearLayout links = new LinearLayout(this);
    ban.addView(links);
    Button rBtn = btn(links, "Rates & Pool", this::showRatesDialog);
    paint(rBtn, false);
    rBtn.setTextSize(11);
    wide(rBtn);
    Button hBtn = btn(links, "History (" + pullHist.size() + ")", this::showPullHistory);
    paint(hBtn, false);
    hBtn.setTextSize(11);
    wide(hBtn);

    if (last.isEmpty()) {
      label(body, "Your new players appear here. Tap pulled cards to inspect or train them.", 13, MUTED);
    } else {
      label(body, "Last Scout (" + last.size() + ")", 15, Color.WHITE);
      grid(body, last, 3, null, lastNotes, true, 0);
    }
  }

  void renderRoster() {
    LinearLayout sum = panel(body);
    int curPow = power();
    label(sum, "Team OVR " + curPow + (bestOvr > 0 ? "  •  Best " + bestOvr : ""), 18, GOLD);
    label(sum, synergyText(), 12, curPow == 0 ? RED : GREEN);
    spacer(sum, 4);
    LinearLayout act = new LinearLayout(this);
    sum.addView(act);
    wide(btn(act, "Auto-fill best 5", this::autoFill));
    Button tBtn = btn(act, "How training works", () -> {
      toast("Tap any card to train with ⚡ XP, switch roles, lock, or sell.");
    });
    paint(tBtn, false);
    wide(tBtn);

    LinearLayout heads = new LinearLayout(this);
    body.addView(heads);
    List<Card> five = new ArrayList<>();
    for (int i = 0; i < 5; i++) {
      Card found = null;
      for (Card c : cards) if (c.slot == i) found = c;
      five.add(found);
      TextView v = label(heads, ROLES[i], 12, found != null && !found.r.equals(ROLES[i]) ? RED : MUTED);
      v.setGravity(Gravity.CENTER);
      wide(v);
    }
    grid(body, five, 5, ROLES, null, true, 1);
    label(body, "Red role = off-role (−5 OVR). Tap any player to manage, train, or lock.", 11, MUTED);

    List<Card> r = new ArrayList<>();
    for (Card c : cards) {
      if (c.slot >= 0) continue;
      if (sel[5] == 1 && !c.t.startsWith("Balanghai")) continue;
      if (sel[5] == 2 && c.rar < 2) continue;
      if (sel[5] == 3 && !c.locked) continue;
      r.add(c);
    }
    r.sort((a, b) -> {
      if (sel[6] == 1 && b.rar != a.rar) return b.rar - a.rar;
      if (sel[6] == 2 && b.lvl != a.lvl) return b.lvl - a.lvl;
      if (sel[6] == 3 && roleIdx(a.r) != roleIdx(b.r)) return roleIdx(a.r) - roleIdx(b.r);
      int d = b.effOvr() - a.effOvr();
      return d != 0 ? d : b.rar - a.rar;
    });

    spacer(body, 6);
    label(body, "Reserves (" + r.size() + ")", 16, Color.WHITE);
    chips(body, 5, () -> show(1), "All", "Balanghai", "SR+", "Locked");
    chips(body, 6, () -> show(1), "Sort: OVR", "Sort: Rarity", "Sort: Lv", "Sort: Role");
    if (r.isEmpty()) label(body, "No reserves match this filter.", 13, MUTED);
    else grid(body, r, 3, null, null, true, 1);
  }

  void renderArena() {
    LinearLayout top = panel(body);
    score = label(top, lastScoreText, 40, Color.WHITE);
    score.setGravity(Gravity.CENTER);
    matchSub = label(top, lastMatchSub, 12, MUTED);
    matchSub.setGravity(Gravity.CENTER);

    LinearLayout ctrl = panel(body);
    label(ctrl, "Opponent", 12, MUTED);
    chips(ctrl, 0, null, OPPN);
    label(ctrl, "Series", 12, MUTED);
    chips(ctrl, 1, null, "Best of 1", "Best of 3", "Best of 5");
    label(ctrl, "Strategy (counters enemy draft)", 12, MUTED);
    chips(ctrl, 2, null, STRATS);
    label(ctrl, "Playback Speed", 12, MUTED);
    chips(ctrl, 3, this::save, "1x", "2x", "Instant");

    LinearLayout row = new LinearLayout(this);
    body.addView(row);
    wide(btn(row, "Play scrim\nfree", () -> play(sel[0], 1 + 2 * sel[1], sel[2])));
    Button cupBtn = btn(row, "Collegiate Cup\n💎 500", this::cup);
    cupBtn.setBackground(box(0xFFB8860B, 12, GOLD));
    cupBtn.setTextColor(Color.WHITE);
    wide(cupBtn);
    skipBtn = btn(row, "Skip", this::flushPending);
    paint(skipBtn, busy);
    skipBtn.setEnabled(busy);

    LinearLayout logCard = panel(body);
    log = label(logCard, "", 13, MUTED);
    if (logBuffer.isEmpty()) log.setText("Pick your match, then play. Higher opponents grant more 💎 and ⚡ XP.");
    else for (String line : logBuffer) appendStyled(log, line);
  }

  void renderMissions() {
    int readyAll = claimableCount();
    if (readyAll > 1) {
      Button allBtn = btn(body, "Claim All Ready Rewards (" + readyAll + ")", this::claimAll);
      allBtn.setBackground(box(0xFFB8860B, 12, GOLD));
      allBtn.setTextColor(Color.WHITE);
      allBtn.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
    }

    label(body, "Daily Missions (Streak: Day " + Math.max(1, loginStreak) + ")", 14, BRIGHT);
    for (int i = 0; i < MID.length; i++) {
      if (i == DAILY_COUNT) {
        spacer(body, 6);
        label(body, "Milestones & Achievements", 14, GOLD);
      }
      int k = i;
      boolean done = p.getBoolean("c_" + MID[i], false);
      int cur = missionProgress(i);
      LinearLayout pn = panel(body);
      label(pn, MT[i], 14, Color.WHITE);
      spacer(pn, 3);
      boolean ready = !done && cur >= MG[i];
      bar(pn, Math.min(cur, MG[i]), MG[i], done ? GREEN : ready ? GOLD : BRIGHT);
      spacer(pn, 4);
      String rewardTxt = "💎 " + MP[i] + "  •  ⚡ " + MTP[i];
      Button b = btn(pn, done ? "Claimed" : ready ? "Claim  " + rewardTxt : Math.min(cur, MG[i]) + " / " + MG[i] + "  •  " + rewardTxt, () -> {
        claimMission(k);
        show(3);
      });
      if (ready) {
        b.setBackground(box(0xFFB8860B, 12, GOLD));
        b.setTextColor(Color.WHITE);
      } else {
        paint(b, false);
      }
      b.setEnabled(ready);
    }
  }

  void claimMission(int k) {
    if (p.getBoolean("c_" + MID[k], false) || missionProgress(k) < MG[k]) return;
    p.edit().putBoolean("c_" + MID[k], true).apply();
    gems += MP[k];
    tp += MTP[k];
    save();
    buzz(new long[]{0, 40});
  }

  void claimAll() {
    int count = 0;
    for (int i = 0; i < MID.length; i++) {
      if (!p.getBoolean("c_" + MID[i], false) && missionProgress(i) >= MG[i]) {
        claimMission(i);
        count++;
      }
    }
    if (count > 0) toast("Claimed " + count + " rewards!");
    show(3);
  }

  void pull(int n) {
    int banner = sel[4];
    int cost = n == 10 ? (banner == 1 ? 3500 : 3000) : (banner == 1 ? 350 : 300);
    if (gems < cost) {
      toast("Not enough diamonds");
      return;
    }
    gems -= cost;
    last.clear();
    lastNotes.clear();
    List<Card> hits = new ArrayList<>();
    List<String> hitTags = new ArrayList<>();
    int starChance = banner == 1 ? 60 : 25;

    for (int i = 0; i < n; i++) {
      boolean sure = n == 10 && i == 9;
      int x = rng.nextInt(100);
      int rar;
      if (sure) rar = 2 + rng.nextInt(2);
      else if (banner == 1) rar = x < 2 ? 3 : x < 18 ? 2 : x < 55 ? 1 : 0;
      else rar = x < 1 ? 3 : x < 15 ? 2 : x < 50 ? 1 : 0;

      if (++pity >= 50) rar = 3;
      if (rar == 3) pity = 0;

      String[] s = sure || rng.nextInt(100) < starChance
        ? STARS[rng.nextInt(STARS.length)]
        : new String[]{pick(IGNS), pick(ROLES), pick(TEAMS)};
      String[] note = new String[1];
      Card c = addOrMerge(new Card(s[0], s[1], s[2], 80 + rar * 5 + rng.nextInt(5), rar), note);
      last.add(c);
      lastNotes.add(note[0]);
      totalPulls++;
      pullHist.add(0, "[" + RAR[rar] + "] " + s[0] + " (" + s[1] + ") - " + note[0]);
      while (pullHist.size() > 20) pullHist.remove(pullHist.size() - 1);

      if (rar == 3) { hits.add(c); hitTags.add(note[0]); }
    }
    inc("scout");
    save();
    show(0);
    ssr(hits, hitTags);
  }

  Card addOrMerge(Card c, String[] noteOut) {
    for (Card o : cards) {
      if (o.n.equals(c.n) && o.r.equals(c.r) && o.t.equals(c.t)) {
        if (o.stars < 5) {
          o.ovr = Math.max(o.ovr, c.ovr) + 1;
          o.rar = Math.max(o.rar, c.rar);
          o.stars++;
          noteOut[0] = "★" + o.stars + " UP";
          return o;
        }
        boolean up = c.rar > o.rar;
        if (up) {
          o.rar = c.rar;
          o.ovr = Math.max(o.ovr, c.ovr);
        }
        int[] oTp = {35, 70, 160, 400};
        int[] oGem = {20, 40, 150, 600};
        tp += oTp[c.rar];
        gems += oGem[c.rar];
        noteOut[0] = (up ? RAR[c.rar] + "! " : "") + "+" + oTp[c.rar] + "⚡";
        return o;
      }
    }
    cards.add(c);
    noteOut[0] = "NEW!";
    return c;
  }

  void autoFill() {
    if (cards.size() < 5) {
      toast("You need at least 5 players");
      return;
    }
    for (Card c : cards) c.slot = -1;
    // Order roles by scarcity of native players so rare lanes match first
    Integer[] order = {0, 1, 2, 3, 4};
    Arrays.sort(order, (a, b) -> countRole(ROLES[a]) - countRole(ROLES[b]));
    Set<Card> used = new HashSet<>();
    for (int roleId : order) {
      Card best = null;
      int bestVal = -999;
      for (Card c : cards) {
        if (used.contains(c)) continue;
        int val = c.effOvr() - (c.r.equals(ROLES[roleId]) ? 0 : 5);
        if (val > bestVal) { bestVal = val; best = c; }
      }
      if (best != null) { best.slot = roleId; used.add(best); }
    }
    save();
    show(1);
    toast("Best 5 deployed! Team OVR " + power());
  }

  int countRole(String role) {
    int n = 0;
    for (Card c : cards) if (c.r.equals(role)) n++;
    return n;
  }

  void manage(Card c, int returnTab) {
    LinearLayout root = new LinearLayout(this);
    root.setOrientation(LinearLayout.VERTICAL);
    root.setBackground(box(SURF, 16, LINE));
    root.setPadding(dp(12), dp(12), dp(12), dp(12));

    boolean[] dirty = {false};
    AlertDialog d = new AlertDialog.Builder(this).setView(root).create();
    if (d.getWindow() != null) d.getWindow().setBackgroundDrawable(box(SURF, 16, LINE));
    d.setOnDismissListener(x -> { if (dirty[0]) show(returnTab); });

    Runnable[] rebuild = new Runnable[1];
    rebuild[0] = () -> {
      root.removeAllViews();
      LinearLayout topRow = new LinearLayout(this);
      topRow.setGravity(Gravity.CENTER_VERTICAL);
      root.addView(topRow);

      Face preview = new Face(c, "", null);
      topRow.addView(preview, new LinearLayout.LayoutParams(dp(102), -2));

      LinearLayout info = new LinearLayout(this);
      info.setOrientation(LinearLayout.VERTICAL);
      info.setPadding(dp(12), 0, 0, 0);
      topRow.addView(info, new LinearLayout.LayoutParams(0, -2, 1));

      label(info, c.n, 20, c.rar == 3 ? GOLD : c.rar == 2 ? BRIGHT : c.rar == 1 ? BLUE : Color.WHITE);
      label(info, c.t, 13, MUTED);
      label(info, RAR[c.rar] + "  •  " + c.r + "  •  ★" + c.stars + "/5", 13, Color.WHITE);
      label(info, "OVR " + c.effOvr() + " (Base " + c.ovr + " + Lv." + c.lvl + "−1)", 13, GREEN);
      label(info, "MVPs: " + c.mvps + (c.locked ? "  •  🔒 Locked" : ""), 12, c.locked ? GOLD : MUTED);
      String status = c.slot < 0 ? "Status: Reserve"
        : c.r.equals(ROLES[c.slot]) ? "Starter: " + ROLES[c.slot]
        : "Starter: " + ROLES[c.slot] + " (OFF-ROLE −5)";
      label(info, status, 12, c.slot >= 0 && !c.r.equals(ROLES[c.slot]) ? RED : BRIGHT);

      spacer(root, 8);
      label(root, "Deploy to role (★ = native)", 12, MUTED);
      LinearLayout rolesRow = new LinearLayout(this);
      root.addView(rolesRow);
      for (int i = 0; i < 5; i++) {
        int slotId = i;
        boolean nativeRole = c.r.equals(ROLES[i]);
        Button rb = btn(rolesRow, (nativeRole ? "★" : "") + SHORT_ROLES[i], () -> {
          for (Card x : cards) if (x.slot == slotId) x.slot = -1;
          c.slot = slotId;
          dirty[0] = true;
          save();
          head();
          rebuild[0].run();
        });
        rb.setTextSize(10);
        rb.setPadding(dp(2), dp(6), dp(2), dp(6));
        paint(rb, c.slot == i);
        wide(rb);
      }

      spacer(root, 4);
      boolean canTrain = c.lvl < MAX_LVL;
      int cost = c.trainCost();
      Button trainBtn = btn(root,
        canTrain ? "Train Lv." + c.lvl + " → Lv." + (c.lvl + 1) + "  (+1 OVR)  •  ⚡ " + cost
                 : "MAX LEVEL (" + MAX_LVL + ")",
        () -> {
          if (tp < cost) { toast("Need " + cost + " ⚡ Training XP"); return; }
          tp -= cost;
          c.lvl++;
          dirty[0] = true;
          save();
          head();
          buzz(new long[]{0, 25});
          rebuild[0].run();
        });
      paint(trainBtn, canTrain && tp >= cost);
      trainBtn.setEnabled(canTrain);
      trainBtn.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));

      LinearLayout act = new LinearLayout(this);
      root.addView(act);
      Button bench = btn(act, c.slot >= 0 ? "Bench" : "Benched", () -> {
        c.slot = -1;
        dirty[0] = true;
        save();
        head();
        rebuild[0].run();
      });
      paint(bench, false);
      bench.setEnabled(c.slot >= 0);
      wide(bench);

      Button lockBtn = btn(act, c.locked ? "Unlock" : "Lock 🔒", () -> {
        c.locked = !c.locked;
        dirty[0] = true;
        save();
        rebuild[0].run();
      });
      paint(lockBtn, c.locked);
      wide(lockBtn);

      boolean canSell = c.slot < 0 && !c.locked;
      String sellTxt = c.slot >= 0 ? "Bench first" : c.locked ? "Locked"
        : "Sell\n+" + c.sellGems() + "💎 +" + c.sellTp() + "⚡";
      Button sellBtn = btn(act, sellTxt, () -> {
        Runnable doSell = () -> {
          int sg = c.sellGems(), st = c.sellTp();
          cards.remove(c);
          int li = last.indexOf(c);
          if (li >= 0) {
            last.remove(li);
            if (li < lastNotes.size()) lastNotes.remove(li);
          }
          gems += sg;
          tp += st;
          dirty[0] = true;
          save();
          head();
          toast("Sold " + c.n + " (+" + sg + "💎 +" + st + "⚡)");
          d.dismiss();
        };
        if (c.rar >= 2) {
          new AlertDialog.Builder(this)
            .setTitle("Sell " + RAR[c.rar] + " player?")
            .setMessage("Release " + c.n + " for " + c.sellGems() + "💎 and " + c.sellTp() + "⚡?")
            .setPositiveButton("Sell", (x, y) -> doSell.run())
            .setNegativeButton("Cancel", null)
            .show();
        } else doSell.run();
      });
      sellBtn.setTextSize(11);
      sellBtn.setBackground(box(canSell ? 0xFF7F1D1D : SURF2, 12, canSell ? RED : LINE));
      sellBtn.setTextColor(canSell ? Color.WHITE : MUTED);
      sellBtn.setEnabled(canSell);
      wide(sellBtn);

      spacer(root, 4);
      Button close = btn(root, "Done", d::dismiss);
      close.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
    };

    rebuild[0].run();
    d.show();
  }

  Card pickSeriesMvp(boolean won) {
    Card best = null;
    float bestScore = -1f;
    for (Card c : cards) {
      if (c.slot < 0) continue;
      float s = c.effOvr() - (c.r.equals(ROLES[c.slot]) ? 0 : 5) + rng.nextFloat() * 14f;
      if (s > bestScore) { bestScore = s; best = c; }
    }
    if (best != null && won) best.mvps++;
    return best;
  }

  void play(int o, int bo, int st) {
    if (busy) return;
    int me = power();
    if (me == 0) { toast("Fill all five roles first"); return; }

    int opp = OPP[o];
    int oppStrat = rng.nextInt(STRATS.length);
    List<String> out = new ArrayList<>();
    out.add("── " + OPPN[o] + " • Bo" + bo + " ──");
    out.add("Draft: You (" + STRATS[st] + ") vs Enemy (" + STRATS[oppStrat] + ")");

    int w = 0, l = 0;
    while (w <= bo / 2 && l <= bo / 2) {
      int won = 0;
      for (int i = 0; i < 3; i++) {
        boolean good = me + STRAT_MOD[st][i] + rng.nextFloat() * 22f
          > opp + STRAT_MOD[oppStrat][i] + rng.nextFloat() * 22f;
        if (good) won++;
        out.add((good ? "✔ " : "✖ ") + PHASES[i] + ": " + pick((good ? GOOD : BAD)[i]));
      }
      if (won >= 2) w++; else l++;
      out.add("Game " + (w + l) + (won >= 2 ? " won" : " lost") + "  (" + w + "-" + l + ")\n");
    }

    boolean win = w > l;
    int gPrize = win ? (bo == 5 ? 300 + o * 25 : bo == 3 ? 150 + o * 12 : 50 + o * 5) : 0;
    int tPrize = win ? (bo == 5 ? 120 + o * 10 : bo == 3 ? 75 + o * 6 : 40 + o * 4)
                     : (bo == 5 ? 45 + o * 4 : bo == 3 ? 30 + o * 3 : 15 + o * 2);

    inc("play");
    if (win) {
      wins++;
      streak++;
      if (streak > bestStreak) bestStreak = streak;
      inc("win");
      if (opp >= 96) inc("big");
      if (bo == 5 && opp >= 98) inc("giant");
    } else {
      losses++;
      streak = 0;
    }

    Card mvp = pickSeriesMvp(win);
    if (mvp != null && win) out.add("★ Series MVP: " + mvp.n + " (" + mvp.r + ")");
    out.add(win ? "Series victory! +" + gPrize + " 💎  +" + tPrize + " ⚡"
                : "Series defeat. +" + tPrize + " ⚡ experience gained");
    lastMatchSub = "vs " + OPPN[o] + " • Bo" + bo;
    save();
    reveal(out, gPrize, tPrize);
  }

  void cup() {
    if (busy) return;
    int me = power();
    if (me == 0) { toast("Fill all five roles first"); return; }
    if (gems < 500) { toast("Entry costs 500 💎"); return; }
    gems -= 500;
    inc("play");
    save();
    head();

    String[] rNames = {"Quarter-final", "Semi-final", "Grand final"};
    int[] bos = {1, 3, 3};
    String[][] pools = {CUP_R0, CUP_R1, CUP_R2};
    int[] base = {84, 90, 95};
    int[] spread = {7, 6, 8};

    List<String> out = new ArrayList<>();
    out.add("── Collegiate Cup Run ──");
    int roundsWon = 0;
    boolean alive = true;

    for (int r = 0; r < 3 && alive; r++) {
      String enemy = pick(pools[r]);
      int oppOvr = base[r] + rng.nextInt(spread[r]);
      int bo = bos[r];
      int w = 0, l = 0;
      out.add("Round " + (r + 1) + " • " + rNames[r] + " (Bo" + bo + ") vs " + enemy + " (" + oppOvr + ")");
      while (w <= bo / 2 && l <= bo / 2) {
        boolean gw = me + rng.nextFloat() * 21f > oppOvr + rng.nextFloat() * 21f;
        if (gw) w++; else l++;
        out.add("Game " + (w + l) + (gw ? " won" : " lost") + "  (" + w + "-" + l + ")");
      }
      alive = w > l;
      if (alive) {
        roundsWon++;
        wins++;
        streak++;
        if (streak > bestStreak) bestStreak = streak;
        inc("win");
        if (oppOvr >= 96) inc("big");
        out.add("✔ Advanced from " + rNames[r] + "!\n");
      } else {
        losses++;
        streak = 0;
        out.add("✖ Eliminated in " + rNames[r] + ".\n");
      }
    }

    int gPrize, tPrize;
    if (roundsWon == 3) {
      cupsWon++;
      gPrize = 3200;
      tPrize = 700;
      Card mvp = pickSeriesMvp(true);
      if (mvp != null) out.add("★ Cup Finals MVP: " + mvp.n + " (" + mvp.r + ")");
      out.add("Champion! +" + gPrize + " 💎  +" + tPrize + " ⚡");
    } else if (roundsWon == 2) {
      gPrize = 1000; tPrize = 350;
      out.add("Runner-up finish! +" + gPrize + " 💎  +" + tPrize + " ⚡");
    } else if (roundsWon == 1) {
      gPrize = 400; tPrize = 180;
      out.add("Semi-final exit. +" + gPrize + " 💎  +" + tPrize + " ⚡");
    } else {
      gPrize = 100; tPrize = 80;
      out.add("Quarter-final exit. +" + gPrize + " 💎  +" + tPrize + " ⚡");
    }

    lastMatchSub = "Collegiate Cup • " + (roundsWon == 3 ? "Champion!" : rNames[Math.min(roundsWon, 2)]);
    save();
    reveal(out, gPrize, tPrize);
  }

  void reveal(List<String> lines, int gPrize, int tPrize) {
    busy = true;
    pendingGems = gPrize;
    pendingTp = tPrize;
    pendingLines.clear();
    pendingLines.addAll(lines);
    pendingIdx = 0;

    logBuffer.clear();
    lastScoreText = "0 : 0";
    if (log != null) log.setText("");
    if (score != null) score.setText(lastScoreText);
    if (matchSub != null) matchSub.setText(lastMatchSub);
    if (skipBtn != null) { paint(skipBtn, true); skipBtn.setEnabled(true); }

    long step = sel[3] == 2 ? 0L : sel[3] == 1 ? 140L : 380L;
    if (step == 0L) {
      flushPending();
      return;
    }
    for (int i = 0; i < lines.size(); i++) {
      String line = lines.get(i);
      handler.postDelayed(() -> {
        if (!busy) return;
        pendingIdx++;
        logBuffer.add(line);
        if (log != null) appendStyled(log, line);
      }, i * step);
    }
    handler.postDelayed(this::flushPending, lines.size() * step + 100L);
  }

  void flushPending() {
    handler.removeCallbacksAndMessages(null);
    if (!busy) return;
    while (pendingIdx < pendingLines.size()) {
      String line = pendingLines.get(pendingIdx++);
      logBuffer.add(line);
      if (log != null && curTab == 2) appendStyled(log, line);
    }
    gems += pendingGems;
    tp += pendingTp;
    pendingGems = 0;
    pendingTp = 0;
    pendingLines.clear();
    pendingIdx = 0;
    busy = false;
    if (skipBtn != null) { paint(skipBtn, false); skipBtn.setEnabled(false); }
    save();
    if (gemPill != null) head();
  }

  void appendStyled(TextView view, String line) {
    int c = line.contains("Champion") || line.contains("★") || line.contains("Runner-up") ? GOLD
      : line.contains("✔") || line.contains(" won") || line.contains("victory") ? GREEN
      : line.contains("✖") || line.contains(" lost") || line.contains("defeat") || line.contains("Eliminated") ? RED
      : line.startsWith("──") || line.startsWith("Draft:") || line.startsWith("Round ") ? BRIGHT
      : Color.WHITE;
    SpannableString s = new SpannableString(line + "\n");
    s.setSpan(new ForegroundColorSpan(c), 0, s.length(), 0);
    view.append(s);

    if (line.startsWith("Game")) {
      int a = line.indexOf('('), b = line.indexOf(')');
      if (a >= 0 && b > a) {
        lastScoreText = line.substring(a + 1, b).replace("-", " : ");
        if (score != null) score.setText(lastScoreText);
      }
    }
    if (view.isAttachedToWindow()) scroll.post(() -> scroll.fullScroll(View.FOCUS_DOWN));
  }

  void showRatesDialog() {
    LinearLayout box = dialogShell("Scout Rates & Guarantees");
    LinearLayout sCard = subPanel(box);
    label(sCard, "Standard Banner (💎 300 / 3,000)", 14, GOLD);
    label(sCard, "SSR: 1%  •  SR: 14%  •  R: 35%  •  Base: 50%\nStar player chance: 25% per regular pull", 12, Color.WHITE);
    LinearLayout bCard = subPanel(box);
    label(bCard, "Balanghai Spotlight (💎 350 / 3,500)", 14, BRIGHT);
    label(bCard, "SSR: 2%  •  SR: 16%  •  R: 37%  •  Base: 45%\nStar player chance: 60% per regular pull", 12, Color.WHITE);
    LinearLayout gCard = subPanel(box);
    label(gCard, "Guarantees & Overflow", 13, GREEN);
    label(gCard, "• Pity: SSR guaranteed within 50 pulls (shared across banners)\n• 10x Slot 10: Guaranteed Star player, SR+ (50% SSR)\n• Duplicates: +1 OVR & +1 Star up to ★5\n• Max-star overflow converts to ⚡ XP + 💎 Gems", 12, Color.WHITE);
    AlertDialog d = new AlertDialog.Builder(this).setView(box).create();
    if (d.getWindow() != null) d.getWindow().setBackgroundDrawable(box(SURF, 16, LINE));
    spacer(box, 6);
    btn(box, "Close", d::dismiss).setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
    d.show();
  }

  void showPullHistory() {
    LinearLayout box = dialogShell("Recent Pull History (" + pullHist.size() + ")");
    ScrollView sv = new ScrollView(this);
    LinearLayout list = new LinearLayout(this);
    list.setOrientation(LinearLayout.VERTICAL);
    if (pullHist.isEmpty()) label(list, "No pulls recorded yet.", 13, MUTED);
    else {
      for (String item : pullHist) {
        int col = item.startsWith("[SSR]") ? GOLD : item.startsWith("[SR]") ? BRIGHT : item.startsWith("[R]") ? BLUE : MUTED;
        label(list, item, 12, col);
      }
    }
    sv.addView(list);
    box.addView(sv, new LinearLayout.LayoutParams(-1, dp(260)));
    AlertDialog d = new AlertDialog.Builder(this).setView(box).create();
    if (d.getWindow() != null) d.getWindow().setBackgroundDrawable(box(SURF, 16, LINE));
    spacer(box, 6);
    btn(box, "Close", d::dismiss).setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
    d.show();
  }

  void showSettings() {
    LinearLayout box = dialogShell("Career Stats & Settings");
    int totalGames = wins + losses;
    int wr = totalGames == 0 ? 0 : Math.round(wins * 100f / totalGames);

    LinearLayout st = subPanel(box);
    label(st, "Series Record: " + wins + "W – " + losses + "L (" + wr + "% WR)", 13, Color.WHITE);
    label(st, "Win Streak: " + streak + "  •  Best Streak: " + bestStreak, 13, GREEN);
    label(st, "Collegiate Cups Won: " + cupsWon, 13, GOLD);
    label(st, "Best Team OVR: " + Math.max(bestOvr, power()) + "  •  Roster: " + cards.size(), 13, BRIGHT);
    label(st, "Total Pulls: " + totalPulls + "  •  Login Streak: Day " + Math.max(1, loginStreak), 12, MUTED);

    AlertDialog d = new AlertDialog.Builder(this).setView(box).create();
    if (d.getWindow() != null) d.getWindow().setBackgroundDrawable(box(SURF, 16, LINE));
    spacer(box, 6);
    Button hap = btn(box, "Haptics: " + (haptics ? "ON" : "OFF"), () -> {});
    paint(hap, haptics);
    hap.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
    hap.setOnClickListener(v -> {
      haptics = !haptics;
      hap.setText("Haptics: " + (haptics ? "ON" : "OFF"));
      paint(hap, haptics);
      save();
    });

    Button reset = btn(box, "Reset Save Data", () -> {
      new AlertDialog.Builder(this)
        .setTitle("Reset all progress?")
        .setMessage("This deletes your roster, diamonds, XP, stats, and missions.")
        .setPositiveButton("Reset", (x, y) -> {
          flushPending();
          p.edit().clear().apply();
          cards.clear(); last.clear(); lastNotes.clear(); pullHist.clear(); logBuffer.clear();
          lastScoreText = "0 : 0";
          lastMatchSub = "Pick your match, then play.";
          load();
          d.dismiss();
          showStarterDialog();
        })
        .setNegativeButton("Cancel", null)
        .show();
    });
    reset.setBackground(box(0xFF7F1D1D, 12, RED));
    reset.setTextColor(Color.WHITE);
    reset.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));

    btn(box, "Close", d::dismiss).setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
    d.show();
  }

  void ssr(List<Card> q, List<String> tags) {
    if (q.isEmpty()) return;
    Card c = q.remove(0);
    String tag = tags.isEmpty() ? "" : tags.remove(0);
    Ssr v = new Ssr(c, tag);
    v.setClickable(true);
    v.setFocusable(true);
    v.setOnClickListener(x -> {
      if (v.age() < 1.6f) return;
      if (v.getParent() instanceof ViewGroup) ((ViewGroup) v.getParent()).removeView(v);
      ssr(q, tags);
    });
    addContentView(v, new ViewGroup.LayoutParams(-1, -1));
    v.postDelayed(() -> buzz(new long[]{0, 60, 40, 220}), 900);
  }

  class Face extends View {
    final Card c;
    final String empty, badge;
    final Paint pt = new Paint(Paint.ANTI_ALIAS_FLAG);

    Face(Card c, String empty, String badge) {
      super(MainActivity.this);
      this.c = c;
      this.empty = empty;
      this.badge = badge;
    }

    @Override protected void onMeasure(int w, int h) {
      int x = MeasureSpec.getSize(w);
      if (x <= 0) x = dp(70);
      setMeasuredDimension(x, (int) (x * 1.45f));
    }

    void say(Canvas g, String s, float size, int color, float x, float y, float max) {
      pt.setColor(color);
      pt.setTextSize(size);
      float n = pt.measureText(s);
      if (n > max && n > 0) pt.setTextSize(size * max / n);
      g.drawText(s, x, y, pt);
    }

    @Override protected void onDraw(Canvas g) {
      float w = getWidth(), h = getHeight(), r = w * 0.1f;
      if (w <= 0 || h <= 0) return;
      pt.setTextAlign(Paint.Align.CENTER);
      pt.setTypeface(FONT);
      pt.setShader(new LinearGradient(0, 0, w, h, c == null ? SURF2 : COL[c.rar], BG, Shader.TileMode.CLAMP));
      g.drawRoundRect(2, 2, w - 2, h - 2, r, r, pt);
      pt.setShader(null);

      pt.setStyle(Paint.Style.STROKE);
      pt.setStrokeWidth(dp(c != null && c.rar == 3 ? 2.5f : 1));
      pt.setColor(c == null ? LINE : c.rar == 3 ? GOLD : COL[c.rar]);
      g.drawRoundRect(2, 2, w - 2, h - 2, r, r, pt);
      pt.setStyle(Paint.Style.FILL);

      if (c == null) {
        say(g, empty, w * 0.18f, MUTED, w / 2f, h / 2f, w * 0.85f);
        return;
      }

      Path q = new Path();
      if (c.t.startsWith("Balanghai")) {
        q.moveTo(w * 0.54f, h * 0.28f);
        q.lineTo(w * 0.54f, h * 0.54f);
        q.lineTo(w * 0.24f, h * 0.54f);
        q.close();
        q.moveTo(w * 0.12f, h * 0.58f);
        q.quadTo(w * 0.5f, h * 0.74f, w * 0.88f, h * 0.52f);
        q.quadTo(w * 0.5f, h * 0.63f, w * 0.12f, h * 0.58f);
      } else {
        q.addCircle(w * 0.5f, h * 0.39f, w * 0.13f, Path.Direction.CW);
        q.moveTo(w * 0.2f, h * 0.66f);
        q.quadTo(w * 0.5f, h * 0.39f, w * 0.8f, h * 0.66f);
        q.close();
      }
      pt.setColor(0x44FFFFFF);
      g.drawPath(q, pt);

      pt.setColor(0xB8000000);
      g.drawRect(3, h * 0.69f, w - 3, h * 0.89f, pt);

      say(g, "" + c.effOvr(), w * 0.24f, Color.WHITE, w * 0.24f, h * 0.16f, w * 0.42f);
      say(g, c.r, w * 0.125f, Color.WHITE, w * 0.72f, h * 0.14f, w * 0.46f);
      say(g, "Lv." + c.lvl, w * 0.11f, GREEN, w * 0.24f, h * 0.245f, w * 0.42f);
      if (c.locked) say(g, "🔒", w * 0.12f, GOLD, w * 0.8f, h * 0.25f, w * 0.25f);

      if (badge != null && !badge.isEmpty()) {
        pt.setColor(0xDD090A10);
        g.drawRoundRect(w * 0.1f, h * 0.5f, w * 0.9f, h * 0.64f, r, r, pt);
        pt.setStyle(Paint.Style.STROKE);
        pt.setStrokeWidth(dp(1));
        pt.setColor(badge.startsWith("NEW") ? GREEN : GOLD);
        g.drawRoundRect(w * 0.1f, h * 0.5f, w * 0.9f, h * 0.64f, r, r, pt);
        pt.setStyle(Paint.Style.FILL);
        say(g, badge, w * 0.12f, badge.startsWith("NEW") ? GREEN : GOLD, w / 2f, h * 0.60f, w * 0.72f);
      }

      say(g, c.n, w * 0.155f, Color.WHITE, w / 2f, h * 0.785f, w * 0.88f);
      say(g, c.t, w * 0.095f, 0xFFD0D3E0, w / 2f, h * 0.86f, w * 0.88f);
      say(g, RAR[c.rar] + (c.stars > 0 ? "  ★" + c.stars : ""), w * 0.105f, c.rar == 3 ? GOLD : Color.WHITE, w / 2f, h * 0.96f, w * 0.88f);
    }
  }

  class Ssr extends View {
    final Card c;
    final String tag;
    final long t0 = SystemClock.uptimeMillis();
    final Paint pt = new Paint(Paint.ANTI_ALIAS_FLAG);
    final float[] vx = new float[140], vy = new float[140];

    Ssr(Card card, String tag) {
      super(MainActivity.this);
      this.c = card;
      this.tag = tag;
      for (int i = 0; i < 140; i++) {
        double a = rng.nextDouble() * 6.283;
        float s = 0.2f + rng.nextFloat() * 0.9f;
        vx[i] = (float) Math.cos(a) * s;
        vy[i] = (float) Math.sin(a) * s;
      }
    }

    float age() { return (SystemClock.uptimeMillis() - t0) / 1000f; }

    void line(Canvas g, String s, float size, float x, float y, float max) {
      pt.setTextSize(size);
      float n = pt.measureText(s);
      if (n > max && n > 0) pt.setTextSize(size * max / n);
      g.drawText(s, x, y, pt);
    }

    @Override protected void onDraw(Canvas g) {
      float t = age(), w = getWidth(), h = getHeight(), x = w / 2f, y = h / 2f;
      if (w <= 0 || h <= 0) { postInvalidateOnAnimation(); return; }
      g.drawColor(0xFF05030A);
      pt.setTextAlign(Paint.Align.CENTER);
      pt.setTypeface(FONT);

      if (t < 0.9f) {
        float r = Math.max(1f, w * (0.1f + 0.5f * t * t));
        pt.setShader(new RadialGradient(x, y, r, new int[]{Color.WHITE, 0xFFB538EB, 0}, null, Shader.TileMode.CLAMP));
        g.drawCircle(x, y, r, pt);
        pt.setShader(null);
      } else {
        float u = t - 0.9f;
        g.save();
        if (u < 0.45f) g.translate(rng.nextInt(31) - 15, rng.nextInt(31) - 15);
        pt.setColor(0x44FFD700);
        for (int i = 0; i < 18; i++) g.drawArc(x - h, y - h, x + h, y + h, i * 20 + u * 25, 8, true, pt);
        pt.setColor(GOLD);
        for (int i = 0; i < 140; i++) {
          g.drawCircle(x + vx[i] * w * u * 1.5f, y + vy[i] * w * u * 1.5f + w * u * u * 0.6f, w * 0.008f, pt);
        }
        line(g, "SSR", w * 0.22f * (1 + 3 * Math.max(0, 0.3f - u)), x, y - w * 0.45f, w * 0.9f);

        float k = Math.min(1, u / 0.7f);
        g.save();
        g.scale((float) Math.abs(Math.cos((1 - k) * Math.PI * 1.5)), 1, x, y);
        pt.setColor(0xFFB8860B);
        g.drawRoundRect(x - w * 0.33f, y - w * 0.36f, x + w * 0.33f, y + w * 0.46f, 40, 40, pt);
        pt.setStyle(Paint.Style.STROKE);
        pt.setStrokeWidth(dp(3));
        pt.setColor(GOLD);
        g.drawRoundRect(x - w * 0.33f, y - w * 0.36f, x + w * 0.33f, y + w * 0.46f, 40, 40, pt);
        pt.setStyle(Paint.Style.FILL);

        pt.setColor(0x30FFFFFF);
        if (c.t.startsWith("Balanghai")) {
          Path q = new Path();
          q.moveTo(x + w * 0.05f, y - w * 0.26f);
          q.lineTo(x + w * 0.05f, y - w * 0.05f);
          q.lineTo(x - w * 0.14f, y - w * 0.05f);
          q.close();
          g.drawPath(q, pt);
        }

        pt.setColor(Color.WHITE);
        line(g, "" + c.effOvr(), w * 0.22f, x, y + w * 0.02f, w * 0.56f);
        line(g, c.n, w * 0.085f, x, y + w * 0.18f, w * 0.58f);
        line(g, c.r + " · " + c.t, w * 0.045f, x, y + w * 0.28f, w * 0.58f);
        if (!tag.isEmpty()) {
          pt.setColor(GOLD);
          line(g, tag, w * 0.048f, x, y + w * 0.38f, w * 0.56f);
        }
        g.restore();

        pt.setColor(Color.WHITE);
        if (u > 0.7f) line(g, "Tap to continue", w * 0.042f, x, y + w * 0.62f, w * 0.8f);
        g.restore();
        if (u < 0.5f) g.drawColor(Color.argb((int) (255 * (1 - u * 2)), 255, 255, 255));
      }
      postInvalidateOnAnimation();
    }
  }
}