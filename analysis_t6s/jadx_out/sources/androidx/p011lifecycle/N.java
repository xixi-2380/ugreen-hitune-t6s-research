package androidx.p011lifecycle;

import B4.z;
import android.os.Looper;
import p179o.a;
import p179o.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class N extends J {
    @Override // androidx.p011lifecycle.J
    public final void h(Object obj) {
        J.a("setValue");
        this.f13165g++;
        this.f13163e = obj;
        c(null);
    }

    public final void i(Object obj) {
        boolean z10;
        synchronized (this.f13160a) {
            z10 = this.f13164f == J.k;
            this.f13164f = obj;
        }
        if (z10) {
            a aVarH0 = a.h0();
            z zVar = this.j;
            c cVar = aVarH0.f36201d;
            if (cVar.f36205f == null) {
                synchronized (cVar.f36203d) {
                    try {
                        if (cVar.f36205f == null) {
                            cVar.f36205f = c.h0(Looper.getMainLooper());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            cVar.f36205f.post(zVar);
        }
    }
}
