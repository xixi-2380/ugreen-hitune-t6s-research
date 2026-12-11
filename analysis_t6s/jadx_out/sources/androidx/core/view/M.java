package androidx.core.view;

import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class M {
    public static float a(VelocityTracker velocityTracker, int i3) {
        return velocityTracker.getAxisVelocity(i3);
    }

    public static int b(ViewConfiguration viewConfiguration, int i3, int i10, int i11) {
        return viewConfiguration.getScaledMaximumFlingVelocity(i3, i10, i11);
    }

    public static int c(ViewConfiguration viewConfiguration, int i3, int i10, int i11) {
        return viewConfiguration.getScaledMinimumFlingVelocity(i3, i10, i11);
    }
}
