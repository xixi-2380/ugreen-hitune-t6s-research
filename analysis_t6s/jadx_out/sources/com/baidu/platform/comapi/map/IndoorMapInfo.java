package com.baidu.platform.comapi.map;

import android.text.TextUtils;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class IndoorMapInfo implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f18627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f18628b;
    private String[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f18629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f18630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f18631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f18632g;

    public IndoorMapInfo(String str, String str2) {
        this.f18627a = str;
        this.f18628b = str2;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof IndoorMapInfo)) {
            return false;
        }
        IndoorMapInfo indoorMapInfo = (IndoorMapInfo) obj;
        if (TextUtils.equals(this.f18627a, indoorMapInfo.f18627a) && TextUtils.equals(this.f18628b, indoorMapInfo.f18628b) && Arrays.equals(this.c, indoorMapInfo.c)) {
            return Arrays.equals(this.f18629d, indoorMapInfo.f18629d);
        }
        return false;
    }

    public String getBuildingId() {
        return this.f18627a;
    }

    public final int[] getFloorAttribute() {
        return this.f18629d;
    }

    public String getFloorId() {
        return this.f18628b;
    }

    public final String[] getFloorList() {
        return this.c;
    }

    public String getIdrSearch() {
        return this.f18632g;
    }

    public int getIdrguide() {
        return this.f18631f;
    }

    public int getIndoorType() {
        return this.f18630e;
    }

    public String toString() {
        return "IndoorMapInfo:building_id:" + this.f18627a + ";floor_id:" + this.f18628b + ";indoor_type:" + this.f18630e + ";floor_list:" + Arrays.toString(this.c) + ";floor_attribute:" + Arrays.toString(this.f18629d);
    }

    public IndoorMapInfo(String str, String str2, String[] strArr, int[] iArr, int i3) {
        this(str, str2, strArr, iArr, i3, 0, "");
    }

    public IndoorMapInfo(String str, String str2, String[] strArr, int[] iArr, int i3, int i10) {
        this(str, str2, strArr, iArr, i3, i10, "");
    }

    public IndoorMapInfo(String str, String str2, String[] strArr, int[] iArr, int i3, int i10, String str3) {
        this.f18627a = str;
        this.f18628b = str2;
        this.f18630e = i3;
        this.f18631f = i10;
        if (strArr != null) {
            String[] strArr2 = (String[]) Array.newInstance((Class<?>) String.class, strArr.length);
            this.c = strArr2;
            System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        }
        if (iArr != null) {
            int[] iArr2 = new int[iArr.length];
            this.f18629d = iArr2;
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        }
        this.f18632g = str3;
    }
}
