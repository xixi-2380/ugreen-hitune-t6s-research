package com.baidu.mapsdkplatform.comapi;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class c implements FilenameFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f18077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ NativeLoader f18078b;

    public c(NativeLoader nativeLoader, String str) {
        this.f18078b = nativeLoader;
        this.f18077a = str;
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return (str == null || !str.contains("libBaiduMapSDK_") || str.contains(this.f18077a)) ? false : true;
    }
}
