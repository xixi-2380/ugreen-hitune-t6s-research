package com.ugreen.rnmodule.ear.model;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/GetLanguagePackParams;", "", "userId", "", "deviceUniqueCode", "softwarePackageSerialNo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUserId", "()Ljava/lang/String;", "getDeviceUniqueCode", "getSoftwarePackageSerialNo", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GetLanguagePackParams {
    private final String deviceUniqueCode;
    private final String softwarePackageSerialNo;
    private final String userId;

    public GetLanguagePackParams(String userId, String deviceUniqueCode, String softwarePackageSerialNo) {
        h.g(userId, "userId");
        h.g(deviceUniqueCode, "deviceUniqueCode");
        h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
        this.userId = userId;
        this.deviceUniqueCode = deviceUniqueCode;
        this.softwarePackageSerialNo = softwarePackageSerialNo;
    }

    public static /* synthetic */ GetLanguagePackParams copy$default(GetLanguagePackParams getLanguagePackParams, String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = getLanguagePackParams.userId;
        }
        if ((i3 & 2) != 0) {
            str2 = getLanguagePackParams.deviceUniqueCode;
        }
        if ((i3 & 4) != 0) {
            str3 = getLanguagePackParams.softwarePackageSerialNo;
        }
        return getLanguagePackParams.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceUniqueCode() {
        return this.deviceUniqueCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSoftwarePackageSerialNo() {
        return this.softwarePackageSerialNo;
    }

    public final GetLanguagePackParams copy(String userId, String deviceUniqueCode, String softwarePackageSerialNo) {
        h.g(userId, "userId");
        h.g(deviceUniqueCode, "deviceUniqueCode");
        h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
        return new GetLanguagePackParams(userId, deviceUniqueCode, softwarePackageSerialNo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetLanguagePackParams)) {
            return false;
        }
        GetLanguagePackParams getLanguagePackParams = (GetLanguagePackParams) other;
        return h.b(this.userId, getLanguagePackParams.userId) && h.b(this.deviceUniqueCode, getLanguagePackParams.deviceUniqueCode) && h.b(this.softwarePackageSerialNo, getLanguagePackParams.softwarePackageSerialNo);
    }

    public final String getDeviceUniqueCode() {
        return this.deviceUniqueCode;
    }

    public final String getSoftwarePackageSerialNo() {
        return this.softwarePackageSerialNo;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return this.softwarePackageSerialNo.hashCode() + o.d(this.userId.hashCode() * 31, 31, this.deviceUniqueCode);
    }

    public String toString() {
        return d1.p(this.softwarePackageSerialNo, ")", d.o("GetLanguagePackParams(userId=", this.userId, ", deviceUniqueCode=", this.deviceUniqueCode, ", softwarePackageSerialNo="));
    }
}
