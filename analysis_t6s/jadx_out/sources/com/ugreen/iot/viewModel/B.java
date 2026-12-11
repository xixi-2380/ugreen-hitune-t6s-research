package com.ugreen.iot.viewModel;

import com.ugreen.data.DeviceBean;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class B implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29101a;

    public /* synthetic */ B(int i3) {
        this.f29101a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f29101a) {
            case 0:
                C0.c initializer = (C0.c) obj;
                kotlin.jvm.internal.h.g(initializer, "$this$initializer");
                return new F(new C(0), HomeNearbyScanViewModel$Companion$Factory$1$1$3.INSTANCE);
            case 1:
                C0.c initializer2 = (C0.c) obj;
                kotlin.jvm.internal.h.g(initializer2, "$this$initializer");
                return new C1640y(p087g9.c.f30625a.e());
            case 2:
                DeviceBean it = (DeviceBean) obj;
                kotlin.jvm.internal.h.g(it, "it");
                String mac = it.getMac();
                String str = null;
                if (mac == null || kotlin.text.q.N0(mac)) {
                    mac = null;
                }
                String bleMac = it.getBleMac();
                if (bleMac == null || kotlin.text.q.N0(bleMac)) {
                    bleMac = null;
                }
                String boxmac = it.getBoxmac();
                if (boxmac != null && !kotlin.text.q.N0(boxmac)) {
                    str = boxmac;
                }
                return kotlin.collections.s.u0(kotlin.collections.p.t0(new String[]{mac, bleMac, str}));
            case 3:
                kotlin.text.m match = (kotlin.text.m) obj;
                kotlin.jvm.internal.h.g(match, "match");
                return ((kotlin.text.n) match).c().equals(":") ? "-" : "_";
            case 4:
                kotlin.text.m match2 = (kotlin.text.m) obj;
                kotlin.jvm.internal.h.g(match2, "match");
                return ((kotlin.text.n) match2).c().equals(":") ? "-" : "_";
            case 5:
                DeviceBean it2 = (DeviceBean) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                String mac2 = it2.getMac();
                if (mac2 != null) {
                    return mac2;
                }
                String bleMac2 = it2.getBleMac();
                if (bleMac2 != null) {
                    return bleMac2;
                }
                String typeName = it2.getTypeName();
                return typeName == null ? it2.getName() : typeName;
            default:
                C0.c initializer3 = (C0.c) obj;
                kotlin.jvm.internal.h.g(initializer3, "$this$initializer");
                com.ugreen.care.domain.repo.k kVarF = p087g9.h.f30633a.f();
                return new E0(kVarF, new com.ugreen.care.repo.device.setup.b(kVarF), androidx.p011lifecycle.A.c(initializer3));
        }
    }
}
