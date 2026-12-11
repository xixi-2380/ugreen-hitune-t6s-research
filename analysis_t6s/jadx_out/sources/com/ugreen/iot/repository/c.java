package com.ugreen.iot.repository;

import com.ugreen.common.aiutils.SummaryResultInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SummaryResultInfo f28436a;

    public c(SummaryResultInfo summaryResultInfo) {
        this.f28436a = summaryResultInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && kotlin.jvm.internal.h.b(this.f28436a, ((c) obj).f28436a);
    }

    public final int hashCode() {
        return this.f28436a.hashCode();
    }

    public final String toString() {
        return "Success(data=" + this.f28436a + ")";
    }
}
