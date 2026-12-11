package io.mimi.sdk.testflow.flowfactory;

import io.mimi.hte.AmbientLoudnessRating;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@p080g.a
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lio/mimi/sdk/testflow/flowfactory/MutableInterruptionData;", "", "loudnessLimit", "Lio/mimi/hte/AmbientLoudnessRating;", "loudnessEventCount", "", "(Lio/mimi/hte/AmbientLoudnessRating;I)V", "getLoudnessEventCount", "()I", "setLoudnessEventCount", "(I)V", "getLoudnessLimit", "()Lio/mimi/hte/AmbientLoudnessRating;", "setLoudnessLimit", "(Lio/mimi/hte/AmbientLoudnessRating;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "libtestflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MutableInterruptionData {
    private int loudnessEventCount;
    private AmbientLoudnessRating loudnessLimit;

    /* JADX WARN: Multi-variable type inference failed */
    public MutableInterruptionData() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ MutableInterruptionData copy$default(MutableInterruptionData mutableInterruptionData, AmbientLoudnessRating ambientLoudnessRating, int i3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            ambientLoudnessRating = mutableInterruptionData.loudnessLimit;
        }
        if ((i10 & 2) != 0) {
            i3 = mutableInterruptionData.loudnessEventCount;
        }
        return mutableInterruptionData.copy(ambientLoudnessRating, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AmbientLoudnessRating getLoudnessLimit() {
        return this.loudnessLimit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLoudnessEventCount() {
        return this.loudnessEventCount;
    }

    public final MutableInterruptionData copy(AmbientLoudnessRating loudnessLimit, int loudnessEventCount) {
        kotlin.jvm.internal.h.g(loudnessLimit, "loudnessLimit");
        return new MutableInterruptionData(loudnessLimit, loudnessEventCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MutableInterruptionData)) {
            return false;
        }
        MutableInterruptionData mutableInterruptionData = (MutableInterruptionData) other;
        return this.loudnessLimit == mutableInterruptionData.loudnessLimit && this.loudnessEventCount == mutableInterruptionData.loudnessEventCount;
    }

    public final int getLoudnessEventCount() {
        return this.loudnessEventCount;
    }

    public final AmbientLoudnessRating getLoudnessLimit() {
        return this.loudnessLimit;
    }

    public int hashCode() {
        return Integer.hashCode(this.loudnessEventCount) + (this.loudnessLimit.hashCode() * 31);
    }

    public final void setLoudnessEventCount(int i3) {
        this.loudnessEventCount = i3;
    }

    public final void setLoudnessLimit(AmbientLoudnessRating ambientLoudnessRating) {
        kotlin.jvm.internal.h.g(ambientLoudnessRating, "<set-?>");
        this.loudnessLimit = ambientLoudnessRating;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MutableInterruptionData(loudnessLimit=");
        sb2.append(this.loudnessLimit);
        sb2.append(", loudnessEventCount=");
        return D0.c.m(sb2, this.loudnessEventCount, ')');
    }

    public MutableInterruptionData(AmbientLoudnessRating loudnessLimit, int i3) {
        kotlin.jvm.internal.h.g(loudnessLimit, "loudnessLimit");
        this.loudnessLimit = loudnessLimit;
        this.loudnessEventCount = i3;
    }

    public /* synthetic */ MutableInterruptionData(AmbientLoudnessRating ambientLoudnessRating, int i3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? AmbientLoudnessRating.LOUD : ambientLoudnessRating, (i10 & 2) != 0 ? 0 : i3);
    }
}
