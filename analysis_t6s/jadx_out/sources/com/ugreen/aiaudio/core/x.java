package com.ugreen.aiaudio.core;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.ugreen.aiaudio.contract.AiCapability;
import com.ugreen.aiaudio.contract.AiVendorRuntimeExclusivity;
import com.ugreen.aiaudio.contract.C1434b;
import com.ugreen.aiaudio.contract.N;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AiCapability f27195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1434b f27196b;
    public final b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AiVendorRuntimeExclusivity f27198e;

    public x(AiCapability capability, C1434b c1434b, b bVar, String str, AiVendorRuntimeExclusivity exclusivity) {
        kotlin.jvm.internal.h.g(capability, "capability");
        kotlin.jvm.internal.h.g(exclusivity, "exclusivity");
        this.f27195a = capability;
        this.f27196b = c1434b;
        this.c = bVar;
        this.f27197d = str;
        this.f27198e = exclusivity;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0033  */
    public final boolean equals(Object obj) {
        boolean zB;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (this.f27195a != xVar.f27195a || !kotlin.jvm.internal.h.b(this.f27196b, xVar.f27196b) || !kotlin.jvm.internal.h.b(this.c, xVar.c)) {
            return false;
        }
        String str = xVar.f27197d;
        String str2 = this.f27197d;
        if (str2 == null) {
            if (str == null) {
                zB = true;
            } else {
                zB = false;
            }
        } else if (str == null) {
            zB = false;
        } else {
            zB = kotlin.jvm.internal.h.b(str2, str);
        }
        return zB && this.f27198e == xVar.f27198e;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.f27196b.hashCode() + (this.f27195a.hashCode() * 31)) * 31)) * 31;
        String str = this.f27197d;
        return this.f27198e.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        String str = this.f27197d;
        return "OperationRoutingContext(capability=" + this.f27195a + ", config=" + this.f27196b + ", factory=" + this.c + ", currentType=" + (str == null ? TmpConstant.GROUP_ROLE_UNKNOWN : N.b(str)) + ", exclusivity=" + this.f27198e + ")";
    }
}
