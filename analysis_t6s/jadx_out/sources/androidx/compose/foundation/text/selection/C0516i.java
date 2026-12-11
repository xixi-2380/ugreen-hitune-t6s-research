package androidx.compose.foundation.text.selection;

import androidx.compose.ui.layout.InterfaceC0759p;

/* JADX INFO: renamed from: androidx.compose.foundation.text.selection.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0516i implements InterfaceC0518k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p051dc.a f9451b;
    public final p051dc.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.compose.ui.text.z f9452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9453e = -1;

    public C0516i(long j, p051dc.a aVar, p051dc.a aVar2) {
        this.f9450a = j;
        this.f9451b = aVar;
        this.c = aVar2;
    }

    public final long a(C0521n c0521n, boolean z10) {
        C0520m c0520m = c0521n.f9462b;
        C0520m c0520m2 = c0521n.f9461a;
        long j = this.f9450a;
        if ((z10 && c0520m2.c != j) || (!z10 && c0520m.c != j)) {
            return F.c.f1551d;
        }
        if (c() == null) {
            return F.c.f1551d;
        }
        androidx.compose.ui.text.z zVar = (androidx.compose.ui.text.z) this.c.invoke();
        if (zVar == null) {
            return F.c.f1551d;
        }
        return AbstractC0508a.t(zVar, p000a.a.p(z10 ? c0520m2.f9460b : c0520m.f9460b, 0, b(zVar)), z10, c0521n.c);
    }

    public final synchronized int b(androidx.compose.ui.text.z zVar) {
        try {
            if (this.f9452d != zVar) {
                androidx.compose.ui.text.i iVar = zVar.f12469b;
                boolean z10 = iVar.c;
                int i3 = 0;
                if (!(z10 || ((float) ((int) (zVar.c & 4294967295L))) < iVar.f12274e) || z10) {
                    i3 = iVar.f12275f - 1;
                } else {
                    int iH = zVar.h((int) (zVar.c & 4294967295L));
                    int i10 = zVar.f12469b.f12275f - 1;
                    if (iH > i10) {
                        iH = i10;
                    }
                    while (iH >= 0 && zVar.l(iH) >= ((int) (zVar.c & 4294967295L))) {
                        iH--;
                    }
                    if (iH >= 0) {
                        i3 = iH;
                    }
                }
                this.f9453e = zVar.f(i3, true);
                this.f9452d = zVar;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f9453e;
    }

    public final InterfaceC0759p c() {
        InterfaceC0759p interfaceC0759p = (InterfaceC0759p) this.f9451b.invoke();
        if (interfaceC0759p == null || !interfaceC0759p.j()) {
            return null;
        }
        return interfaceC0759p;
    }
}
