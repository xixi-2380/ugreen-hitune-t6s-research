package androidx.compose.runtime.snapshots;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function2 f10924a;

    public /* synthetic */ f(Function2 function2) {
        this.f10924a = function2;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Iterable, java.lang.Object] */
    public final void a() {
        Function2 function2 = this.f10924a;
        synchronized (l.c) {
            l.f10942h = kotlin.collections.s.N0(function2, l.f10942h);
        }
    }
}
