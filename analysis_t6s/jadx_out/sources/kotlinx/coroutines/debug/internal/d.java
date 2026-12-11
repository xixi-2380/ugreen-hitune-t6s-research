package kotlinx.coroutines.debug.internal;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends kotlin.collections.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function2 f35138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f35139b;

    public d(e eVar, Function2 function2) {
        this.f35139b = eVar;
        this.f35138a = function2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException("not implemented");
    }

    @Override // kotlin.collections.l
    public final int getSize() {
        return this.f35139b.d();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        b bVar = (b) e.c.get(this.f35139b);
        bVar.getClass();
        return new a(bVar, this.f35138a);
    }
}
