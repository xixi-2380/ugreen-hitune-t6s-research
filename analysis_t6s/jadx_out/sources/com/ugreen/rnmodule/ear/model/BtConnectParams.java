package com.ugreen.rnmodule.ear.model;

import D0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0013JJ\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\tHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0002\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/ugreen/rnmodule/ear/model/BtConnectParams;", "", "isBtConnect", "", "deviceUniqueCode", "", "deviceType", "productSerialNo", "timeout", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDeviceUniqueCode", "()Ljava/lang/String;", "getDeviceType", "getProductSerialNo", "getTimeout", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/ugreen/rnmodule/ear/model/BtConnectParams;", "equals", "other", "hashCode", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BtConnectParams {
    private final String deviceType;
    private final String deviceUniqueCode;
    private final Boolean isBtConnect;
    private final String productSerialNo;
    private final Integer timeout;

    public BtConnectParams() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ BtConnectParams copy$default(BtConnectParams btConnectParams, Boolean bool, String str, String str2, String str3, Integer num, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            bool = btConnectParams.isBtConnect;
        }
        if ((i3 & 2) != 0) {
            str = btConnectParams.deviceUniqueCode;
        }
        if ((i3 & 4) != 0) {
            str2 = btConnectParams.deviceType;
        }
        if ((i3 & 8) != 0) {
            str3 = btConnectParams.productSerialNo;
        }
        if ((i3 & 16) != 0) {
            num = btConnectParams.timeout;
        }
        Integer num2 = num;
        String str4 = str2;
        return btConnectParams.copy(bool, str, str4, str3, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsBtConnect() {
        return this.isBtConnect;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceUniqueCode() {
        return this.deviceUniqueCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeviceType() {
        return this.deviceType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductSerialNo() {
        return this.productSerialNo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getTimeout() {
        return this.timeout;
    }

    public final BtConnectParams copy(Boolean isBtConnect, String deviceUniqueCode, String deviceType, String productSerialNo, Integer timeout) {
        return new BtConnectParams(isBtConnect, deviceUniqueCode, deviceType, productSerialNo, timeout);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BtConnectParams)) {
            return false;
        }
        BtConnectParams btConnectParams = (BtConnectParams) other;
        return h.b(this.isBtConnect, btConnectParams.isBtConnect) && h.b(this.deviceUniqueCode, btConnectParams.deviceUniqueCode) && h.b(this.deviceType, btConnectParams.deviceType) && h.b(this.productSerialNo, btConnectParams.productSerialNo) && h.b(this.timeout, btConnectParams.timeout);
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

    public final Integer getTimeout() {
        return this.timeout;
    }

    public int hashCode() {
        Boolean bool = this.isBtConnect;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.deviceUniqueCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.deviceType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.productSerialNo;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.timeout;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final Boolean isBtConnect() {
        return this.isBtConnect;
    }

    public String toString() {
        Boolean bool = this.isBtConnect;
        String str = this.deviceUniqueCode;
        String str2 = this.deviceType;
        String str3 = this.productSerialNo;
        Integer num = this.timeout;
        StringBuilder sb2 = new StringBuilder("BtConnectParams(isBtConnect=");
        sb2.append(bool);
        sb2.append(", deviceUniqueCode=");
        sb2.append(str);
        sb2.append(", deviceType=");
        c.C(sb2, str2, ", productSerialNo=", str3, ", timeout=");
        sb2.append(num);
        sb2.append(")");
        return sb2.toString();
    }

    public BtConnectParams(Boolean bool, String str, String str2, String str3, Integer num) {
        this.isBtConnect = bool;
        this.deviceUniqueCode = str;
        this.deviceType = str2;
        this.productSerialNo = str3;
        this.timeout = num;
    }

    public /* synthetic */ BtConnectParams(Boolean bool, String str, String str2, String str3, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? Boolean.TRUE : bool, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? null : str2, (i3 & 8) != 0 ? null : str3, (i3 & 16) != 0 ? null : num);
    }
}
