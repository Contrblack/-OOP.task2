package ru.vsu.cs.oop.g1_2.vostrikov.task2.rasterization;

import java.util.Objects;

// Декоратор считает закрашенные пиксели,  а запись делает нижележащий врайтер
public final class CountingPixelWriter implements PixelWriter {
    private final PixelWriter delegate;
    private long count;

    public CountingPixelWriter(PixelWriter delegate) {
        this.delegate = Objects.requireNonNull(delegate, "delegate");
    }

    @Override
    public void setPixel(int x, int y, int rgb) {
        delegate.setPixel(x, y, rgb);
        count++;
    }

    public long count() { return count; }
}
