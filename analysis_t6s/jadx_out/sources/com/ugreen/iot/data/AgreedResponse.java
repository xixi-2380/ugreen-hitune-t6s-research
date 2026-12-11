package com.ugreen.iot.data;

import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/ugreen/iot/data/AgreedResponse;", "", "type", "", "data", "", "<init>", "(Ljava/lang/String;Z)V", "getType", "()Ljava/lang/String;", "getData", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AgreedResponse {
    public static final int $stable = 0;
    private final boolean data;
    private final String type;

    public AgreedResponse(String type, boolean z10) {
        h.g(type, "type");
        this.type = type;
        this.data = z10;
    }

    public static /* synthetic */ AgreedResponse copy$default(AgreedResponse agreedResponse, String str, boolean z10, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = agreedResponse.type;
        }
        if ((i3 & 2) != 0) {
            z10 = agreedResponse.data;
        }
        return agreedResponse.copy(str, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getData() {
        return this.data;
    }

    public final AgreedResponse copy(String type, boolean data) {
        h.g(type, "type");
        return new AgreedResponse(type, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AgreedResponse)) {
            return false;
        }
        AgreedResponse agreedResponse = (AgreedResponse) other;
        return h.b(this.type, agreedResponse.type) && this.data == agreedResponse.data;
    }

    public final boolean getData() {
        return this.data;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return Boolean.hashCode(this.data) + (this.type.hashCode() * 31);
    }

    public String toString() {
        return "AgreedResponse(type=" + this.type + ", data=" + this.data + ")";
    }
}
