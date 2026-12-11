package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.selection.C0523p;
import androidx.compose.foundation.text.selection.E;
import androidx.compose.foundation.text.selection.G;
import androidx.compose.foundation.text.selection.H;
import androidx.compose.foundation.text.selection.InterfaceC0513f;
import androidx.compose.foundation.text.selection.InterfaceC0524q;
import androidx.compose.ui.layout.InterfaceC0759p;
import p051dc.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements InterfaceC0513f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f9323a = F.c.f1550b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p051dc.a f9324b;
    public final /* synthetic */ E c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f9325d;

    public i(p051dc.a aVar, E e10, long j) {
        this.f9324b = aVar;
        this.c = e10;
        this.f9325d = j;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC0513f
    public final void a() {
        p051dc.a aVar = ((G) this.c).f9392h;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC0513f
    public final boolean b(long j) {
        InterfaceC0759p interfaceC0759p = (InterfaceC0759p) this.f9324b.invoke();
        if (interfaceC0759p == null) {
            return true;
        }
        if (!interfaceC0759p.j()) {
            return false;
        }
        E e10 = this.c;
        if (!H.a(e10, this.f9325d)) {
            return false;
        }
        if (!((G) e10).b(interfaceC0759p, j, this.f9323a, C0523p.f9465d, false)) {
            return true;
        }
        this.f9323a = j;
        return true;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC0513f
    public final boolean c(long j, InterfaceC0524q interfaceC0524q) {
        InterfaceC0759p interfaceC0759p = (InterfaceC0759p) this.f9324b.invoke();
        if (interfaceC0759p == null || !interfaceC0759p.j()) {
            return false;
        }
        G g3 = (G) this.c;
        p pVar = g3.f9390f;
        if (pVar != null) {
            pVar.invoke(Boolean.FALSE, interfaceC0759p, new F.c(j), interfaceC0524q);
        }
        this.f9323a = j;
        return H.a(g3, this.f9325d);
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC0513f
    public final boolean d(long j, InterfaceC0524q interfaceC0524q) {
        InterfaceC0759p interfaceC0759p = (InterfaceC0759p) this.f9324b.invoke();
        if (interfaceC0759p == null) {
            return true;
        }
        if (!interfaceC0759p.j()) {
            return false;
        }
        E e10 = this.c;
        if (!H.a(e10, this.f9325d)) {
            return false;
        }
        if (!((G) e10).b(interfaceC0759p, j, this.f9323a, interfaceC0524q, false)) {
            return true;
        }
        this.f9323a = j;
        return true;
    }
}
