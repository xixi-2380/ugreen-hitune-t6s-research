package com.ugreen.iot.viewModel;

import androidx.p011lifecycle.Lifecycle$State;
import com.ugreen.data.DeviceBean;
import com.ugreen.iot.device.FirstDeviceAddCoordinator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class E0 extends AbstractC1616f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C0.d f29116n;
    public final com.ugreen.care.domain.repo.k j;
    public final com.ugreen.care.repo.device.setup.b k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.p011lifecycle.b0 f29117l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f29118m;

    static {
        C0.e eVar = new C0.e();
        eVar.a(kotlin.jvm.internal.k.f33897a.b(E0.class), new B(6));
        f29116n = eVar.b();
    }

    public E0(com.ugreen.care.domain.repo.k kVar, com.ugreen.care.repo.device.setup.b bVar, androidx.p011lifecycle.b0 b0Var) {
        Object value;
        C0 setState;
        super(new C0(false, false, false, true, false, true, false, null, EmptyList.INSTANCE, null));
        this.j = kVar;
        this.k = bVar;
        this.f29117l = b0Var;
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new ScanDeviceViewModel$initCollect$1(this, null), 3);
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new ScanDeviceViewModel$initCollect$2(this, null), 3);
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new ScanDeviceViewModel$initCollect$3(this, null), 3);
        if (!this.f29205i) {
            U0 u3 = this.f29201e;
            do {
                value = u3.getValue();
                setState = (C0) ((InterfaceC1618g) value);
                kotlin.jvm.internal.h.g(setState, "$this$setState");
            } while (!u3.j(value, C0.a(setState, false, false, false, false, true, false, false, null, null, null, 1007)));
        }
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new ScanDeviceViewModel$getProducts$2(this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0071  */
    public static final void n(E0 e10, List list) {
        p022b9.f fVar;
        Object value;
        C0 setState;
        Object next;
        Object value2;
        C0 setState2;
        e10.getClass();
        U0 u3 = e10.f29201e;
        if (list.isEmpty()) {
            if (!e10.f29205i) {
                do {
                    value2 = u3.getValue();
                    setState2 = (C0) ((InterfaceC1618g) value2);
                    kotlin.jvm.internal.h.g(setState2, "$this$setState");
                } while (!u3.j(value2, C0.a(setState2, false, false, false, false, false, true, false, null, EmptyList.INSTANCE, null, 223)));
            }
            e10.s();
            return;
        }
        C0 c10 = (C0) e10.l();
        boolean zIsEmpty = c10.f29110i.isEmpty();
        p022b9.f fVar2 = c10.j;
        if (fVar2 != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((p022b9.f) next).getId() != fVar2.getId());
            fVar = (p022b9.f) next;
            if (fVar == null) {
                fVar = (p022b9.f) kotlin.collections.s.E0(list);
            }
        } else {
            fVar = (p022b9.f) kotlin.collections.s.E0(list);
        }
        p022b9.f fVar3 = fVar;
        if (!e10.f29205i) {
            do {
                value = u3.getValue();
                setState = (C0) ((InterfaceC1618g) value);
                kotlin.jvm.internal.h.g(setState, "$this$setState");
            } while (!u3.j(value, C0.a(setState, false, false, false, false, false, false, false, null, list, fVar3, 223)));
        }
        if (zIsEmpty) {
            e10.r();
        }
    }

    @Override // com.ugreen.iot.viewModel.AbstractC1616f, androidx.p011lifecycle.i0
    public final void f() {
        this.f29205i = true;
        s();
    }

    public final boolean o() {
        C0 c10 = (C0) l();
        return c10.f29103a && c10.f29104b && c10.c && c10.f29105d && !c10.f29107f && !c10.f29110i.isEmpty();
    }

    public final void p(boolean z10, Lifecycle$State lifecycleState) {
        kotlin.jvm.internal.h.g(lifecycleState, "lifecycleState");
        boolean z11 = z10;
        if (z11 == ((C0) l()).c) {
            return;
        }
        if (!this.f29205i) {
            while (true) {
                U0 u3 = this.f29201e;
                Object value = u3.getValue();
                C0 setState = (C0) ((InterfaceC1618g) value);
                kotlin.jvm.internal.h.g(setState, "$this$setState");
                if (u3.j(value, C0.a(setState, false, false, z11, false, false, false, false, null, null, null, 1019))) {
                    break;
                } else {
                    z11 = z10;
                }
            }
        }
        u(lifecycleState);
    }

    public final void q() {
        U0 u3;
        Object value;
        C0 setState;
        if (((C0) l()).f29106e) {
            return;
        }
        if (!this.f29205i) {
            do {
                u3 = this.f29201e;
                value = u3.getValue();
                setState = (C0) ((InterfaceC1618g) value);
                kotlin.jvm.internal.h.g(setState, "$this$setState");
            } while (!u3.j(value, C0.a(setState, false, false, false, false, true, false, false, null, null, null, 1007)));
        }
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(this), null, null, new ScanDeviceViewModel$retryRefresh$2(this, null), 3);
    }

    public final void r() {
        C0 c10 = (C0) l();
        if (this.f29118m && o() && !c10.f29108g) {
            p289y3.a.N(this.k);
        }
    }

    public final void s() {
        this.k.d();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Map] */
    public final void t(p008a9.c device, com.ugreen.iot.ui.dev.E e10) {
        kotlin.jvm.internal.h.g(device, "device");
        if (device instanceof p008a9.b) {
            m(new C1639x(device, 2));
            return;
        }
        if (!(device instanceof p008a9.a)) {
            if (e10 != null) {
                e10.invoke();
                return;
            }
            return;
        }
        DeviceBean deviceBeanV = p095h3.d.V((p008a9.a) device);
        if (com.ugreen.common.a.f27543d.containsKey(deviceBeanV.getTypeName())) {
            FirstDeviceAddCoordinator.a(deviceBeanV, false);
            m(new C1639x(deviceBeanV, 3));
        } else if (e10 != null) {
            e10.invoke();
        }
    }

    public final void u(Lifecycle$State lifecycle$State) {
        if (o() && lifecycle$State.isAtLeast(Lifecycle$State.STARTED) && this.f29118m) {
            r();
        } else {
            s();
        }
    }
}
