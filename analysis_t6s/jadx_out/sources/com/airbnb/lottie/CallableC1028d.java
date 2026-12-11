package com.airbnb.lottie;

import android.content.Context;
import com.facebook.cache.common.CacheErrorLogger$CacheErrorCategory;
import com.facebook.react.runtime.ReactHostImpl;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;

/* JADX INFO: renamed from: com.airbnb.lottie.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CallableC1028d implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14591b;
    public final /* synthetic */ Object c;

    public /* synthetic */ CallableC1028d(int i3, Object obj, Object obj2) {
        this.f14590a = i3;
        this.c = obj;
        this.f14591b = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f14590a) {
            case 0:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.c;
                String str = (String) this.f14591b;
                if (!lottieAnimationView.j) {
                    return n.b(lottieAnimationView.getContext(), str, null);
                }
                Context context = lottieAnimationView.getContext();
                HashMap map = n.f14625a;
                return n.b(context, str, "asset_" + str);
            case 1:
                return n.d((InputStream) this.c, (String) this.f14591b);
            case 2:
                return n.g(null, (ZipInputStream) this.c, (String) this.f14591b);
            case 3:
                com.facebook.imagepipeline.cache.d dVar = (com.facebook.imagepipeline.cache.d) this.c;
                p192p2.a key = (p192p2.a) this.f14591b;
                kotlin.jvm.internal.h.g(key, "$key");
                dVar.f20041g.d(key);
                com.facebook.cache.disk.h hVar = (com.facebook.cache.disk.h) dVar.f20036a;
                synchronized (hVar.f19908l) {
                    try {
                        ArrayList arrayListD = com.facebook.imagepipeline.nativecode.b.D(key);
                        for (int i3 = 0; i3 < arrayListD.size(); i3++) {
                            String str2 = (String) arrayListD.get(i3);
                            hVar.f19905g.remove(str2);
                            hVar.f19902d.remove(str2);
                        }
                    } catch (IOException e10) {
                        p192p2.c cVar = hVar.f19907i;
                        CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
                        e10.getMessage();
                        cVar.getClass();
                    }
                    break;
                }
                return null;
            default:
                return ReactHostImpl.reload$lambda$8((ReactHostImpl) this.c, (String) this.f14591b);
        }
    }
}
