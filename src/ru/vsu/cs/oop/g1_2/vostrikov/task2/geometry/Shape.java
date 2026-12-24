package ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry;


public interface Shape {
    boolean contains(int x, int y);
    Bounds bounds();
}