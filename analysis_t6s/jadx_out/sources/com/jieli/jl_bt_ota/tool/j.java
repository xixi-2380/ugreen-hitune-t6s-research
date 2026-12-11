package com.jieli.jl_bt_ota.tool;

import com.jieli.jl_bt_ota.model.DataInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataHandlerModify f22895b;
    public final /* synthetic */ DataInfo c;

    public /* synthetic */ j(DataHandlerModify dataHandlerModify, DataInfo dataInfo, int i3) {
        this.f22894a = i3;
        this.f22895b = dataHandlerModify;
        this.c = dataInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22894a) {
            case 0:
                this.f22895b.a(this.c);
                break;
            default:
                this.f22895b.b(this.c);
                break;
        }
    }
}
