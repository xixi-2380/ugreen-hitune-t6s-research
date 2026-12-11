package com.ugreen.rnmodule.ear.model;

import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/LogUploadParams;", "", AUserTrack.UTKEY_START_TIME, "", AUserTrack.UTKEY_END_TIME, "<init>", "(Ljava/lang/Long;Ljava/lang/Long;)V", "getStartTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEndTime", "component1", "component2", "copy", "(Ljava/lang/Long;Ljava/lang/Long;)Lcom/ugreen/rnmodule/ear/model/LogUploadParams;", "equals", "", "other", "hashCode", "", "toString", "", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LogUploadParams {
    private final Long endTime;
    private final Long startTime;

    public LogUploadParams(Long l3, Long l10) {
        this.startTime = l3;
        this.endTime = l10;
    }

    public static /* synthetic */ LogUploadParams copy$default(LogUploadParams logUploadParams, Long l3, Long l10, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            l3 = logUploadParams.startTime;
        }
        if ((i3 & 2) != 0) {
            l10 = logUploadParams.endTime;
        }
        return logUploadParams.copy(l3, l10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getEndTime() {
        return this.endTime;
    }

    public final LogUploadParams copy(Long startTime, Long endTime) {
        return new LogUploadParams(startTime, endTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogUploadParams)) {
            return false;
        }
        LogUploadParams logUploadParams = (LogUploadParams) other;
        return h.b(this.startTime, logUploadParams.startTime) && h.b(this.endTime, logUploadParams.endTime);
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        Long l3 = this.startTime;
        int iHashCode = (l3 == null ? 0 : l3.hashCode()) * 31;
        Long l10 = this.endTime;
        return iHashCode + (l10 != null ? l10.hashCode() : 0);
    }

    public String toString() {
        return "LogUploadParams(startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
    }
}
