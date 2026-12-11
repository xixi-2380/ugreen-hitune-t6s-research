package com.airbnb.lottie.model.content;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public enum PolystarShape$Type {
    STAR(1),
    POLYGON(2);

    private final int value;

    PolystarShape$Type(int i3) {
        this.value = i3;
    }

    public static PolystarShape$Type forValue(int i3) {
        for (PolystarShape$Type polystarShape$Type : values()) {
            if (polystarShape$Type.value == i3) {
                return polystarShape$Type;
            }
        }
        return null;
    }
}
