package com.ugreen.db.room.base.model.datamanager;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.analytics.pro.j;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;
import p281x9.C2185a;
import p281x9.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0014J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0014J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0012J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0012Jz\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b \u0010\u0014J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b,\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b-\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b.\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b/\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b0\u0010\u0014R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b2\u0010\u001bR\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010(\u001a\u0004\b3\u0010\u0012R\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010(\u001a\u0004\b4\u0010\u0012¨\u00065"}, d2 = {"Lcom/ugreen/db/room/base/model/datamanager/TranslationEntity;", "", "", "id", "", "fileId", j.f24301Q, "transcriptionId", az.f24034N, "text", "textList", "Lx9/b;", "extra", "createTime", "updateTime", "<init>", "(JLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lx9/b;JJ)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "()Lx9/b;", "component9", "component10", "copy", "(JLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lx9/b;JJ)Lcom/ugreen/db/room/base/model/datamanager/TranslationEntity;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getId", "Ljava/lang/String;", "getFileId", "getUuid", "getTranscriptionId", "getLanguage", "getText", "getTextList", "Lx9/b;", "getExtra", "getCreateTime", "getUpdateTime", "db_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TranslationEntity {
    private final long createTime;
    private final b extra;
    private final String fileId;
    private final long id;
    private final String language;
    private final String text;
    private final String textList;
    private final long transcriptionId;
    private final long updateTime;
    private final String uuid;

    public TranslationEntity(long j, String fileId, String uuid, long j2, String language, String str, String str2, b bVar, long j3, long j9) {
        h.g(fileId, "fileId");
        h.g(uuid, "uuid");
        h.g(language, "language");
        this.id = j;
        this.fileId = fileId;
        this.uuid = uuid;
        this.transcriptionId = j2;
        this.language = language;
        this.text = str;
        this.textList = str2;
        this.extra = bVar;
        this.createTime = j3;
        this.updateTime = j9;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getUpdateTime() {
        return this.updateTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFileId() {
        return this.fileId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getTranscriptionId() {
        return this.transcriptionId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTextList() {
        return this.textList;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final b getExtra() {
        return this.extra;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getCreateTime() {
        return this.createTime;
    }

    public final TranslationEntity copy(long id2, String fileId, String uuid, long transcriptionId, String language, String text, String textList, b extra, long createTime, long updateTime) {
        h.g(fileId, "fileId");
        h.g(uuid, "uuid");
        h.g(language, "language");
        return new TranslationEntity(id2, fileId, uuid, transcriptionId, language, text, textList, extra, createTime, updateTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranslationEntity)) {
            return false;
        }
        TranslationEntity translationEntity = (TranslationEntity) other;
        return this.id == translationEntity.id && h.b(this.fileId, translationEntity.fileId) && h.b(this.uuid, translationEntity.uuid) && this.transcriptionId == translationEntity.transcriptionId && h.b(this.language, translationEntity.language) && h.b(this.text, translationEntity.text) && h.b(this.textList, translationEntity.textList) && h.b(this.extra, translationEntity.extra) && this.createTime == translationEntity.createTime && this.updateTime == translationEntity.updateTime;
    }

    public final long getCreateTime() {
        return this.createTime;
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

    public final String getLanguage() {
        return this.language;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextList() {
        return this.textList;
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
        int iD = o.d(d1.d(o.d(o.d(Long.hashCode(this.id) * 31, 31, this.fileId), 31, this.uuid), 31, this.transcriptionId), 31, this.language);
        String str = this.text;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.textList;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        b bVar = this.extra;
        return Long.hashCode(this.updateTime) + d1.d((iHashCode2 + (bVar != null ? bVar.hashCode() : 0)) * 31, 31, this.createTime);
    }

    public String toString() {
        long j = this.id;
        String str = this.fileId;
        String str2 = this.uuid;
        long j2 = this.transcriptionId;
        String str3 = this.language;
        String str4 = this.text;
        String str5 = this.textList;
        b bVar = this.extra;
        long j3 = this.createTime;
        long j9 = this.updateTime;
        StringBuilder sb2 = new StringBuilder("TranslationEntity(id=");
        sb2.append(j);
        sb2.append(", fileId=");
        sb2.append(str);
        o.B(sb2, ", uuid=", str2, ", transcriptionId=");
        sb2.append(j2);
        sb2.append(", language=");
        sb2.append(str3);
        c.C(sb2, ", text=", str4, ", textList=", str5);
        sb2.append(", extra=");
        sb2.append(bVar);
        sb2.append(", createTime=");
        sb2.append(j3);
        sb2.append(", updateTime=");
        sb2.append(j9);
        sb2.append(")");
        return sb2.toString();
    }

    public /* synthetic */ TranslationEntity(long j, String str, String str2, long j2, String str3, String str4, String str5, b bVar, long j3, long j9, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0L : j, str, (i3 & 4) != 0 ? UUID.randomUUID().toString() : str2, j2, str3, (i3 & 32) != 0 ? null : str4, (i3 & 64) != 0 ? null : str5, (i3 & 128) != 0 ? C2185a.c : bVar, (i3 & 256) != 0 ? System.currentTimeMillis() : j3, (i3 & 512) != 0 ? System.currentTimeMillis() : j9);
    }
}
