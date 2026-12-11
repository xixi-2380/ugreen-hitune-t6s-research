package com.ugreen.rnmodule.ear.model;

import D0.c;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJf\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0012J\u0010\u0010 \u001a\u00020\nHÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u001a\u0010\"\u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\u0012R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010\u0019R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b-\u0010\u0019R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010.\u001a\u0004\b\u000e\u0010\u001c¨\u0006/"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/BridgeLanguagePackData;", "", "", "userId", "deviceUniqueCode", "softwarePackageSerialNo", "name", "", "Lcom/ugreen/rnmodule/ear/model/LanguageSourceData;", "softwareDtoList", "", "state", ReactProgressBarViewManager.PROP_PROGRESS, "", "isUpdate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IIZ)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/List;", "component6", "()I", "component7", "component8", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IIZ)Lcom/ugreen/rnmodule/ear/model/BridgeLanguagePackData;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUserId", "getDeviceUniqueCode", "getSoftwarePackageSerialNo", "getName", "Ljava/util/List;", "getSoftwareDtoList", "I", "getState", "getProgress", "Z", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BridgeLanguagePackData {
    private final String deviceUniqueCode;
    private final boolean isUpdate;
    private final String name;
    private final int progress;
    private final List<LanguageSourceData> softwareDtoList;
    private final String softwarePackageSerialNo;
    private final int state;
    private final String userId;

    public BridgeLanguagePackData(String userId, String deviceUniqueCode, String softwarePackageSerialNo, String name, List<LanguageSourceData> softwareDtoList, int i3, int i10, boolean z10) {
        h.g(userId, "userId");
        h.g(deviceUniqueCode, "deviceUniqueCode");
        h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
        h.g(name, "name");
        h.g(softwareDtoList, "softwareDtoList");
        this.userId = userId;
        this.deviceUniqueCode = deviceUniqueCode;
        this.softwarePackageSerialNo = softwarePackageSerialNo;
        this.name = name;
        this.softwareDtoList = softwareDtoList;
        this.state = i3;
        this.progress = i10;
        this.isUpdate = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BridgeLanguagePackData copy$default(BridgeLanguagePackData bridgeLanguagePackData, String str, String str2, String str3, String str4, List list, int i3, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = bridgeLanguagePackData.userId;
        }
        if ((i11 & 2) != 0) {
            str2 = bridgeLanguagePackData.deviceUniqueCode;
        }
        if ((i11 & 4) != 0) {
            str3 = bridgeLanguagePackData.softwarePackageSerialNo;
        }
        if ((i11 & 8) != 0) {
            str4 = bridgeLanguagePackData.name;
        }
        if ((i11 & 16) != 0) {
            list = bridgeLanguagePackData.softwareDtoList;
        }
        if ((i11 & 32) != 0) {
            i3 = bridgeLanguagePackData.state;
        }
        if ((i11 & 64) != 0) {
            i10 = bridgeLanguagePackData.progress;
        }
        if ((i11 & 128) != 0) {
            z10 = bridgeLanguagePackData.isUpdate;
        }
        int i12 = i10;
        boolean z11 = z10;
        List list2 = list;
        int i13 = i3;
        return bridgeLanguagePackData.copy(str, str2, str3, str4, list2, i13, i12, z11);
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

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<LanguageSourceData> component5() {
        return this.softwareDtoList;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsUpdate() {
        return this.isUpdate;
    }

    public final BridgeLanguagePackData copy(String userId, String deviceUniqueCode, String softwarePackageSerialNo, String name, List<LanguageSourceData> softwareDtoList, int state, int progress, boolean isUpdate) {
        h.g(userId, "userId");
        h.g(deviceUniqueCode, "deviceUniqueCode");
        h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
        h.g(name, "name");
        h.g(softwareDtoList, "softwareDtoList");
        return new BridgeLanguagePackData(userId, deviceUniqueCode, softwarePackageSerialNo, name, softwareDtoList, state, progress, isUpdate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BridgeLanguagePackData)) {
            return false;
        }
        BridgeLanguagePackData bridgeLanguagePackData = (BridgeLanguagePackData) other;
        return h.b(this.userId, bridgeLanguagePackData.userId) && h.b(this.deviceUniqueCode, bridgeLanguagePackData.deviceUniqueCode) && h.b(this.softwarePackageSerialNo, bridgeLanguagePackData.softwarePackageSerialNo) && h.b(this.name, bridgeLanguagePackData.name) && h.b(this.softwareDtoList, bridgeLanguagePackData.softwareDtoList) && this.state == bridgeLanguagePackData.state && this.progress == bridgeLanguagePackData.progress && this.isUpdate == bridgeLanguagePackData.isUpdate;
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

    public final List<LanguageSourceData> getSoftwareDtoList() {
        return this.softwareDtoList;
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
        return Boolean.hashCode(this.isUpdate) + o.c(this.progress, o.c(this.state, o.e(this.softwareDtoList, o.d(o.d(o.d(this.userId.hashCode() * 31, 31, this.deviceUniqueCode), 31, this.softwarePackageSerialNo), 31, this.name), 31), 31), 31);
    }

    public final boolean isUpdate() {
        return this.isUpdate;
    }

    public String toString() {
        String str = this.userId;
        String str2 = this.deviceUniqueCode;
        String str3 = this.softwarePackageSerialNo;
        String str4 = this.name;
        List<LanguageSourceData> list = this.softwareDtoList;
        int i3 = this.state;
        int i10 = this.progress;
        boolean z10 = this.isUpdate;
        StringBuilder sbO = d.o("BridgeLanguagePackData(userId=", str, ", deviceUniqueCode=", str2, ", softwarePackageSerialNo=");
        c.C(sbO, str3, ", name=", str4, ", softwareDtoList=");
        sbO.append(list);
        sbO.append(", state=");
        sbO.append(i3);
        sbO.append(", progress=");
        sbO.append(i10);
        sbO.append(", isUpdate=");
        sbO.append(z10);
        sbO.append(")");
        return sbO.toString();
    }

    public /* synthetic */ BridgeLanguagePackData(String str, String str2, String str3, String str4, List list, int i3, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, list, (i11 & 32) != 0 ? 0 : i3, (i11 & 64) != 0 ? 0 : i10, (i11 & 128) != 0 ? false : z10);
    }
}
