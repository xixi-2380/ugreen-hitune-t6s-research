package androidx.compose.ui.graphics;

import android.graphics.BlendMode;
import android.graphics.PorterDuff;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0720c {
    public static final BlendMode a(int i3) {
        if (i3 == 0) {
            return BlendMode.CLEAR;
        }
        if (i3 == 1) {
            return BlendMode.SRC;
        }
        if (i3 == 2) {
            return BlendMode.DST;
        }
        if (i3 == 3) {
            return BlendMode.SRC_OVER;
        }
        if (i3 == 4) {
            return BlendMode.DST_OVER;
        }
        if (i3 == 5) {
            return BlendMode.SRC_IN;
        }
        if (i3 == 6) {
            return BlendMode.DST_IN;
        }
        if (i3 == 7) {
            return BlendMode.SRC_OUT;
        }
        if (i3 == 8) {
            return BlendMode.DST_OUT;
        }
        if (i3 == 9) {
            return BlendMode.SRC_ATOP;
        }
        if (i3 == 10) {
            return BlendMode.DST_ATOP;
        }
        if (i3 == 11) {
            return BlendMode.XOR;
        }
        if (i3 == 12) {
            return BlendMode.PLUS;
        }
        if (i3 == 13) {
            return BlendMode.MODULATE;
        }
        if (i3 == 14) {
            return BlendMode.SCREEN;
        }
        if (i3 == 15) {
            return BlendMode.OVERLAY;
        }
        if (i3 == 16) {
            return BlendMode.DARKEN;
        }
        if (i3 == 17) {
            return BlendMode.LIGHTEN;
        }
        if (i3 == 18) {
            return BlendMode.COLOR_DODGE;
        }
        if (i3 == 19) {
            return BlendMode.COLOR_BURN;
        }
        if (i3 == 20) {
            return BlendMode.HARD_LIGHT;
        }
        if (i3 == 21) {
            return BlendMode.SOFT_LIGHT;
        }
        if (i3 == 22) {
            return BlendMode.DIFFERENCE;
        }
        if (i3 == 23) {
            return BlendMode.EXCLUSION;
        }
        if (i3 == 24) {
            return BlendMode.MULTIPLY;
        }
        if (i3 == 25) {
            return BlendMode.HUE;
        }
        if (i3 == 26) {
            return BlendMode.SATURATION;
        }
        if (i3 == 27) {
            return BlendMode.COLOR;
        }
        return i3 == 28 ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    public static final PorterDuff.Mode b(int i3) {
        if (i3 == 0) {
            return PorterDuff.Mode.CLEAR;
        }
        if (i3 == 1) {
            return PorterDuff.Mode.SRC;
        }
        if (i3 == 2) {
            return PorterDuff.Mode.DST;
        }
        if (i3 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i3 == 4) {
            return PorterDuff.Mode.DST_OVER;
        }
        if (i3 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i3 == 6) {
            return PorterDuff.Mode.DST_IN;
        }
        if (i3 == 7) {
            return PorterDuff.Mode.SRC_OUT;
        }
        if (i3 == 8) {
            return PorterDuff.Mode.DST_OUT;
        }
        if (i3 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        if (i3 == 10) {
            return PorterDuff.Mode.DST_ATOP;
        }
        if (i3 == 11) {
            return PorterDuff.Mode.XOR;
        }
        if (i3 == 12) {
            return PorterDuff.Mode.ADD;
        }
        if (i3 == 14) {
            return PorterDuff.Mode.SCREEN;
        }
        if (i3 == 15) {
            return PorterDuff.Mode.OVERLAY;
        }
        if (i3 == 16) {
            return PorterDuff.Mode.DARKEN;
        }
        if (i3 == 17) {
            return PorterDuff.Mode.LIGHTEN;
        }
        return i3 == 13 ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }
}
