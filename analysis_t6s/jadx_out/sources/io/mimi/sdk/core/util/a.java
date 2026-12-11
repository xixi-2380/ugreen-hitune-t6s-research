package io.mimi.sdk.core.util;

import kotlin.Lazy;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p051dc.a f31655b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f31656d;

    public a(String key, final io.mimi.sdk.core.securestore.c cVar) {
        h.g(key, "key");
        p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.core.util.KeyedPersistentField$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.securestore.c invoke() {
                return cVar;
            }
        };
        this.f31654a = key;
        this.f31655b = aVar;
        this.f31656d = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.util.KeyedPersistentField$store$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.securestore.c invoke() {
                return (io.mimi.sdk.core.securestore.c) this.this$0.f31655b.invoke();
            }
        });
    }
}
