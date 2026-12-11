package com.ugreen.common.aiutils;

import D0.c;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/ugreen/common/aiutils/SummaryResultInfo;", "", "taskId", "", "processStatus", "", "content", "title", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getTaskId", "()Ljava/lang/String;", "getProcessStatus", "()I", "getContent", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SummaryResultInfo {
    private final String content;
    private final int processStatus;
    private final String taskId;
    private final String title;

    public SummaryResultInfo(String taskId, int i3, String str, String str2) {
        h.g(taskId, "taskId");
        this.taskId = taskId;
        this.processStatus = i3;
        this.content = str;
        this.title = str2;
    }

    public static /* synthetic */ SummaryResultInfo copy$default(SummaryResultInfo summaryResultInfo, String str, int i3, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = summaryResultInfo.taskId;
        }
        if ((i10 & 2) != 0) {
            i3 = summaryResultInfo.processStatus;
        }
        if ((i10 & 4) != 0) {
            str2 = summaryResultInfo.content;
        }
        if ((i10 & 8) != 0) {
            str3 = summaryResultInfo.title;
        }
        return summaryResultInfo.copy(str, i3, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getProcessStatus() {
        return this.processStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final SummaryResultInfo copy(String taskId, int processStatus, String content, String title) {
        h.g(taskId, "taskId");
        return new SummaryResultInfo(taskId, processStatus, content, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SummaryResultInfo)) {
            return false;
        }
        SummaryResultInfo summaryResultInfo = (SummaryResultInfo) other;
        return h.b(this.taskId, summaryResultInfo.taskId) && this.processStatus == summaryResultInfo.processStatus && h.b(this.content, summaryResultInfo.content) && h.b(this.title, summaryResultInfo.title);
    }

    public final String getContent() {
        return this.content;
    }

    public final int getProcessStatus() {
        return this.processStatus;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iC = o.c(this.processStatus, this.taskId.hashCode() * 31, 31);
        String str = this.content;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.taskId;
        int i3 = this.processStatus;
        return d.k(c.q("SummaryResultInfo(taskId=", i3, str, ", processStatus=", ", content="), this.content, ", title=", this.title, ")");
    }

    public /* synthetic */ SummaryResultInfo(String str, int i3, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i3, str2, (i10 & 8) != 0 ? null : str3);
    }
}
