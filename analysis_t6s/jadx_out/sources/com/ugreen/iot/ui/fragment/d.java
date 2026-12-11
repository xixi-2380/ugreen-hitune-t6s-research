package com.ugreen.iot.ui.fragment;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28682a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28683b = "";
    public final String c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28684d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f28685e = "";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f28682a.equals(dVar.f28682a) && this.f28683b.equals(dVar.f28683b) && this.c.equals(dVar.c) && this.f28684d.equals(dVar.f28684d) && this.f28685e.equals(dVar.f28685e);
    }

    public final int hashCode() {
        return o.d(o.d(o.d(o.d(this.f28682a.hashCode() * 31, 31, this.f28683b), 31, this.c), 31, this.f28684d), 961, this.f28685e);
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("UIState(ivTipData=null, title=", this.f28682a, ", desc=", this.f28683b, ", tip=");
        D0.c.C(sbO, this.c, ", btnPrimaryText=", this.f28684d, ", btnSecondaryText=");
        return d1.p(this.f28685e, ", onClickPrimary=null, onClickSecondary=null)", sbO);
    }
}
