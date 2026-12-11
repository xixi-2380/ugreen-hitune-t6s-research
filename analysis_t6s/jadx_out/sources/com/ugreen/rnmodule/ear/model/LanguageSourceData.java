package com.ugreen.rnmodule.ear.model;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0014J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0014J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0014J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0014J\u0010\u0010\u001c\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0014J\u0010\u0010\u001e\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b \u0010\u0017J\u0010\u0010!\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b!\u0010\u001fJ\u0088\u0001\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0014J\u0010\u0010%\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b%\u0010\u001fJ\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010*\u001a\u0004\b,\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b.\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b/\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b0\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b1\u0010\u0014R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b2\u0010\u0014R\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b3\u0010\u0017R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010*\u001a\u0004\b4\u0010\u0014R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00105\u001a\u0004\b6\u0010\u001fR\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010-\u001a\u0004\b7\u0010\u0017R\u0017\u0010\u0010\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0010\u00105\u001a\u0004\b8\u0010\u001f¨\u00069"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/LanguageSourceData;", "", "", "softwareSerialNo", "softwareName", "", "fileSize", "fileMd5", "eTag", "fileUrl", "resourceType", "versionCode", "versionName", "", "upgradeMode", "downloadSize", "state", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;IJI)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()J", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "()I", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;IJI)Lcom/ugreen/rnmodule/ear/model/LanguageSourceData;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSoftwareSerialNo", "getSoftwareName", "J", "getFileSize", "getFileMd5", "getETag", "getFileUrl", "getResourceType", "getVersionCode", "getVersionName", "I", "getUpgradeMode", "getDownloadSize", "getState", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LanguageSourceData {
    private final long downloadSize;
    private final String eTag;
    private final String fileMd5;
    private final long fileSize;
    private final String fileUrl;
    private final String resourceType;
    private final String softwareName;
    private final String softwareSerialNo;
    private final int state;
    private final int upgradeMode;
    private final long versionCode;
    private final String versionName;

    public LanguageSourceData(String softwareSerialNo, String softwareName, long j, String fileMd5, String eTag, String fileUrl, String resourceType, long j2, String versionName, int i3, long j3, int i10) {
        h.g(softwareSerialNo, "softwareSerialNo");
        h.g(softwareName, "softwareName");
        h.g(fileMd5, "fileMd5");
        h.g(eTag, "eTag");
        h.g(fileUrl, "fileUrl");
        h.g(resourceType, "resourceType");
        h.g(versionName, "versionName");
        this.softwareSerialNo = softwareSerialNo;
        this.softwareName = softwareName;
        this.fileSize = j;
        this.fileMd5 = fileMd5;
        this.eTag = eTag;
        this.fileUrl = fileUrl;
        this.resourceType = resourceType;
        this.versionCode = j2;
        this.versionName = versionName;
        this.upgradeMode = i3;
        this.downloadSize = j3;
        this.state = i10;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSoftwareSerialNo() {
        return this.softwareSerialNo;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getUpgradeMode() {
        return this.upgradeMode;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getDownloadSize() {
        return this.downloadSize;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSoftwareName() {
        return this.softwareName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getFileSize() {
        return this.fileSize;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFileMd5() {
        return this.fileMd5;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getETag() {
        return this.eTag;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFileUrl() {
        return this.fileUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getResourceType() {
        return this.resourceType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getVersionCode() {
        return this.versionCode;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getVersionName() {
        return this.versionName;
    }

    public final LanguageSourceData copy(String softwareSerialNo, String softwareName, long fileSize, String fileMd5, String eTag, String fileUrl, String resourceType, long versionCode, String versionName, int upgradeMode, long downloadSize, int state) {
        h.g(softwareSerialNo, "softwareSerialNo");
        h.g(softwareName, "softwareName");
        h.g(fileMd5, "fileMd5");
        h.g(eTag, "eTag");
        h.g(fileUrl, "fileUrl");
        h.g(resourceType, "resourceType");
        h.g(versionName, "versionName");
        return new LanguageSourceData(softwareSerialNo, softwareName, fileSize, fileMd5, eTag, fileUrl, resourceType, versionCode, versionName, upgradeMode, downloadSize, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LanguageSourceData)) {
            return false;
        }
        LanguageSourceData languageSourceData = (LanguageSourceData) other;
        return h.b(this.softwareSerialNo, languageSourceData.softwareSerialNo) && h.b(this.softwareName, languageSourceData.softwareName) && this.fileSize == languageSourceData.fileSize && h.b(this.fileMd5, languageSourceData.fileMd5) && h.b(this.eTag, languageSourceData.eTag) && h.b(this.fileUrl, languageSourceData.fileUrl) && h.b(this.resourceType, languageSourceData.resourceType) && this.versionCode == languageSourceData.versionCode && h.b(this.versionName, languageSourceData.versionName) && this.upgradeMode == languageSourceData.upgradeMode && this.downloadSize == languageSourceData.downloadSize && this.state == languageSourceData.state;
    }

    public final long getDownloadSize() {
        return this.downloadSize;
    }

    public final String getETag() {
        return this.eTag;
    }

    public final String getFileMd5() {
        return this.fileMd5;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    public final String getFileUrl() {
        return this.fileUrl;
    }

    public final String getResourceType() {
        return this.resourceType;
    }

    public final String getSoftwareName() {
        return this.softwareName;
    }

    public final String getSoftwareSerialNo() {
        return this.softwareSerialNo;
    }

    public final int getState() {
        return this.state;
    }

    public final int getUpgradeMode() {
        return this.upgradeMode;
    }

    public final long getVersionCode() {
        return this.versionCode;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public int hashCode() {
        return Integer.hashCode(this.state) + d1.d(o.c(this.upgradeMode, o.d(d1.d(o.d(o.d(o.d(o.d(d1.d(o.d(this.softwareSerialNo.hashCode() * 31, 31, this.softwareName), 31, this.fileSize), 31, this.fileMd5), 31, this.eTag), 31, this.fileUrl), 31, this.resourceType), 31, this.versionCode), 31, this.versionName), 31), 31, this.downloadSize);
    }

    public String toString() {
        String str = this.softwareSerialNo;
        String str2 = this.softwareName;
        long j = this.fileSize;
        String str3 = this.fileMd5;
        String str4 = this.eTag;
        String str5 = this.fileUrl;
        String str6 = this.resourceType;
        long j2 = this.versionCode;
        String str7 = this.versionName;
        int i3 = this.upgradeMode;
        long j3 = this.downloadSize;
        int i10 = this.state;
        StringBuilder sbO = d.o("LanguageSourceData(softwareSerialNo=", str, ", softwareName=", str2, ", fileSize=");
        sbO.append(j);
        sbO.append(", fileMd5=");
        sbO.append(str3);
        c.C(sbO, ", eTag=", str4, ", fileUrl=", str5);
        o.B(sbO, ", resourceType=", str6, ", versionCode=");
        sbO.append(j2);
        sbO.append(", versionName=");
        sbO.append(str7);
        sbO.append(", upgradeMode=");
        sbO.append(i3);
        sbO.append(", downloadSize=");
        sbO.append(j3);
        sbO.append(", state=");
        sbO.append(i10);
        sbO.append(")");
        return sbO.toString();
    }

    public /* synthetic */ LanguageSourceData(String str, String str2, long j, String str3, String str4, String str5, String str6, long j2, String str7, int i3, long j3, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, str3, str4, str5, (i11 & 64) != 0 ? "" : str6, j2, str7, i3, (i11 & 1024) != 0 ? 0L : j3, (i11 & 2048) != 0 ? 0 : i10);
    }
}
