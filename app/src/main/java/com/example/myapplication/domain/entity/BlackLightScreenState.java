package com.example.myapplication.domain.entity;

import android.graphics.Color;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class BlackLightScreenState {
    private final List<ColorEntity> actualBoxColors = Arrays.asList(ColorEntity.values());
    private List<ColorEntity> statusColor = new ArrayList<>(
            Arrays.asList(
                    ColorEntity.RED,
                    ColorEntity.BLUE,
                    ColorEntity.YELLOW,
                    ColorEntity.GREEN
            )
    );
    private int score = 0;

    private boolean isGameOver = false;

    public BlackLightScreenState() {
        int position = new Random().nextInt(4);
        this.statusColor.set(position, ColorEntity.GREY);
    }

    private BlackLightScreenState(List<ColorEntity> statusColor, int score, boolean isGameOver) {
        this.statusColor = statusColor;
        this.score = score;
        this.isGameOver = isGameOver;
    }

    public int getScore() {
        return score;
    }

    public void increaseScore() {
        this.score += 1;
    }

    public List<ColorEntity> getStatusColor() {
        return statusColor;
    }

    public void changeColor(int position) {
        for (int i = 0; i < statusColor.size(); i++) {
            if (position == i) {
                statusColor.set(i, ColorEntity.GREY);
            } else {
                statusColor.set(i, actualBoxColors.get(i));
            }
        }
    }

    public static BlackLightScreenState getCurrentState(List<ColorEntity> statusColor, int score, boolean isGameOver) {
        return new BlackLightScreenState(
                statusColor,
                score,
                isGameOver
        );
    }

    public boolean isGameOver() {
        return isGameOver;
    }

    public void setGameOver(boolean gameOver) {
        isGameOver = gameOver;
    }
}
