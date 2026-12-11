package com.jieli.jl_rcsp.tool.datahandles;

import com.jieli.jl_rcsp.model.DataInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataHandlerModify f23421b;
    public final /* synthetic */ DataInfo c;

    public /* synthetic */ b(DataHandlerModify dataHandlerModify, DataInfo dataInfo, int i3) {
        this.f23420a = i3;
        this.f23421b = dataHandlerModify;
        this.c = dataInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23420a) {
            case 0:
                this.f23421b.b(this.c);
                break;
            default:
                this.f23421b.a(this.c);
                break;
        }
    }
}
