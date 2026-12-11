package androidx.recyclerview.widget;

import androidx.core.util.Pools$SimplePool;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Y0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pools$SimplePool f13437d = new Pools$SimplePool(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0993m0 f13439b;
    public C0993m0 c;

    public static Y0 a() {
        Y0 y6 = (Y0) f13437d.acquire();
        return y6 == null ? new Y0() : y6;
    }
}
