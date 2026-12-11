package com.ugreen.rnmodule.ear.model;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/StartDownloadParams;", "", "userId", "", "deviceUniqueCode", "packageData", "Lcom/ugreen/rnmodule/ear/model/LanguagePackDetailParams;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/ugreen/rnmodule/ear/model/LanguagePackDetailParams;)V", "getUserId", "()Ljava/lang/String;", "getDeviceUniqueCode", "getPackageData", "()Lcom/ugreen/rnmodule/ear/model/LanguagePackDetailParams;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StartDownloadParams {
    private final String deviceUniqueCode;
    private final LanguagePackDetailParams packageData;
    private final String userId;

    public StartDownloadParams(String userId, String deviceUniqueCode, LanguagePackDetailParams languagePackDetailParams) {
        h.g(userId, "userId");
        h.g(deviceUniqueCode, "deviceUniqueCode");
        this.userId = userId;
        this.deviceUniqueCode = deviceUniqueCode;
        this.packageData = languagePackDetailParams;
    }

    public static /* synthetic */ StartDownloadParams copy$default(StartDownloadParams startDownloadParams, String str, String str2, LanguagePackDetailParams languagePackDetailParams, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = startDownloadParams.userId;
        }
        if ((i3 & 2) != 0) {
            str2 = startDownloadParams.deviceUniqueCode;
        }
        if ((i3 & 4) != 0) {
            languagePackDetailParams = startDownloadParams.packageData;
        }
        return startDownloadParams.copy(str, str2, languagePackDetailParams);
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
    public final LanguagePackDetailParams getPackageData() {
        return this.packageData;
    }

    public final StartDownloadParams copy(String userId, String deviceUniqueCode, LanguagePackDetailParams packageData) {
        h.g(userId, "userId");
        h.g(deviceUniqueCode, "deviceUniqueCode");
        return new StartDownloadParams(userId, deviceUniqueCode, packageData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StartDownloadParams)) {
            return false;
        }
        StartDownloadParams startDownloadParams = (StartDownloadParams) other;
        return h.b(this.userId, startDownloadParams.userId) && h.b(this.deviceUniqueCode, startDownloadParams.deviceUniqueCode) && h.b(this.packageData, startDownloadParams.packageData);
    }

    public final String getDeviceUniqueCode() {
        return this.deviceUniqueCode;
    }

    public final LanguagePackDetailParams getPackageData() {
        return this.packageData;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int iD = o.d(this.userId.hashCode() * 31, 31, this.deviceUniqueCode);
        LanguagePackDetailParams languagePackDetailParams = this.packageData;
        return iD + (languagePackDetailParams == null ? 0 : languagePackDetailParams.hashCode());
    }

    public String toString() {
        String str = this.userId;
        String str2 = this.deviceUniqueCode;
        LanguagePackDetailParams languagePackDetailParams = this.packageData;
        StringBuilder sbO = d.o("StartDownloadParams(userId=", str, ", deviceUniqueCode=", str2, ", packageData=");
        sbO.append(languagePackDetailParams);
        sbO.append(")");
        return sbO.toString();
    }

    public /* synthetic */ StartDownloadParams(String str, String str2, LanguagePackDetailParams languagePackDetailParams, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i3 & 4) != 0 ? null : languagePackDetailParams);
    }
}
