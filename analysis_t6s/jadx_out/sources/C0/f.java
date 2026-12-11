package C0;

import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends c {
    public /* synthetic */ f(int i3) {
        this(a.f521b);
    }

    @Override // C0.c
    public final Object a(b bVar) {
        return this.f522a.get(bVar);
    }

    public f(c initialExtras) {
        h.g(initialExtras, "initialExtras");
        this.f522a.putAll(initialExtras.f522a);
    }
}
