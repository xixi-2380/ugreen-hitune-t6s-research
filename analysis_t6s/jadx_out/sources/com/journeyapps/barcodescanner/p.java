package com.journeyapps.barcodescanner;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class p extends l {
    public boolean c;

    @Override // com.journeyapps.barcodescanner.l
    public final com.google.zxing.a b(com.google.zxing.d dVar) {
        if (this.c) {
            this.c = false;
            return new com.google.zxing.a(new p208q5.d(new com.google.zxing.b(dVar)));
        }
        this.c = true;
        return new com.google.zxing.a(new p208q5.d(dVar));
    }
}
