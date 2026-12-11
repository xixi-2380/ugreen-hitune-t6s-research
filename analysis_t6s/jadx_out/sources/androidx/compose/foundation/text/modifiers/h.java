package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.selection.C0522o;
import androidx.compose.foundation.text.selection.C0523p;
import androidx.compose.foundation.text.selection.E;
import androidx.compose.foundation.text.selection.G;
import androidx.compose.foundation.text.selection.H;
import androidx.compose.foundation.text.z;
import androidx.compose.ui.layout.InterfaceC0759p;
import p051dc.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f9319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f9320b;
    public final /* synthetic */ p051dc.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E f9321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f9322e;

    public h(p051dc.a aVar, E e10, long j) {
        this.c = aVar;
        this.f9321d = e10;
        this.f9322e = j;
        long j2 = F.c.f1550b;
        this.f9319a = j2;
        this.f9320b = j2;
    }

    @Override // androidx.compose.foundation.text.z
    public final void b(long j) {
        InterfaceC0759p interfaceC0759p = (InterfaceC0759p) this.c.invoke();
        E e10 = this.f9321d;
        if (interfaceC0759p != null) {
            if (!interfaceC0759p.j()) {
                return;
            }
            C0522o c0522o = C0523p.f9467f;
            p pVar = ((G) e10).f9390f;
            if (pVar != null) {
                pVar.invoke(Boolean.TRUE, interfaceC0759p, new F.c(j), c0522o);
            }
            this.f9319a = j;
        }
        if (H.a(e10, this.f9322e)) {
            this.f9320b = F.c.f1550b;
        }
    }

    @Override // androidx.compose.foundation.text.z
    public final void d(long j) {
        InterfaceC0759p interfaceC0759p = (InterfaceC0759p) this.c.invoke();
        if (interfaceC0759p == null || !interfaceC0759p.j()) {
            return;
        }
        E e10 = this.f9321d;
        if (H.a(e10, this.f9322e)) {
            long jG = F.c.g(this.f9320b, j);
            this.f9320b = jG;
            long jG2 = F.c.g(this.f9319a, jG);
            if (((G) e10).b(interfaceC0759p, jG2, this.f9319a, C0523p.f9469h, true)) {
                this.f9319a = jG2;
                this.f9320b = F.c.f1550b;
            }
        }
    }

    @Override // androidx.compose.foundation.text.z
    public final void onCancel() {
        p051dc.a aVar;
        long j = this.f9322e;
        E e10 = this.f9321d;
        if (!H.a(e10, j) || (aVar = ((G) e10).f9392h) == null) {
            return;
        }
        aVar.invoke();
    }

    @Override // androidx.compose.foundation.text.z
    public final void onStop() {
        p051dc.a aVar;
        long j = this.f9322e;
        E e10 = this.f9321d;
        if (!H.a(e10, j) || (aVar = ((G) e10).f9392h) == null) {
            return;
        }
        aVar.invoke();
    }

    @Override // androidx.compose.foundation.text.z
    public final void a() {
    }

    @Override // androidx.compose.foundation.text.z
    public final void c() {
    }
}
