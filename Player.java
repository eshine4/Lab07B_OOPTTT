package edu.uc.lab07b;

public enum Player {
    X, O, NONE;

    public Player toggle() {
        return this == X ? O : X;
    }

    @Override
    public String toString() {
        return this == NONE ? " " : name();
    }
}
