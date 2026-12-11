package com.baidu.lbsapi.auth;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f16008a;

    public h(g gVar) {
        this.f16008a = gVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        g gVar = this.f16008a;
        gVar.a((List<HashMap<String, String>>) gVar.f16007b);
    }
}
