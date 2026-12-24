package ru.vsu.cs.oop.g1_2.vostrikov.task2.rasterization;


@FunctionalInterface
public interface Rasterizer {
    void rasterize(PixelWriter writer, int width, int height);
}
