package U2;

import androidx.compose.ui.node.U;
import com.facebook.common.internal.ImmutableMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.E;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5084b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f5085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f5086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f5087f;

    public d(final e eVar) {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.f5083a = kotlin.d.c(lazyThreadSafetyMode, new b(eVar, 1));
        final int i3 = 0;
        this.f5084b = kotlin.d.c(lazyThreadSafetyMode, new p051dc.a(this) { // from class: U2.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d f5082b;

            {
                this.f5082b = this;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kotlin.Lazy] */
            /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, kotlin.Lazy] */
            /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object, kotlin.Lazy] */
            @Override // p051dc.a
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        com.facebook.cache.disk.j jVar = (com.facebook.cache.disk.j) this.f5082b.f5083a.getValue();
                        e eVar2 = eVar;
                        U u3 = eVar2.f5089b;
                        X1.b bVarF = u3.f(0);
                        kotlin.jvm.internal.h.f(bVarF, "getPooledByteBufferFactory(...)");
                        A.n nVarG = u3.g();
                        kotlin.jvm.internal.h.f(nVarG, "getPooledByteStreams(...)");
                        a aVar = eVar2.c;
                        ExecutorService executorService = (ExecutorService) aVar.f5075b;
                        kotlin.jvm.internal.h.f(executorService, "forLocalStorageRead(...)");
                        ExecutorService executorService2 = (ExecutorService) aVar.f5075b;
                        kotlin.jvm.internal.h.f(executorService2, "forLocalStorageWrite(...)");
                        return new com.facebook.imagepipeline.cache.d(jVar, bVarF, nVarG, executorService, executorService2, eVar2.f5090d);
                    case 1:
                        com.facebook.cache.disk.j jVar2 = (com.facebook.cache.disk.j) this.f5082b.c.getValue();
                        e eVar3 = eVar;
                        U u5 = eVar3.f5089b;
                        X1.b bVarF2 = u5.f(0);
                        kotlin.jvm.internal.h.f(bVarF2, "getPooledByteBufferFactory(...)");
                        A.n nVarG2 = u5.g();
                        kotlin.jvm.internal.h.f(nVarG2, "getPooledByteStreams(...)");
                        a aVar2 = eVar3.c;
                        ExecutorService executorService3 = (ExecutorService) aVar2.f5075b;
                        kotlin.jvm.internal.h.f(executorService3, "forLocalStorageRead(...)");
                        ExecutorService executorService4 = (ExecutorService) aVar2.f5075b;
                        kotlin.jvm.internal.h.f(executorService4, "forLocalStorageWrite(...)");
                        return new com.facebook.imagepipeline.cache.d(jVar2, bVarF2, nVarG2, executorService3, executorService4, eVar3.f5090d);
                    default:
                        e eVar4 = eVar;
                        a aVar3 = eVar4.c;
                        U u9 = eVar4.f5089b;
                        Map map = (Map) this.f5082b.f5086e.getValue();
                        LinkedHashMap linkedHashMap = new LinkedHashMap(E.M(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            com.facebook.cache.disk.j jVar3 = (com.facebook.cache.disk.j) entry.getValue();
                            X1.b bVarF3 = u9.f(0);
                            kotlin.jvm.internal.h.f(bVarF3, "getPooledByteBufferFactory(...)");
                            A.n nVarG3 = u9.g();
                            kotlin.jvm.internal.h.f(nVarG3, "getPooledByteStreams(...)");
                            ExecutorService executorService5 = (ExecutorService) aVar3.f5075b;
                            kotlin.jvm.internal.h.f(executorService5, "forLocalStorageRead(...)");
                            ExecutorService executorService6 = (ExecutorService) aVar3.f5075b;
                            kotlin.jvm.internal.h.f(executorService6, "forLocalStorageWrite(...)");
                            linkedHashMap.put(key, new com.facebook.imagepipeline.cache.d(jVar3, bVarF3, nVarG3, executorService5, executorService6, eVar4.f5090d));
                        }
                        return ImmutableMap.copyOf((Map) linkedHashMap);
                }
            }
        });
        this.c = kotlin.d.c(lazyThreadSafetyMode, new b(eVar, 2));
        final int i10 = 1;
        this.f5085d = kotlin.d.c(lazyThreadSafetyMode, new p051dc.a(this) { // from class: U2.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d f5082b;

            {
                this.f5082b = this;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kotlin.Lazy] */
            /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, kotlin.Lazy] */
            /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object, kotlin.Lazy] */
            @Override // p051dc.a
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        com.facebook.cache.disk.j jVar = (com.facebook.cache.disk.j) this.f5082b.f5083a.getValue();
                        e eVar2 = eVar;
                        U u3 = eVar2.f5089b;
                        X1.b bVarF = u3.f(0);
                        kotlin.jvm.internal.h.f(bVarF, "getPooledByteBufferFactory(...)");
                        A.n nVarG = u3.g();
                        kotlin.jvm.internal.h.f(nVarG, "getPooledByteStreams(...)");
                        a aVar = eVar2.c;
                        ExecutorService executorService = (ExecutorService) aVar.f5075b;
                        kotlin.jvm.internal.h.f(executorService, "forLocalStorageRead(...)");
                        ExecutorService executorService2 = (ExecutorService) aVar.f5075b;
                        kotlin.jvm.internal.h.f(executorService2, "forLocalStorageWrite(...)");
                        return new com.facebook.imagepipeline.cache.d(jVar, bVarF, nVarG, executorService, executorService2, eVar2.f5090d);
                    case 1:
                        com.facebook.cache.disk.j jVar2 = (com.facebook.cache.disk.j) this.f5082b.c.getValue();
                        e eVar3 = eVar;
                        U u5 = eVar3.f5089b;
                        X1.b bVarF2 = u5.f(0);
                        kotlin.jvm.internal.h.f(bVarF2, "getPooledByteBufferFactory(...)");
                        A.n nVarG2 = u5.g();
                        kotlin.jvm.internal.h.f(nVarG2, "getPooledByteStreams(...)");
                        a aVar2 = eVar3.c;
                        ExecutorService executorService3 = (ExecutorService) aVar2.f5075b;
                        kotlin.jvm.internal.h.f(executorService3, "forLocalStorageRead(...)");
                        ExecutorService executorService4 = (ExecutorService) aVar2.f5075b;
                        kotlin.jvm.internal.h.f(executorService4, "forLocalStorageWrite(...)");
                        return new com.facebook.imagepipeline.cache.d(jVar2, bVarF2, nVarG2, executorService3, executorService4, eVar3.f5090d);
                    default:
                        e eVar4 = eVar;
                        a aVar3 = eVar4.c;
                        U u9 = eVar4.f5089b;
                        Map map = (Map) this.f5082b.f5086e.getValue();
                        LinkedHashMap linkedHashMap = new LinkedHashMap(E.M(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            com.facebook.cache.disk.j jVar3 = (com.facebook.cache.disk.j) entry.getValue();
                            X1.b bVarF3 = u9.f(0);
                            kotlin.jvm.internal.h.f(bVarF3, "getPooledByteBufferFactory(...)");
                            A.n nVarG3 = u9.g();
                            kotlin.jvm.internal.h.f(nVarG3, "getPooledByteStreams(...)");
                            ExecutorService executorService5 = (ExecutorService) aVar3.f5075b;
                            kotlin.jvm.internal.h.f(executorService5, "forLocalStorageRead(...)");
                            ExecutorService executorService6 = (ExecutorService) aVar3.f5075b;
                            kotlin.jvm.internal.h.f(executorService6, "forLocalStorageWrite(...)");
                            linkedHashMap.put(key, new com.facebook.imagepipeline.cache.d(jVar3, bVarF3, nVarG3, executorService5, executorService6, eVar4.f5090d));
                        }
                        return ImmutableMap.copyOf((Map) linkedHashMap);
                }
            }
        });
        this.f5086e = kotlin.d.c(lazyThreadSafetyMode, new E9.a(eVar, this));
        final int i11 = 2;
        this.f5087f = kotlin.d.c(lazyThreadSafetyMode, new p051dc.a(this) { // from class: U2.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d f5082b;

            {
                this.f5082b = this;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kotlin.Lazy] */
            /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, kotlin.Lazy] */
            /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object, kotlin.Lazy] */
            @Override // p051dc.a
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        com.facebook.cache.disk.j jVar = (com.facebook.cache.disk.j) this.f5082b.f5083a.getValue();
                        e eVar2 = eVar;
                        U u3 = eVar2.f5089b;
                        X1.b bVarF = u3.f(0);
                        kotlin.jvm.internal.h.f(bVarF, "getPooledByteBufferFactory(...)");
                        A.n nVarG = u3.g();
                        kotlin.jvm.internal.h.f(nVarG, "getPooledByteStreams(...)");
                        a aVar = eVar2.c;
                        ExecutorService executorService = (ExecutorService) aVar.f5075b;
                        kotlin.jvm.internal.h.f(executorService, "forLocalStorageRead(...)");
                        ExecutorService executorService2 = (ExecutorService) aVar.f5075b;
                        kotlin.jvm.internal.h.f(executorService2, "forLocalStorageWrite(...)");
                        return new com.facebook.imagepipeline.cache.d(jVar, bVarF, nVarG, executorService, executorService2, eVar2.f5090d);
                    case 1:
                        com.facebook.cache.disk.j jVar2 = (com.facebook.cache.disk.j) this.f5082b.c.getValue();
                        e eVar3 = eVar;
                        U u5 = eVar3.f5089b;
                        X1.b bVarF2 = u5.f(0);
                        kotlin.jvm.internal.h.f(bVarF2, "getPooledByteBufferFactory(...)");
                        A.n nVarG2 = u5.g();
                        kotlin.jvm.internal.h.f(nVarG2, "getPooledByteStreams(...)");
                        a aVar2 = eVar3.c;
                        ExecutorService executorService3 = (ExecutorService) aVar2.f5075b;
                        kotlin.jvm.internal.h.f(executorService3, "forLocalStorageRead(...)");
                        ExecutorService executorService4 = (ExecutorService) aVar2.f5075b;
                        kotlin.jvm.internal.h.f(executorService4, "forLocalStorageWrite(...)");
                        return new com.facebook.imagepipeline.cache.d(jVar2, bVarF2, nVarG2, executorService3, executorService4, eVar3.f5090d);
                    default:
                        e eVar4 = eVar;
                        a aVar3 = eVar4.c;
                        U u9 = eVar4.f5089b;
                        Map map = (Map) this.f5082b.f5086e.getValue();
                        LinkedHashMap linkedHashMap = new LinkedHashMap(E.M(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            com.facebook.cache.disk.j jVar3 = (com.facebook.cache.disk.j) entry.getValue();
                            X1.b bVarF3 = u9.f(0);
                            kotlin.jvm.internal.h.f(bVarF3, "getPooledByteBufferFactory(...)");
                            A.n nVarG3 = u9.g();
                            kotlin.jvm.internal.h.f(nVarG3, "getPooledByteStreams(...)");
                            ExecutorService executorService5 = (ExecutorService) aVar3.f5075b;
                            kotlin.jvm.internal.h.f(executorService5, "forLocalStorageRead(...)");
                            ExecutorService executorService6 = (ExecutorService) aVar3.f5075b;
                            kotlin.jvm.internal.h.f(executorService6, "forLocalStorageWrite(...)");
                            linkedHashMap.put(key, new com.facebook.imagepipeline.cache.d(jVar3, bVarF3, nVarG3, executorService5, executorService6, eVar4.f5090d));
                        }
                        return ImmutableMap.copyOf((Map) linkedHashMap);
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    public final ImmutableMap a() {
        Object value = this.f5087f.getValue();
        kotlin.jvm.internal.h.f(value, "getValue(...)");
        return (ImmutableMap) value;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    public final com.facebook.imagepipeline.cache.d b() {
        return (com.facebook.imagepipeline.cache.d) this.f5084b.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    public final com.facebook.imagepipeline.cache.d c() {
        return (com.facebook.imagepipeline.cache.d) this.f5085d.getValue();
    }
}
