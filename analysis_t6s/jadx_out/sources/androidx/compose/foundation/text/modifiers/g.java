package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.o;
import androidx.compose.foundation.text.selection.AbstractC0508a;
import androidx.compose.foundation.text.selection.C0516i;
import androidx.compose.foundation.text.selection.E;
import androidx.compose.foundation.text.selection.G;
import androidx.compose.runtime.InterfaceC0710u0;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.p;
import androidx.compose.ui.text.z;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements InterfaceC0710u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f9315b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f9316d = j.c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0516i f9317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f9318f;

    public g(long j, E e10, long j2) {
        this.f9314a = j;
        this.f9315b = e10;
        this.c = j2;
        p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.foundation.text.modifiers.SelectionController$modifier$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final InterfaceC0759p invoke() {
                return this.this$0.f9316d.f9326a;
            }
        };
        h hVar = new h(aVar, e10, j);
        this.f9318f = AbstractC0508a.z(androidx.compose.ui.m.f11532a, new i(aVar, e10, j), hVar).f0(new PointerHoverIconModifierElement());
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void b() {
        p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.foundation.text.modifiers.SelectionController$onRemembered$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final InterfaceC0759p invoke() {
                return this.this$0.f9316d.f9326a;
            }
        };
        p051dc.a aVar2 = new p051dc.a() { // from class: androidx.compose.foundation.text.modifiers.SelectionController$onRemembered$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final z invoke() {
                return this.this$0.f9316d.f9327b;
            }
        };
        long j = this.f9314a;
        C0516i c0516i = new C0516i(j, aVar, aVar2);
        G g3 = (G) this.f9315b;
        LinkedHashMap linkedHashMap = g3.c;
        if (j == 0) {
            throw new IllegalArgumentException(o.i(j, "The selectable contains an invalid id: ").toString());
        }
        if (linkedHashMap.containsKey(Long.valueOf(j))) {
            throw new IllegalArgumentException(("Another selectable with the id: " + c0516i + ".selectableId has already subscribed.").toString());
        }
        linkedHashMap.put(Long.valueOf(j), c0516i);
        g3.f9387b.add(c0516i);
        g3.f9386a = false;
        this.f9317e = c0516i;
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void c() {
        C0516i c0516i = this.f9317e;
        if (c0516i != null) {
            ((G) this.f9315b).d(c0516i);
            this.f9317e = null;
        }
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void d() {
        C0516i c0516i = this.f9317e;
        if (c0516i != null) {
            ((G) this.f9315b).d(c0516i);
            this.f9317e = null;
        }
    }
}
