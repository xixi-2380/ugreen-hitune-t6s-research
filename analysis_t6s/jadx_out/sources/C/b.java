package C;

import java.util.Iterator;
import kotlin.collections.m;
import p296z.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends m implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f515d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f517b;
    public final A.c c;

    static {
        D.b bVar = D.b.f789a;
        f515d = new b(bVar, bVar, A.c.f9e);
    }

    public b(Object obj, Object obj2, A.c cVar) {
        this.f516a = obj;
        this.f517b = obj2;
        this.c = cVar;
    }

    @Override // kotlin.collections.AbstractC1931a, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.c.containsKey(obj);
    }

    @Override // kotlin.collections.AbstractC1931a
    public final int getSize() {
        return this.c.d();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new c(this.f516a, this.c);
    }
}
