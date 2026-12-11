package com.baidu.mapapi.map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface CustomMapStyleCallBack {
    boolean onCustomMapStyleLoadFailed(int i3, String str, String str2);

    boolean onCustomMapStyleLoadSuccess(boolean z10, String str);

    boolean onPreLoadLastCustomMapStyle(String str);
}
