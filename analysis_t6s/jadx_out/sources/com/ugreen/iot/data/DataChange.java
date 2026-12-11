package com.ugreen.iot.data;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006HÆ\u0003J)\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/ugreen/iot/data/DataChange;", "T", "", "expire", "", TmpConstant.PROPERTY_VALUE, "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getExpire", "()Ljava/lang/String;", "getValue", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DataChange<T> {
    public static final int $stable = 8;
    private final String expire;
    private final List<T> value;

    /* JADX WARN: Multi-variable type inference failed */
    public DataChange(String expire, List<? extends T> value) {
        h.g(expire, "expire");
        h.g(value, "value");
        this.expire = expire;
        this.value = value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DataChange copy$default(DataChange dataChange, String str, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = dataChange.expire;
        }
        if ((i3 & 2) != 0) {
            list = dataChange.value;
        }
        return dataChange.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExpire() {
        return this.expire;
    }

    public final List<T> component2() {
        return this.value;
    }

    public final DataChange<T> copy(String expire, List<? extends T> value) {
        h.g(expire, "expire");
        h.g(value, "value");
        return new DataChange<>(expire, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataChange)) {
            return false;
        }
        DataChange dataChange = (DataChange) other;
        return h.b(this.expire, dataChange.expire) && h.b(this.value, dataChange.value);
    }

    public final String getExpire() {
        return this.expire;
    }

    public final List<T> getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode() + (this.expire.hashCode() * 31);
    }

    public String toString() {
        return "DataChange(expire=" + this.expire + ", value=" + this.value + ")";
    }
}
