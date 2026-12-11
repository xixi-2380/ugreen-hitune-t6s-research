package com.ugreen.rnmodule.ear.model;

import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/BtUnpairParams;", "", "deviceId", "", "macAddress", "devicesType", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getDeviceId", "()Ljava/lang/String;", "getMacAddress", "getDevicesType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/ugreen/rnmodule/ear/model/BtUnpairParams;", "equals", "", "other", "hashCode", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BtUnpairParams {
    private final String deviceId;
    private final Integer devicesType;
    private final String macAddress;

    public BtUnpairParams() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ BtUnpairParams copy$default(BtUnpairParams btUnpairParams, String str, String str2, Integer num, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = btUnpairParams.deviceId;
        }
        if ((i3 & 2) != 0) {
            str2 = btUnpairParams.macAddress;
        }
        if ((i3 & 4) != 0) {
            num = btUnpairParams.devicesType;
        }
        return btUnpairParams.copy(str, str2, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMacAddress() {
        return this.macAddress;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getDevicesType() {
        return this.devicesType;
    }

    public final BtUnpairParams copy(String deviceId, String macAddress, Integer devicesType) {
        return new BtUnpairParams(deviceId, macAddress, devicesType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BtUnpairParams)) {
            return false;
        }
        BtUnpairParams btUnpairParams = (BtUnpairParams) other;
        return h.b(this.deviceId, btUnpairParams.deviceId) && h.b(this.macAddress, btUnpairParams.macAddress) && h.b(this.devicesType, btUnpairParams.devicesType);
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final Integer getDevicesType() {
        return this.devicesType;
    }

    public final String getMacAddress() {
        return this.macAddress;
    }

    public int hashCode() {
        String str = this.deviceId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.macAddress;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.devicesType;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        String str = this.deviceId;
        String str2 = this.macAddress;
        Integer num = this.devicesType;
        StringBuilder sbO = d.o("BtUnpairParams(deviceId=", str, ", macAddress=", str2, ", devicesType=");
        sbO.append(num);
        sbO.append(")");
        return sbO.toString();
    }

    public BtUnpairParams(String str, String str2, Integer num) {
        this.deviceId = str;
        this.macAddress = str2;
        this.devicesType = num;
    }

    public /* synthetic */ BtUnpairParams(String str, String str2, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? null : num);
    }
}
