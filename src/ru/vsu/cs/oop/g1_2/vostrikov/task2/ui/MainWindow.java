package ru.vsu.cs.oop.g1_2.vostrikov.task2.ui;

import ru.vsu.cs.oop.g1_2.vostrikov.task2.color.ColorInterpolator;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.color.RgbColor;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry.AngleRange;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry.Circle;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry.Sector;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.rasterization.SectorRasterizer;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;
import java.util.Random;

/** Контроллер приложения: связывает холст, панель управления и модель. */
public final class MainWindow extends JFrame implements ControlPanelListener, CanvasListener {
    private final DrawingPanel canvas = new DrawingPanel();
    private final ControlPanel controls;
    private final JLabel status = new JLabel(" ");
    private final Timer animationTimer;
    private final Random random = new Random();

    public MainWindow() {
        super("Задача 2.7 — заполнение сектора окружности");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setBackground(UiTheme.BG);
        setLayout(new BorderLayout());

        controls = new ControlPanel(this);
        canvas.setCanvasListener(this);

        add(buildHeader(), BorderLayout.NORTH);
        JPanel canvasWrap = new JPanel(new GridBagLayout());
        canvasWrap.setBackground(UiTheme.BG);
        canvasWrap.add(canvas);
        add(canvasWrap, BorderLayout.CENTER);
        add(buildControlsScroll(), BorderLayout.EAST);
        add(buildStatusBar(), BorderLayout.SOUTH);

        animationTimer = new Timer(33, e -> {
            controls.setStartAngle((controls.startAngle() + 2) % 360);
            redraw();
        });
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { animationTimer.stop(); }
        });

        redraw();
        pack();
        setMinimumSize(new Dimension(1040, 740));
        setLocationRelativeTo(null);
    }

    /** Сборка модели из параметров и перерисовка. */
    private void redraw() {
        long t0 = System.nanoTime();
        Sector sector = new Sector(
                new Circle(controls.centerX(), controls.centerY(), controls.radius()),
                new AngleRange(controls.startAngle(), controls.sweepAngle()));
        ColorInterpolator colors = controls.mode().create(sector,
                new RgbColor(controls.centerColorRgb()), new RgbColor(controls.edgeColorRgb()));
        canvas.setGridEnabled(controls.gridEnabled());
        long pixels = canvas.render(new SectorRasterizer(sector, colors));
        double ms = (System.nanoTime() - t0) / 1_000_000.0;
        status.setText(String.format("Пикселей: %,d   ·   %.1f мс   ·   r = %d   ·   углы: %d° → %d°",
                pixels, ms, controls.radius(), controls.startAngle(),
                controls.startAngle() + controls.sweepAngle()));
    }

    // ---- ControlPanelListener ----
    @Override public void parametersChanged() { redraw(); }

    @Override public void resetRequested() {
        controls.applyDefaults();
        controls.markCustom();
        redraw();
    }

    @Override public void randomizeRequested() {
        int size = DrawingPanel.SIZE;
        int xc = 120 + random.nextInt(size - 240);
        int yc = 120 + random.nextInt(size - 240);
        int r = 50 + random.nextInt(260);
        int start = random.nextInt(360);
        int sw = 15 + random.nextInt(346);
        float hue = random.nextFloat();
        Color c0 = Color.getHSBColor(hue, 0.85f, 1.0f);
        Color c1 = Color.getHSBColor((hue + 0.35f + random.nextFloat() * 0.3f) % 1f, 0.9f, 0.85f);
        controls.applyPreset(xc, yc, r, start, sw, c0.getRGB(), c1.getRGB());
        controls.markCustom();
        redraw();
    }

    @Override public void exportRequested() {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("sector.png"));
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
        File f = chooser.getSelectedFile();
        if (!f.getName().toLowerCase().endsWith(".png")) {
            f = new File(f.getParentFile(), f.getName() + ".png");
        }
        try {
            canvas.exportPng(f);
            status.setText("Сохранено: " + f.getAbsolutePath());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Не удалось сохранить файл:\n" + ex.getMessage(),
                    "Ошибка экспорта", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override public void animationToggled(boolean enabled) {
        if (enabled) animationTimer.start();
        else animationTimer.stop();
    }

    // ---- CanvasListener ----
    @Override public void centerMoved(int x, int y) {
        controls.setCenter(x, y);
        controls.markCustom();
        redraw();
    }

    @Override public void radiusWheel(int delta) {
        controls.setRadius(controls.radius() + delta);
        controls.markCustom();
        redraw();
    }

    @Override public void startAngleWheel(int delta) {
        controls.setStartAngle(Math.floorMod(controls.startAngle() + delta, 360));
        controls.markCustom();
        redraw();
    }

    @Override public void sweepWheel(int delta) {
        controls.setSweep(controls.sweepAngle() + delta);
        controls.markCustom();
        redraw();
    }

    // ---- сборка интерфейса ----
    private JComponent buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UiTheme.SURFACE);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, UiTheme.ACCENT_2),
                BorderFactory.createEmptyBorder(10, 16, 10, 16)));
        JLabel title = new JLabel("<html><span style='color:#FFD400;'>2.7</span>"
                + "&nbsp; Заполнение сектора окружности</html>");
        title.setFont(UiTheme.TITLE);
        title.setForeground(UiTheme.TEXT);
        JLabel hint = new JLabel("ЛКМ — центр · колесо — радиус · Shift+колесо — старт · Ctrl+колесо — раствор");
        hint.setFont(UiTheme.LABEL);
        hint.setForeground(UiTheme.TEXT_DIM);
        header.add(title, BorderLayout.WEST);
        header.add(hint, BorderLayout.EAST);
        return header;
    }

    private JComponent buildControlsScroll() {
        JScrollPane scroll = new JScrollPane(controls,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.setBorder(null);
        scroll.setPreferredSize(new Dimension(312, DrawingPanel.SIZE));
        scroll.getViewport().setBackground(UiTheme.SURFACE);
        JScrollBar bar = scroll.getVerticalScrollBar();
        bar.setPreferredSize(new Dimension(10, 0));
        bar.setUnitIncrement(16);
        bar.setBackground(UiTheme.SURFACE);
        bar.setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                thumbColor = UiTheme.BORDER;
                trackColor = UiTheme.SURFACE;
            }
            @Override protected JButton createDecreaseButton(int o) { return zeroButton(); }
            @Override protected JButton createIncreaseButton(int o) { return zeroButton(); }
            private JButton zeroButton() {
                JButton b = new JButton();
                b.setPreferredSize(new Dimension(0, 0));
                b.setEnabled(false);
                return b;
            }
            @Override
            protected void paintThumb(Graphics g, JComponent c, Rectangle r) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(isThumbRollover() ? UiTheme.ACCENT_2 : UiTheme.BORDER);
                g2.fillRoundRect(r.x + 3, r.y + 2, r.width - 6, r.height - 4, 6, 6);
                g2.dispose();
            }
            @Override
            protected void paintTrack(Graphics g, JComponent c, Rectangle r) {
                g.setColor(UiTheme.SURFACE);
                g.fillRect(r.x, r.y, r.width, r.height);
            }
        });
        return scroll;
    }

    private JComponent buildStatusBar() {
        status.setFont(UiTheme.MONO);
        status.setForeground(UiTheme.TEXT_DIM);
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(UiTheme.SURFACE);
        bar.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
        bar.add(status, BorderLayout.WEST);
        return bar;
    }
}