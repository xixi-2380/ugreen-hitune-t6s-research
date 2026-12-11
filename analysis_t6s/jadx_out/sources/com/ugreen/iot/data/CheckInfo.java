package com.ugreen.iot.data;

import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.android.exoplayer2.AbstractC1141j;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0013\u001a\u00028\u0000HÀ\u0003¢\u0006\u0004\b\u0014\u0010\u000bJ\u000e\u0010\u0015\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0016J\u000e\u0010\u0017\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b\u0018J2\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0003\u001a\u00028\u0000X\u0080\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/ugreen/iot/data/CheckInfo;", "T", "", TmpConstant.PAYLOAD_CODE, "name", "", "isSelect", "", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Z)V", "getCode$app_domesticProd", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getName$app_domesticProd", "()Ljava/lang/String;", "isSelect$app_domesticProd", "()Z", "setSelect$app_domesticProd", "(Z)V", "component1", "component1$app_domesticProd", "component2", "component2$app_domesticProd", "component3", "component3$app_domesticProd", "copy", "(Ljava/lang/Object;Ljava/lang/String;Z)Lcom/ugreen/iot/data/CheckInfo;", "equals", "other", "hashCode", "", "toString", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CheckInfo<T> {
    public static final int $stable = 8;
    private final T code;
    private boolean isSelect;
    private final String name;

    public CheckInfo(T t3, String name, boolean z10) {
        h.g(name, "name");
        this.code = t3;
        this.name = name;
        this.isSelect = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckInfo copy$default(CheckInfo checkInfo, Object obj, String str, boolean z10, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            obj = checkInfo.code;
        }
        if ((i3 & 2) != 0) {
            str = checkInfo.name;
        }
        if ((i3 & 4) != 0) {
            z10 = checkInfo.isSelect;
        }
        return checkInfo.copy(obj, str, z10);
    }

    public final T component1$app_domesticProd() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2$app_domesticProd, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3$app_domesticProd, reason: from getter */
    public final boolean getIsSelect() {
        return this.isSelect;
    }

    public final CheckInfo<T> copy(T code, String name, boolean isSelect) {
        h.g(name, "name");
        return new CheckInfo<>(code, name, isSelect);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInfo)) {
            return false;
        }
        CheckInfo checkInfo = (CheckInfo) other;
        return h.b(this.code, checkInfo.code) && h.b(this.name, checkInfo.name) && this.isSelect == checkInfo.isSelect;
    }

    public final T getCode$app_domesticProd() {
        return this.code;
    }

    public final String getName$app_domesticProd() {
        return this.name;
    }

    public int hashCode() {
        T t3 = this.code;
        return Boolean.hashCode(this.isSelect) + o.d((t3 == null ? 0 : t3.hashCode()) * 31, 31, this.name);
    }

    public final boolean isSelect$app_domesticProd() {
        return this.isSelect;
    }

    public final void setSelect$app_domesticProd(boolean z10) {
        this.isSelect = z10;
    }

    public String toString() {
        T t3 = this.code;
        String str = this.name;
        boolean z10 = this.isSelect;
        StringBuilder sb2 = new StringBuilder("CheckInfo(code=");
        sb2.append(t3);
        sb2.append(", name=");
        sb2.append(str);
        sb2.append(", isSelect=");
        return AbstractC1141j.q(sb2, z10, ")");
    }
}
