package com.airbnb.lottie.model.content;

import E1.p;
import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public enum ShapeStroke$LineJoinType {
    MITER,
    ROUND,
    BEVEL;

    public Paint.Join toPaintJoin() {
        int i3 = p.f1226b[ordinal()];
        if (i3 == 1) {
            return Paint.Join.BEVEL;
        }
        if (i3 == 2) {
            return Paint.Join.MITER;
        }
        if (i3 != 3) {
            return null;
        }
        return Paint.Join.ROUND;
    }
}
