package com.ugreen.rnmodule.ear.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/CaseSetWallpaperParams;", "", "wallpaper", "", "wallpaperID", "", "<init>", "(Ljava/lang/String;I)V", "getWallpaper", "()Ljava/lang/String;", "getWallpaperID", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CaseSetWallpaperParams {
    private final String wallpaper;
    private final int wallpaperID;

    public CaseSetWallpaperParams(String str, int i3) {
        this.wallpaper = str;
        this.wallpaperID = i3;
    }

    public static /* synthetic */ CaseSetWallpaperParams copy$default(CaseSetWallpaperParams caseSetWallpaperParams, String str, int i3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = caseSetWallpaperParams.wallpaper;
        }
        if ((i10 & 2) != 0) {
            i3 = caseSetWallpaperParams.wallpaperID;
        }
        return caseSetWallpaperParams.copy(str, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWallpaper() {
        return this.wallpaper;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWallpaperID() {
        return this.wallpaperID;
    }

    public final CaseSetWallpaperParams copy(String wallpaper, int wallpaperID) {
        return new CaseSetWallpaperParams(wallpaper, wallpaperID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CaseSetWallpaperParams)) {
            return false;
        }
        CaseSetWallpaperParams caseSetWallpaperParams = (CaseSetWallpaperParams) other;
        return h.b(this.wallpaper, caseSetWallpaperParams.wallpaper) && this.wallpaperID == caseSetWallpaperParams.wallpaperID;
    }

    public final String getWallpaper() {
        return this.wallpaper;
    }

    public final int getWallpaperID() {
        return this.wallpaperID;
    }

    public int hashCode() {
        String str = this.wallpaper;
        return Integer.hashCode(this.wallpaperID) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public String toString() {
        return "CaseSetWallpaperParams(wallpaper=" + this.wallpaper + ", wallpaperID=" + this.wallpaperID + ")";
    }

    public /* synthetic */ CaseSetWallpaperParams(String str, int i3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, i3);
    }
}
