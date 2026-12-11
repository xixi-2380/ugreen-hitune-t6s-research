package com.ugreen.rnmodule.ear.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/OtaCompleteParams;", "", "status", "", "statusCode", "", "<init>", "(ZI)V", "getStatus", "()Z", "getStatusCode", "()I", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OtaCompleteParams {
    private final boolean status;
    private final int statusCode;

    public OtaCompleteParams(boolean z10, int i3) {
        this.status = z10;
        this.statusCode = i3;
    }

    public static /* synthetic */ OtaCompleteParams copy$default(OtaCompleteParams otaCompleteParams, boolean z10, int i3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = otaCompleteParams.status;
        }
        if ((i10 & 2) != 0) {
            i3 = otaCompleteParams.statusCode;
        }
        return otaCompleteParams.copy(z10, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    public final OtaCompleteParams copy(boolean status, int statusCode) {
        return new OtaCompleteParams(status, statusCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OtaCompleteParams)) {
            return false;
        }
        OtaCompleteParams otaCompleteParams = (OtaCompleteParams) other;
        return this.status == otaCompleteParams.status && this.statusCode == otaCompleteParams.statusCode;
    }

    public final boolean getStatus() {
        return this.status;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        return Integer.hashCode(this.statusCode) + (Boolean.hashCode(this.status) * 31);
    }

    public String toString() {
        return "OtaCompleteParams(status=" + this.status + ", statusCode=" + this.statusCode + ")";
    }
}
