package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.os.CancellationSignal;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import com.luck.picture.lib.config.PictureMimeType;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class O implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f20112b;
    public final ContentResolver c;

    public /* synthetic */ O(Executor executor, ContentResolver contentResolver, int i3) {
        this.f20111a = i3;
        this.f20112b = executor;
        this.c = contentResolver;
    }

    @Override // com.facebook.imagepipeline.producers.U
    public final void b(InterfaceC1088l interfaceC1088l, V v3) {
        switch (this.f20111a) {
            case 0:
                C1081e c1081e = (C1081e) v3;
                W w = c1081e.c;
                com.facebook.imagepipeline.request.b bVar = c1081e.f20151a;
                c1081e.j(TmpStorage.FLAG_LOCAL, "thumbnail_bitmap");
                N n6 = new N(this, interfaceC1088l, w, v3, w, v3, bVar, new CancellationSignal());
                c1081e.a(new C1093q(n6, 4));
                this.f20112b.execute(n6);
                break;
            default:
                C1081e c1081e2 = (C1081e) v3;
                W w3 = c1081e2.c;
                com.facebook.imagepipeline.request.b bVar2 = c1081e2.f20151a;
                c1081e2.j(TmpStorage.FLAG_LOCAL, PictureMimeType.MIME_TYPE_PREFIX_VIDEO);
                L l3 = new L(this, interfaceC1088l, w3, v3, w3, v3, bVar2);
                c1081e2.a(new C1093q(l3, 5));
                this.f20112b.execute(l3);
                break;
        }
    }
}
