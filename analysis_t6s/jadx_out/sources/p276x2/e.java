package p276x2;

import java.util.IdentityHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final IdentityHashMap f38366d = new IdentityHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f38367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38368b;
    public final d c;

    public e(Object obj, d dVar, boolean z10) {
        obj.getClass();
        this.f38367a = obj;
        this.c = dVar;
        this.f38368b = 1;
        if (z10) {
            IdentityHashMap identityHashMap = f38366d;
            synchronized (identityHashMap) {
                try {
                    Integer num = (Integer) identityHashMap.get(obj);
                    if (num == null) {
                        identityHashMap.put(obj, 1);
                    } else {
                        identityHashMap.put(obj, Integer.valueOf(num.intValue() + 1));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final synchronized Object a() {
        return this.f38367a;
    }
}
