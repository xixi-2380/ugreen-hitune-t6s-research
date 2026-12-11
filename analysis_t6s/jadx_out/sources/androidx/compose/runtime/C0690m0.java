package androidx.compose.runtime;

import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.compose.runtime.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0690m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10782a;

    public final Continuation a() {
        Object obj = C0663c.j;
        Object obj2 = this.f10782a;
        if (obj2 instanceof Continuation) {
            this.f10782a = obj;
            return (Continuation) obj2;
        }
        Object obj3 = C0663c.f10684i;
        if (kotlin.jvm.internal.h.b(obj2, obj3) ? true : kotlin.jvm.internal.h.b(obj2, obj)) {
            return null;
        }
        if (obj2 == null) {
            this.f10782a = obj3;
            return null;
        }
        throw new IllegalStateException(("invalid pendingFrameContinuation " + obj2).toString());
    }
}
