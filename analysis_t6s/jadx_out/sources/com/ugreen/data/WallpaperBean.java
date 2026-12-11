package com.ugreen.data;

import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ&\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/ugreen/data/WallpaperBean;", "", "img", "", "wallpaperId", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getImg", "()Ljava/lang/String;", "setImg", "(Ljava/lang/String;)V", "getWallpaperId", "()Ljava/lang/Integer;", "setWallpaperId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/ugreen/data/WallpaperBean;", "equals", "", "other", "hashCode", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WallpaperBean {
    private String img;
    private Integer wallpaperId;

    public WallpaperBean(String str, Integer num) {
        this.img = str;
        this.wallpaperId = num;
    }

    public static /* synthetic */ WallpaperBean copy$default(WallpaperBean wallpaperBean, String str, Integer num, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = wallpaperBean.img;
        }
        if ((i3 & 2) != 0) {
            num = wallpaperBean.wallpaperId;
        }
        return wallpaperBean.copy(str, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImg() {
        return this.img;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getWallpaperId() {
        return this.wallpaperId;
    }

    public final WallpaperBean copy(String img, Integer wallpaperId) {
        return new WallpaperBean(img, wallpaperId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WallpaperBean)) {
            return false;
        }
        WallpaperBean wallpaperBean = (WallpaperBean) other;
        return h.b(this.img, wallpaperBean.img) && h.b(this.wallpaperId, wallpaperBean.wallpaperId);
    }

    public final String getImg() {
        return this.img;
    }

    public final Integer getWallpaperId() {
        return this.wallpaperId;
    }

    public int hashCode() {
        String str = this.img;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.wallpaperId;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final void setImg(String str) {
        this.img = str;
    }

    public final void setWallpaperId(Integer num) {
        this.wallpaperId = num;
    }

    public String toString() {
        return "WallpaperBean(img=" + this.img + ", wallpaperId=" + this.wallpaperId + ")";
    }
}
