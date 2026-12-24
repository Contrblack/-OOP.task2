package ru.vsu.cs.oop.g1_2.vostrikov.task2;

//2.7 Реализовать метод (класс) для заполнения сектора окружности. Добавить воз-
//можность интерполяции цвета, например, при удалении от центра круга.

import ru.vsu.cs.oop.g1_2.vostrikov.task2.ui.MainWindow;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            } catch (Exception ignored) {
            }
            new MainWindow().setVisible(true);
        });
    }
}