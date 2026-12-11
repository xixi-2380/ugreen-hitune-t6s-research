package com.ugreen.data;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\u008b\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0005HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u0003HÖ\u0001J\t\u00104\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016¨\u00065"}, d2 = {"Lcom/ugreen/data/OtaInfo;", "", "id", "", "softwareSerialNo", "", "versionCode", "versionName", "fileName", "status", "fileUrl", "fileSize", "fileMd5", "changeList", "upgradeMode", "publishTime", "softwareFileMode", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getSoftwareSerialNo", "()Ljava/lang/String;", "getVersionCode", "getVersionName", "getFileName", "getStatus", "getFileUrl", "getFileSize", "getFileMd5", "getChangeList", "getUpgradeMode", "getPublishTime", "getSoftwareFileMode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OtaInfo {
    private final String changeList;
    private final String fileMd5;
    private final String fileName;
    private final int fileSize;
    private final String fileUrl;
    private final int id;
    private final String publishTime;
    private final String softwareFileMode;
    private final String softwareSerialNo;
    private final int status;
    private final String upgradeMode;
    private final int versionCode;
    private final String versionName;

    public OtaInfo(int i3, String softwareSerialNo, int i10, String versionName, String fileName, int i11, String fileUrl, int i12, String fileMd5, String changeList, String upgradeMode, String publishTime, String softwareFileMode) {
        h.g(softwareSerialNo, "softwareSerialNo");
        h.g(versionName, "versionName");
        h.g(fileName, "fileName");
        h.g(fileUrl, "fileUrl");
        h.g(fileMd5, "fileMd5");
        h.g(changeList, "changeList");
        h.g(upgradeMode, "upgradeMode");
        h.g(publishTime, "publishTime");
        h.g(softwareFileMode, "softwareFileMode");
        this.id = i3;
        this.softwareSerialNo = softwareSerialNo;
        this.versionCode = i10;
        this.versionName = versionName;
        this.fileName = fileName;
        this.status = i11;
        this.fileUrl = fileUrl;
        this.fileSize = i12;
        this.fileMd5 = fileMd5;
        this.changeList = changeList;
        this.upgradeMode = upgradeMode;
        this.publishTime = publishTime;
        this.softwareFileMode = softwareFileMode;
    }

    public static /* synthetic */ OtaInfo copy$default(OtaInfo otaInfo, int i3, String str, int i10, String str2, String str3, int i11, String str4, int i12, String str5, String str6, String str7, String str8, String str9, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i3 = otaInfo.id;
        }
        return otaInfo.copy(i3, (i13 & 2) != 0 ? otaInfo.softwareSerialNo : str, (i13 & 4) != 0 ? otaInfo.versionCode : i10, (i13 & 8) != 0 ? otaInfo.versionName : str2, (i13 & 16) != 0 ? otaInfo.fileName : str3, (i13 & 32) != 0 ? otaInfo.status : i11, (i13 & 64) != 0 ? otaInfo.fileUrl : str4, (i13 & 128) != 0 ? otaInfo.fileSize : i12, (i13 & 256) != 0 ? otaInfo.fileMd5 : str5, (i13 & 512) != 0 ? otaInfo.changeList : str6, (i13 & 1024) != 0 ? otaInfo.upgradeMode : str7, (i13 & 2048) != 0 ? otaInfo.publishTime : str8, (i13 & 4096) != 0 ? otaInfo.softwareFileMode : str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getChangeList() {
        return this.changeList;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getUpgradeMode() {
        return this.upgradeMode;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPublishTime() {
        return this.publishTime;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSoftwareFileMode() {
        return this.softwareFileMode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSoftwareSerialNo() {
        return this.softwareSerialNo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getVersionCode() {
        return this.versionCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVersionName() {
        return this.versionName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFileUrl() {
        return this.fileUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getFileSize() {
        return this.fileSize;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFileMd5() {
        return this.fileMd5;
    }

    public final OtaInfo copy(int id2, String softwareSerialNo, int versionCode, String versionName, String fileName, int status, String fileUrl, int fileSize, String fileMd5, String changeList, String upgradeMode, String publishTime, String softwareFileMode) {
        h.g(softwareSerialNo, "softwareSerialNo");
        h.g(versionName, "versionName");
        h.g(fileName, "fileName");
        h.g(fileUrl, "fileUrl");
        h.g(fileMd5, "fileMd5");
        h.g(changeList, "changeList");
        h.g(upgradeMode, "upgradeMode");
        h.g(publishTime, "publishTime");
        h.g(softwareFileMode, "softwareFileMode");
        return new OtaInfo(id2, softwareSerialNo, versionCode, versionName, fileName, status, fileUrl, fileSize, fileMd5, changeList, upgradeMode, publishTime, softwareFileMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OtaInfo)) {
            return false;
        }
        OtaInfo otaInfo = (OtaInfo) other;
        return this.id == otaInfo.id && h.b(this.softwareSerialNo, otaInfo.softwareSerialNo) && this.versionCode == otaInfo.versionCode && h.b(this.versionName, otaInfo.versionName) && h.b(this.fileName, otaInfo.fileName) && this.status == otaInfo.status && h.b(this.fileUrl, otaInfo.fileUrl) && this.fileSize == otaInfo.fileSize && h.b(this.fileMd5, otaInfo.fileMd5) && h.b(this.changeList, otaInfo.changeList) && h.b(this.upgradeMode, otaInfo.upgradeMode) && h.b(this.publishTime, otaInfo.publishTime) && h.b(this.softwareFileMode, otaInfo.softwareFileMode);
    }

    public final String getChangeList() {
        return this.changeList;
    }

    public final String getFileMd5() {
        return this.fileMd5;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final int getFileSize() {
        return this.fileSize;
    }

    public final String getFileUrl() {
        return this.fileUrl;
    }

    public final int getId() {
        return this.id;
    }

    public final String getPublishTime() {
        return this.publishTime;
    }

    public final String getSoftwareFileMode() {
        return this.softwareFileMode;
    }

    public final String getSoftwareSerialNo() {
        return this.softwareSerialNo;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getUpgradeMode() {
        return this.upgradeMode;
    }

    public final int getVersionCode() {
        return this.versionCode;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public int hashCode() {
        return this.softwareFileMode.hashCode() + o.d(o.d(o.d(o.d(o.c(this.fileSize, o.d(o.c(this.status, o.d(o.d(o.c(this.versionCode, o.d(Integer.hashCode(this.id) * 31, 31, this.softwareSerialNo), 31), 31, this.versionName), 31, this.fileName), 31), 31, this.fileUrl), 31), 31, this.fileMd5), 31, this.changeList), 31, this.upgradeMode), 31, this.publishTime);
    }

    public String toString() {
        int i3 = this.id;
        String str = this.softwareSerialNo;
        int i10 = this.versionCode;
        String str2 = this.versionName;
        String str3 = this.fileName;
        int i11 = this.status;
        String str4 = this.fileUrl;
        int i12 = this.fileSize;
        String str5 = this.fileMd5;
        String str6 = this.changeList;
        String str7 = this.upgradeMode;
        String str8 = this.publishTime;
        String str9 = this.softwareFileMode;
        StringBuilder sbN = d.n("OtaInfo(id=", i3, ", softwareSerialNo=", str, ", versionCode=");
        o.z(i10, ", versionName=", str2, ", fileName=", sbN);
        c.v(i11, str3, ", status=", ", fileUrl=", sbN);
        c.v(i12, str4, ", fileSize=", ", fileMd5=", sbN);
        c.C(sbN, str5, ", changeList=", str6, ", upgradeMode=");
        c.C(sbN, str7, ", publishTime=", str8, ", softwareFileMode=");
        return d1.p(str9, ")", sbN);
    }
}
