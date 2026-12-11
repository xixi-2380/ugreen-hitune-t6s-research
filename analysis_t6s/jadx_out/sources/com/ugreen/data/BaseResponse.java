package com.ugreen.data;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.ugreen.net.ApiException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.f;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0000\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016¢\u0006\u0004\b\u0017\u0010\u0011J\t\u0010\u0018\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\u000e\u0010\u001a\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J<\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00028\u00002\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010 \u001a\u00020\u0004HÖ\u0001J\t\u0010!\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/ugreen/data/BaseResponse;", "T", "", TmpConstant.PAYLOAD_CODE, "", "msg", "", "data", "success", "", "<init>", "(ILjava/lang/String;Ljava/lang/Object;Z)V", "getCode", "()I", "getMsg", "()Ljava/lang/String;", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getSuccess", "()Z", "toResult", "Lkotlin/Result;", "toResult-d1pmJ48", "component1", "component2", "component3", "component4", "copy", "(ILjava/lang/String;Ljava/lang/Object;Z)Lcom/ugreen/data/BaseResponse;", "equals", "other", "hashCode", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BaseResponse<T> {
    private final int code;
    private final T data;
    private final String msg;
    private final boolean success;

    public BaseResponse(int i3, String msg, T t3, boolean z10) {
        h.g(msg, "msg");
        this.code = i3;
        this.msg = msg;
        this.data = t3;
        this.success = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BaseResponse copy$default(BaseResponse baseResponse, int i3, String str, Object obj, boolean z10, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            i3 = baseResponse.code;
        }
        if ((i10 & 2) != 0) {
            str = baseResponse.msg;
        }
        if ((i10 & 4) != 0) {
            obj = baseResponse.data;
        }
        if ((i10 & 8) != 0) {
            z10 = baseResponse.success;
        }
        return baseResponse.copy(i3, str, obj, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    public final T component3() {
        return this.data;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    public final BaseResponse<T> copy(int code, String msg, T data, boolean success) {
        h.g(msg, "msg");
        return new BaseResponse<>(code, msg, data, success);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseResponse)) {
            return false;
        }
        BaseResponse baseResponse = (BaseResponse) other;
        return this.code == baseResponse.code && h.b(this.msg, baseResponse.msg) && h.b(this.data, baseResponse.data) && this.success == baseResponse.success;
    }

    public final int getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        int iD = o.d(Integer.hashCode(this.code) * 31, 31, this.msg);
        T t3 = this.data;
        return Boolean.hashCode(this.success) + ((iD + (t3 == null ? 0 : t3.hashCode())) * 31);
    }

    /* JADX INFO: renamed from: toResult-d1pmJ48, reason: not valid java name */
    public final Object m487toResultd1pmJ48() {
        return this.code == 100000 ? Result.m708constructorimpl(this.data) : Result.m708constructorimpl(f.a(new ApiException(this.code, this.msg)));
    }

    public String toString() {
        int i3 = this.code;
        String str = this.msg;
        T t3 = this.data;
        boolean z10 = this.success;
        StringBuilder sbN = d.n("BaseResponse(code=", i3, ", msg=", str, ", data=");
        sbN.append(t3);
        sbN.append(", success=");
        sbN.append(z10);
        sbN.append(")");
        return sbN.toString();
    }
}
