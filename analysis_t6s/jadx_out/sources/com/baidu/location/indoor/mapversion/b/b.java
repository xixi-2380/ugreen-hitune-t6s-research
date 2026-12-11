package com.baidu.location.indoor.mapversion.b;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: classes.dex */
class b implements FilenameFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f17059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ a f17060b;

    public b(a aVar, String str) {
        this.f17060b = aVar;
        this.f17059a = str;
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f17060b.d(this.f17059a));
        sb2.append("_");
        return str.startsWith(sb2.toString());
    }
}
