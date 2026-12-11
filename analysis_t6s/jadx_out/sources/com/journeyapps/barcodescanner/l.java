package com.journeyapps.barcodescanner;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class l implements com.google.zxing.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.zxing.c f23667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f23668b = new ArrayList();

    public l(com.google.zxing.c cVar) {
        this.f23667a = cVar;
    }

    @Override // com.google.zxing.h
    public final void a(com.google.zxing.g gVar) {
        this.f23668b.add(gVar);
    }

    public com.google.zxing.a b(com.google.zxing.d dVar) {
        return new com.google.zxing.a(new p208q5.d(dVar));
    }
}
