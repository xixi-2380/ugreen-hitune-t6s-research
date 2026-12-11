package com.ugreen.common.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0001HÆ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0002\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/ugreen/common/model/ToWebBeanImage;", "", "wallpaperInfo", "<init>", "(Ljava/lang/Object;)V", "component1", "()Ljava/lang/Object;", "copy", "(Ljava/lang/Object;)Lcom/ugreen/common/model/ToWebBeanImage;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "getWallpaperInfo", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ToWebBeanImage {

    @SerializedName("wallpaperInfo")
    private final Object wallpaperInfo;

    public ToWebBeanImage(Object wallpaperInfo) {
        h.g(wallpaperInfo, "wallpaperInfo");
        this.wallpaperInfo = wallpaperInfo;
    }

    public static /* synthetic */ ToWebBeanImage copy$default(ToWebBeanImage toWebBeanImage, Object obj, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            obj = toWebBeanImage.wallpaperInfo;
        }
        return toWebBeanImage.copy(obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Object getWallpaperInfo() {
        return this.wallpaperInfo;
    }

    public final ToWebBeanImage copy(Object wallpaperInfo) {
        h.g(wallpaperInfo, "wallpaperInfo");
        return new ToWebBeanImage(wallpaperInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ToWebBeanImage) && h.b(this.wallpaperInfo, ((ToWebBeanImage) other).wallpaperInfo);
    }

    public final Object getWallpaperInfo() {
        return this.wallpaperInfo;
    }

    public int hashCode() {
        return this.wallpaperInfo.hashCode();
    }

    public String toString() {
        return "ToWebBeanImage(wallpaperInfo=" + this.wallpaperInfo + ")";
    }
}
