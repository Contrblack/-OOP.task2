package ru.vsu.cs.oop.g1_2.vostrikov.task2.rasterization;

@FunctionalInterface
public interface PixelWriter {
    void setPixel(int x, int y, int rgb);
}