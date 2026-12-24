package ru.vsu.cs.oop.g1_2.vostrikov.task2.ui;

/** События панели управления наружу (инверсия зависимостей). */
public interface ControlPanelListener {
    void parametersChanged();
    void resetRequested();
    void randomizeRequested();
    void exportRequested();
    void animationToggled(boolean enabled);
}
