package androidx.compose.foundation.layout;

import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f8752a = ViewConfiguration.getScrollFriction();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final double f8753b;
    public static final double c;

    static {
        double dLog = Math.log(0.78d) / Math.log(0.9d);
        f8753b = dLog;
        c = dLog - 1.0d;
    }
}
