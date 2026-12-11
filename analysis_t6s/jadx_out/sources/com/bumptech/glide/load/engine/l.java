package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f19448b = new l(0);
    public static final l c = new l(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f19449d = new l(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f19450e = new l(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19451a;

    public /* synthetic */ l(int i3) {
        this.f19451a = i3;
    }

    public final boolean a(DataSource dataSource) {
        switch (this.f19451a) {
            case 0:
                return false;
            case 1:
                return (dataSource == DataSource.DATA_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
            case 2:
                return false;
            default:
                return dataSource == DataSource.REMOTE;
        }
    }
}
