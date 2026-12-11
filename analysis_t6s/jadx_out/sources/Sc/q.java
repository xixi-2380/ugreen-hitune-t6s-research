package Sc;

import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.types.C2023h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2023h f4738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4739b;

    public q(int i3, C2023h c2023h) {
        this.f4738a = c2023h;
        this.f4739b = i3;
    }

    @Override // Sc.a
    public final int a() {
        return 1;
    }

    @Override // Sc.a
    public final void b(int i3, C2023h c2023h) {
        throw new IllegalStateException();
    }

    @Override // Sc.a
    public final Object get(int i3) {
        if (i3 == this.f4739b) {
            return this.f4738a;
        }
        return null;
    }

    @Override // Sc.a, java.lang.Iterable
    public final Iterator iterator() {
        return new p(this, 0);
    }
}
