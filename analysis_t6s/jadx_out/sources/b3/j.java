package b3;

import android.util.SparseIntArray;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f13822a = new SparseIntArray(0);

    public static final u a() {
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        return new u(0, iMin > 16777216 ? (iMin / 4) * 3 : iMin / 2, f13822a, -1);
    }
}
