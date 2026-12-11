package U2;

import androidx.compose.ui.node.U;
import b3.s;
import kotlin.LazyThreadSafetyMode;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements p242t2.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f5088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U f5089b;
    public final a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.facebook.imagepipeline.cache.m f5090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.facebook.cache.disk.e f5091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.facebook.cache.disk.e f5092f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f5093g;

    public e(s sVar, i iVar) {
        U poolFactory = iVar.f5121n;
        a executorSupplier = iVar.f5117h;
        com.facebook.imagepipeline.cache.m imageCacheStatsTracker = iVar.f5118i;
        com.facebook.cache.disk.e mainDiskCacheConfig = iVar.k;
        com.facebook.cache.disk.e smallImageDiskCacheConfig = iVar.f5127t;
        kotlin.jvm.internal.h.g(poolFactory, "poolFactory");
        kotlin.jvm.internal.h.g(executorSupplier, "executorSupplier");
        kotlin.jvm.internal.h.g(imageCacheStatsTracker, "imageCacheStatsTracker");
        kotlin.jvm.internal.h.g(mainDiskCacheConfig, "mainDiskCacheConfig");
        kotlin.jvm.internal.h.g(smallImageDiskCacheConfig, "smallImageDiskCacheConfig");
        this.f5088a = sVar;
        this.f5089b = poolFactory;
        this.c = executorSupplier;
        this.f5090d = imageCacheStatsTracker;
        this.f5091e = mainDiskCacheConfig;
        this.f5092f = smallImageDiskCacheConfig;
        this.f5093g = kotlin.d.c(LazyThreadSafetyMode.SYNCHRONIZED, new b(this, 0));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p242t2.f
    public final Object get() {
        return (d) this.f5093g.getValue();
    }
}
