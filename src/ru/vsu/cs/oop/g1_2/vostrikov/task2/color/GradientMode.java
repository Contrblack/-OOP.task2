package ru.vsu.cs.oop.g1_2.vostrikov.task2.color;

import ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry.Sector;


public enum GradientMode {
    RADIAL("Радиальная") {
        @Override
        public ColorInterpolator create(Sector sector, RgbColor a, RgbColor b) {
            return new RadialGradient(sector.circle(), a, b);
        }
    },
    ANGULAR("Угловая") {
        @Override
        public ColorInterpolator create(Sector sector, RgbColor a, RgbColor b) {
            return new AngularGradient(sector.circle(), sector.angles(), a, b);
        }
    },
    SOLID("Однотонная") {
        @Override
        public ColorInterpolator create(Sector sector, RgbColor a, RgbColor b) {
            return new SolidColor(a);
        }
    };

    private final String title;

    GradientMode(String title) { this.title = title; }

    public abstract ColorInterpolator create(Sector sector, RgbColor a, RgbColor b);

    @Override
    public String toString() { return title; }
}