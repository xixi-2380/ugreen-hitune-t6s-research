package com.ugreen.rnmodule.ear.model;

import com.quick.qt.analytics.pro.j;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006!"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/ApiBooleanResult;", "T", "", "", "success", "data", "Lcom/ugreen/rnmodule/ear/model/ErrorPayload;", j.ai, "<init>", "(ZLjava/lang/Object;Lcom/ugreen/rnmodule/ear/model/ErrorPayload;)V", "component1", "()Z", "component2", "()Ljava/lang/Object;", "component3", "()Lcom/ugreen/rnmodule/ear/model/ErrorPayload;", "copy", "(ZLjava/lang/Object;Lcom/ugreen/rnmodule/ear/model/ErrorPayload;)Lcom/ugreen/rnmodule/ear/model/ApiBooleanResult;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getSuccess", "Ljava/lang/Object;", "getData", "Lcom/ugreen/rnmodule/ear/model/ErrorPayload;", "getError", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ApiBooleanResult<T> {
    private final T data;
    private final ErrorPayload error;
    private final boolean success;

    public ApiBooleanResult(boolean z10, T t3, ErrorPayload errorPayload) {
        this.success = z10;
        this.data = t3;
        this.error = errorPayload;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApiBooleanResult copy$default(ApiBooleanResult apiBooleanResult, boolean z10, Object obj, ErrorPayload errorPayload, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            z10 = apiBooleanResult.success;
        }
        if ((i3 & 2) != 0) {
            obj = apiBooleanResult.data;
        }
        if ((i3 & 4) != 0) {
            errorPayload = apiBooleanResult.error;
        }
        return apiBooleanResult.copy(z10, obj, errorPayload);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    public final T component2() {
        return this.data;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ErrorPayload getError() {
        return this.error;
    }

    public final ApiBooleanResult<T> copy(boolean success, T data, ErrorPayload error) {
        return new ApiBooleanResult<>(success, data, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiBooleanResult)) {
            return false;
        }
        ApiBooleanResult apiBooleanResult = (ApiBooleanResult) other;
        return this.success == apiBooleanResult.success && h.b(this.data, apiBooleanResult.data) && h.b(this.error, apiBooleanResult.error);
    }

    public final T getData() {
        return this.data;
    }

    public final ErrorPayload getError() {
        return this.error;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        T t3 = this.data;
        int iHashCode2 = (iHashCode + (t3 == null ? 0 : t3.hashCode())) * 31;
        ErrorPayload errorPayload = this.error;
        return iHashCode2 + (errorPayload != null ? errorPayload.hashCode() : 0);
    }

    public String toString() {
        return "ApiBooleanResult(success=" + this.success + ", data=" + this.data + ", error=" + this.error + ")";
    }

    public /* synthetic */ ApiBooleanResult(boolean z10, Object obj, ErrorPayload errorPayload, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, (i3 & 2) != 0 ? null : obj, (i3 & 4) != 0 ? null : errorPayload);
    }
}
