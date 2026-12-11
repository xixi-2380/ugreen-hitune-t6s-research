package com.turboimage;

import R8.c;
import coil.a;
import coil.disk.b;
import coil.disk.f;
import coil.g;
import coil.i;
import coil.util.n;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.quick.qt.analytics.pro.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.h;
import okhttp3.Headers;
import p191p1.d;
import p191p1.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/turboimage/TurboImageModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "Lcom/facebook/react/bridge/ReactApplicationContext;", j.al, "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/bridge/ReadableArray;", "sources", "cachePolicy", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "Lkotlin/m;", "prefetch", "(Lcom/facebook/react/bridge/ReadableArray;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "clearMemoryCache", "(Lcom/facebook/react/bridge/Promise;)V", "clearDiskCache", "Lcom/facebook/react/bridge/ReactApplicationContext;", "Lcoil/g;", "imageLoader", "Lcoil/g;", "Companion", "R8/c", "react-native-turbo-image_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TurboImageModule extends ReactContextBaseJavaModule {
    public static final c Companion = new c();
    private static final String REACT_CLASS = "TurboImageViewManager";
    private final ReactApplicationContext context;
    private g imageLoader;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TurboImageModule(ReactApplicationContext context) {
        super(context);
        h.g(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prefetch$handleRequestCount(Ref$IntRef ref$IntRef, ReadableArray readableArray, Promise promise) {
        ref$IntRef.element++;
        if (readableArray.size() == ref$IntRef.element) {
            promise.resolve(Boolean.TRUE);
        }
    }

    @ReactMethod
    public final void clearDiskCache(Promise promise) {
        h.g(promise, "promise");
        b bVar = (b) ((i) a.a(this.context)).f14313d.getValue();
        if (bVar != null) {
            f fVar = ((coil.disk.i) bVar).f14281b;
            synchronized (fVar) {
                try {
                    fVar.l();
                    for (coil.disk.c cVar : (coil.disk.c[]) fVar.f14268f.values().toArray(new coil.disk.c[0])) {
                        fVar.w(cVar);
                    }
                    fVar.f14274n = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        promise.resolve("Success");
    }

    @ReactMethod
    public final void clearMemoryCache(Promise promise) {
        h.g(promise, "promise");
        d dVar = (d) ((i) a.a(this.context)).c.getValue();
        if (dVar != null) {
            e eVar = (e) dVar;
            eVar.f36960a.b();
            eVar.f36961b.b();
        }
        promise.resolve("Success");
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @ReactMethod
    public final void prefetch(ReadableArray sources, String cachePolicy, Promise promise) {
        Promise promise2;
        ReadableArray readableArray;
        coil.request.j jVarA;
        h.g(sources, "sources");
        h.g(cachePolicy, "cachePolicy");
        h.g(promise, "promise");
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ArrayList<Object> arrayList = sources.toArrayList();
        ArrayList<coil.request.j> arrayList2 = new ArrayList(u.h0(arrayList));
        for (Object obj : arrayList) {
            h.e(obj, "null cannot be cast to non-null type java.util.HashMap<*, *>");
            Object obj2 = ((HashMap) obj).get("uri");
            h.e(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            Object obj3 = ((Map) obj).get("headers");
            HashMap map = obj3 instanceof HashMap ? (HashMap) obj3 : null;
            if (map != null) {
                Headers.Builder builder = new Headers.Builder();
                ArrayList arrayList3 = new ArrayList(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    h.e(key, "null cannot be cast to non-null type kotlin.String");
                    h.e(value, "null cannot be cast to non-null type kotlin.String");
                    arrayList3.add(builder.add((String) key, (String) value));
                }
                coil.request.h hVar = new coil.request.h(this.context);
                hVar.k = builder.build().newBuilder();
                hVar.c = str;
                readableArray = sources;
                promise2 = promise;
                hVar.f14365e = new R8.d(ref$IntRef, readableArray, promise2, ref$IntRef, sources, promise, 0);
                jVarA = hVar.a();
            } else {
                promise2 = promise;
                coil.request.h hVar2 = new coil.request.h(this.context);
                hVar2.c = str;
                readableArray = sources;
                hVar2.f14365e = new R8.d(ref$IntRef, readableArray, promise2, ref$IntRef, sources, promise2, 1);
                jVarA = hVar2.a();
            }
            arrayList2.add(jVarA);
            sources = readableArray;
            promise = promise2;
        }
        coil.f fVar = new coil.f((i) a.a(this.context));
        boolean zEquals = cachePolicy.equals("urlCache");
        n nVar = fVar.f14289h;
        fVar.f14289h = new n(nVar.f14470a, nVar.f14471b, zEquals, nVar.f14472d, nVar.f14473e);
        this.imageLoader = fVar.a();
        for (coil.request.j jVar : arrayList2) {
            g gVar = this.imageLoader;
            if (gVar != null) {
                ((i) gVar).b(jVar);
            }
        }
    }
}
