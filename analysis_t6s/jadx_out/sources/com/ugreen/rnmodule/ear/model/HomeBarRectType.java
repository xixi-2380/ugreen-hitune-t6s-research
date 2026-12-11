package com.ugreen.rnmodule.ear.model;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/HomeBarRectType;", "", "x", "", "y", "width", "height", "<init>", "(IIII)V", "getX", "()I", "getY", "getWidth", "getHeight", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HomeBarRectType {
    private final int height;
    private final int width;
    private final int x;
    private final int y;

    public HomeBarRectType(int i3, int i10, int i11, int i12) {
        this.x = i3;
        this.y = i10;
        this.width = i11;
        this.height = i12;
    }

    public static /* synthetic */ HomeBarRectType copy$default(HomeBarRectType homeBarRectType, int i3, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i3 = homeBarRectType.x;
        }
        if ((i13 & 2) != 0) {
            i10 = homeBarRectType.y;
        }
        if ((i13 & 4) != 0) {
            i11 = homeBarRectType.width;
        }
        if ((i13 & 8) != 0) {
            i12 = homeBarRectType.height;
        }
        return homeBarRectType.copy(i3, i10, i11, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public final HomeBarRectType copy(int x, int y6, int width, int height) {
        return new HomeBarRectType(x, y6, width, height);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeBarRectType)) {
            return false;
        }
        HomeBarRectType homeBarRectType = (HomeBarRectType) other;
        return this.x == homeBarRectType.x && this.y == homeBarRectType.y && this.width == homeBarRectType.width && this.height == homeBarRectType.height;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public int hashCode() {
        return Integer.hashCode(this.height) + o.c(this.width, o.c(this.y, Integer.hashCode(this.x) * 31, 31), 31);
    }

    public String toString() {
        int i3 = this.x;
        int i10 = this.y;
        return o.q(d.l(i3, i10, "HomeBarRectType(x=", ", y=", ", width="), this.width, ", height=", this.height, ")");
    }
}
