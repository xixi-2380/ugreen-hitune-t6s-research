package com.ugreen.rnmodule.ear.model;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ.\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/AiStopRecordingParams;", "", "recordingType", "", "type", "timeout", "<init>", "(IILjava/lang/Integer;)V", "getRecordingType", "()I", "getType", "getTimeout", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(IILjava/lang/Integer;)Lcom/ugreen/rnmodule/ear/model/AiStopRecordingParams;", "equals", "", "other", "hashCode", "toString", "", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AiStopRecordingParams {
    private final int recordingType;
    private final Integer timeout;
    private final int type;

    public AiStopRecordingParams(int i3, int i10, Integer num) {
        this.recordingType = i3;
        this.type = i10;
        this.timeout = num;
    }

    public static /* synthetic */ AiStopRecordingParams copy$default(AiStopRecordingParams aiStopRecordingParams, int i3, int i10, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i3 = aiStopRecordingParams.recordingType;
        }
        if ((i11 & 2) != 0) {
            i10 = aiStopRecordingParams.type;
        }
        if ((i11 & 4) != 0) {
            num = aiStopRecordingParams.timeout;
        }
        return aiStopRecordingParams.copy(i3, i10, num);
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
    public final Integer getTimeout() {
        return this.timeout;
    }

    public final AiStopRecordingParams copy(int recordingType, int type, Integer timeout) {
        return new AiStopRecordingParams(recordingType, type, timeout);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiStopRecordingParams)) {
            return false;
        }
        AiStopRecordingParams aiStopRecordingParams = (AiStopRecordingParams) other;
        return this.recordingType == aiStopRecordingParams.recordingType && this.type == aiStopRecordingParams.type && h.b(this.timeout, aiStopRecordingParams.timeout);
    }

    public final int getRecordingType() {
        return this.recordingType;
    }

    public final Integer getTimeout() {
        return this.timeout;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int iC = o.c(this.type, Integer.hashCode(this.recordingType) * 31, 31);
        Integer num = this.timeout;
        return iC + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        int i3 = this.recordingType;
        int i10 = this.type;
        Integer num = this.timeout;
        StringBuilder sbL = d.l(i3, i10, "AiStopRecordingParams(recordingType=", ", type=", ", timeout=");
        sbL.append(num);
        sbL.append(")");
        return sbL.toString();
    }

    public /* synthetic */ AiStopRecordingParams(int i3, int i10, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, i10, (i11 & 4) != 0 ? null : num);
    }
}
