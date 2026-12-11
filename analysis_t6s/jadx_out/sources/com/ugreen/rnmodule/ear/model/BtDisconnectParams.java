package com.ugreen.rnmodule.ear.model;

import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/BtDisconnectParams;", "", "deviceUniqueCode", "", "deviceType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDeviceUniqueCode", "()Ljava/lang/String;", "getDeviceType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BtDisconnectParams {
    private final String deviceType;
    private final String deviceUniqueCode;

    /* JADX WARN: Multi-variable type inference failed */
    public BtDisconnectParams() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ BtDisconnectParams copy$default(BtDisconnectParams btDisconnectParams, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = btDisconnectParams.deviceUniqueCode;
        }
        if ((i3 & 2) != 0) {
            str2 = btDisconnectParams.deviceType;
        }
        return btDisconnectParams.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceUniqueCode() {
        return this.deviceUniqueCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceType() {
        return this.deviceType;
    }

    public final BtDisconnectParams copy(String deviceUniqueCode, String deviceType) {
        return new BtDisconnectParams(deviceUniqueCode, deviceType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BtDisconnectParams)) {
            return false;
        }
        BtDisconnectParams btDisconnectParams = (BtDisconnectParams) other;
        return h.b(this.deviceUniqueCode, btDisconnectParams.deviceUniqueCode) && h.b(this.deviceType, btDisconnectParams.deviceType);
    }

    public final String getDeviceType() {
        return this.deviceType;
    }

    public final String getDeviceUniqueCode() {
        return this.deviceUniqueCode;
    }

    public int hashCode() {
        String str = this.deviceUniqueCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.deviceType;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return d.i("BtDisconnectParams(deviceUniqueCode=", this.deviceUniqueCode, ", deviceType=", this.deviceType, ")");
    }

    public BtDisconnectParams(String str, String str2) {
        this.deviceUniqueCode = str;
        this.deviceType = str2;
    }

    public /* synthetic */ BtDisconnectParams(String str, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : str2);
    }
}
