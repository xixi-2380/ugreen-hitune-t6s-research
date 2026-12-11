package io.mimi.sdk.ux.flow;

import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import androidx.fragment.app.C0920i0;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import androidx.fragment.app.v0;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.flow.view.StepFragment;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.collections.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f32569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f32570b;
    public final Lazy c = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.ux.flow.FlowCoordinator$id$2
        @Override // p051dc.a
        public final String invoke() {
            return UUID.randomUUID().toString();
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f32571d;

    public e(boolean z10, o oVar) {
        this.f32569a = z10;
        this.f32570b = oVar;
    }

    public final void a(p pVar) {
        kotlin.jvm.internal.h.g(pVar, "<this>");
        String strValueOf = String.valueOf(pVar.hashCode());
        StepFragment.f32598e.getClass();
        StepFragment stepFragment = new StepFragment();
        stepFragment.setArguments(com.bumptech.glide.c.d(new Pair("STEP_OF_ACTIVITY", Boolean.valueOf(this.f32569a))));
        stepFragment.f32600b = pVar;
        C0903a c0903a = new C0903a(e());
        c0903a.e(R.id.frameContainer, stepFragment, strValueOf);
        c0903a.c(strValueOf);
        c0903a.j(true, true);
    }

    public final d b() {
        o oVar = this.f32570b;
        int i3 = oVar.f32588b;
        List list = oVar.f32587a;
        if (i3 < list.size()) {
            return (d) list.get(oVar.f32588b);
        }
        throw new IllegalStateException("Can't get flow for index " + oVar.f32588b + " from flows " + list + '.');
    }

    public final p c() {
        d dVarB = b();
        return (p) dVarB.f32568a.get(d(dVarB));
    }

    public final int d(d dVar) {
        int[] iArrG = g(dVar);
        if (iArrG.length != 0) {
            return iArrG[iArrG.length - 1];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public final AbstractC0924k0 e() {
        H h10;
        M m2;
        AbstractC0924k0 supportFragmentManager;
        HashMap map = f.f32572a;
        WeakReference weakReference = (WeakReference) f.f32572a.get(this);
        if (weakReference != null && (m2 = (M) weakReference.get()) != null && (supportFragmentManager = m2.getSupportFragmentManager()) != null) {
            return supportFragmentManager;
        }
        WeakReference weakReference2 = (WeakReference) f.f32573b.get(this);
        AbstractC0924k0 childFragmentManager = (weakReference2 == null || (h10 = (H) weakReference2.get()) == null) ? null : h10.getChildFragmentManager();
        if (childFragmentManager != null) {
            return childFragmentManager;
        }
        throw new IllegalStateException("Unable to access FragmentManager instance");
    }

    public final boolean f(d dVar) {
        return d(dVar) < t.a0(dVar.f32568a);
    }

    public final int[] g(d dVar) {
        Object obj = this.f32570b.c.get(dVar);
        if (obj == null) {
            obj = new int[0];
        }
        return (int[]) obj;
    }

    public final boolean h() {
        boolean z10 = !i() && c().a();
        if (z10) {
            j(h.c);
        }
        return z10;
    }

    public final boolean i() {
        return this.f32570b.f32588b == 0 && d(b()) == 0;
    }

    public final void j(k flowLocation) {
        h hVar = h.f32576b;
        kotlin.jvm.internal.h.g(flowLocation, "flowLocation");
        i iVar = i.f32578a;
        boolean zEquals = flowLocation.equals(iVar);
        o oVar = this.f32570b;
        oVar.f32589d = zEquals;
        if (flowLocation.equals(iVar)) {
            k();
            return;
        }
        if (flowLocation.equals(h.c)) {
            d dVarB = b();
            int[] iArrG = g(dVarB);
            int length = iArrG.length - 2;
            if (length >= 0) {
                length = iArrG[length];
            }
            if (length >= 0) {
                m(dVarB, length);
                p pVarC = c();
                AbstractC0924k0 abstractC0924k0E = e();
                kotlin.jvm.internal.h.g(pVarC, "<this>");
                abstractC0924k0E.x(new C0920i0(abstractC0924k0E, String.valueOf(pVarC.hashCode()), -1, 0), false);
                return;
            }
            if (oVar.f32588b > 0) {
                AbstractC0924k0 abstractC0924k0E2 = e();
                abstractC0924k0E2.x(new C0920i0(abstractC0924k0E2, null, -1, 0), false);
                j(hVar);
                return;
            } else {
                g gVar = this.f32571d;
                if (gVar != null) {
                    gVar.a();
                    return;
                }
                return;
            }
        }
        if (flowLocation.equals(h.f32575a)) {
            m(b(), 0);
            p pVarC2 = c();
            AbstractC0924k0 abstractC0924k0E3 = e();
            kotlin.jvm.internal.h.g(pVarC2, "<this>");
            abstractC0924k0E3.x(new C0920i0(abstractC0924k0E3, String.valueOf(pVarC2.hashCode()), -1, 0), false);
            return;
        }
        if (flowLocation.equals(hVar)) {
            if (oVar.f32588b == 0) {
                return;
            }
            p pVar = (p) s.C0(b().f32568a);
            AbstractC0924k0 abstractC0924k0E4 = e();
            kotlin.jvm.internal.h.g(pVar, "<this>");
            abstractC0924k0E4.x(new C0920i0(abstractC0924k0E4, String.valueOf(pVar.hashCode()), -1, 1), false);
            oVar.f32588b--;
            l();
            return;
        }
        if (flowLocation.equals(h.f32577d)) {
            oVar.f32588b = 0;
            m(b(), 0);
            l();
            p pVarC3 = c();
            AbstractC0924k0 abstractC0924k0E5 = e();
            kotlin.jvm.internal.h.g(pVarC3, "<this>");
            abstractC0924k0E5.x(new C0920i0(abstractC0924k0E5, String.valueOf(pVarC3.hashCode()), -1, 0), false);
            return;
        }
        if (flowLocation instanceof j) {
            int i3 = ((j) flowLocation).f32579a;
            d dVarB2 = b();
            p pVar2 = (p) s.F0(i3, dVarB2.f32568a);
            if (pVar2 == null) {
                StringBuilder sbP = D0.c.p(i3, "Step index: ", ", last index: ");
                sbP.append(t.a0(dVarB2.f32568a));
                sbP.append('.');
                throw new IllegalArgumentException(sbP.toString());
            }
            if (i3 != d(dVarB2)) {
                oVar.f32589d = i3 > d(dVarB2);
                m(dVarB2, i3);
                if (oVar.f32589d) {
                    a(pVar2);
                    return;
                } else {
                    AbstractC0924k0 abstractC0924k0E6 = e();
                    abstractC0924k0E6.x(new C0920i0(abstractC0924k0E6, String.valueOf(pVar2.hashCode()), -1, 0), false);
                    return;
                }
            }
            AbstractC0924k0 abstractC0924k0E7 = e();
            H hE = abstractC0924k0E7.E(String.valueOf(pVar2.hashCode()));
            kotlin.jvm.internal.h.d(hE);
            C0903a c0903a = new C0903a(abstractC0924k0E7);
            c0903a.l(hE);
            c0903a.j(true, true);
            C0903a c0903a2 = new C0903a(abstractC0924k0E7);
            c0903a2.b(new v0(7, hE));
            c0903a2.j(true, true);
        }
    }

    public final void k() {
        int i3;
        g gVar;
        d dVarB = b();
        boolean zF = true;
        if (f(dVarB)) {
            m(dVarB, d(dVarB) + 1);
            a(c());
            return;
        }
        o oVar = this.f32570b;
        int i10 = oVar.f32588b;
        List list = oVar.f32587a;
        if (i10 == 0) {
            zF = true ^ f(b());
        } else {
            while (true) {
                i3 = i10 - 1;
                if (i3 <= 0 || f((d) list.get(i3))) {
                    break;
                } else {
                    i10 = i3;
                }
            }
            if (f((d) list.get(i3))) {
                p pVar = (p) s.C0(((d) list.get(i10)).f32568a);
                AbstractC0924k0 abstractC0924k0E = e();
                kotlin.jvm.internal.h.g(pVar, "<this>");
                zF = false;
                abstractC0924k0E.x(new C0920i0(abstractC0924k0E, String.valueOf(pVar.hashCode()), -1, 1), false);
                oVar.f32588b = i3;
                l();
                k();
            }
        }
        if (!zF || (gVar = this.f32571d) == null) {
            return;
        }
        gVar.b();
    }

    public final void l() {
        o oVar = this.f32570b;
        List list = oVar.f32587a;
        list.subList(oVar.f32588b + 1, list.size()).clear();
    }

    public final void m(d dVar, int i3) {
        Collection qVar;
        int[] iArrD1;
        int iZ0 = kotlin.collections.p.z0(i3, g(dVar));
        Map map = this.f32570b.c;
        if (iZ0 == -1) {
            int[] iArrG = g(dVar);
            int length = iArrG.length;
            iArrD1 = Arrays.copyOf(iArrG, length + 1);
            iArrD1[length] = i3;
        } else {
            int[] iArrG2 = g(dVar);
            p119ic.i iVar = new p119ic.i(0, iZ0, 1);
            if (iVar.isEmpty()) {
                qVar = EmptyList.INSTANCE;
            } else {
                int i10 = iVar.f31154b + 1;
                p095h3.d.o(i10, iArrG2.length);
                int[] iArrCopyOfRange = Arrays.copyOfRange(iArrG2, 0, i10);
                kotlin.jvm.internal.h.f(iArrCopyOfRange, "copyOfRange(...)");
                qVar = new kotlin.collections.q(iArrCopyOfRange);
            }
            iArrD1 = s.d1(qVar);
        }
        map.put(dVar, iArrD1);
    }

    public final void n(d flow, g gVar) {
        kotlin.jvm.internal.h.g(flow, "flow");
        this.f32571d = gVar;
        m(flow, 0);
        o oVar = this.f32570b;
        oVar.f32587a.add(flow);
        oVar.f32588b = oVar.f32587a.size() - 1;
        a(c());
    }
}
