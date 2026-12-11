package com.ugreen.rnmodule.ear.model;

import D0.c;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012JF\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/ugreen/rnmodule/ear/model/AiStartRecordingParams;", "", "recordingType", "", "type", "from", "", "to", "timeout", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getRecordingType", "()I", "getType", "getFrom", "()Ljava/lang/String;", "getTo", "getTimeout", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/ugreen/rnmodule/ear/model/AiStartRecordingParams;", "equals", "", "other", "hashCode", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AiStartRecordingParams {
    private final String from;
    private final int recordingType;
    private final Integer timeout;
    private final String to;
    private final int type;

    public AiStartRecordingParams(int i3, int i10, String str, String str2, Integer num) {
        this.recordingType = i3;
        this.type = i10;
        this.from = str;
        this.to = str2;
        this.timeout = num;
    }

    public static /* synthetic */ AiStartRecordingParams copy$default(AiStartRecordingParams aiStartRecordingParams, int i3, int i10, String str, String str2, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i3 = aiStartRecordingParams.recordingType;
        }
        if ((i11 & 2) != 0) {
            i10 = aiStartRecordingParams.type;
        }
        if ((i11 & 4) != 0) {
            str = aiStartRecordingParams.from;
        }
        if ((i11 & 8) != 0) {
            str2 = aiStartRecordingParams.to;
        }
        if ((i11 & 16) != 0) {
            num = aiStartRecordingParams.timeout;
        }
        Integer num2 = num;
        String str3 = str;
        return aiStartRecordingParams.copy(i3, i10, str3, str2, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRecordingType() {
        return this.recordingType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTo() {
        return this.to;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getTimeout() {
        return this.timeout;
    }

    public final AiStartRecordingParams copy(int recordingType, int type, String from, String to, Integer timeout) {
        return new AiStartRecordingParams(recordingType, type, from, to, timeout);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiStartRecordingParams)) {
            return false;
        }
        AiStartRecordingParams aiStartRecordingParams = (AiStartRecordingParams) other;
        return this.recordingType == aiStartRecordingParams.recordingType && this.type == aiStartRecordingParams.type && h.b(this.from, aiStartRecordingParams.from) && h.b(this.to, aiStartRecordingParams.to) && h.b(this.timeout, aiStartRecordingParams.timeout);
    }

    public final String getFrom() {
        return this.from;
    }

    public final int getRecordingType() {
        return this.recordingType;
    }

    public final Integer getTimeout() {
        return this.timeout;
    }

    public final String getTo() {
        return this.to;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int iC = o.c(this.type, Integer.hashCode(this.recordingType) * 31, 31);
        String str = this.from;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.to;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.timeout;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        int i3 = this.recordingType;
        int i10 = this.type;
        String str = this.from;
        String str2 = this.to;
        Integer num = this.timeout;
        StringBuilder sbL = d.l(i3, i10, "AiStartRecordingParams(recordingType=", ", type=", ", from=");
        c.C(sbL, str, ", to=", str2, ", timeout=");
        sbL.append(num);
        sbL.append(")");
        return sbL.toString();
    }

    public /* synthetic */ AiStartRecordingParams(int i3, int i10, String str, String str2, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, i10, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? null : num);
    }
}
