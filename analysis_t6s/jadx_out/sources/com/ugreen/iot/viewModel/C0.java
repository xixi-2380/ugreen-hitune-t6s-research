package com.ugreen.iot.viewModel;

import androidx.appcompat.widget.d1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0 implements InterfaceC1618g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f29104b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f29106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f29107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f29108g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f29109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f29110i;
    public final p022b9.f j;

    public C0(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, List list, List productGroupList, p022b9.f fVar) {
        kotlin.jvm.internal.h.g(productGroupList, "productGroupList");
        this.f29103a = z10;
        this.f29104b = z11;
        this.c = z12;
        this.f29105d = z13;
        this.f29106e = z14;
        this.f29107f = z15;
        this.f29108g = z16;
        this.f29109h = list;
        this.f29110i = productGroupList;
        this.j = fVar;
    }

    public static C0 a(C0 c10, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, List list, List list2, p022b9.f fVar, int i3) {
        if ((i3 & 1) != 0) {
            z10 = c10.f29103a;
        }
        boolean z17 = z10;
        if ((i3 & 2) != 0) {
            z11 = c10.f29104b;
        }
        boolean z18 = z11;
        if ((i3 & 4) != 0) {
            z12 = c10.c;
        }
        boolean z19 = z12;
        if ((i3 & 8) != 0) {
            z13 = c10.f29105d;
        }
        boolean z20 = z13;
        boolean z21 = (i3 & 16) != 0 ? c10.f29106e : z14;
        boolean z22 = (i3 & 32) != 0 ? c10.f29107f : z15;
        boolean z23 = (i3 & 64) != 0 ? c10.f29108g : z16;
        List list3 = (i3 & 128) != 0 ? c10.f29109h : list;
        List productGroupList = (i3 & 256) != 0 ? c10.f29110i : list2;
        p022b9.f fVar2 = (i3 & 512) != 0 ? c10.j : fVar;
        c10.getClass();
        kotlin.jvm.internal.h.g(productGroupList, "productGroupList");
        return new C0(z17, z18, z19, z20, z21, z22, z23, list3, productGroupList, fVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0)) {
            return false;
        }
        C0 c10 = (C0) obj;
        return this.f29103a == c10.f29103a && this.f29104b == c10.f29104b && this.c == c10.c && this.f29105d == c10.f29105d && this.f29106e == c10.f29106e && this.f29107f == c10.f29107f && this.f29108g == c10.f29108g && kotlin.jvm.internal.h.b(this.f29109h, c10.f29109h) && kotlin.jvm.internal.h.b(this.f29110i, c10.f29110i) && kotlin.jvm.internal.h.b(this.j, c10.j);
    }

    public final int hashCode() {
        int iE = d1.e(d1.e(d1.e(d1.e(d1.e(d1.e(Boolean.hashCode(this.f29103a) * 31, 31, this.f29104b), 31, this.c), 31, this.f29105d), 31, this.f29106e), 31, this.f29107f), 31, this.f29108g);
        List list = this.f29109h;
        int iE2 = androidx.compose.foundation.text.o.e(this.f29110i, (iE + (list == null ? 0 : list.hashCode())) * 31, 31);
        p022b9.f fVar = this.j;
        return iE2 + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbQ = androidx.media3.common.d.q("ScanDeviceUiState(hasBlePermission=", ", isSupportBle=", ", isEnableBle=", this.f29103a, this.f29104b);
        sbQ.append(this.c);
        sbQ.append(", isLocationEnabled=");
        sbQ.append(this.f29105d);
        sbQ.append(", isRefreshing=");
        sbQ.append(this.f29106e);
        sbQ.append(", isAcquireDataEmpty=");
        sbQ.append(this.f29107f);
        sbQ.append(", scanning=");
        sbQ.append(this.f29108g);
        sbQ.append(", deviceList=");
        sbQ.append(this.f29109h);
        sbQ.append(", productGroupList=");
        sbQ.append(this.f29110i);
        sbQ.append(", selectGroup=");
        sbQ.append(this.j);
        sbQ.append(")");
        return sbQ.toString();
    }
}
