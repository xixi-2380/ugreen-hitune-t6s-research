package com.ugreen.iot.data;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/ugreen/iot/data/VisitorResponse;", "", "expire", "", TmpConstant.PROPERTY_VALUE, "", "<init>", "(Ljava/lang/String;Z)V", "getExpire", "()Ljava/lang/String;", "getValue", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VisitorResponse {
    public static final int $stable = 0;
    private final String expire;
    private final boolean value;

    public VisitorResponse(String expire, boolean z10) {
        h.g(expire, "expire");
        this.expire = expire;
        this.value = z10;
    }

    public static /* synthetic */ VisitorResponse copy$default(VisitorResponse visitorResponse, String str, boolean z10, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = visitorResponse.expire;
        }
        if ((i3 & 2) != 0) {
            z10 = visitorResponse.value;
        }
        return visitorResponse.copy(str, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExpire() {
        return this.expire;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getValue() {
        return this.value;
    }

    public final VisitorResponse copy(String expire, boolean value) {
        h.g(expire, "expire");
        return new VisitorResponse(expire, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VisitorResponse)) {
            return false;
        }
        VisitorResponse visitorResponse = (VisitorResponse) other;
        return h.b(this.expire, visitorResponse.expire) && this.value == visitorResponse.value;
    }

    public final String getExpire() {
        return this.expire;
    }

    public final boolean getValue() {
        return this.value;
    }

    public int hashCode() {
        return Boolean.hashCode(this.value) + (this.expire.hashCode() * 31);
    }

    public String toString() {
        return "VisitorResponse(expire=" + this.expire + ", value=" + this.value + ")";
    }
}
