package com.miguelveloso.pocomonochrome;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(9,9,9), panel = Color.rgb(22,22,22), fg = Color.rgb(245,245,245), muted = Color.rgb(175,175,175);
    private SharedPreferences prefs;
    private TextView progress;
    private final ArrayList<CheckBox> checks = new ArrayList<>();

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);
        getWindow().getDecorView().setSystemUiVisibility(0);
        prefs = getSharedPreferences("setup", MODE_PRIVATE);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(bg);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(28), dp(20), dp(32));
        scroll.addView(root);

        TextView eyebrow = text("POCO X3 PRO  •  MIUI  •  GUIA DE CONFIGURAÇÃO", 11, muted, false);
        root.addView(eyebrow);
        TextView title = text("POCO\nMONOCHROME", 34, fg, true);
        title.setPadding(0, dp(12), 0, dp(6));
        root.addView(title);
        root.addView(text("Personalização escura, minimalista e monocromática.", 15, muted, false));

        addCard(root, "SEU PAPEL DE PAREDE ESTÁ PROTEGIDO",
                "Este aplicativo não troca, baixa, edita nem aplica wallpaper. Ele também não precisa de root nem permissões especiais.");

        progress = text("", 14, fg, true);
        progress.setPadding(0, dp(18), 0, dp(8));
        root.addView(progress);

        addSection(root, "1. APLICATIVOS");
        addLink(root, "Instalar Niagara Launcher", "https://play.google.com/store/apps/details?id=bitpit.launcher");
        addLink(root, "Instalar Whicons (opcional)", "https://play.google.com/store/apps/details?id=com.whicons.iconpack");
        addLink(root, "Instalar KWGT (opcional)", "https://play.google.com/store/apps/details?id=org.kustom.widget");

        addSection(root, "2. CONFIGURAR A TELA INICIAL");
        addTask(root, "Definir Niagara como launcher padrão", "Abra o Niagara e aceite defini-lo como tela inicial.");
        addTask(root, "Escolher de 4 a 6 apps favoritos", "Telefone, mensagens, câmera e os apps que você mais usa.");
        addTask(root, "Ativar aparência escura", "Nas opções de aparência do Niagara, escolha tema escuro e texto claro, se disponível.");
        addTask(root, "Aplicar Whicons (opcional)", "Use o seletor de ícones, caso esteja disponível.");

        addSection(root, "3. AJUSTES DA MIUI");
        addTask(root, "Ativar modo escuro", "Configurações → Tela → Modo escuro. O caminho pode variar.");
        addTask(root, "Escolher taxa de atualização", "120 Hz para fluidez ou 60 Hz para priorizar bateria.");
        addTask(root, "Ajustar animações (opcional)", "Experimente 0,5x nas três escalas; volte a 1x se não gostar.");

        addSection(root, "4. ACABAMENTO");
        addTask(root, "Criar relógio minimalista no KWGT (opcional)", "Hora branca, data cinza e sem elementos coloridos.");
        addTask(root, "Conferir o resultado", "Confira notificações, atalhos e se o wallpaper continua igual.");

        addCard(root, "LIMITES DO ANDROID",
                "Este é um assistente, não um instalador silencioso. O Android exige sua confirmação para instalar apps, trocar o launcher e alterar configurações protegidas. Faça cada mudança diretamente no aparelho.");

        Button reset = new Button(this);
        reset.setText("ZERAR CHECKLIST");
        reset.setTextColor(fg);
        reset.setBackgroundTintList(android.content.res.ColorStateList.valueOf(panel));
        reset.setOnClickListener(v -> {
            prefs.edit().clear().apply();
            for (CheckBox c : checks) c.setChecked(false);
            updateProgress();
        });
        root.addView(reset);
        root.addView(text("POCO X3 Pro usa tela IPS LCD. O modo escuro é visual e não oferece a economia típica de AMOLED.", 12, muted, false));
        setContentView(scroll);
        updateProgress();
    }

    private void addSection(LinearLayout root, String label) {
        TextView t = text(label, 13, muted, true);
        t.setPadding(0, dp(22), 0, dp(8));
        root.addView(t);
    }

    private void addTask(LinearLayout root, String label, String detail) {
        LinearLayout wrap = new LinearLayout(this);
        wrap.setOrientation(LinearLayout.VERTICAL);
        wrap.setPadding(dp(12), dp(8), dp(12), dp(8));
        GradientDrawable taskBg = new GradientDrawable();
        taskBg.setColor(panel);
        taskBg.setCornerRadius(dp(14));
        wrap.setBackground(taskBg);
        CheckBox box = new CheckBox(this);
        box.setText(label);
        box.setTextColor(fg);
        box.setTextSize(15);
        box.setButtonTintList(android.content.res.ColorStateList.valueOf(fg));
        box.setChecked(prefs.getBoolean("task_"+checks.size(), false));
        int index = checks.size();
        box.setOnCheckedChangeListener((button, checked) -> {
            prefs.edit().putBoolean("task_"+index, checked).apply();
            updateProgress();
        });
        checks.add(box);
        wrap.addView(box);
        TextView sub = text(detail, 12, muted, false);
        sub.setPadding(dp(34), 0, dp(4), dp(5));
        wrap.addView(sub);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.bottomMargin = dp(7);
        root.addView(wrap, lp);
    }

    private void addLink(LinearLayout root, String label, String url) {
        Button b = new Button(this);
        b.setText(label + "  ↗");
        b.setTextColor(Color.BLACK);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.WHITE));
        b.setOnClickListener(v -> {
            try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url))); }
            catch (Exception ignored) { }
        });
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.bottomMargin = dp(7);
        root.addView(b, lp);
    }

    private void addCard(LinearLayout root, String heading, String body) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(15), dp(13), dp(15), dp(13));
        GradientDrawable cardBg = new GradientDrawable();
        cardBg.setColor(panel);
        cardBg.setCornerRadius(dp(16));
        card.setBackground(cardBg);
        TextView h = text(heading, 12, fg, true);
        card.addView(h);
        TextView p = text(body, 13, muted, false);
        p.setPadding(0, dp(6), 0, 0);
        card.addView(p);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.topMargin = dp(14);
        root.addView(card, lp);
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private void updateProgress() {
        if (progress == null) return;
        int done = 0;
        for (CheckBox c : checks) if (c.isChecked()) done++;
        progress.setText("PROGRESSO  •  " + done + " / " + checks.size() + " ETAPAS");
    }

    private int dp(int value) { return (int)(value * getResources().getDisplayMetrics().density + 0.5f); }
}