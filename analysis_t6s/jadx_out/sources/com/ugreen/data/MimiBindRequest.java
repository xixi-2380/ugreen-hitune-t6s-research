package com.ugreen.data;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/ugreen/data/MimiBindRequest;", "", "productSerialNo", "", "deviceMac", "anonymousId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProductSerialNo", "()Ljava/lang/String;", "getDeviceMac", "getAnonymousId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MimiBindRequest {
    private final String anonymousId;
    private final String deviceMac;
    private final String productSerialNo;

    public MimiBindRequest(String productSerialNo, String deviceMac, String anonymousId) {
        h.g(productSerialNo, "productSerialNo");
        h.g(deviceMac, "deviceMac");
        h.g(anonymousId, "anonymousId");
        this.productSerialNo = productSerialNo;
        this.deviceMac = deviceMac;
        this.anonymousId = anonymousId;
    }

    public static /* synthetic */ MimiBindRequest copy$default(MimiBindRequest mimiBindRequest, String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mimiBindRequest.productSerialNo;
        }
        if ((i3 & 2) != 0) {
            str2 = mimiBindRequest.deviceMac;
        }
        if ((i3 & 4) != 0) {
            str3 = mimiBindRequest.anonymousId;
        }
        return mimiBindRequest.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductSerialNo() {
        return this.productSerialNo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceMac() {
        return this.deviceMac;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAnonymousId() {
        return this.anonymousId;
    }

    public final MimiBindRequest copy(String productSerialNo, String deviceMac, String anonymousId) {
        h.g(productSerialNo, "productSerialNo");
        h.g(deviceMac, "deviceMac");
        h.g(anonymousId, "anonymousId");
        return new MimiBindRequest(productSerialNo, deviceMac, anonymousId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MimiBindRequest)) {
            return false;
        }
        MimiBindRequest mimiBindRequest = (MimiBindRequest) other;
        return h.b(this.productSerialNo, mimiBindRequest.productSerialNo) && h.b(this.deviceMac, mimiBindRequest.deviceMac) && h.b(this.anonymousId, mimiBindRequest.anonymousId);
    }

    public final String getAnonymousId() {
        return this.anonymousId;
    }

    public final String getDeviceMac() {
        return this.deviceMac;
    }

    public final String getProductSerialNo() {
        return this.productSerialNo;
    }

    public int hashCode() {
        return this.anonymousId.hashCode() + o.d(this.productSerialNo.hashCode() * 31, 31, this.deviceMac);
    }

    public String toString() {
        return d1.p(this.anonymousId, ")", d.o("MimiBindRequest(productSerialNo=", this.productSerialNo, ", deviceMac=", this.deviceMac, ", anonymousId="));
    }
}
