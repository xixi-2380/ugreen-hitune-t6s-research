package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p071f2.n;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements a {
    public static final Bitmap.Config j = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f19372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f19373b;
    public final w2.c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f19374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f19375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19379i;

    public g(long j2) {
        k kVar = new k();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i3 = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i3 >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.f19374d = j2;
        this.f19372a = kVar;
        this.f19373b = setUnmodifiableSet;
        this.c = new w2.c(13);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.a
    public final void a(int i3) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            B.i(i3, "trimMemory, level=", "LruBitmapPool");
        }
        if (i3 >= 40 || i3 >= 20) {
            b();
        } else if (i3 >= 20 || i3 == 15) {
            h(this.f19374d / 2);
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.a
    public final void b() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        h(0L);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.a
    public final Bitmap c(int i3, int i10, Bitmap.Config config) {
        Bitmap bitmapG = g(i3, i10, config);
        if (bitmapG != null) {
            return bitmapG;
        }
        if (config == null) {
            config = j;
        }
        return Bitmap.createBitmap(i3, i10, config);
    }

    public final void d() {
        Log.v("LruBitmapPool", "Hits=" + this.f19376f + ", misses=" + this.f19377g + ", puts=" + this.f19378h + ", evictions=" + this.f19379i + ", currentSize=" + this.f19375e + ", maxSize=" + this.f19374d + "\nStrategy=" + this.f19372a);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.a
    public final synchronized void e(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable()) {
                this.f19372a.getClass();
                if (n.c(bitmap) <= this.f19374d && this.f19373b.contains(bitmap.getConfig())) {
                    this.f19372a.getClass();
                    int iC = n.c(bitmap);
                    this.f19372a.e(bitmap);
                    this.c.getClass();
                    this.f19378h++;
                    this.f19375e += (long) iC;
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        StringBuilder sb2 = new StringBuilder("Put bitmap in pool=");
                        this.f19372a.getClass();
                        sb2.append(k.c(n.c(bitmap), bitmap.getConfig()));
                        Log.v("LruBitmapPool", sb2.toString());
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        d();
                    }
                    h(this.f19374d);
                    return;
                }
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                StringBuilder sb3 = new StringBuilder("Reject bitmap from pool, bitmap: ");
                this.f19372a.getClass();
                sb3.append(k.c(n.c(bitmap), bitmap.getConfig()));
                sb3.append(", is mutable: ");
                sb3.append(bitmap.isMutable());
                sb3.append(", is allowed config: ");
                sb3.append(this.f19373b.contains(bitmap.getConfig()));
                Log.v("LruBitmapPool", sb3.toString());
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.a
    public final Bitmap f(int i3, int i10, Bitmap.Config config) {
        Bitmap bitmapG = g(i3, i10, config);
        if (bitmapG != null) {
            bitmapG.eraseColor(0);
            return bitmapG;
        }
        if (config == null) {
            config = j;
        }
        return Bitmap.createBitmap(i3, i10, config);
    }

    public final synchronized Bitmap g(int i3, int i10, Bitmap.Config config) {
        Bitmap bitmapB;
        try {
            if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
                throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
            }
            bitmapB = this.f19372a.b(i3, i10, config != null ? config : j);
            if (bitmapB == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    StringBuilder sb2 = new StringBuilder("Missing bitmap=");
                    this.f19372a.getClass();
                    sb2.append(k.c(n.d(config) * i3 * i10, config));
                    Log.d("LruBitmapPool", sb2.toString());
                }
                this.f19377g++;
            } else {
                this.f19376f++;
                long j2 = this.f19375e;
                this.f19372a.getClass();
                this.f19375e = j2 - ((long) n.c(bitmapB));
                this.c.getClass();
                bitmapB.setHasAlpha(true);
                bitmapB.setPremultiplied(true);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                StringBuilder sb3 = new StringBuilder("Get bitmap=");
                this.f19372a.getClass();
                sb3.append(k.c(n.d(config) * i3 * i10, config));
                Log.v("LruBitmapPool", sb3.toString());
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return bitmapB;
    }

    public final synchronized void h(long j2) {
        while (this.f19375e > j2) {
            try {
                k kVar = this.f19372a;
                Bitmap bitmap = (Bitmap) kVar.f19389b.J();
                if (bitmap != null) {
                    kVar.a(Integer.valueOf(n.c(bitmap)), bitmap);
                }
                if (bitmap == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        Log.w("LruBitmapPool", "Size mismatch, resetting");
                        d();
                    }
                    this.f19375e = 0L;
                    return;
                }
                this.c.getClass();
                long j3 = this.f19375e;
                this.f19372a.getClass();
                this.f19375e = j3 - ((long) n.c(bitmap));
                this.f19379i++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Evicting bitmap=");
                    this.f19372a.getClass();
                    sb2.append(k.c(n.c(bitmap), bitmap.getConfig()));
                    Log.d("LruBitmapPool", sb2.toString());
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    d();
                }
                bitmap.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
