package com.ugreen.iot.ui.fragment.deviceSetup;

import androidx.compose.foundation.text.o;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f28726a;

    public n(List rememberWifiList) {
        kotlin.jvm.internal.h.g(rememberWifiList, "rememberWifiList");
        this.f28726a = rememberWifiList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && kotlin.jvm.internal.h.b(this.f28726a, ((n) obj).f28726a);
    }

    public final int hashCode() {
        return o.e(this.f28726a, Boolean.hashCode(false) * 31, 31);
    }

    public final String toString() {
        return "WifiListDialogState(isLoadingList=false, rememberWifiList=" + this.f28726a + ", wifiList=null)";
    }
}
