package com.ugreen.data;

import D0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJV\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0014\u0010\r¨\u0006#"}, d2 = {"Lcom/ugreen/data/MimiBindInfo;", "", "id", "", "userId", "", "productSerialNo", "deviceMac", "anonymousId", "bindTime", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getUserId", "()Ljava/lang/String;", "getProductSerialNo", "getDeviceMac", "getAnonymousId", "getBindTime", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/ugreen/data/MimiBindInfo;", "equals", "", "other", "hashCode", "", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MimiBindInfo {
    private final String anonymousId;
    private final Long bindTime;
    private final String deviceMac;
    private final Long id;
    private final String productSerialNo;
    private final String userId;

    public MimiBindInfo() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ MimiBindInfo copy$default(MimiBindInfo mimiBindInfo, Long l3, String str, String str2, String str3, String str4, Long l10, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            l3 = mimiBindInfo.id;
        }
        if ((i3 & 2) != 0) {
            str = mimiBindInfo.userId;
        }
        if ((i3 & 4) != 0) {
            str2 = mimiBindInfo.productSerialNo;
        }
        if ((i3 & 8) != 0) {
            str3 = mimiBindInfo.deviceMac;
        }
        if ((i3 & 16) != 0) {
            str4 = mimiBindInfo.anonymousId;
        }
        if ((i3 & 32) != 0) {
            l10 = mimiBindInfo.bindTime;
        }
        String str5 = str4;
        Long l11 = l10;
        return mimiBindInfo.copy(l3, str, str2, str3, str5, l11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductSerialNo() {
        return this.productSerialNo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeviceMac() {
        return this.deviceMac;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAnonymousId() {
        return this.anonymousId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getBindTime() {
        return this.bindTime;
    }

    public final MimiBindInfo copy(Long id2, String userId, String productSerialNo, String deviceMac, String anonymousId, Long bindTime) {
        return new MimiBindInfo(id2, userId, productSerialNo, deviceMac, anonymousId, bindTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MimiBindInfo)) {
            return false;
        }
        MimiBindInfo mimiBindInfo = (MimiBindInfo) other;
        return h.b(this.id, mimiBindInfo.id) && h.b(this.userId, mimiBindInfo.userId) && h.b(this.productSerialNo, mimiBindInfo.productSerialNo) && h.b(this.deviceMac, mimiBindInfo.deviceMac) && h.b(this.anonymousId, mimiBindInfo.anonymousId) && h.b(this.bindTime, mimiBindInfo.bindTime);
    }

    public final String getAnonymousId() {
        return this.anonymousId;
    }

    public final Long getBindTime() {
        return this.bindTime;
    }

    public final String getDeviceMac() {
        return this.deviceMac;
    }

    public final Long getId() {
        return this.id;
    }

    public final String getProductSerialNo() {
        return this.productSerialNo;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        Long l3 = this.id;
        int iHashCode = (l3 == null ? 0 : l3.hashCode()) * 31;
        String str = this.userId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.productSerialNo;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deviceMac;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.anonymousId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l10 = this.bindTime;
        return iHashCode5 + (l10 != null ? l10.hashCode() : 0);
    }

    public String toString() {
        Long l3 = this.id;
        String str = this.userId;
        String str2 = this.productSerialNo;
        String str3 = this.deviceMac;
        String str4 = this.anonymousId;
        Long l10 = this.bindTime;
        StringBuilder sb2 = new StringBuilder("MimiBindInfo(id=");
        sb2.append(l3);
        sb2.append(", userId=");
        sb2.append(str);
        sb2.append(", productSerialNo=");
        c.C(sb2, str2, ", deviceMac=", str3, ", anonymousId=");
        sb2.append(str4);
        sb2.append(", bindTime=");
        sb2.append(l10);
        sb2.append(")");
        return sb2.toString();
    }

    public MimiBindInfo(Long l3, String str, String str2, String str3, String str4, Long l10) {
        this.id = l3;
        this.userId = str;
        this.productSerialNo = str2;
        this.deviceMac = str3;
        this.anonymousId = str4;
        this.bindTime = l10;
    }

    public /* synthetic */ MimiBindInfo(Long l3, String str, String str2, String str3, String str4, Long l10, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : l3, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? null : str2, (i3 & 8) != 0 ? null : str3, (i3 & 16) != 0 ? null : str4, (i3 & 32) != 0 ? null : l10);
    }
}
