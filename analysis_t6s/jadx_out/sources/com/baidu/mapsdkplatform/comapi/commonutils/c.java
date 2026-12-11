package com.baidu.mapsdkplatform.comapi.commonutils;

import com.baidu.platform.comjni.engine.NAEngine;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ b.EnumC0099b f18111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f18112b;
    final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ b f18113d;

    public c(b bVar, b.EnumC0099b enumC0099b, String str, String str2) {
        this.f18113d = bVar;
        this.f18111a = enumC0099b;
        this.f18112b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        NAEngine.a(this.f18111a.ordinal(), this.f18112b, this.c);
    }
}
