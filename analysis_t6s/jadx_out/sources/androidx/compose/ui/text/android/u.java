package androidx.compose.ui.text.android;

import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f12220a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f12221b;

    static {
        long j = 0;
        f12221b = (j & 4294967295L) | (j << 32);
    }

    public static final TextDirectionHeuristic a(int i3) {
        if (i3 == 0) {
            return TextDirectionHeuristics.LTR;
        }
        if (i3 == 1) {
            return TextDirectionHeuristics.RTL;
        }
        if (i3 == 2) {
            return TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
        if (i3 == 3) {
            return TextDirectionHeuristics.FIRSTSTRONG_RTL;
        }
        if (i3 != 4) {
            return i3 != 5 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.LOCALE;
        }
        return TextDirectionHeuristics.ANYRTL_LTR;
    }
}
