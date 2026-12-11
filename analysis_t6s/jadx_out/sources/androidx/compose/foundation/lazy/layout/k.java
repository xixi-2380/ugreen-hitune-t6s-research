package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.layout.InterfaceC0759p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f8948a;

    public k(int i3) {
        switch (i3) {
            case 1:
                this.f8948a = new androidx.compose.runtime.collection.d(new androidx.compose.ui.input.pointer.g[16]);
                break;
            default:
                this.f8948a = new androidx.compose.runtime.collection.d(new j[16]);
                break;
        }
    }

    public boolean a(androidx.collection.k kVar, InterfaceC0759p interfaceC0759p, Z1.p pVar, boolean z10) {
        androidx.compose.runtime.collection.d dVar = this.f8948a;
        int i3 = dVar.c;
        if (i3 <= 0) {
            return false;
        }
        Object[] objArr = dVar.f10719a;
        int i10 = 0;
        boolean z11 = false;
        do {
            z11 = ((androidx.compose.ui.input.pointer.g) objArr[i10]).a(kVar, interfaceC0759p, pVar, z10) || z11;
            i10++;
        } while (i10 < i3);
        return z11;
    }

    public void b(Z1.p pVar) {
        androidx.compose.runtime.collection.d dVar = this.f8948a;
        int i3 = dVar.c;
        while (true) {
            i3--;
            if (-1 >= i3) {
                return;
            }
            if (((androidx.compose.ui.input.pointer.g) dVar.f10719a[i3]).c.f616a == 0) {
                dVar.m(i3);
            }
        }
    }

    public void c() {
        int i3 = 0;
        while (true) {
            androidx.compose.runtime.collection.d dVar = this.f8948a;
            if (i3 >= dVar.c) {
                return;
            }
            androidx.compose.ui.input.pointer.g gVar = (androidx.compose.ui.input.pointer.g) dVar.f10719a[i3];
            if (gVar.f11396b.f11766m) {
                i3++;
                gVar.c();
            } else {
                dVar.m(i3);
                gVar.d();
            }
        }
    }
}
