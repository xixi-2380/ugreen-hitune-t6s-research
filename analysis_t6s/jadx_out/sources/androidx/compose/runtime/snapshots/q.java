package androidx.compose.runtime.snapshots;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f10950a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f10951b = new Object();

    public static final void a(int i3, int i10) {
        if (i3 < 0 || i3 >= i10) {
            throw new IndexOutOfBoundsException("index (" + i3 + ") is out of bound of [0, " + i10 + ')');
        }
    }

    public static final int b(int i3, int[] iArr) {
        int length = iArr.length - 1;
        int i10 = 0;
        while (i10 <= length) {
            int i11 = (i10 + length) >>> 1;
            int i12 = iArr[i11];
            if (i3 > i12) {
                i10 = i11 + 1;
            } else {
                if (i3 >= i12) {
                    return i11;
                }
                length = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static Object c(p051dc.a aVar, Function1 function1) {
        g d10;
        if (function1 == null) {
            return aVar.invoke();
        }
        g gVar = (g) l.f10937b.get();
        if (gVar instanceof D) {
            D d11 = (D) gVar;
            if (d11.f10906t == Thread.currentThread().getId()) {
                Function1 function2 = d11.f10904r;
                Function1 function3 = d11.f10905s;
                try {
                    ((D) gVar).f10904r = l.l(true, function1, function2);
                    ((D) gVar).f10905s = function3;
                    return aVar.invoke();
                } finally {
                    d11.f10904r = function2;
                    d11.f10905s = function3;
                }
            }
        }
        if (gVar == null || (gVar instanceof C0703b)) {
            d10 = new D(gVar instanceof C0703b ? (C0703b) gVar : null, function1, null, true, false);
        } else {
            if (function1 == null) {
                return aVar.invoke();
            }
            d10 = gVar.t(function1);
        }
        try {
            g gVarJ = d10.j();
            try {
                Object objInvoke = aVar.invoke();
                g.p(gVarJ);
                d10.c();
                return objInvoke;
            } catch (Throwable th) {
                g.p(gVarJ);
                throw th;
            }
        } catch (Throwable th2) {
            d10.c();
            throw th2;
        }
    }

    public static final void d() {
        throw new UnsupportedOperationException();
    }
}
