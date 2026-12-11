package com.ugreen.db.room.base.model.datamanager;

import androidx.appcompat.widget.d1;
import androidx.media3.common.d;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;
import p281x9.A;
import p281x9.C2185a;
import p281x9.b;
import p281x9.n;
import p281x9.o;
import p281x9.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0016J\u0010\u0010\u001d\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\"\u0010\u001eJ\u0012\u0010#\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0086\u0001\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010\u0016J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b/\u00100R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00101\u001a\u0004\b2\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00101\u001a\u0004\b3\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00104\u001a\u0004\b5\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00106\u001a\u0004\b7\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b8\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00109\u001a\u0004\b:\u0010\u001eR\u001a\u0010\f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00109\u001a\u0004\b;\u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010<\u001a\u0004\b=\u0010!R\u001a\u0010\u000e\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00109\u001a\u0004\b>\u0010\u001eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010?\u001a\u0004\b@\u0010$R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010A\u001a\u0004\bB\u0010&¨\u0006C"}, d2 = {"Lcom/ugreen/db/room/base/model/datamanager/FilesEntity;", "", "", "id", "name", "Lx9/q;", "type", "Lx9/A;", "subType", "filePath", "", "fileSize", "deviceId", "originId", "createdTime", "Lx9/o;", "status", "Lx9/b;", "extra", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lx9/q;Lx9/A;Ljava/lang/String;JJLjava/lang/Long;JLx9/o;Lx9/b;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lx9/q;", "component4", "()Lx9/A;", "component5", "component6", "()J", "component7", "component8", "()Ljava/lang/Long;", "component9", "component10", "()Lx9/o;", "component11", "()Lx9/b;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lx9/q;Lx9/A;Ljava/lang/String;JJLjava/lang/Long;JLx9/o;Lx9/b;)Lcom/ugreen/db/room/base/model/datamanager/FilesEntity;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getName", "Lx9/q;", "getType", "Lx9/A;", "getSubType", "getFilePath", "J", "getFileSize", "getDeviceId", "Ljava/lang/Long;", "getOriginId", "getCreatedTime", "Lx9/o;", "getStatus", "Lx9/b;", "getExtra", "db_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FilesEntity {
    private final long createdTime;
    private final long deviceId;
    private final b extra;
    private final String filePath;
    private final long fileSize;
    private final String id;
    private final String name;
    private final Long originId;
    private final o status;
    private final A subType;
    private final q type;

    public FilesEntity(String id2, String name, q type, A subType, String str, long j, long j2, Long l3, long j3, o oVar, b bVar) {
        h.g(id2, "id");
        h.g(name, "name");
        h.g(type, "type");
        h.g(subType, "subType");
        this.id = id2;
        this.name = name;
        this.type = type;
        this.subType = subType;
        this.filePath = str;
        this.fileSize = j;
        this.deviceId = j2;
        this.originId = l3;
        this.createdTime = j3;
        this.status = oVar;
        this.extra = bVar;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final o getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final b getExtra() {
        return this.extra;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final q getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final A getSubType() {
        return this.subType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getFileSize() {
        return this.fileSize;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getOriginId() {
        return this.originId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getCreatedTime() {
        return this.createdTime;
    }

    public final FilesEntity copy(String id2, String name, q type, A subType, String filePath, long fileSize, long deviceId, Long originId, long createdTime, o status, b extra) {
        h.g(id2, "id");
        h.g(name, "name");
        h.g(type, "type");
        h.g(subType, "subType");
        return new FilesEntity(id2, name, type, subType, filePath, fileSize, deviceId, originId, createdTime, status, extra);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilesEntity)) {
            return false;
        }
        FilesEntity filesEntity = (FilesEntity) other;
        return h.b(this.id, filesEntity.id) && h.b(this.name, filesEntity.name) && h.b(this.type, filesEntity.type) && h.b(this.subType, filesEntity.subType) && h.b(this.filePath, filesEntity.filePath) && this.fileSize == filesEntity.fileSize && this.deviceId == filesEntity.deviceId && h.b(this.originId, filesEntity.originId) && this.createdTime == filesEntity.createdTime && h.b(this.status, filesEntity.status) && h.b(this.extra, filesEntity.extra);
    }

    public final long getCreatedTime() {
        return this.createdTime;
    }

    public final long getDeviceId() {
        return this.deviceId;
    }

    public final b getExtra() {
        return this.extra;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final Long getOriginId() {
        return this.originId;
    }

    public final o getStatus() {
        return this.status;
    }

    public final A getSubType() {
        return this.subType;
    }

    public final q getType() {
        return this.type;
    }

    public int hashCode() {
        int iD = androidx.compose.foundation.text.o.d(this.id.hashCode() * 31, 31, this.name);
        this.type.getClass();
        int iHashCode = (this.subType.hashCode() + (((-1384480558) + iD) * 31)) * 31;
        String str = this.filePath;
        int iD2 = d1.d(d1.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.fileSize), 31, this.deviceId);
        Long l3 = this.originId;
        int iD3 = d1.d((iD2 + (l3 == null ? 0 : l3.hashCode())) * 31, 31, this.createdTime);
        o oVar = this.status;
        int iHashCode2 = (iD3 + (oVar == null ? 0 : oVar.hashCode())) * 31;
        b bVar = this.extra;
        return iHashCode2 + (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.name;
        q qVar = this.type;
        A a2 = this.subType;
        String str3 = this.filePath;
        long j = this.fileSize;
        long j2 = this.deviceId;
        Long l3 = this.originId;
        long j3 = this.createdTime;
        o oVar = this.status;
        b bVar = this.extra;
        StringBuilder sbO = d.o("FilesEntity(id=", str, ", name=", str2, ", type=");
        sbO.append(qVar);
        sbO.append(", subType=");
        sbO.append(a2);
        sbO.append(", filePath=");
        sbO.append(str3);
        sbO.append(", fileSize=");
        sbO.append(j);
        d1.C(sbO, ", deviceId=", j2, ", originId=");
        sbO.append(l3);
        sbO.append(", createdTime=");
        sbO.append(j3);
        sbO.append(", status=");
        sbO.append(oVar);
        sbO.append(", extra=");
        sbO.append(bVar);
        sbO.append(")");
        return sbO.toString();
    }

    public /* synthetic */ FilesEntity(String str, String str2, q qVar, A a2, String str3, long j, long j2, Long l3, long j3, o oVar, b bVar, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? UUID.randomUUID().toString() : str, str2, qVar, a2, (i3 & 16) != 0 ? null : str3, (i3 & 32) != 0 ? 0L : j, j2, (i3 & 128) != 0 ? null : l3, (i3 & 256) != 0 ? System.currentTimeMillis() : j3, (i3 & 512) != 0 ? n.f38448b : oVar, (i3 & 1024) != 0 ? C2185a.c : bVar);
    }
}
