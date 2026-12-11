package com.ugreen.rnmodule.ear.model;

import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J>\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0002\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/BtGetMtuParams;", "", "isBtConnect", "", "deviceType", "", "deviceUniqueCode", "productSerialNo", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDeviceType", "()Ljava/lang/String;", "getDeviceUniqueCode", "getProductSerialNo", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ugreen/rnmodule/ear/model/BtGetMtuParams;", "equals", "other", "hashCode", "", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BtGetMtuParams {
    private final String deviceType;
    private final String deviceUniqueCode;
    private final Boolean isBtConnect;
    private final String productSerialNo;

    public BtGetMtuParams() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ BtGetMtuParams copy$default(BtGetMtuParams btGetMtuParams, Boolean bool, String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            bool = btGetMtuParams.isBtConnect;
        }
        if ((i3 & 2) != 0) {
            str = btGetMtuParams.deviceType;
        }
        if ((i3 & 4) != 0) {
            str2 = btGetMtuParams.deviceUniqueCode;
        }
        if ((i3 & 8) != 0) {
            str3 = btGetMtuParams.productSerialNo;
        }
        return btGetMtuParams.copy(bool, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsBtConnect() {
        return this.isBtConnect;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceType() {
        return this.deviceType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeviceUniqueCode() {
        return this.deviceUniqueCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductSerialNo() {
        return this.productSerialNo;
    }

    public final BtGetMtuParams copy(Boolean isBtConnect, String deviceType, String deviceUniqueCode, String productSerialNo) {
        return new BtGetMtuParams(isBtConnect, deviceType, deviceUniqueCode, productSerialNo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BtGetMtuParams)) {
            return false;
        }
        BtGetMtuParams btGetMtuParams = (BtGetMtuParams) other;
        return h.b(this.isBtConnect, btGetMtuParams.isBtConnect) && h.b(this.deviceType, btGetMtuParams.deviceType) && h.b(this.deviceUniqueCode, btGetMtuParams.deviceUniqueCode) && h.b(this.productSerialNo, btGetMtuParams.productSerialNo);
    }

    public final String getDeviceType() {
        return this.deviceType;
    }

    public final String getDeviceUniqueCode() {
        return this.deviceUniqueCode;
    }

    public final String getProductSerialNo() {
        return this.productSerialNo;
    }

    public int hashCode() {
        Boolean bool = this.isBtConnect;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.deviceType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.deviceUniqueCode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.productSerialNo;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final Boolean isBtConnect() {
        return this.isBtConnect;
    }

    public String toString() {
        Boolean bool = this.isBtConnect;
        String str = this.deviceType;
        String str2 = this.deviceUniqueCode;
        String str3 = this.productSerialNo;
        StringBuilder sb2 = new StringBuilder("BtGetMtuParams(isBtConnect=");
        sb2.append(bool);
        sb2.append(", deviceType=");
        sb2.append(str);
        sb2.append(", deviceUniqueCode=");
        return d.k(sb2, str2, ", productSerialNo=", str3, ")");
    }

    public BtGetMtuParams(Boolean bool, String str, String str2, String str3) {
        this.isBtConnect = bool;
        this.deviceType = str;
        this.deviceUniqueCode = str2;
        this.productSerialNo = str3;
    }

    public /* synthetic */ BtGetMtuParams(Boolean bool, String str, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? Boolean.FALSE : bool, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? null : str3);
    }
}
