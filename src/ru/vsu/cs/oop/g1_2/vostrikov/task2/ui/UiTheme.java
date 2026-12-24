package ru.vsu.cs.oop.g1_2.vostrikov.task2.ui;

import java.awt.Color;
import java.awt.Font;

/** Единый источник оформления: палитра и шрифты приложения. */
public final class UiTheme {
    public static final Color BG        = new Color(0x14151B);
    public static final Color SURFACE   = new Color(0x1E1F26);
    public static final Color SURFACE_2 = new Color(0x262833);
    public static final Color BORDER    = new Color(0x343747);
    public static final Color TEXT      = new Color(0xE8E9F0);
    public static final Color TEXT_DIM  = new Color(0x9A9DB0);
    public static final Color ACCENT    = new Color(0xFFD400);
    public static final Color ACCENT_2  = new Color(0x00E5FF);
    public static final Color CANVAS_BG = new Color(0x1E1F26);
    public static final Color GRID      = new Color(0x2C2F3C);

    public static final Font TITLE = new Font(Font.SANS_SERIF, Font.BOLD, 18);
    public static final Font LABEL = new Font(Font.SANS_SERIF, Font.PLAIN, 13);
    public static final Font MONO  = new Font(Font.MONOSPACED, Font.PLAIN, 12);

    private UiTheme() { }
}
