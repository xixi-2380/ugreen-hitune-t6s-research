package com.ugreen.rnmodule.ear.model;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ6\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/StandardResponse;", "T", "", "data", "", TmpConstant.PAYLOAD_CODE, "", "message", "<init>", "(Ljava/lang/Object;ILjava/lang/String;)V", "component1", "()Ljava/lang/Object;", "component2", "()I", "component3", "()Ljava/lang/String;", "copy", "(Ljava/lang/Object;ILjava/lang/String;)Lcom/ugreen/rnmodule/ear/model/StandardResponse;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "getData", "I", "getCode", "Ljava/lang/String;", "getMessage", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StandardResponse<T> {
    private final int code;
    private final T data;
    private final String message;

    public StandardResponse(T t3, int i3, String message) {
        h.g(message, "message");
        this.data = t3;
        this.code = i3;
        this.message = message;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StandardResponse copy$default(StandardResponse standardResponse, Object obj, int i3, String str, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = standardResponse.data;
        }
        if ((i10 & 2) != 0) {
            i3 = standardResponse.code;
        }
        if ((i10 & 4) != 0) {
            str = standardResponse.message;
        }
        return standardResponse.copy(obj, i3, str);
    }

    public final T component1() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final StandardResponse<T> copy(T data, int code, String message) {
        h.g(message, "message");
        return new StandardResponse<>(data, code, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandardResponse)) {
            return false;
        }
        StandardResponse standardResponse = (StandardResponse) other;
        return h.b(this.data, standardResponse.data) && this.code == standardResponse.code && h.b(this.message, standardResponse.message);
    }

    public final int getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        T t3 = this.data;
        return this.message.hashCode() + o.c(this.code, (t3 == null ? 0 : t3.hashCode()) * 31, 31);
    }

    public String toString() {
        T t3 = this.data;
        int i3 = this.code;
        String str = this.message;
        StringBuilder sb2 = new StringBuilder("StandardResponse(data=");
        sb2.append(t3);
        sb2.append(", code=");
        sb2.append(i3);
        sb2.append(", message=");
        return d1.p(str, ")", sb2);
    }

    public /* synthetic */ StandardResponse(Object obj, int i3, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : obj, i3, str);
    }
}
