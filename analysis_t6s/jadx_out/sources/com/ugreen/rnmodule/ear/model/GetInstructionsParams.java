package com.ugreen.rnmodule.ear.model;

import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/GetInstructionsParams;", "", "deviceName", "", "deviceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDeviceName", "()Ljava/lang/String;", "getDeviceId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GetInstructionsParams {
    private final String deviceId;
    private final String deviceName;

    public GetInstructionsParams(String deviceName, String str) {
        h.g(deviceName, "deviceName");
        this.deviceName = deviceName;
        this.deviceId = str;
    }

    public static /* synthetic */ GetInstructionsParams copy$default(GetInstructionsParams getInstructionsParams, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = getInstructionsParams.deviceName;
        }
        if ((i3 & 2) != 0) {
            str2 = getInstructionsParams.deviceId;
        }
        return getInstructionsParams.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    public final GetInstructionsParams copy(String deviceName, String deviceId) {
        h.g(deviceName, "deviceName");
        return new GetInstructionsParams(deviceName, deviceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetInstructionsParams)) {
            return false;
        }
        GetInstructionsParams getInstructionsParams = (GetInstructionsParams) other;
        return h.b(this.deviceName, getInstructionsParams.deviceName) && h.b(this.deviceId, getInstructionsParams.deviceId);
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public int hashCode() {
        int iHashCode = this.deviceName.hashCode() * 31;
        String str = this.deviceId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return d.i("GetInstructionsParams(deviceName=", this.deviceName, ", deviceId=", this.deviceId, ")");
    }

    public /* synthetic */ GetInstructionsParams(String str, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : str2);
    }
}
