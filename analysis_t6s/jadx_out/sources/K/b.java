package K;

import androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f3023a;

    static {
        int[] iArr = new int[VelocityTracker1D$Strategy.values().length];
        try {
            iArr[VelocityTracker1D$Strategy.Impulse.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[VelocityTracker1D$Strategy.Lsq2.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f3023a = iArr;
    }
}
