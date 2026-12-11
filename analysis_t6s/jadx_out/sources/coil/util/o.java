package coil.util;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f14474a = new o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static coil.disk.i f14475b;

    @Override // coil.util.m
    public boolean a(coil.p039size.f fVar) {
        p000a.a aVar = fVar.f14449a;
        if ((aVar instanceof coil.p039size.a ? ((coil.p039size.a) aVar).f14444e : Integer.MAX_VALUE) <= 100) {
            return false;
        }
        p000a.a aVar2 = fVar.f14450b;
        return (aVar2 instanceof coil.p039size.a ? ((coil.p039size.a) aVar2).f14444e : Integer.MAX_VALUE) > 100;
    }

    @Override // coil.util.m
    public boolean b() {
        boolean z10;
        synchronized (l.f14466a) {
            try {
                int i3 = l.c;
                l.c = i3 + 1;
                if (i3 >= 30 || SystemClock.uptimeMillis() > l.f14468d + ((long) 30000)) {
                    l.c = 0;
                    l.f14468d = SystemClock.uptimeMillis();
                    String[] list = l.f14467b.list();
                    if (list == null) {
                        list = new String[0];
                    }
                    l.f14469e = list.length < 800;
                }
                z10 = l.f14469e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }
}
