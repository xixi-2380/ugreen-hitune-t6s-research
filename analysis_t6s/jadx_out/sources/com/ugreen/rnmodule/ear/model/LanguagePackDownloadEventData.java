package com.ugreen.rnmodule.ear.model;

import D0.c;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJL\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\rJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b \u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b!\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\"\u0010\u000fR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b#\u0010\r¨\u0006$"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/LanguagePackDownloadEventData;", "", "", ReactProgressBarViewManager.PROP_PROGRESS, "", "softwarePackageSerialNo", "name", "userId", "deviceUniqueCode", "state", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lcom/ugreen/rnmodule/ear/model/LanguagePackDownloadEventData;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getProgress", "Ljava/lang/String;", "getSoftwarePackageSerialNo", "getName", "getUserId", "getDeviceUniqueCode", "getState", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LanguagePackDownloadEventData {
    private final String deviceUniqueCode;
    private final String name;
    private final int progress;
    private final String softwarePackageSerialNo;
    private final int state;
    private final String userId;

    public LanguagePackDownloadEventData(int i3, String softwarePackageSerialNo, String name, String userId, String deviceUniqueCode, int i10) {
        h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
        h.g(name, "name");
        h.g(userId, "userId");
        h.g(deviceUniqueCode, "deviceUniqueCode");
        this.progress = i3;
        this.softwarePackageSerialNo = softwarePackageSerialNo;
        this.name = name;
        this.userId = userId;
        this.deviceUniqueCode = deviceUniqueCode;
        this.state = i10;
    }

    public static /* synthetic */ LanguagePackDownloadEventData copy$default(LanguagePackDownloadEventData languagePackDownloadEventData, int i3, String str, String str2, String str3, String str4, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i3 = languagePackDownloadEventData.progress;
        }
        if ((i11 & 2) != 0) {
            str = languagePackDownloadEventData.softwarePackageSerialNo;
        }
        if ((i11 & 4) != 0) {
            str2 = languagePackDownloadEventData.name;
        }
        if ((i11 & 8) != 0) {
            str3 = languagePackDownloadEventData.userId;
        }
        if ((i11 & 16) != 0) {
            str4 = languagePackDownloadEventData.deviceUniqueCode;
        }
        if ((i11 & 32) != 0) {
            i10 = languagePackDownloadEventData.state;
        }
        String str5 = str4;
        int i12 = i10;
        return languagePackDownloadEventData.copy(i3, str, str2, str3, str5, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSoftwarePackageSerialNo() {
        return this.softwarePackageSerialNo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeviceUniqueCode() {
        return this.deviceUniqueCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getState() {
        return this.state;
    }

    public final LanguagePackDownloadEventData copy(int progress, String softwarePackageSerialNo, String name, String userId, String deviceUniqueCode, int state) {
        h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
        h.g(name, "name");
        h.g(userId, "userId");
        h.g(deviceUniqueCode, "deviceUniqueCode");
        return new LanguagePackDownloadEventData(progress, softwarePackageSerialNo, name, userId, deviceUniqueCode, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LanguagePackDownloadEventData)) {
            return false;
        }
        LanguagePackDownloadEventData languagePackDownloadEventData = (LanguagePackDownloadEventData) other;
        return this.progress == languagePackDownloadEventData.progress && h.b(this.softwarePackageSerialNo, languagePackDownloadEventData.softwarePackageSerialNo) && h.b(this.name, languagePackDownloadEventData.name) && h.b(this.userId, languagePackDownloadEventData.userId) && h.b(this.deviceUniqueCode, languagePackDownloadEventData.deviceUniqueCode) && this.state == languagePackDownloadEventData.state;
    }

    public final String getDeviceUniqueCode() {
        return this.deviceUniqueCode;
    }

    public final String getName() {
        return this.name;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final String getSoftwarePackageSerialNo() {
        return this.softwarePackageSerialNo;
    }

    public final int getState() {
        return this.state;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return Integer.hashCode(this.state) + o.d(o.d(o.d(o.d(Integer.hashCode(this.progress) * 31, 31, this.softwarePackageSerialNo), 31, this.name), 31, this.userId), 31, this.deviceUniqueCode);
    }

    public String toString() {
        int i3 = this.progress;
        String str = this.softwarePackageSerialNo;
        String str2 = this.name;
        String str3 = this.userId;
        String str4 = this.deviceUniqueCode;
        int i10 = this.state;
        StringBuilder sbN = d.n("LanguagePackDownloadEventData(progress=", i3, ", softwarePackageSerialNo=", str, ", name=");
        c.C(sbN, str2, ", userId=", str3, ", deviceUniqueCode=");
        sbN.append(str4);
        sbN.append(", state=");
        sbN.append(i10);
        sbN.append(")");
        return sbN.toString();
    }
}
