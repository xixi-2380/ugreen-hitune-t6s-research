package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: renamed from: com.bumptech.glide.load.resource.bitmap.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1042d implements com.bumptech.glide.load.engine.A, com.bumptech.glide.load.engine.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19522a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19523b;
    public final Object c;

    public C1042d(Bitmap bitmap, com.bumptech.glide.load.engine.bitmap_recycle.a aVar) {
        p071f2.f.c(bitmap, "Bitmap must not be null");
        this.f19523b = bitmap;
        p071f2.f.c(aVar, "BitmapPool must not be null");
        this.c = aVar;
    }

    public static C1042d b(Bitmap bitmap, com.bumptech.glide.load.engine.bitmap_recycle.a aVar) {
        if (bitmap == null) {
            return null;
        }
        return new C1042d(bitmap, aVar);
    }

    @Override // com.bumptech.glide.load.engine.A
    public final int a() {
        switch (this.f19522a) {
            case 0:
                return p071f2.n.c((Bitmap) this.f19523b);
            default:
                return ((com.bumptech.glide.load.engine.A) this.c).a();
        }
    }

    @Override // com.bumptech.glide.load.engine.A
    public final Class c() {
        switch (this.f19522a) {
            case 0:
                return Bitmap.class;
            default:
                return BitmapDrawable.class;
        }
    }

    @Override // com.bumptech.glide.load.engine.A
    public final Object get() {
        switch (this.f19522a) {
            case 0:
                return (Bitmap) this.f19523b;
            default:
                return new BitmapDrawable((Resources) this.f19523b, (Bitmap) ((com.bumptech.glide.load.engine.A) this.c).get());
        }
    }

    @Override // com.bumptech.glide.load.engine.x
    public final void initialize() {
        switch (this.f19522a) {
            case 0:
                ((Bitmap) this.f19523b).prepareToDraw();
                break;
            default:
                com.bumptech.glide.load.engine.A a2 = (com.bumptech.glide.load.engine.A) this.c;
                if (a2 instanceof com.bumptech.glide.load.engine.x) {
                    ((com.bumptech.glide.load.engine.x) a2).initialize();
                }
                break;
        }
    }

    @Override // com.bumptech.glide.load.engine.A
    public final void recycle() {
        switch (this.f19522a) {
            case 0:
                ((com.bumptech.glide.load.engine.bitmap_recycle.a) this.c).e((Bitmap) this.f19523b);
                break;
            default:
                ((com.bumptech.glide.load.engine.A) this.c).recycle();
                break;
        }
    }

    public C1042d(Resources resources, com.bumptech.glide.load.engine.A a2) {
        p071f2.f.c(resources, "Argument must not be null");
        this.f19523b = resources;
        p071f2.f.c(a2, "Argument must not be null");
        this.c = a2;
    }
}
