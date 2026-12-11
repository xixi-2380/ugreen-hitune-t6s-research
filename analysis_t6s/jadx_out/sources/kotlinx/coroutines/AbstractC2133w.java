package kotlinx.coroutines;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: kotlinx.coroutines.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2133w extends kotlin.coroutines.a implements kotlin.coroutines.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C2132v f35416b = new C2132v(kotlin.coroutines.c.f33864a, new Function1() { // from class: kotlinx.coroutines.CoroutineDispatcher$Key$1
        @Override // kotlin.jvm.functions.Function1
        public final AbstractC2133w invoke(kotlin.coroutines.f fVar) {
            if (fVar instanceof AbstractC2133w) {
                return (AbstractC2133w) fVar;
            }
            return null;
        }
    });

    public AbstractC2133w() {
        super(kotlin.coroutines.c.f33864a);
    }

    public abstract void c0(kotlin.coroutines.h hVar, Runnable runnable);

    public void d0(kotlin.coroutines.h hVar, Runnable runnable) {
        c0(hVar, runnable);
    }

    public boolean e0(kotlin.coroutines.h hVar) {
        return !(this instanceof D0);
    }

    public AbstractC2133w f0(int i3) {
        kotlinx.coroutines.internal.a.b(i3);
        return new kotlinx.coroutines.internal.h(this, i3);
    }

    @Override // kotlin.coroutines.a, kotlin.coroutines.h
    public final kotlin.coroutines.f get(kotlin.coroutines.g key) {
        kotlin.coroutines.f fVar;
        kotlin.jvm.internal.h.g(key, "key");
        if (key instanceof C2132v) {
            C2132v c2132v = (C2132v) key;
            kotlin.coroutines.g key2 = this.f33863a;
            kotlin.jvm.internal.h.g(key2, "key");
            if ((key2 == c2132v || c2132v.f35415b == key2) && (fVar = (kotlin.coroutines.f) c2132v.f35414a.invoke(this)) != null) {
                return fVar;
            }
        } else if (kotlin.coroutines.c.f33864a == key) {
            return this;
        }
        return null;
    }

    @Override // kotlin.coroutines.a, kotlin.coroutines.h
    public final kotlin.coroutines.h minusKey(kotlin.coroutines.g key) {
        kotlin.jvm.internal.h.g(key, "key");
        if (key instanceof C2132v) {
            C2132v c2132v = (C2132v) key;
            kotlin.coroutines.g key2 = this.f33863a;
            kotlin.jvm.internal.h.g(key2, "key");
            if ((key2 == c2132v || c2132v.f35415b == key2) && ((kotlin.coroutines.f) c2132v.f35414a.invoke(this)) != null) {
                return EmptyCoroutineContext.INSTANCE;
            }
        } else if (kotlin.coroutines.c.f33864a == key) {
            return EmptyCoroutineContext.INSTANCE;
        }
        return this;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + D.r(this);
    }
}
