package androidx.compose.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class O0 implements Iterable, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0 f10657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10658b;
    public final C0663c c;

    public O0(z0 z0Var, int i3, L l3, C0663c c0663c) {
        this.f10657a = z0Var;
        this.f10658b = i3;
        this.c = c0663c;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new K(this.f10657a, this.f10658b, null, this.c);
    }
}
