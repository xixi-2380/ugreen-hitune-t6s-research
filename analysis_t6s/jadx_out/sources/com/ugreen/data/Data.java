package com.ugreen.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/ugreen/data/Data;", "", "taskStatus", "", "textSummaryInfo", "Lcom/ugreen/data/TextSummaryInfo;", "<init>", "(ILcom/ugreen/data/TextSummaryInfo;)V", "getTaskStatus", "()I", "getTextSummaryInfo", "()Lcom/ugreen/data/TextSummaryInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Data {
    private final int taskStatus;
    private final TextSummaryInfo textSummaryInfo;

    public Data(int i3, TextSummaryInfo textSummaryInfo) {
        this.taskStatus = i3;
        this.textSummaryInfo = textSummaryInfo;
    }

    public static /* synthetic */ Data copy$default(Data data, int i3, TextSummaryInfo textSummaryInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i3 = data.taskStatus;
        }
        if ((i10 & 2) != 0) {
            textSummaryInfo = data.textSummaryInfo;
        }
        return data.copy(i3, textSummaryInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTaskStatus() {
        return this.taskStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextSummaryInfo getTextSummaryInfo() {
        return this.textSummaryInfo;
    }

    public final Data copy(int taskStatus, TextSummaryInfo textSummaryInfo) {
        return new Data(taskStatus, textSummaryInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Data)) {
            return false;
        }
        Data data = (Data) other;
        return this.taskStatus == data.taskStatus && h.b(this.textSummaryInfo, data.textSummaryInfo);
    }

    public final int getTaskStatus() {
        return this.taskStatus;
    }

    public final TextSummaryInfo getTextSummaryInfo() {
        return this.textSummaryInfo;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.taskStatus) * 31;
        TextSummaryInfo textSummaryInfo = this.textSummaryInfo;
        return iHashCode + (textSummaryInfo == null ? 0 : textSummaryInfo.hashCode());
    }

    public String toString() {
        return "Data(taskStatus=" + this.taskStatus + ", textSummaryInfo=" + this.textSummaryInfo + ")";
    }

    public /* synthetic */ Data(int i3, TextSummaryInfo textSummaryInfo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, (i10 & 2) != 0 ? null : textSummaryInfo);
    }
}
