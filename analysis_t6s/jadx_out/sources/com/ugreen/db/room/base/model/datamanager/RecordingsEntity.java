package com.ugreen.db.room.base.model.datamanager;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import com.quick.qt.analytics.pro.j;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;
import p281x9.C2185a;
import p281x9.b;
import p281x9.w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0014J\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0014J\u0012\u0010!\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b!\u0010\"J|\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b%\u0010\u0016J\u0010\u0010&\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b0\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00101\u001a\u0004\b2\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00103\u001a\u0004\b4\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00105\u001a\u0004\b6\u0010\u001dR\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b7\u0010\u001bR\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010,\u001a\u0004\b8\u0010\u0014R\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010,\u001a\u0004\b9\u0010\u0014R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010:\u001a\u0004\b;\u0010\"¨\u0006<"}, d2 = {"Lcom/ugreen/db/room/base/model/datamanager/RecordingsEntity;", "", "", "id", "", j.f24301Q, "fileId", "providerFileId", "", "aiType", "Lx9/w;", "type", "nameIndex", AUserTrack.UTKEY_START_TIME, "duration", "Lx9/b;", "extra", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Lx9/w;Ljava/lang/Integer;JJLx9/b;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "()Ljava/lang/Long;", "component5", "()Ljava/lang/Integer;", "component6", "()Lx9/w;", "component7", "component8", "component9", "component10", "()Lx9/b;", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Lx9/w;Ljava/lang/Integer;JJLx9/b;)Lcom/ugreen/db/room/base/model/datamanager/RecordingsEntity;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getId", "Ljava/lang/String;", "getUuid", "getFileId", "Ljava/lang/Long;", "getProviderFileId", "Ljava/lang/Integer;", "getAiType", "Lx9/w;", "getType", "getNameIndex", "getStartTime", "getDuration", "Lx9/b;", "getExtra", "db_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RecordingsEntity {
    private final Integer aiType;
    private final long duration;
    private final b extra;
    private final String fileId;
    private final long id;
    private final Integer nameIndex;
    private final Long providerFileId;
    private final long startTime;
    private final w type;
    private final String uuid;

    public RecordingsEntity(long j, String uuid, String fileId, Long l3, Integer num, w type, Integer num2, long j2, long j3, b bVar) {
        h.g(uuid, "uuid");
        h.g(fileId, "fileId");
        h.g(type, "type");
        this.id = j;
        this.uuid = uuid;
        this.fileId = fileId;
        this.providerFileId = l3;
        this.aiType = num;
        this.type = type;
        this.nameIndex = num2;
        this.startTime = j2;
        this.duration = j3;
        this.extra = bVar;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final b getExtra() {
        return this.extra;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFileId() {
        return this.fileId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getProviderFileId() {
        return this.providerFileId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getAiType() {
        return this.aiType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final w getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getNameIndex() {
        return this.nameIndex;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    public final RecordingsEntity copy(long id2, String uuid, String fileId, Long providerFileId, Integer aiType, w type, Integer nameIndex, long startTime, long duration, b extra) {
        h.g(uuid, "uuid");
        h.g(fileId, "fileId");
        h.g(type, "type");
        return new RecordingsEntity(id2, uuid, fileId, providerFileId, aiType, type, nameIndex, startTime, duration, extra);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecordingsEntity)) {
            return false;
        }
        RecordingsEntity recordingsEntity = (RecordingsEntity) other;
        return this.id == recordingsEntity.id && h.b(this.uuid, recordingsEntity.uuid) && h.b(this.fileId, recordingsEntity.fileId) && h.b(this.providerFileId, recordingsEntity.providerFileId) && h.b(this.aiType, recordingsEntity.aiType) && h.b(this.type, recordingsEntity.type) && h.b(this.nameIndex, recordingsEntity.nameIndex) && this.startTime == recordingsEntity.startTime && this.duration == recordingsEntity.duration && h.b(this.extra, recordingsEntity.extra);
    }

    public final Integer getAiType() {
        return this.aiType;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final b getExtra() {
        return this.extra;
    }

    public final String getFileId() {
        return this.fileId;
    }

    public final long getId() {
        return this.id;
    }

    public final Integer getNameIndex() {
        return this.nameIndex;
    }

    public final Long getProviderFileId() {
        return this.providerFileId;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final w getType() {
        return this.type;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        int iD = o.d(o.d(Long.hashCode(this.id) * 31, 31, this.uuid), 31, this.fileId);
        Long l3 = this.providerFileId;
        int iHashCode = (iD + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num = this.aiType;
        int iHashCode2 = (this.type.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31)) * 31;
        Integer num2 = this.nameIndex;
        int iD2 = d1.d(d1.d((iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31, 31, this.startTime), 31, this.duration);
        b bVar = this.extra;
        return iD2 + (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        long j = this.id;
        String str = this.uuid;
        String str2 = this.fileId;
        Long l3 = this.providerFileId;
        Integer num = this.aiType;
        w wVar = this.type;
        Integer num2 = this.nameIndex;
        long j2 = this.startTime;
        long j3 = this.duration;
        b bVar = this.extra;
        StringBuilder sb2 = new StringBuilder("RecordingsEntity(id=");
        sb2.append(j);
        sb2.append(", uuid=");
        sb2.append(str);
        sb2.append(", fileId=");
        sb2.append(str2);
        sb2.append(", providerFileId=");
        sb2.append(l3);
        sb2.append(", aiType=");
        sb2.append(num);
        sb2.append(", type=");
        sb2.append(wVar);
        sb2.append(", nameIndex=");
        sb2.append(num2);
        sb2.append(", startTime=");
        sb2.append(j2);
        d1.C(sb2, ", duration=", j3, ", extra=");
        sb2.append(bVar);
        sb2.append(")");
        return sb2.toString();
    }

    public /* synthetic */ RecordingsEntity(long j, String str, String str2, Long l3, Integer num, w wVar, Integer num2, long j2, long j3, b bVar, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0L : j, (i3 & 2) != 0 ? UUID.randomUUID().toString() : str, str2, (i3 & 8) != 0 ? null : l3, (i3 & 16) != 0 ? null : num, wVar, (i3 & 64) != 0 ? null : num2, (i3 & 128) != 0 ? 0L : j2, (i3 & 256) != 0 ? 0L : j3, (i3 & 512) != 0 ? C2185a.c : bVar);
    }
}
