package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class K implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f20099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X1.b f20100b;
    public final ContentResolver c;

    public K(Executor executor, X1.b bVar, ContentResolver contentResolver) {
        this.f20099a = executor;
        this.f20100b = bVar;
        this.c = contentResolver;
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public final boolean a(T2.d dVar) {
        return com.ugreen.unisdk.h6magic.custom.ota.a.O(512, 512, dVar);
    }

    @Override // com.facebook.imagepipeline.producers.U
    public final void b(InterfaceC1088l interfaceC1088l, V v3) {
        C1081e c1081e = (C1081e) v3;
        W w = c1081e.c;
        com.facebook.imagepipeline.request.b bVar = c1081e.f20151a;
        c1081e.j(TmpStorage.FLAG_LOCAL, "exif");
        J j = new J(this, interfaceC1088l, w, v3, bVar);
        c1081e.a(new C1093q(j, 2));
        this.f20099a.execute(j);
    }
}
