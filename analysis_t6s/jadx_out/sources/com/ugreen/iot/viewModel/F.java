package com.ugreen.iot.viewModel;

import com.ugreen.data.DeviceBean;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class F extends androidx.p011lifecycle.i0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final long f29119u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final C0.d f29120v;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f29121b;
    public final Function1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.B f29122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final U0 f29123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.flow.G0 f29124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final U0 f29125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.flow.G0 f29126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashMap f29127i;
    public Set j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f29128l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f29129m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f29130n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f29131o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f29132p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.ugreen.care.domain.repo.k f29133q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.ugreen.care.domain.device.setup.repo.a f29134r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public kotlinx.coroutines.x0 f29135s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public kotlinx.coroutines.x0 f29136t;

    static {
        int i3 = kotlin.time.a.c;
        f29119u = kotlin.time.e.d(15, DurationUnit.SECONDS);
        C0.e eVar = new C0.e();
        eVar.a(kotlin.jvm.internal.k.f33897a.b(F.class), new B(0));
        f29120v = eVar.b();
    }

    public F(C c, Function1 scannerFactory) {
        kotlin.jvm.internal.h.g(scannerFactory, "scannerFactory");
        this.f29121b = c;
        this.c = scannerFactory;
        this.f29122d = androidx.p011lifecycle.A.j(this);
        U0 u0C = AbstractC2086k.c(EmptyList.INSTANCE);
        this.f29123e = u0C;
        this.f29124f = new kotlinx.coroutines.flow.G0(u0C);
        U0 u0C2 = AbstractC2086k.c(Boolean.FALSE);
        this.f29125g = u0C2;
        this.f29126h = new kotlinx.coroutines.flow.G0(u0C2);
        this.f29127i = new LinkedHashMap();
        this.j = EmptySet.INSTANCE;
        i(p087g9.h.f30633a.f(), false);
    }

    @Override // androidx.p011lifecycle.i0
    public final void f() {
        j();
    }

    public final void i(com.ugreen.care.domain.repo.k kVar, boolean z10) {
        j();
        this.f29133q = kVar;
        long j = this.f29132p;
        com.ugreen.care.domain.device.setup.repo.a aVar = (com.ugreen.care.domain.device.setup.repo.a) this.c.invoke(kVar);
        this.f29134r = aVar;
        HomeNearbyScanViewModel$collectScanResults$1 homeNearbyScanViewModel$collectScanResults$1 = new HomeNearbyScanViewModel$collectScanResults$1(aVar, j, this, null);
        kotlinx.coroutines.B b10 = this.f29122d;
        this.f29135s = kotlinx.coroutines.D.A(b10, null, null, homeNearbyScanViewModel$collectScanResults$1, 3);
        if (z10 || ((Collection) kVar.e().getValue()).isEmpty()) {
            this.f29136t = kotlinx.coroutines.D.A(b10, null, null, new HomeNearbyScanViewModel$bindRepository$1(kVar, z10, j, this, null), 3);
            return;
        }
        Boolean bool = Boolean.TRUE;
        U0 u3 = this.f29125g;
        u3.getClass();
        u3.l(null, bool);
    }

    public final void j() {
        this.f29132p++;
        kotlinx.coroutines.x0 x0Var = this.f29136t;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.f29136t = null;
        kotlinx.coroutines.x0 x0Var2 = this.f29135s;
        if (x0Var2 != null) {
            x0Var2.a(null);
        }
        this.f29135s = null;
        com.ugreen.care.domain.device.setup.repo.a aVar = this.f29134r;
        if (aVar != null) {
            ((com.ugreen.care.repo.device.setup.b) aVar).d();
        }
        this.f29134r = null;
        this.f29128l = false;
        this.f29129m++;
        Boolean bool = Boolean.FALSE;
        U0 u3 = this.f29125g;
        u3.getClass();
        u3.l(null, bool);
        this.f29127i.clear();
        this.f29123e.k(EmptyList.INSTANCE);
    }

    public final void k() {
        if (this.k) {
            Collection collectionValues = this.f29127i.values();
            kotlin.jvm.internal.h.f(collectionValues, "<get-values>(...)");
            Set addedKeys = this.j;
            kotlin.jvm.internal.h.g(addedKeys, "addedKeys");
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                DeviceBean deviceBean = (DeviceBean) obj;
                String mac = deviceBean.getMac();
                String str = null;
                if (mac == null || kotlin.text.q.N0(mac)) {
                    mac = null;
                }
                String bleMac = deviceBean.getBleMac();
                if (bleMac == null || kotlin.text.q.N0(bleMac)) {
                    bleMac = null;
                }
                String boxmac = deviceBean.getBoxmac();
                if (boxmac != null && !kotlin.text.q.N0(boxmac)) {
                    str = boxmac;
                }
                ArrayList arrayListT0 = kotlin.collections.p.t0(new String[]{mac, bleMac, str});
                if (!arrayListT0.isEmpty()) {
                    Iterator it = arrayListT0.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (!addedKeys.contains((String) it.next()));
                }
                arrayList.add(obj);
            }
            this.f29123e.k(kotlin.collections.s.Z0(arrayList, 5));
        }
    }

    public final void l() {
        this.f29128l = false;
        this.f29129m++;
        com.ugreen.care.domain.device.setup.repo.a aVar = this.f29134r;
        if (aVar != null) {
            ((com.ugreen.care.repo.device.setup.b) aVar).d();
        }
        this.f29127i.clear();
        this.f29123e.k(EmptyList.INSTANCE);
    }

    public final void m() {
        this.f29121b.getClass();
        com.ugreen.care.domain.repo.k kVarF = p087g9.h.f30633a.f();
        if (kVarF != this.f29133q) {
            i(kVarF, true);
        }
    }
}
