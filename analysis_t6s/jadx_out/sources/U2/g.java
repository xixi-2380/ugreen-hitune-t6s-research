package U2;

import android.net.Uri;
import android.os.StrictMode;
import com.bumptech.glide.load.resource.bitmap.y;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.producers.B;
import com.facebook.imagepipeline.producers.Q;
import com.facebook.imagepipeline.producers.U;
import com.facebook.imagepipeline.producers.a0;
import com.facebook.imagepipeline.request.ImageRequest$CacheChoice;
import com.facebook.imagepipeline.request.ImageRequest$RequestLevel;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public static final CancellationException k = new CancellationException("Prefetching is not enabled");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f5095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p242t2.f f5096b;
    public final p242t2.f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p002a3.c f5097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p002a3.b f5098e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.facebook.imagepipeline.cache.j f5099f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.facebook.imagepipeline.cache.j f5100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.facebook.imagepipeline.cache.g f5101h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicLong f5102i;
    public final i j;

    static {
        new CancellationException("ImageRequest is null");
        new CancellationException("Modified URL is null");
    }

    public g(n producerSequenceFactory, Set requestListeners, Set requestListener2s, p242t2.f isPrefetchEnabledSupplier, y bitmapMemoryCache, y encodedMemoryCache, p242t2.f diskCachesStoreSupplier, com.facebook.imagepipeline.cache.g cacheKeyFactory, Q threadHandoffProducerQueue, com.facebook.datasource.e suppressBitmapPrefetchingSupplier, i config) {
        kotlin.jvm.internal.h.g(producerSequenceFactory, "producerSequenceFactory");
        kotlin.jvm.internal.h.g(requestListeners, "requestListeners");
        kotlin.jvm.internal.h.g(requestListener2s, "requestListener2s");
        kotlin.jvm.internal.h.g(isPrefetchEnabledSupplier, "isPrefetchEnabledSupplier");
        kotlin.jvm.internal.h.g(bitmapMemoryCache, "bitmapMemoryCache");
        kotlin.jvm.internal.h.g(encodedMemoryCache, "encodedMemoryCache");
        kotlin.jvm.internal.h.g(diskCachesStoreSupplier, "diskCachesStoreSupplier");
        kotlin.jvm.internal.h.g(cacheKeyFactory, "cacheKeyFactory");
        kotlin.jvm.internal.h.g(threadHandoffProducerQueue, "threadHandoffProducerQueue");
        kotlin.jvm.internal.h.g(suppressBitmapPrefetchingSupplier, "suppressBitmapPrefetchingSupplier");
        kotlin.jvm.internal.h.g(config, "config");
        this.f5095a = producerSequenceFactory;
        this.f5096b = isPrefetchEnabledSupplier;
        this.c = diskCachesStoreSupplier;
        this.f5097d = new p002a3.c(requestListeners);
        this.f5098e = new p002a3.b(requestListener2s);
        this.f5102i = new AtomicLong();
        this.f5099f = bitmapMemoryCache;
        this.f5100g = encodedMemoryCache;
        this.f5101h = cacheKeyFactory;
        this.j = config;
    }

    public final com.facebook.datasource.b a(com.facebook.imagepipeline.request.b bVar, Object obj, ImageRequest$RequestLevel imageRequest$RequestLevel, p002a3.e eVar, String str) {
        if (bVar == null) {
            return com.bumptech.glide.d.M(new NullPointerException());
        }
        try {
            n nVar = this.f5095a;
            nVar.getClass();
            p058e3.a.s();
            U uA = nVar.a(bVar);
            if (bVar.getPostprocessor() != null) {
                uA = nVar.c(uA);
            }
            U u3 = uA;
            if (imageRequest$RequestLevel == null) {
                imageRequest$RequestLevel = ImageRequest$RequestLevel.FULL_FETCH;
            }
            return e(u3, bVar, imageRequest$RequestLevel, obj, eVar, str);
        } catch (Exception e10) {
            return com.bumptech.glide.d.M(e10);
        }
    }

    public final p002a3.c b(com.facebook.imagepipeline.request.b bVar, p002a3.e eVar) {
        if (bVar == null) {
            throw new IllegalStateException("Required value was null.");
        }
        p002a3.c cVar = this.f5097d;
        if (eVar == null) {
            return bVar.getRequestListener() == null ? cVar : new p002a3.c(cVar, bVar.getRequestListener());
        }
        return bVar.getRequestListener() == null ? new p002a3.c(cVar, eVar) : new p002a3.c(cVar, eVar, bVar.getRequestListener());
    }

    public final boolean c(Uri uri, ImageRequest$CacheChoice imageRequest$CacheChoice) {
        boolean zB;
        com.facebook.imagepipeline.request.c cVarD = com.facebook.imagepipeline.request.c.d(uri);
        cVarD.f20223g = imageRequest$CacheChoice;
        com.facebook.imagepipeline.request.b bVarA = cVarD.a();
        Object obj = this.c.get();
        kotlin.jvm.internal.h.f(obj, "get(...)");
        d dVar = (d) obj;
        this.f5101h.getClass();
        p192p2.e eVar = new p192p2.e(bVarA.getSourceUri().toString());
        ImageRequest$CacheChoice cacheChoice = bVarA.getCacheChoice();
        kotlin.jvm.internal.h.f(cacheChoice, "getCacheChoice(...)");
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            int i3 = f.f5094a[cacheChoice.ordinal()];
            if (i3 == 1) {
                zB = dVar.b().b(eVar);
            } else if (i3 == 2) {
                zB = dVar.c().b(eVar);
            } else {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                zB = d(bVarA);
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return zB;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean d(com.facebook.imagepipeline.request.b bVar) {
        Object obj = this.c.get();
        kotlin.jvm.internal.h.f(obj, "get(...)");
        d dVar = (d) obj;
        p192p2.e eVarI = this.f5101h.i(bVar, null);
        String diskCacheId = bVar.getDiskCacheId();
        if (diskCacheId != null) {
            com.facebook.imagepipeline.cache.d dVar2 = (com.facebook.imagepipeline.cache.d) dVar.a().get(diskCacheId);
            if (dVar2 != null) {
                return dVar2.b(eVarI);
            }
            return false;
        }
        Iterator it = dVar.a().entrySet().iterator();
        while (it.hasNext()) {
            if (((com.facebook.imagepipeline.cache.d) ((Map.Entry) it.next()).getValue()).b(eVarI)) {
                return true;
            }
        }
        return false;
    }

    public final com.facebook.datasource.b e(U u3, com.facebook.imagepipeline.request.b bVar, ImageRequest$RequestLevel imageRequest$RequestLevel, Object obj, p002a3.e eVar, String str) {
        p058e3.a.s();
        B b10 = new B(b(bVar, eVar), this.f5098e);
        try {
            ImageRequest$RequestLevel max = ImageRequest$RequestLevel.getMax(bVar.getLowestPermittedRequestLevel(), imageRequest$RequestLevel);
            kotlin.jvm.internal.h.f(max, "getMax(...)");
            a0 a0Var = new a0(bVar, String.valueOf(this.f5102i.getAndIncrement()), str, b10, obj, max, false, bVar.getProgressiveRenderingEnabled() || !B2.b.c(bVar.getSourceUri()), bVar.getPriority(), this.j);
            p058e3.a.s();
            V2.b bVar2 = new V2.b(u3, a0Var, b10, 0);
            p058e3.a.s();
            return bVar2;
        } catch (Exception e10) {
            return com.bumptech.glide.d.M(e10);
        }
    }

    public final com.facebook.datasource.b f(U u3, com.facebook.imagepipeline.request.b bVar, ImageRequest$RequestLevel imageRequest$RequestLevel, Object obj, Priority priority) {
        B b10 = new B(b(bVar, null), this.f5098e);
        Uri sourceUri = bVar.getSourceUri();
        kotlin.jvm.internal.h.f(sourceUri, "getSourceUri(...)");
        if (!sourceUri.equals(sourceUri)) {
            com.facebook.imagepipeline.request.c cVarB = com.facebook.imagepipeline.request.c.b(bVar);
            cVarB.f20218a = sourceUri;
            bVar = cVarB.a();
        }
        com.facebook.imagepipeline.request.b bVar2 = bVar;
        try {
            ImageRequest$RequestLevel max = ImageRequest$RequestLevel.getMax(bVar2.getLowestPermittedRequestLevel(), imageRequest$RequestLevel);
            kotlin.jvm.internal.h.f(max, "getMax(...)");
            String strValueOf = String.valueOf(this.f5102i.getAndIncrement());
            i iVar = this.j;
            E4.c cVar = iVar.f5128u;
            return new V2.b(u3, new a0(bVar2, strValueOf, null, b10, obj, max, true, false, priority, iVar), b10, 1);
        } catch (Exception e10) {
            return com.bumptech.glide.d.M(e10);
        }
    }
}
