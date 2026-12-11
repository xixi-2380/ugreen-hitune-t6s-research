package com.ugreen.data;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.android.exoplayer2.AbstractC1141j;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/ugreen/data/BaseUserData;", "", TmpConstant.PAYLOAD_CODE, "", "msg", "", "success", "", "<init>", "(ILjava/lang/String;Z)V", "getCode", "()I", "getMsg", "()Ljava/lang/String;", "getSuccess", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BaseUserData {
    private final int code;
    private final String msg;
    private final boolean success;

    public BaseUserData(int i3, String msg, boolean z10) {
        h.g(msg, "msg");
        this.code = i3;
        this.msg = msg;
        this.success = z10;
    }

    public static /* synthetic */ BaseUserData copy$default(BaseUserData baseUserData, int i3, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i3 = baseUserData.code;
        }
        if ((i10 & 2) != 0) {
            str = baseUserData.msg;
        }
        if ((i10 & 4) != 0) {
            z10 = baseUserData.success;
        }
        return baseUserData.copy(i3, str, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    public final BaseUserData copy(int code, String msg, boolean success) {
        h.g(msg, "msg");
        return new BaseUserData(code, msg, success);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseUserData)) {
            return false;
        }
        BaseUserData baseUserData = (BaseUserData) other;
        return this.code == baseUserData.code && h.b(this.msg, baseUserData.msg) && this.success == baseUserData.success;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        return Boolean.hashCode(this.success) + o.d(Integer.hashCode(this.code) * 31, 31, this.msg);
    }

    public String toString() {
        int i3 = this.code;
        String str = this.msg;
        return AbstractC1141j.q(d.n("BaseUserData(code=", i3, ", msg=", str, ", success="), this.success, ")");
    }
}
