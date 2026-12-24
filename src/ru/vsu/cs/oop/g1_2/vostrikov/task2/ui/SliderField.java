package ru.vsu.cs.oop.g1_2.vostrikov.task2.ui;

import javax.swing.*;
import javax.swing.plaf.basic.BasicSliderUI;
import java.awt.*;

/** Подписанный слайдер с live-значением. Инкапсулирует состояние и события. */
public final class SliderField extends JPanel {
    private final JSlider slider;
    private final JLabel valueLabel;
    private final String unit;
    private boolean silent; // защита от рекурсивных событий при программной установке

    public SliderField(String title, int min, int max, int value, String unit, Runnable onChanged) {
        this.unit = unit;
        setLayout(new BorderLayout(6, 2));
        setBackground(UiTheme.SURFACE);

        JLabel nameLabel = new JLabel(title);
        nameLabel.setForeground(UiTheme.TEXT_DIM);
        nameLabel.setFont(UiTheme.LABEL);
        valueLabel = new JLabel(value + unit, SwingConstants.RIGHT);
        valueLabel.setForeground(UiTheme.ACCENT);
        valueLabel.setFont(UiTheme.MONO);

        JPanel head = new JPanel(new BorderLayout());
        head.setBackground(UiTheme.SURFACE);
        head.add(nameLabel, BorderLayout.WEST);
        head.add(valueLabel, BorderLayout.EAST);

        slider = new JSlider(min, max, value);
        styleSlider(slider);
        slider.addChangeListener(e -> {
            valueLabel.setText(slider.getValue() + unit);
            if (!silent) onChanged.run();
        });

        add(head, BorderLayout.NORTH);
        add(slider, BorderLayout.CENTER);
    }

    public int value() { return slider.getValue(); }

    /** Программная установка без запуска обработчиков; значение обрезается диапазоном. */
    public void setValue(int v) {
        silent = true;
        slider.setValue(Math.max(slider.getMinimum(), Math.min(slider.getMaximum(), v)));
        valueLabel.setText(slider.getValue() + unit);
        silent = false;
    }

    private static void styleSlider(JSlider s) {
        s.setOpaque(false);
        s.setFocusable(false);
        s.setUI(new BasicSliderUI(s) {
            @Override
            protected Dimension getThumbSize() { return new Dimension(14, 14); }

            @Override
            public void paintTrack(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Rectangle t = trackRect;
                int cy = t.y + t.height / 2;
                g2.setColor(UiTheme.BORDER);
                g2.fillRoundRect(t.x, cy - 2, t.width, 4, 4, 4);
                int thumbX = thumbRect.x + thumbRect.width / 2;
                g2.setColor(UiTheme.ACCENT_2);
                g2.fillRoundRect(t.x, cy - 2, Math.max(0, thumbX - t.x), 4, 4, 4);
                g2.dispose();
            }

            @Override
            public void paintThumb(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(UiTheme.ACCENT);
                g2.fillOval(thumbRect.x, thumbRect.y, thumbRect.width, thumbRect.height);
                g2.setColor(UiTheme.BG);
                g2.drawOval(thumbRect.x, thumbRect.y, thumbRect.width - 1, thumbRect.height - 1);
                g2.dispose();
            }

            @Override
            public void paintFocus(Graphics g) { }
        });
    }
}
