package ru.vsu.cs.oop.g1_2.vostrikov.task2.ui;

import javax.swing.*;
import java.awt.*;

/** Кнопка-свотч: хранит выбранный цвет и открывает JColorChooser по клику. */
public final class ColorChooserButton extends JButton {
    private int rgb;

    public ColorChooserButton(String title, int initialRgb, Runnable onChanged) {
        super(title);
        this.rgb = initialRgb & 0xFFFFFF;
        setFocusPainted(false);
        setOpaque(true);
        setFont(UiTheme.LABEL.deriveFont(Font.BOLD));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setBorder(BorderFactory.createLineBorder(UiTheme.BORDER, 1));
        applyStyle();
        addActionListener(e -> {
            Color chosen = JColorChooser.showDialog(this, "Выберите цвет", new Color(rgb));
            if (chosen != null) {
                setRgb(chosen.getRGB());
                onChanged.run();
            }
        });
    }

    public int rgb() { return rgb; }

    /** Программная установка без запуска обработчиков. */
    public void setRgb(int rgb) {
        this.rgb = rgb & 0xFFFFFF;
        applyStyle();
    }

    private void applyStyle() {
        Color bg = new Color(rgb);
        setBackground(bg);
        double lum = 0.299 * bg.getRed() + 0.587 * bg.getGreen() + 0.114 * bg.getBlue();
        setForeground(lum > 140 ? UiTheme.BG : UiTheme.TEXT);
    }
}
