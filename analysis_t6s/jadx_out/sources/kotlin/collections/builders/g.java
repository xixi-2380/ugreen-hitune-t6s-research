package kotlin.collections.builders;

import androidx.core.view.T;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends T implements Iterator, p065ec.a {
    @Override // java.util.Iterator
    public final Object next() {
        b();
        int i3 = this.f12729a;
        MapBuilder mapBuilder = (MapBuilder) this.f12731d;
        if (i3 >= mapBuilder.length) {
            throw new NoSuchElementException();
        }
        int i10 = this.f12729a;
        this.f12729a = i10 + 1;
        this.f12730b = i10;
        Object[] objArr = mapBuilder.valuesArray;
        kotlin.jvm.internal.h.d(objArr);
        Object obj = objArr[this.f12730b];
        f();
        return obj;
    }
}
