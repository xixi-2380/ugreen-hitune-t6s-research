package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends a {
    public final f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f10741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10742f;

    public h(f fVar, int i3) {
        super(i3, fVar.size());
        this.c = fVar;
        this.f10740d = fVar.d();
        this.f10742f = -1;
        b();
    }

    public final void a() {
        if (this.f10740d != this.c.d()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i3 = this.f10725a;
        f fVar = this.c;
        fVar.add(i3, obj);
        this.f10725a++;
        this.f10726b = fVar.size();
        this.f10740d = fVar.d();
        this.f10742f = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void b() {
        f fVar = this.c;
        Object[] objArr = fVar.f10736f;
        if (objArr == null) {
            this.f10741e = null;
            return;
        }
        int size = (fVar.size() - 1) & (-32);
        int i3 = this.f10725a;
        if (i3 > size) {
            i3 = size;
        }
        int i10 = (fVar.f10734d / 5) + 1;
        j jVar = this.f10741e;
        if (jVar == null) {
            this.f10741e = new j(objArr, i3, size, i10);
            return;
        }
        jVar.f10725a = i3;
        jVar.f10726b = size;
        jVar.c = i10;
        if (jVar.f10745d.length < i10) {
            jVar.f10745d = new Object[i10];
        }
        jVar.f10745d[0] = objArr;
        ?? r8 = i3 == size ? 1 : 0;
        jVar.f10746e = r8;
        jVar.b(i3 - r8, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f10725a;
        this.f10742f = i3;
        j jVar = this.f10741e;
        f fVar = this.c;
        if (jVar == null) {
            Object[] objArr = fVar.f10737g;
            this.f10725a = i3 + 1;
            return objArr[i3];
        }
        if (jVar.hasNext()) {
            this.f10725a++;
            return jVar.next();
        }
        Object[] objArr2 = fVar.f10737g;
        int i10 = this.f10725a;
        this.f10725a = i10 + 1;
        return objArr2[i10 - jVar.f10726b];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f10725a;
        this.f10742f = i3 - 1;
        j jVar = this.f10741e;
        f fVar = this.c;
        if (jVar == null) {
            Object[] objArr = fVar.f10737g;
            int i10 = i3 - 1;
            this.f10725a = i10;
            return objArr[i10];
        }
        int i11 = jVar.f10726b;
        if (i3 <= i11) {
            this.f10725a = i3 - 1;
            return jVar.previous();
        }
        Object[] objArr2 = fVar.f10737g;
        int i12 = i3 - 1;
        this.f10725a = i12;
        return objArr2[i12 - i11];
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i3 = this.f10742f;
        if (i3 == -1) {
            throw new IllegalStateException();
        }
        f fVar = this.c;
        fVar.remove(i3);
        int i10 = this.f10742f;
        if (i10 < this.f10725a) {
            this.f10725a = i10;
        }
        this.f10726b = fVar.size();
        this.f10740d = fVar.d();
        this.f10742f = -1;
        b();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i3 = this.f10742f;
        if (i3 == -1) {
            throw new IllegalStateException();
        }
        f fVar = this.c;
        fVar.set(i3, obj);
        this.f10740d = fVar.d();
        b();
    }
}
