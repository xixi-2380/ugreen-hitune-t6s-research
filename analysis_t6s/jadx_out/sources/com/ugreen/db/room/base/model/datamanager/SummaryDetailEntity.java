package com.ugreen.db.room.base.model.datamanager;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.quick.qt.analytics.pro.j;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u0085\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\nHÖ\u0001J\t\u00103\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0016\u0010\u000e\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u00064"}, d2 = {"Lcom/ugreen/db/room/base/model/datamanager/SummaryDetailEntity;", "", "id", "", j.f24301Q, "", "transcriptionId", "summaryTemplateId", "targetLanguage", "aiType", "", "taskId", "summary", "title", "status", "createTime", "updateTime", "<init>", "(JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IJJ)V", "getId", "()J", "getUuid", "()Ljava/lang/String;", "getTranscriptionId", "getSummaryTemplateId", "getTargetLanguage", "getAiType", "()I", "getTaskId", "getSummary", "getTitle", "getStatus", "getCreateTime", "getUpdateTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "toString", "db_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SummaryDetailEntity {
    private final int aiType;
    private final long createTime;
    private final long id;
    private final int status;
    private final String summary;
    private final String summaryTemplateId;
    private final String targetLanguage;
    private final String taskId;
    private final String title;
    private final long transcriptionId;
    private final long updateTime;
    private final String uuid;

    public SummaryDetailEntity(long j, String uuid, long j2, String summaryTemplateId, String targetLanguage, int i3, String taskId, String str, String str2, int i10, long j3, long j9) {
        h.g(uuid, "uuid");
        h.g(summaryTemplateId, "summaryTemplateId");
        h.g(targetLanguage, "targetLanguage");
        h.g(taskId, "taskId");
        this.id = j;
        this.uuid = uuid;
        this.transcriptionId = j2;
        this.summaryTemplateId = summaryTemplateId;
        this.targetLanguage = targetLanguage;
        this.aiType = i3;
        this.taskId = taskId;
        this.summary = str;
        this.title = str2;
        this.status = i10;
        this.createTime = j3;
        this.updateTime = j9;
    }

    public static /* synthetic */ SummaryDetailEntity copy$default(SummaryDetailEntity summaryDetailEntity, long j, String str, long j2, String str2, String str3, int i3, String str4, String str5, String str6, int i10, long j3, long j9, int i11, Object obj) {
        long j10;
        long j11;
        long j12 = (i11 & 1) != 0 ? summaryDetailEntity.id : j;
        String str7 = (i11 & 2) != 0 ? summaryDetailEntity.uuid : str;
        long j13 = (i11 & 4) != 0 ? summaryDetailEntity.transcriptionId : j2;
        String str8 = (i11 & 8) != 0 ? summaryDetailEntity.summaryTemplateId : str2;
        String str9 = (i11 & 16) != 0 ? summaryDetailEntity.targetLanguage : str3;
        int i12 = (i11 & 32) != 0 ? summaryDetailEntity.aiType : i3;
        String str10 = (i11 & 64) != 0 ? summaryDetailEntity.taskId : str4;
        String str11 = (i11 & 128) != 0 ? summaryDetailEntity.summary : str5;
        String str12 = (i11 & 256) != 0 ? summaryDetailEntity.title : str6;
        int i13 = (i11 & 512) != 0 ? summaryDetailEntity.status : i10;
        long j14 = (i11 & 1024) != 0 ? summaryDetailEntity.createTime : j3;
        if ((i11 & 2048) != 0) {
            j10 = summaryDetailEntity.updateTime;
            j11 = j12;
        } else {
            j10 = j9;
            j11 = j12;
        }
        return summaryDetailEntity.copy(j11, str7, j13, str8, str9, i12, str10, str11, str12, i13, j14, j10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getCreateTime() {
        return this.createTime;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getUpdateTime() {
        return this.updateTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getTranscriptionId() {
        return this.transcriptionId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSummaryTemplateId() {
        return this.summaryTemplateId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTargetLanguage() {
        return this.targetLanguage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getAiType() {
        return this.aiType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final SummaryDetailEntity copy(long id2, String uuid, long transcriptionId, String summaryTemplateId, String targetLanguage, int aiType, String taskId, String summary, String title, int status, long createTime, long updateTime) {
        h.g(uuid, "uuid");
        h.g(summaryTemplateId, "summaryTemplateId");
        h.g(targetLanguage, "targetLanguage");
        h.g(taskId, "taskId");
        return new SummaryDetailEntity(id2, uuid, transcriptionId, summaryTemplateId, targetLanguage, aiType, taskId, summary, title, status, createTime, updateTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SummaryDetailEntity)) {
            return false;
        }
        SummaryDetailEntity summaryDetailEntity = (SummaryDetailEntity) other;
        return this.id == summaryDetailEntity.id && h.b(this.uuid, summaryDetailEntity.uuid) && this.transcriptionId == summaryDetailEntity.transcriptionId && h.b(this.summaryTemplateId, summaryDetailEntity.summaryTemplateId) && h.b(this.targetLanguage, summaryDetailEntity.targetLanguage) && this.aiType == summaryDetailEntity.aiType && h.b(this.taskId, summaryDetailEntity.taskId) && h.b(this.summary, summaryDetailEntity.summary) && h.b(this.title, summaryDetailEntity.title) && this.status == summaryDetailEntity.status && this.createTime == summaryDetailEntity.createTime && this.updateTime == summaryDetailEntity.updateTime;
    }

    public final int getAiType() {
        return this.aiType;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final long getId() {
        return this.id;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final String getSummaryTemplateId() {
        return this.summaryTemplateId;
    }

    public final String getTargetLanguage() {
        return this.targetLanguage;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getTranscriptionId() {
        return this.transcriptionId;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        int iD = o.d(o.c(this.aiType, o.d(o.d(d1.d(o.d(Long.hashCode(this.id) * 31, 31, this.uuid), 31, this.transcriptionId), 31, this.summaryTemplateId), 31, this.targetLanguage), 31), 31, this.taskId);
        String str = this.summary;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        return Long.hashCode(this.updateTime) + d1.d(o.c(this.status, (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31, this.createTime);
    }

    public String toString() {
        long j = this.id;
        String str = this.uuid;
        long j2 = this.transcriptionId;
        String str2 = this.summaryTemplateId;
        String str3 = this.targetLanguage;
        int i3 = this.aiType;
        String str4 = this.taskId;
        String str5 = this.summary;
        String str6 = this.title;
        int i10 = this.status;
        long j3 = this.createTime;
        long j9 = this.updateTime;
        StringBuilder sb2 = new StringBuilder("SummaryDetailEntity(id=");
        sb2.append(j);
        sb2.append(", uuid=");
        sb2.append(str);
        d1.C(sb2, ", transcriptionId=", j2, ", summaryTemplateId=");
        c.C(sb2, str2, ", targetLanguage=", str3, ", aiType=");
        o.z(i3, ", taskId=", str4, ", summary=", sb2);
        c.C(sb2, str5, ", title=", str6, ", status=");
        sb2.append(i10);
        sb2.append(", createTime=");
        sb2.append(j3);
        sb2.append(", updateTime=");
        sb2.append(j9);
        sb2.append(")");
        return sb2.toString();
    }

    public /* synthetic */ SummaryDetailEntity(long j, String str, long j2, String str2, String str3, int i3, String str4, String str5, String str6, int i10, long j3, long j9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0L : j, (i11 & 2) != 0 ? UUID.randomUUID().toString() : str, j2, str2, (i11 & 16) != 0 ? "" : str3, (i11 & 32) != 0 ? -1 : i3, str4, (i11 & 128) != 0 ? null : str5, (i11 & 256) != 0 ? null : str6, (i11 & 512) != 0 ? 1 : i10, (i11 & 1024) != 0 ? System.currentTimeMillis() : j3, (i11 & 2048) != 0 ? System.currentTimeMillis() : j9);
    }
}
