package com.ugreen.data;

import D0.c;
import com.iflytek.sparkchain.utils.DataUtil;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\bA\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B÷\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u00103\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010:\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010=\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010?\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010B\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010D\u001a\u0004\u0018\u00010\u0006HÆ\u0003Jþ\u0001\u0010E\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010FJ\u0013\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010J\u001a\u00020\u0003HÖ\u0001J\t\u0010K\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u001bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b \u0010\u001bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b%\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b(\u0010\u001bR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b*\u0010\u001bR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001fR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001fR\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b-\u0010\u001bR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001fR\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b/\u0010\u001bR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001f¨\u0006L"}, d2 = {"Lcom/ugreen/data/AppVersionBean;", "", "id", "", "createBy", "createTime", "", "updateBy", "updateTime", "softwareSerialNo", "softwareName", "softwareGroupId", "versionCode", "versionName", "fileName", "status", "fileUrl", "fileSize", "fileMd5", "changeList", "upgradeMode", "publishTime", "softwareFileMode", "operators", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCreateBy", "getCreateTime", "()Ljava/lang/String;", "getUpdateBy", "getUpdateTime", "getSoftwareSerialNo", "getSoftwareName", "getSoftwareGroupId", "getVersionCode", "getVersionName", "getFileName", "getStatus", "getFileUrl", "getFileSize", "getFileMd5", "getChangeList", "getUpgradeMode", "getPublishTime", "getSoftwareFileMode", "getOperators", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/ugreen/data/AppVersionBean;", "equals", "", "other", "hashCode", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AppVersionBean {
    private final String changeList;
    private final Integer createBy;
    private final String createTime;
    private final String fileMd5;
    private final String fileName;
    private final Integer fileSize;
    private final String fileUrl;
    private final Integer id;
    private final String operators;
    private final String publishTime;
    private final Integer softwareFileMode;
    private final String softwareGroupId;
    private final String softwareName;
    private final String softwareSerialNo;
    private final Integer status;
    private final Integer updateBy;
    private final String updateTime;
    private final Integer upgradeMode;
    private final Integer versionCode;
    private final String versionName;

    public AppVersionBean() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, ErrorCode.ERR_UNKNOWN, null);
    }

    public static /* synthetic */ AppVersionBean copy$default(AppVersionBean appVersionBean, Integer num, Integer num2, String str, Integer num3, String str2, String str3, String str4, String str5, Integer num4, String str6, String str7, Integer num5, String str8, Integer num6, String str9, String str10, Integer num7, String str11, Integer num8, String str12, int i3, Object obj) {
        String str13;
        Integer num9;
        Integer num10 = (i3 & 1) != 0 ? appVersionBean.id : num;
        Integer num11 = (i3 & 2) != 0 ? appVersionBean.createBy : num2;
        String str14 = (i3 & 4) != 0 ? appVersionBean.createTime : str;
        Integer num12 = (i3 & 8) != 0 ? appVersionBean.updateBy : num3;
        String str15 = (i3 & 16) != 0 ? appVersionBean.updateTime : str2;
        String str16 = (i3 & 32) != 0 ? appVersionBean.softwareSerialNo : str3;
        String str17 = (i3 & 64) != 0 ? appVersionBean.softwareName : str4;
        String str18 = (i3 & 128) != 0 ? appVersionBean.softwareGroupId : str5;
        Integer num13 = (i3 & 256) != 0 ? appVersionBean.versionCode : num4;
        String str19 = (i3 & 512) != 0 ? appVersionBean.versionName : str6;
        String str20 = (i3 & 1024) != 0 ? appVersionBean.fileName : str7;
        Integer num14 = (i3 & 2048) != 0 ? appVersionBean.status : num5;
        String str21 = (i3 & 4096) != 0 ? appVersionBean.fileUrl : str8;
        Integer num15 = (i3 & 8192) != 0 ? appVersionBean.fileSize : num6;
        Integer num16 = num10;
        String str22 = (i3 & 16384) != 0 ? appVersionBean.fileMd5 : str9;
        String str23 = (i3 & 32768) != 0 ? appVersionBean.changeList : str10;
        Integer num17 = (i3 & DataUtil.SIZE_64K) != 0 ? appVersionBean.upgradeMode : num7;
        String str24 = (i3 & 131072) != 0 ? appVersionBean.publishTime : str11;
        Integer num18 = (i3 & 262144) != 0 ? appVersionBean.softwareFileMode : num8;
        if ((i3 & 524288) != 0) {
            num9 = num18;
            str13 = appVersionBean.operators;
        } else {
            str13 = str12;
            num9 = num18;
        }
        return appVersionBean.copy(num16, num11, str14, num12, str15, str16, str17, str18, num13, str19, str20, num14, str21, num15, str22, str23, num17, str24, num9, str13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getVersionName() {
        return this.versionName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getFileUrl() {
        return this.fileUrl;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getFileSize() {
        return this.fileSize;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getFileMd5() {
        return this.fileMd5;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getChangeList() {
        return this.changeList;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getUpgradeMode() {
        return this.upgradeMode;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getPublishTime() {
        return this.publishTime;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Integer getSoftwareFileMode() {
        return this.softwareFileMode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getCreateBy() {
        return this.createBy;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getOperators() {
        return this.operators;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCreateTime() {
        return this.createTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getUpdateBy() {
        return this.updateBy;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUpdateTime() {
        return this.updateTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSoftwareSerialNo() {
        return this.softwareSerialNo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSoftwareName() {
        return this.softwareName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSoftwareGroupId() {
        return this.softwareGroupId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getVersionCode() {
        return this.versionCode;
    }

    public final AppVersionBean copy(Integer id2, Integer createBy, String createTime, Integer updateBy, String updateTime, String softwareSerialNo, String softwareName, String softwareGroupId, Integer versionCode, String versionName, String fileName, Integer status, String fileUrl, Integer fileSize, String fileMd5, String changeList, Integer upgradeMode, String publishTime, Integer softwareFileMode, String operators) {
        return new AppVersionBean(id2, createBy, createTime, updateBy, updateTime, softwareSerialNo, softwareName, softwareGroupId, versionCode, versionName, fileName, status, fileUrl, fileSize, fileMd5, changeList, upgradeMode, publishTime, softwareFileMode, operators);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppVersionBean)) {
            return false;
        }
        AppVersionBean appVersionBean = (AppVersionBean) other;
        return h.b(this.id, appVersionBean.id) && h.b(this.createBy, appVersionBean.createBy) && h.b(this.createTime, appVersionBean.createTime) && h.b(this.updateBy, appVersionBean.updateBy) && h.b(this.updateTime, appVersionBean.updateTime) && h.b(this.softwareSerialNo, appVersionBean.softwareSerialNo) && h.b(this.softwareName, appVersionBean.softwareName) && h.b(this.softwareGroupId, appVersionBean.softwareGroupId) && h.b(this.versionCode, appVersionBean.versionCode) && h.b(this.versionName, appVersionBean.versionName) && h.b(this.fileName, appVersionBean.fileName) && h.b(this.status, appVersionBean.status) && h.b(this.fileUrl, appVersionBean.fileUrl) && h.b(this.fileSize, appVersionBean.fileSize) && h.b(this.fileMd5, appVersionBean.fileMd5) && h.b(this.changeList, appVersionBean.changeList) && h.b(this.upgradeMode, appVersionBean.upgradeMode) && h.b(this.publishTime, appVersionBean.publishTime) && h.b(this.softwareFileMode, appVersionBean.softwareFileMode) && h.b(this.operators, appVersionBean.operators);
    }

    public final String getChangeList() {
        return this.changeList;
    }

    public final Integer getCreateBy() {
        return this.createBy;
    }

    public final String getCreateTime() {
        return this.createTime;
    }

    public final String getFileMd5() {
        return this.fileMd5;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final Integer getFileSize() {
        return this.fileSize;
    }

    public final String getFileUrl() {
        return this.fileUrl;
    }

    public final Integer getId() {
        return this.id;
    }

    public final String getOperators() {
        return this.operators;
    }

    public final String getPublishTime() {
        return this.publishTime;
    }

    public final Integer getSoftwareFileMode() {
        return this.softwareFileMode;
    }

    public final String getSoftwareGroupId() {
        return this.softwareGroupId;
    }

    public final String getSoftwareName() {
        return this.softwareName;
    }

    public final String getSoftwareSerialNo() {
        return this.softwareSerialNo;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final Integer getUpdateBy() {
        return this.updateBy;
    }

    public final String getUpdateTime() {
        return this.updateTime;
    }

    public final Integer getUpgradeMode() {
        return this.upgradeMode;
    }

    public final Integer getVersionCode() {
        return this.versionCode;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.createBy;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.createTime;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.updateBy;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.updateTime;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.softwareSerialNo;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.softwareName;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.softwareGroupId;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num4 = this.versionCode;
        int iHashCode9 = (iHashCode8 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str6 = this.versionName;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.fileName;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num5 = this.status;
        int iHashCode12 = (iHashCode11 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str8 = this.fileUrl;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num6 = this.fileSize;
        int iHashCode14 = (iHashCode13 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str9 = this.fileMd5;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.changeList;
        int iHashCode16 = (iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num7 = this.upgradeMode;
        int iHashCode17 = (iHashCode16 + (num7 == null ? 0 : num7.hashCode())) * 31;
        String str11 = this.publishTime;
        int iHashCode18 = (iHashCode17 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Integer num8 = this.softwareFileMode;
        int iHashCode19 = (iHashCode18 + (num8 == null ? 0 : num8.hashCode())) * 31;
        String str12 = this.operators;
        return iHashCode19 + (str12 != null ? str12.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.id;
        Integer num2 = this.createBy;
        String str = this.createTime;
        Integer num3 = this.updateBy;
        String str2 = this.updateTime;
        String str3 = this.softwareSerialNo;
        String str4 = this.softwareName;
        String str5 = this.softwareGroupId;
        Integer num4 = this.versionCode;
        String str6 = this.versionName;
        String str7 = this.fileName;
        Integer num5 = this.status;
        String str8 = this.fileUrl;
        Integer num6 = this.fileSize;
        String str9 = this.fileMd5;
        String str10 = this.changeList;
        Integer num7 = this.upgradeMode;
        String str11 = this.publishTime;
        Integer num8 = this.softwareFileMode;
        String str12 = this.operators;
        StringBuilder sb2 = new StringBuilder("AppVersionBean(id=");
        sb2.append(num);
        sb2.append(", createBy=");
        sb2.append(num2);
        sb2.append(", createTime=");
        sb2.append(str);
        sb2.append(", updateBy=");
        sb2.append(num3);
        sb2.append(", updateTime=");
        c.C(sb2, str2, ", softwareSerialNo=", str3, ", softwareName=");
        c.C(sb2, str4, ", softwareGroupId=", str5, ", versionCode=");
        sb2.append(num4);
        sb2.append(", versionName=");
        sb2.append(str6);
        sb2.append(", fileName=");
        sb2.append(str7);
        sb2.append(", status=");
        sb2.append(num5);
        sb2.append(", fileUrl=");
        sb2.append(str8);
        sb2.append(", fileSize=");
        sb2.append(num6);
        sb2.append(", fileMd5=");
        c.C(sb2, str9, ", changeList=", str10, ", upgradeMode=");
        sb2.append(num7);
        sb2.append(", publishTime=");
        sb2.append(str11);
        sb2.append(", softwareFileMode=");
        sb2.append(num8);
        sb2.append(", operators=");
        sb2.append(str12);
        sb2.append(")");
        return sb2.toString();
    }

    public AppVersionBean(Integer num, Integer num2, String str, Integer num3, String str2, String str3, String str4, String str5, Integer num4, String str6, String str7, Integer num5, String str8, Integer num6, String str9, String str10, Integer num7, String str11, Integer num8, String str12) {
        this.id = num;
        this.createBy = num2;
        this.createTime = str;
        this.updateBy = num3;
        this.updateTime = str2;
        this.softwareSerialNo = str3;
        this.softwareName = str4;
        this.softwareGroupId = str5;
        this.versionCode = num4;
        this.versionName = str6;
        this.fileName = str7;
        this.status = num5;
        this.fileUrl = str8;
        this.fileSize = num6;
        this.fileMd5 = str9;
        this.changeList = str10;
        this.upgradeMode = num7;
        this.publishTime = str11;
        this.softwareFileMode = num8;
        this.operators = str12;
    }

    public /* synthetic */ AppVersionBean(Integer num, Integer num2, String str, Integer num3, String str2, String str3, String str4, String str5, Integer num4, String str6, String str7, Integer num5, String str8, Integer num6, String str9, String str10, Integer num7, String str11, Integer num8, String str12, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : num, (i3 & 2) != 0 ? null : num2, (i3 & 4) != 0 ? null : str, (i3 & 8) != 0 ? null : num3, (i3 & 16) != 0 ? null : str2, (i3 & 32) != 0 ? null : str3, (i3 & 64) != 0 ? null : str4, (i3 & 128) != 0 ? null : str5, (i3 & 256) != 0 ? null : num4, (i3 & 512) != 0 ? null : str6, (i3 & 1024) != 0 ? null : str7, (i3 & 2048) != 0 ? null : num5, (i3 & 4096) != 0 ? null : str8, (i3 & 8192) != 0 ? null : num6, (i3 & 16384) != 0 ? null : str9, (i3 & 32768) != 0 ? null : str10, (i3 & DataUtil.SIZE_64K) != 0 ? null : num7, (i3 & 131072) != 0 ? null : str11, (i3 & 262144) != 0 ? null : num8, (i3 & 524288) != 0 ? null : str12);
    }
}
