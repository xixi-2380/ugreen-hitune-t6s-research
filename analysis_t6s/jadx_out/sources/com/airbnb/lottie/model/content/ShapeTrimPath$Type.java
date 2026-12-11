package com.airbnb.lottie.model.content;

import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public enum ShapeTrimPath$Type {
    SIMULTANEOUSLY,
    INDIVIDUALLY;

    public static ShapeTrimPath$Type forId(int i3) {
        if (i3 == 1) {
            return SIMULTANEOUSLY;
        }
        if (i3 == 2) {
            return INDIVIDUALLY;
        }
        throw new IllegalArgumentException(B.b(i3, "Unknown trim path type "));
    }
}
