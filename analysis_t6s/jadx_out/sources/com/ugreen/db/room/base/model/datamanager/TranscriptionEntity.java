package com.ugreen.db.room.base.model.datamanager;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.tmp.api.DevFoundOutputParams;
import com.iflytek.sparkchain.utils.DataUtil;
import com.quick.qt.analytics.pro.j;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;
import p281x9.C2185a;
import p281x9.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b:\b\u0087\b\u0018\u00002\u00020\u0001BÉ\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0010\u0010 \u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u001eJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u001eJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b#\u0010\u001eJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010\u001eJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b%\u0010\u001eJ\u0012\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010\u001eJ\u0010\u0010'\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b)\u0010\u001eJ\u0012\u0010*\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b*\u0010\u001eJ\u0012\u0010+\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\u001cJ\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\u001cJ\u0010\u0010/\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b1\u0010\u001cJÖ\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b4\u0010\u001eJ\u0010\u00105\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b5\u0010(J\u001a\u00107\u001a\u00020\u00162\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b7\u00108R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00109\u001a\u0004\b:\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010;\u001a\u0004\b<\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00109\u001a\u0004\b=\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010;\u001a\u0004\b>\u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010;\u001a\u0004\b?\u0010\u001eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010;\u001a\u0004\b@\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010;\u001a\u0004\bA\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010;\u001a\u0004\bB\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010;\u001a\u0004\bC\u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010;\u001a\u0004\bD\u0010\u001eR\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010E\u001a\u0004\bF\u0010(R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010;\u001a\u0004\bG\u0010\u001eR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010;\u001a\u0004\bH\u0010\u001eR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010I\u001a\u0004\bJ\u0010,R\u001a\u0010\u0014\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00109\u001a\u0004\bK\u0010\u001cR\u001a\u0010\u0015\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00109\u001a\u0004\bL\u0010\u001cR\u001a\u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010M\u001a\u0004\bN\u00100R\u001a\u0010\u0018\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u00109\u001a\u0004\bO\u0010\u001c¨\u0006P"}, d2 = {"Lcom/ugreen/db/room/base/model/datamanager/TranscriptionEntity;", "", "", "id", "", "fileId", "recordingId", j.f24301Q, "text", "textList", "summary", "mindMap", "modelCode", DevFoundOutputParams.PARAMS_MODEL_NAME, "", "useKeyPointContentSummary", "inputLanguage", "outputLanguage", "Lx9/b;", "extra", "updateTime", "summary_updateTime", "", "curIsShowSpk", "createTime", "<init>", "(JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lx9/b;JJZJ)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "()I", "component12", "component13", "component14", "()Lx9/b;", "component15", "component16", "component17", "()Z", "component18", "copy", "(JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lx9/b;JJZJ)Lcom/ugreen/db/room/base/model/datamanager/TranscriptionEntity;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "J", "getId", "Ljava/lang/String;", "getFileId", "getRecordingId", "getUuid", "getText", "getTextList", "getSummary", "getMindMap", "getModelCode", "getModelName", "I", "getUseKeyPointContentSummary", "getInputLanguage", "getOutputLanguage", "Lx9/b;", "getExtra", "getUpdateTime", "getSummary_updateTime", "Z", "getCurIsShowSpk", "getCreateTime", "db_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TranscriptionEntity {
    private final long createTime;
    private final boolean curIsShowSpk;
    private final b extra;
    private final String fileId;
    private final long id;
    private final String inputLanguage;
    private final String mindMap;
    private final String modelCode;
    private final String modelName;
    private final String outputLanguage;
    private final long recordingId;
    private final String summary;
    private final long summary_updateTime;
    private final String text;
    private final String textList;
    private final long updateTime;
    private final int useKeyPointContentSummary;
    private final String uuid;

    public TranscriptionEntity(long j, String fileId, long j2, String uuid, String str, String str2, String str3, String str4, String str5, String str6, int i3, String str7, String str8, b bVar, long j3, long j9, boolean z10, long j10) {
        h.g(fileId, "fileId");
        h.g(uuid, "uuid");
        this.id = j;
        this.fileId = fileId;
        this.recordingId = j2;
        this.uuid = uuid;
        this.text = str;
        this.textList = str2;
        this.summary = str3;
        this.mindMap = str4;
        this.modelCode = str5;
        this.modelName = str6;
        this.useKeyPointContentSummary = i3;
        this.inputLanguage = str7;
        this.outputLanguage = str8;
        this.extra = bVar;
        this.updateTime = j3;
        this.summary_updateTime = j9;
        this.curIsShowSpk = z10;
        this.createTime = j10;
    }

    public static /* synthetic */ TranscriptionEntity copy$default(TranscriptionEntity transcriptionEntity, long j, String str, long j2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i3, String str9, String str10, b bVar, long j3, long j9, boolean z10, long j10, int i10, Object obj) {
        long j11;
        boolean z11;
        long j12 = (i10 & 1) != 0 ? transcriptionEntity.id : j;
        String str11 = (i10 & 2) != 0 ? transcriptionEntity.fileId : str;
        long j13 = (i10 & 4) != 0 ? transcriptionEntity.recordingId : j2;
        String str12 = (i10 & 8) != 0 ? transcriptionEntity.uuid : str2;
        String str13 = (i10 & 16) != 0 ? transcriptionEntity.text : str3;
        String str14 = (i10 & 32) != 0 ? transcriptionEntity.textList : str4;
        String str15 = (i10 & 64) != 0 ? transcriptionEntity.summary : str5;
        String str16 = (i10 & 128) != 0 ? transcriptionEntity.mindMap : str6;
        String str17 = (i10 & 256) != 0 ? transcriptionEntity.modelCode : str7;
        String str18 = (i10 & 512) != 0 ? transcriptionEntity.modelName : str8;
        int i11 = (i10 & 1024) != 0 ? transcriptionEntity.useKeyPointContentSummary : i3;
        String str19 = (i10 & 2048) != 0 ? transcriptionEntity.inputLanguage : str9;
        long j14 = j12;
        String str20 = (i10 & 4096) != 0 ? transcriptionEntity.outputLanguage : str10;
        b bVar2 = (i10 & 8192) != 0 ? transcriptionEntity.extra : bVar;
        String str21 = str20;
        long j15 = (i10 & 16384) != 0 ? transcriptionEntity.updateTime : j3;
        long j16 = (i10 & 32768) != 0 ? transcriptionEntity.summary_updateTime : j9;
        boolean z12 = (i10 & DataUtil.SIZE_64K) != 0 ? transcriptionEntity.curIsShowSpk : z10;
        if ((i10 & 131072) != 0) {
            z11 = z12;
            j11 = transcriptionEntity.createTime;
        } else {
            j11 = j10;
            z11 = z12;
        }
        return transcriptionEntity.copy(j14, str11, j13, str12, str13, str14, str15, str16, str17, str18, i11, str19, str21, bVar2, j15, j16, z11, j11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getModelName() {
        return this.modelName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getUseKeyPointContentSummary() {
        return this.useKeyPointContentSummary;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getInputLanguage() {
        return this.inputLanguage;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getOutputLanguage() {
        return this.outputLanguage;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final b getExtra() {
        return this.extra;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final long getUpdateTime() {
        return this.updateTime;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final long getSummary_updateTime() {
        return this.summary_updateTime;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getCurIsShowSpk() {
        return this.curIsShowSpk;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final long getCreateTime() {
        return this.createTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFileId() {
        return this.fileId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getRecordingId() {
        return this.recordingId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTextList() {
        return this.textList;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMindMap() {
        return this.mindMap;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getModelCode() {
        return this.modelCode;
    }

    public final TranscriptionEntity copy(long id2, String fileId, long recordingId, String uuid, String text, String textList, String summary, String mindMap, String modelCode, String modelName, int useKeyPointContentSummary, String inputLanguage, String outputLanguage, b extra, long updateTime, long summary_updateTime, boolean curIsShowSpk, long createTime) {
        h.g(fileId, "fileId");
        h.g(uuid, "uuid");
        return new TranscriptionEntity(id2, fileId, recordingId, uuid, text, textList, summary, mindMap, modelCode, modelName, useKeyPointContentSummary, inputLanguage, outputLanguage, extra, updateTime, summary_updateTime, curIsShowSpk, createTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranscriptionEntity)) {
            return false;
        }
        TranscriptionEntity transcriptionEntity = (TranscriptionEntity) other;
        return this.id == transcriptionEntity.id && h.b(this.fileId, transcriptionEntity.fileId) && this.recordingId == transcriptionEntity.recordingId && h.b(this.uuid, transcriptionEntity.uuid) && h.b(this.text, transcriptionEntity.text) && h.b(this.textList, transcriptionEntity.textList) && h.b(this.summary, transcriptionEntity.summary) && h.b(this.mindMap, transcriptionEntity.mindMap) && h.b(this.modelCode, transcriptionEntity.modelCode) && h.b(this.modelName, transcriptionEntity.modelName) && this.useKeyPointContentSummary == transcriptionEntity.useKeyPointContentSummary && h.b(this.inputLanguage, transcriptionEntity.inputLanguage) && h.b(this.outputLanguage, transcriptionEntity.outputLanguage) && h.b(this.extra, transcriptionEntity.extra) && this.updateTime == transcriptionEntity.updateTime && this.summary_updateTime == transcriptionEntity.summary_updateTime && this.curIsShowSpk == transcriptionEntity.curIsShowSpk && this.createTime == transcriptionEntity.createTime;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final boolean getCurIsShowSpk() {
        return this.curIsShowSpk;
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

    public final String getInputLanguage() {
        return this.inputLanguage;
    }

    public final String getMindMap() {
        return this.mindMap;
    }

    public final String getModelCode() {
        return this.modelCode;
    }

    public final String getModelName() {
        return this.modelName;
    }

    public final String getOutputLanguage() {
        return this.outputLanguage;
    }

    public final long getRecordingId() {
        return this.recordingId;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final long getSummary_updateTime() {
        return this.summary_updateTime;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextList() {
        return this.textList;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final int getUseKeyPointContentSummary() {
        return this.useKeyPointContentSummary;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        int iD = o.d(d1.d(o.d(Long.hashCode(this.id) * 31, 31, this.fileId), 31, this.recordingId), 31, this.uuid);
        String str = this.text;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.textList;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.summary;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mindMap;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.modelCode;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.modelName;
        int iC = o.c(this.useKeyPointContentSummary, (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31, 31);
        String str7 = this.inputLanguage;
        int iHashCode6 = (iC + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.outputLanguage;
        int iHashCode7 = (iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31;
        b bVar = this.extra;
        return Long.hashCode(this.createTime) + d1.e(d1.d(d1.d((iHashCode7 + (bVar != null ? bVar.hashCode() : 0)) * 31, 31, this.updateTime), 31, this.summary_updateTime), 31, this.curIsShowSpk);
    }

    public String toString() {
        long j = this.id;
        String str = this.fileId;
        long j2 = this.recordingId;
        String str2 = this.uuid;
        String str3 = this.text;
        String str4 = this.textList;
        String str5 = this.summary;
        String str6 = this.mindMap;
        String str7 = this.modelCode;
        String str8 = this.modelName;
        int i3 = this.useKeyPointContentSummary;
        String str9 = this.inputLanguage;
        String str10 = this.outputLanguage;
        b bVar = this.extra;
        long j3 = this.updateTime;
        long j9 = this.summary_updateTime;
        boolean z10 = this.curIsShowSpk;
        long j10 = this.createTime;
        StringBuilder sb2 = new StringBuilder("TranscriptionEntity(id=");
        sb2.append(j);
        sb2.append(", fileId=");
        sb2.append(str);
        d1.C(sb2, ", recordingId=", j2, ", uuid=");
        c.C(sb2, str2, ", text=", str3, ", textList=");
        c.C(sb2, str4, ", summary=", str5, ", mindMap=");
        c.C(sb2, str6, ", modelCode=", str7, ", modelName=");
        c.v(i3, str8, ", useKeyPointContentSummary=", ", inputLanguage=", sb2);
        c.C(sb2, str9, ", outputLanguage=", str10, ", extra=");
        sb2.append(bVar);
        sb2.append(", updateTime=");
        sb2.append(j3);
        d1.C(sb2, ", summary_updateTime=", j9, ", curIsShowSpk=");
        sb2.append(z10);
        sb2.append(", createTime=");
        sb2.append(j10);
        sb2.append(")");
        return sb2.toString();
    }

    public /* synthetic */ TranscriptionEntity(long j, String str, long j2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i3, String str9, String str10, b bVar, long j3, long j9, boolean z10, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j, str, j2, (i10 & 8) != 0 ? UUID.randomUUID().toString() : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : str7, (i10 & 512) != 0 ? null : str8, (i10 & 1024) != 0 ? 0 : i3, (i10 & 2048) != 0 ? null : str9, (i10 & 4096) != 0 ? null : str10, (i10 & 8192) != 0 ? C2185a.c : bVar, (i10 & 16384) != 0 ? 0L : j3, (32768 & i10) != 0 ? 0L : j9, (65536 & i10) != 0 ? false : z10, (i10 & 131072) != 0 ? System.currentTimeMillis() : j10);
    }
}
