package com.ugreen.iot.repository;

import com.ugreen.db.room.base.model.datamanager.SummaryDetailEntity;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f28437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SummaryDetailEntity f28438b;

    public e(long j, SummaryDetailEntity summaryDetailEntity) {
        this.f28437a = j;
        this.f28438b = summaryDetailEntity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f28437a == eVar.f28437a && kotlin.jvm.internal.h.b(this.f28438b, eVar.f28438b);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.f28437a) * 31;
        SummaryDetailEntity summaryDetailEntity = this.f28438b;
        return iHashCode + (summaryDetailEntity == null ? 0 : summaryDetailEntity.hashCode());
    }

    public final String toString() {
        return "SummaryTaskContext(transcriptionId=" + this.f28437a + ", summaryDetail=" + this.f28438b + ")";
    }
}
