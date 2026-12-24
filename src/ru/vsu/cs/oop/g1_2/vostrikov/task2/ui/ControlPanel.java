package ru.vsu.cs.oop.g1_2.vostrikov.task2.ui;

import ru.vsu.cs.oop.g1_2.vostrikov.task2.color.GradientMode;

import javax.swing.*;
import java.awt.*;

/** Панель управления: все параметры live, наружу — только геттеры и события. */
public final class ControlPanel extends JPanel {
    private static final int DEFAULT_XC = DrawingPanel.SIZE / 2;
    private static final int DEFAULT_YC = DrawingPanel.SIZE / 2;

    private final ControlPanelListener listener;
    private final SliderField centerX, centerY, radius, startAngle, sweep;
    private final ColorChooserButton centerColor, edgeColor;
    private final JComboBox<GradientMode> modeBox;
    private final JComboBox<Preset> presetBox;
    private final JCheckBox gridCheck, animateCheck;
    private boolean silent;

    public ControlPanel(ControlPanelListener listener) {
        this.listener = listener;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(UiTheme.SURFACE);
        setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
        setPreferredSize(new Dimension(300, 830));

        centerX    = new SliderField("Центр X", 0, DrawingPanel.SIZE - 1, DEFAULT_XC, "", this::fire);
        centerY    = new SliderField("Центр Y", 0, DrawingPanel.SIZE - 1, DEFAULT_YC, "", this::fire);
        radius     = new SliderField("Радиус", 0, 330, 200, " px", this::fire);
        startAngle = new SliderField("Начальный угол", 0, 360, 0, "°", this::fire);
        sweep      = new SliderField("Угол раствора", 0, 360, 270, "°", this::fire);

        centerColor = new ColorChooserButton("Цвет центра", 0xFFD400, this::fire);
        edgeColor   = new ColorChooserButton("Цвет края", 0xD50000, this::fire);

        modeBox = new JComboBox<>(GradientMode.values());
        styleCombo(modeBox);
        modeBox.addActionListener(e -> fire());

        presetBox = new JComboBox<>(PRESETS);
        styleCombo(presetBox);
        presetBox.setSelectedIndex(3); // рефлекс 270° — совпадает с параметрами по умолчанию
        presetBox.addActionListener(e -> {
            if (silent) return;
            Preset p = (Preset) presetBox.getSelectedItem();
            if (p != null) {
                p.applyTo(this);
                listener.parametersChanged();
            }
        });

        gridCheck = check("Координатная сетка");
        gridCheck.addActionListener(e -> fire());
        animateCheck = check("Вращение сектора");
        animateCheck.addActionListener(e -> listener.animationToggled(animateCheck.isSelected()));

        add(section("Пресеты"));
        addFull(presetBox, 30);
        add(gap());
        add(section("Геометрия"));
        addFull(centerX, 52);
        addFull(centerY, 52);
        addFull(radius, 52);
        addFull(startAngle, 52);
        addFull(sweep, 52);
        add(gap());
        add(section("Цвет и интерполяция"));
        addFull(modeBox, 30);
        add(Box.createVerticalStrut(8));
        JPanel colorsRow = new JPanel(new GridLayout(1, 2, 8, 0));
        colorsRow.setBackground(UiTheme.SURFACE);
        colorsRow.add(centerColor);
        colorsRow.add(edgeColor);
        addFull(colorsRow, 36);
        add(gap());
        add(section("Отображение"));
        addFull(gridCheck, 26);
        addFull(animateCheck, 26);
        add(gap());
        add(section("Действия"));
        JButton reset = button("Сброс", UiTheme.SURFACE_2, UiTheme.TEXT);
        reset.addActionListener(e -> listener.resetRequested());
        JButton rnd = button("Случайный сектор", UiTheme.ACCENT_2, UiTheme.BG);
        rnd.addActionListener(e -> listener.randomizeRequested());
        JButton exp = button("Экспорт PNG", UiTheme.ACCENT, UiTheme.BG);
        exp.addActionListener(e -> listener.exportRequested());
        addFull(reset, 34);
        add(Box.createVerticalStrut(6));
        addFull(rnd, 34);
        add(Box.createVerticalStrut(6));
        addFull(exp, 34);
    }

    // ---- getters ----
    public int centerX() { return centerX.value(); }
    public int centerY() { return centerY.value(); }
    public int radius() { return radius.value(); }
    public int startAngle() { return startAngle.value(); }
    public int sweepAngle() { return sweep.value(); }
    public int centerColorRgb() { return centerColor.rgb(); }
    public int edgeColorRgb() { return edgeColor.rgb(); }
    public GradientMode mode() { return (GradientMode) modeBox.getSelectedItem(); }
    public boolean gridEnabled() { return gridCheck.isSelected(); }

    // ---- программные установки (без событий) ----
    public void setCenter(int x, int y) { centerX.setValue(x); centerY.setValue(y); }
    public void setRadius(int r) { radius.setValue(r); }
    public void setStartAngle(int a) { startAngle.setValue(a); }
    public void setSweep(int a) { sweep.setValue(a); }

    public void applyPreset(int xc, int yc, int r, int start, int sw, int c0, int c1) {
        setCenter(xc, yc);
        setRadius(r);
        setStartAngle(start);
        setSweep(sw);
        centerColor.setRgb(c0);
        edgeColor.setRgb(c1);
    }

    public void applyDefaults() {
        applyPreset(DEFAULT_XC, DEFAULT_YC, 200, 0, 270, 0xFFD400, 0xD50000);
        silent = true;
        modeBox.setSelectedIndex(0);
        silent = false;
    }

    /** Пометить пресет как «пользовательский» после ручных правок. */
    public void markCustom() {
        silent = true;
        presetBox.setSelectedIndex(-1);
        silent = false;
    }

    private void fire() {
        if (silent) return;
        markCustom();
        listener.parametersChanged();
    }

    // ---- оформление ----
    private void addFull(JComponent c, int height) {
        c.setAlignmentX(LEFT_ALIGNMENT);
        c.setMaximumSize(new Dimension(Integer.MAX_VALUE, height));
        add(c);
    }

    private static Component gap() { return Box.createVerticalStrut(8); }

    private static JLabel section(String text) {
        JLabel l = new JLabel(text.toUpperCase());
        l.setFont(UiTheme.LABEL.deriveFont(Font.BOLD, 11f));
        l.setForeground(UiTheme.ACCENT_2);
        l.setBorder(BorderFactory.createEmptyBorder(6, 0, 4, 0));
        l.setAlignmentX(LEFT_ALIGNMENT);
        return l;
    }

    private static JCheckBox check(String text) {
        JCheckBox c = new JCheckBox(text);
        c.setBackground(UiTheme.SURFACE);
        c.setForeground(UiTheme.TEXT);
        c.setFont(UiTheme.LABEL);
        c.setFocusPainted(false);
        return c;
    }

    private static <T> void styleCombo(JComboBox<T> box) {
        box.setBackground(UiTheme.SURFACE_2);
        box.setForeground(UiTheme.TEXT);
        box.setFont(UiTheme.LABEL);
        box.setFocusable(false);
        box.setBorder(BorderFactory.createLineBorder(UiTheme.BORDER));
        box.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                                                          int index, boolean sel, boolean focus) {
                JLabel l = (JLabel) super.getListCellRendererComponent(list, value, index, sel, focus);
                l.setBackground(sel ? UiTheme.SURFACE_2 : UiTheme.SURFACE);
                l.setForeground(UiTheme.TEXT);
                l.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
                return l;
            }
        });
    }

    private static JButton button(String text, Color bg, Color fg) {
        JButton b = new JButton(text);
        b.setBackground(bg);
        b.setForeground(fg);
        b.setFont(UiTheme.LABEL.deriveFont(Font.BOLD));
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        b.getModel().addChangeListener(e -> {
            ButtonModel m = b.getModel();
            b.setBackground(m.isPressed() ? bg.darker() : m.isRollover() ? brighter(bg) : bg);
        });
        return b;
    }

    private static Color brighter(Color c) {
        return new Color(Math.min(255, c.getRed() + 28),
                Math.min(255, c.getGreen() + 28),
                Math.min(255, c.getBlue() + 28));
    }

    // ---- пресеты: инкапсулированные неизменяемые наборы параметров ----
    private static final class Preset {
        final String name;
        final int xc, yc, r, start, sweep, c0, c1;

        Preset(String name, int xc, int yc, int r, int start, int sweep, int c0, int c1) {
            this.name = name;
            this.xc = xc; this.yc = yc; this.r = r;
            this.start = start; this.sweep = sweep;
            this.c0 = c0; this.c1 = c1;
        }

        void applyTo(ControlPanel p) { p.applyPreset(xc, yc, r, start, sweep, c0, c1); }

        @Override public String toString() { return name; }
    }

    private static final int CX = DrawingPanel.SIZE / 2;
    private static final Preset[] PRESETS = {
            new Preset("Четверть · 0°–90°",        CX, CX, 210,   0,  90, 0xFFD400, 0xD50000),
            new Preset("Через ноль · 330° + 60°",  CX, CX, 210, 330,  60, 0x00E5FF, 0x2962FF),
            new Preset("Полукруг · 180°",          CX, CX, 210,  90, 180, 0xFFFFFF, 0xAA00FF),
            new Preset("Рефлекс · 270°",           CX, CX, 210,   0, 270, 0xAEEA00, 0x00C853),
            new Preset("Полный круг · 360°",       CX, CX, 210,   0, 360, 0xFFFFFF, 0xFF6D00),
            new Preset("Узкий · 20°",              CX, CX, 250, 200,  20, 0xFF80AB, 0x6200EA),
            new Preset("Крошечный · r = 8",        CX, CX,   8,   0, 270, 0xFFFFFF, 0xD50000),
    };
}