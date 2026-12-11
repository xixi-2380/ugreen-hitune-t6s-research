package androidx.compose.ui.graphics;

import android.graphics.ColorFilter;
import androidx.appcompat.widget.d1;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0729l extends AbstractC0738v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11245b;
    public final int c;

    public C0729l(long j, int i3, ColorFilter colorFilter) {
        super(colorFilter);
        this.f11245b = j;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0729l)) {
            return false;
        }
        C0729l c0729l = (C0729l) obj;
        return C0737u.c(this.f11245b, c0729l.f11245b) && this.c == c0729l.c;
    }

    public final int hashCode() {
        int i3 = C0737u.f11264g;
        return Integer.hashCode(this.c) + (Long.hashCode(this.f11245b) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("BlendModeColorFilter(color=");
        d1.B(sb2, ", blendMode=", this.f11245b);
        int i3 = this.c;
        if (i3 == 0) {
            str = "Clear";
        } else if (i3 == 1) {
            str = "Src";
        } else if (i3 == 2) {
            str = "Dst";
        } else if (i3 == 3) {
            str = "SrcOver";
        } else if (i3 == 4) {
            str = "DstOver";
        } else if (i3 == 5) {
            str = "SrcIn";
        } else if (i3 == 6) {
            str = "DstIn";
        } else if (i3 == 7) {
            str = "SrcOut";
        } else if (i3 == 8) {
            str = "DstOut";
        } else if (i3 == 9) {
            str = "SrcAtop";
        } else if (i3 == 10) {
            str = "DstAtop";
        } else if (i3 == 11) {
            str = "Xor";
        } else if (i3 == 12) {
            str = "Plus";
        } else if (i3 == 13) {
            str = "Modulate";
        } else if (i3 == 14) {
            str = "Screen";
        } else if (i3 == 15) {
            str = "Overlay";
        } else if (i3 == 16) {
            str = "Darken";
        } else if (i3 == 17) {
            str = "Lighten";
        } else if (i3 == 18) {
            str = "ColorDodge";
        } else if (i3 == 19) {
            str = "ColorBurn";
        } else if (i3 == 20) {
            str = "HardLight";
        } else if (i3 == 21) {
            str = "Softlight";
        } else if (i3 == 22) {
            str = "Difference";
        } else if (i3 == 23) {
            str = "Exclusion";
        } else if (i3 == 24) {
            str = "Multiply";
        } else if (i3 == 25) {
            str = "Hue";
        } else if (i3 == 26) {
            str = "Saturation";
        } else if (i3 == 27) {
            str = "Color";
        } else {
            str = i3 == 28 ? "Luminosity" : "Unknown";
        }
        sb2.append((Object) str);
        sb2.append(')');
        return sb2.toString();
    }
}
