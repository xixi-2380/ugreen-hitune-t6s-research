package com.facebook.imagepipeline.cache;

import android.net.Uri;
import android.os.SystemClock;
import com.facebook.common.time.RealtimeSinceBootClock;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements p192p2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T2.d f20025b;
    public final T2.e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final T2.b f20026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p192p2.a f20027e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f20028f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f20029g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f20030h;

    public a(String sourceString, T2.d dVar, T2.e rotationOptions, T2.b imageDecodeOptions, p192p2.a aVar, String str) {
        kotlin.jvm.internal.h.g(sourceString, "sourceString");
        kotlin.jvm.internal.h.g(rotationOptions, "rotationOptions");
        kotlin.jvm.internal.h.g(imageDecodeOptions, "imageDecodeOptions");
        this.f20024a = sourceString;
        this.f20025b = dVar;
        this.c = rotationOptions;
        this.f20026d = imageDecodeOptions;
        this.f20027e = aVar;
        this.f20028f = str;
        this.f20030h = ((((imageDecodeOptions.hashCode() + ((rotationOptions.hashCode() + (((sourceString.hashCode() * 31) + (dVar != null ? dVar.hashCode() : 0)) * 31)) * 31)) * 31) + (aVar != null ? aVar.hashCode() : 0)) * 31) + (str != null ? str.hashCode() : 0);
        RealtimeSinceBootClock.get().getClass();
        SystemClock.elapsedRealtime();
    }

    @Override // p192p2.a
    public final String a() {
        return this.f20024a;
    }

    @Override // p192p2.a
    public final boolean b(Uri uri) {
        kotlin.jvm.internal.h.g(uri, "uri");
        String string = uri.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return q.z0(this.f20024a, string, false);
    }

    @Override // p192p2.a
    public final boolean c() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!a.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type com.facebook.imagepipeline.cache.BitmapMemoryCacheKey");
        a aVar = (a) obj;
        return kotlin.jvm.internal.h.b(this.f20024a, aVar.f20024a) && kotlin.jvm.internal.h.b(this.f20025b, aVar.f20025b) && kotlin.jvm.internal.h.b(this.c, aVar.c) && kotlin.jvm.internal.h.b(this.f20026d, aVar.f20026d) && kotlin.jvm.internal.h.b(this.f20027e, aVar.f20027e) && kotlin.jvm.internal.h.b(this.f20028f, aVar.f20028f);
    }

    public final int hashCode() {
        return this.f20030h;
    }

    public final String toString() {
        return "BitmapMemoryCacheKey(sourceString=" + this.f20024a + ", resizeOptions=" + this.f20025b + ", rotationOptions=" + this.c + ", imageDecodeOptions=" + this.f20026d + ", postprocessorCacheKey=" + this.f20027e + ", postprocessorName=" + this.f20028f + ")";
    }
}
