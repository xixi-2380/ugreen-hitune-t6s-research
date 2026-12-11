package com.ugreen.iot.data;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\u000e\u0010\u000e\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/ugreen/iot/data/DataWallpaperChange;", "T", "", "expire", "", TmpConstant.PROPERTY_VALUE, "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "getExpire", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/ugreen/iot/data/DataWallpaperChange;", "equals", "", "other", "hashCode", "", "toString", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DataWallpaperChange<T> {
    public static final int $stable = 0;
    private final String expire;
    private final T value;

    public DataWallpaperChange(String expire, T t3) {
        h.g(expire, "expire");
        this.expire = expire;
        this.value = t3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DataWallpaperChange copy$default(DataWallpaperChange dataWallpaperChange, String str, Object obj, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            str = dataWallpaperChange.expire;
        }
        if ((i3 & 2) != 0) {
            obj = dataWallpaperChange.value;
        }
        return dataWallpaperChange.copy(str, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExpire() {
        return this.expire;
    }

    public final T component2() {
        return this.value;
    }

    public final DataWallpaperChange<T> copy(String expire, T value) {
        h.g(expire, "expire");
        return new DataWallpaperChange<>(expire, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataWallpaperChange)) {
            return false;
        }
        DataWallpaperChange dataWallpaperChange = (DataWallpaperChange) other;
        return h.b(this.expire, dataWallpaperChange.expire) && h.b(this.value, dataWallpaperChange.value);
    }

    public final String getExpire() {
        return this.expire;
    }

    public final T getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = this.expire.hashCode() * 31;
        T t3 = this.value;
        return iHashCode + (t3 == null ? 0 : t3.hashCode());
    }

    public String toString() {
        return "DataWallpaperChange(expire=" + this.expire + ", value=" + this.value + ")";
    }
}
