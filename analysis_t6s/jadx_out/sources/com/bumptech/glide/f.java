package com.bumptech.glide;

import Z1.p;
import android.content.Context;
import android.content.ContextWrapper;
import com.bumptech.glide.load.engine.m;
import com.bumptech.glide.load.engine.n;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends ContextWrapper {
    public static final a k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.f f19273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f19274b;
    public final p192p2.d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.facebook.imagepipeline.cache.g f19275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f19276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.collection.f f19277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f19278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final G1.d f19279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f19280i;
    public com.bumptech.glide.request.f j;

    static {
        a aVar = new a();
        aVar.f19251a = d2.b.f29998a;
        k = aVar;
    }

    public f(Context context, com.bumptech.glide.load.engine.bitmap_recycle.f fVar, p pVar, p192p2.d dVar, com.facebook.imagepipeline.cache.g gVar, androidx.collection.f fVar2, List list, n nVar, G1.d dVar2) {
        super(context.getApplicationContext());
        this.f19273a = fVar;
        this.c = dVar;
        this.f19275d = gVar;
        this.f19276e = list;
        this.f19277f = fVar2;
        this.f19278g = nVar;
        this.f19279h = dVar2;
        this.f19280i = 4;
        this.f19274b = new m(pVar);
    }

    public final g a() {
        return (g) this.f19274b.get();
    }
}
