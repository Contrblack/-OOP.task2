package ru.vsu.cs.oop.g1_2.vostrikov.task2.ui;

import ru.vsu.cs.oop.g1_2.vostrikov.task2.rasterization.CountingPixelWriter;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.rasterization.Rasterizer;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

/**
 * Холст: хранит растр, рисует фон и сетку попиксельно (требование задачи —
 * только установка пикселя), отдаёт жесты наружу через CanvasListener.
 */
public final class DrawingPanel extends JPanel {
    public static final int SIZE = 680;

    private final BufferedImage image;
    private boolean gridEnabled;
    private CanvasListener listener;

    public DrawingPanel() {
        image = new BufferedImage(SIZE, SIZE, BufferedImage.TYPE_INT_RGB);
        setPreferredSize(new Dimension(SIZE, SIZE));
        setBackground(UiTheme.BG);
        setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));

        MouseAdapter ma = new MouseAdapter() {
            @Override public void mousePressed(MouseEvent e) { drag(e); }
            @Override public void mouseDragged(MouseEvent e) { drag(e); }
            @Override public void mouseWheelMoved(MouseWheelEvent e) {
                if (listener == null) return;
                int d = -e.getWheelRotation() * 6;
                if (e.isShiftDown()) listener.startAngleWheel(d);
                else if (e.isControlDown()) listener.sweepWheel(d);
                else listener.radiusWheel(d);
            }
        };
        addMouseListener(ma);
        addMouseMotionListener(ma);
        addMouseWheelListener(ma);
    }

    private void drag(MouseEvent e) {
        if (listener != null) {
            listener.centerMoved(Math.max(0, Math.min(SIZE - 1, e.getX())),
                    Math.max(0, Math.min(SIZE - 1, e.getY())));
        }
    }

    public void setCanvasListener(CanvasListener listener) { this.listener = listener; }
    public void setGridEnabled(boolean gridEnabled) { this.gridEnabled = gridEnabled; }

    /** Полная перерисовка: фон, сетка, фигура. Возвращает число пикселей фигуры. */
    public long render(Rasterizer rasterizer) {
        int bg = UiTheme.CANVAS_BG.getRGB();
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                image.setRGB(x, y, bg);
            }
        }
        if (gridEnabled) drawGrid();
        CountingPixelWriter counter = new CountingPixelWriter(image::setRGB);
        rasterizer.rasterize(counter, SIZE, SIZE);
        repaint();
        return counter.count();
    }

    private void drawGrid() {
        int c = UiTheme.GRID.getRGB();
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                if ((x % 60 == 0 || y % 60 == 0) && (x + y) % 4 < 2) {
                    image.setRGB(x, y, c);
                }
            }
        }
    }

    /** Экспорт текущего состояния растра. */
    public void exportPng(File file) throws IOException {
        ImageIO.write(image, "png", file);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int x = Math.max(0, (getWidth() - SIZE) / 2);
        int y = Math.max(0, (getHeight() - SIZE) / 2);
        g.drawImage(image, x, y, null);
        g.setColor(UiTheme.BORDER);
        g.drawRect(x - 1, y - 1, SIZE + 1, SIZE + 1);
    }
}