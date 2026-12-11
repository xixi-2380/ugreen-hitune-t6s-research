package androidx.compose.material.ripple;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0710u0;
import androidx.compose.runtime.T;
import androidx.compose.ui.graphics.AbstractC0722e;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.node.D;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.collections.t;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends l implements InterfaceC0710u0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9727b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC0662b0 f9728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC0662b0 f9729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ViewGroup f9730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i f9731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0682i0 f9732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0682i0 f9733i;
    public long j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p051dc.a f9734l;

    public a(boolean z10, float f10, InterfaceC0662b0 interfaceC0662b0, InterfaceC0662b0 interfaceC0662b1, ViewGroup viewGroup) {
        super(z10, interfaceC0662b1);
        this.f9727b = z10;
        this.c = f10;
        this.f9728d = interfaceC0662b0;
        this.f9729e = interfaceC0662b1;
        this.f9730f = viewGroup;
        T t3 = T.f10671f;
        this.f9732h = C0663c.J(null, t3);
        this.f9733i = C0663c.J(Boolean.TRUE, t3);
        this.j = F.f.f1565b;
        this.k = -1;
        this.f9734l = new p051dc.a() { // from class: androidx.compose.material.ripple.AndroidRippleIndicationInstance$onInvalidateRipple$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m192invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m192invoke() {
                a aVar = this.this$0;
                aVar.f9733i.setValue(Boolean.valueOf(!((Boolean) aVar.f9733i.getValue()).booleanValue()));
            }
        };
    }

    @Override // androidx.compose.foundation.P
    public final void a(D d10) {
        G.b bVar = d10.f11578a;
        this.j = bVar.c();
        float f10 = this.c;
        this.k = Float.isNaN(f10) ? p078fc.b.X(h.a(d10, this.f9727b, bVar.c())) : bVar.L(f10);
        long j = ((C0737u) this.f9728d.getValue()).f11265a;
        float f11 = ((f) this.f9729e.getValue()).f9746d;
        d10.a();
        f(d10, f10, j);
        InterfaceC0735s interfaceC0735sB0 = bVar.f2093b.B0();
        ((Boolean) this.f9733i.getValue()).booleanValue();
        k kVar = (k) this.f9732h.getValue();
        if (kVar != null) {
            kVar.e(bVar.c(), this.k, j, f11);
            kVar.draw(AbstractC0722e.a(interfaceC0735sB0));
        }
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void c() {
        h();
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void d() {
        h();
    }

    @Override // androidx.compose.material.ripple.l
    public final void e(androidx.compose.foundation.interaction.p pVar, B b10) {
        i iVar = this.f9731g;
        if (iVar == null) {
            ViewGroup viewGroup = this.f9730f;
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup.getChildAt(i3);
                if (childAt instanceof i) {
                    this.f9731g = (i) childAt;
                    break;
                }
            }
            if (this.f9731g == null) {
                i iVar2 = new i(viewGroup.getContext());
                viewGroup.addView(iVar2);
                this.f9731g = iVar2;
            }
            iVar = this.f9731g;
            kotlin.jvm.internal.h.d(iVar);
        }
        ArrayList arrayList = iVar.f9758b;
        j jVar = iVar.f9759d;
        LinkedHashMap linkedHashMap = jVar.f9761a;
        LinkedHashMap linkedHashMap2 = jVar.f9761a;
        LinkedHashMap linkedHashMap3 = jVar.f9762b;
        k kVar = (k) linkedHashMap.get(this);
        if (kVar == null) {
            ArrayList arrayList2 = iVar.c;
            kotlin.jvm.internal.h.g(arrayList2, "<this>");
            kVar = (k) (arrayList2.isEmpty() ? null : arrayList2.remove(0));
            if (kVar == null) {
                if (iVar.f9760e > t.a0(arrayList)) {
                    kVar = new k(iVar.getContext());
                    iVar.addView(kVar);
                    arrayList.add(kVar);
                } else {
                    kVar = (k) arrayList.get(iVar.f9760e);
                    a aVar = (a) linkedHashMap3.get(kVar);
                    if (aVar != null) {
                        aVar.f9732h.setValue(null);
                        k kVar2 = (k) linkedHashMap2.get(aVar);
                        if (kVar2 != null) {
                        }
                        linkedHashMap2.remove(aVar);
                        kVar.c();
                    }
                }
                int i10 = iVar.f9760e;
                if (i10 < iVar.f9757a - 1) {
                    iVar.f9760e = i10 + 1;
                } else {
                    iVar.f9760e = 0;
                }
            }
            linkedHashMap2.put(this, kVar);
            linkedHashMap3.put(kVar, this);
        }
        k kVar3 = kVar;
        kVar3.b(pVar, this.f9727b, this.j, this.k, ((C0737u) this.f9728d.getValue()).f11265a, ((f) this.f9729e.getValue()).f9746d, this.f9734l);
        this.f9732h.setValue(kVar3);
    }

    @Override // androidx.compose.material.ripple.l
    public final void g(androidx.compose.foundation.interaction.p pVar) {
        k kVar = (k) this.f9732h.getValue();
        if (kVar != null) {
            kVar.d();
        }
    }

    public final void h() {
        i iVar = this.f9731g;
        if (iVar != null) {
            this.f9732h.setValue(null);
            j jVar = iVar.f9759d;
            k kVar = (k) jVar.f9761a.get(this);
            if (kVar != null) {
                kVar.c();
                LinkedHashMap linkedHashMap = jVar.f9761a;
                k kVar2 = (k) linkedHashMap.get(this);
                if (kVar2 != null) {
                }
                linkedHashMap.remove(this);
                iVar.c.add(kVar);
            }
        }
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void b() {
    }
}
