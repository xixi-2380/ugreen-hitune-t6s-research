package com.ugreen.iot.mimi.data;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.ugreen.rnmodule.ear.mimi.MimiRnFirmwareOperation;
import kotlinx.coroutines.C2128q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28407b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MimiRnFirmwareOperation f28408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f28409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C2128q f28410f;

    public b(String str, String str2, long j, MimiRnFirmwareOperation operation, long j2, C2128q c2128q) {
        kotlin.jvm.internal.h.g(operation, "operation");
        this.f28406a = str;
        this.f28407b = str2;
        this.c = j;
        this.f28408d = operation;
        this.f28409e = j2;
        this.f28410f = c2128q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f28406a.equals(bVar.f28406a) && this.f28407b.equals(bVar.f28407b) && this.c == bVar.c && this.f28408d == bVar.f28408d && this.f28409e == bVar.f28409e && this.f28410f.equals(bVar.f28410f);
    }

    public final int hashCode() {
        return this.f28410f.hashCode() + d1.d((this.f28408d.hashCode() + d1.d(o.d(this.f28406a.hashCode() * 31, 31, this.f28407b), 31, this.c)) * 31, 31, this.f28409e);
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("PendingRequest(requestId=", this.f28406a, ", deviceUniqueCode=", this.f28407b, ", revision=");
        sbO.append(this.c);
        sbO.append(", operation=");
        sbO.append(this.f28408d);
        d1.C(sbO, ", createdAtMillis=", this.f28409e, ", deferred=");
        sbO.append(this.f28410f);
        sbO.append(")");
        return sbO.toString();
    }
}
