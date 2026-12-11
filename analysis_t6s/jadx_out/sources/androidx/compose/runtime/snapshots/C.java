package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.C0663c;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C implements List, p065ec.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f10898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10899b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10900d;

    public C(p pVar, int i3, int i10) {
        this.f10898a = pVar;
        this.f10899b = i3;
        this.c = pVar.d();
        this.f10900d = i10 - i3;
    }

    public final void a() {
        if (this.f10898a.d() != this.c) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        a();
        int i3 = this.f10899b + this.f10900d;
        p pVar = this.f10898a;
        pVar.add(i3, obj);
        this.f10900d++;
        this.c = pVar.d();
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.f10900d, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i3;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b bVar;
        g gVarK;
        boolean z10;
        if (this.f10900d > 0) {
            a();
            p pVar = this.f10898a;
            int i10 = this.f10899b;
            int i11 = this.f10900d + i10;
            do {
                Object obj = q.f10950a;
                synchronized (obj) {
                    o oVar = pVar.f10949a;
                    kotlin.jvm.internal.h.e(oVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                    o oVar2 = (o) l.i(oVar);
                    i3 = oVar2.f10947d;
                    bVar = oVar2.c;
                }
                kotlin.jvm.internal.h.d(bVar);
                androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.f fVarE = bVar.e();
                fVarE.subList(i10, i11).clear();
                androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b bVarA = fVarE.a();
                if (kotlin.jvm.internal.h.b(bVarA, bVar)) {
                    break;
                }
                o oVar3 = pVar.f10949a;
                kotlin.jvm.internal.h.e(oVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                synchronized (l.c) {
                    gVarK = l.k();
                    o oVar4 = (o) l.w(oVar3, pVar, gVarK);
                    synchronized (obj) {
                        int i12 = oVar4.f10947d;
                        if (i12 == i3) {
                            oVar4.c = bVarA;
                            oVar4.f10947d = i12 + 1;
                            z10 = true;
                            oVar4.f10948e++;
                        } else {
                            z10 = false;
                        }
                    }
                }
                l.n(gVarK, pVar);
            } while (!z10);
            this.f10900d = 0;
            this.c = this.f10898a.d();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        a();
        q.a(i3, this.f10900d);
        return this.f10898a.get(this.f10899b + i3);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        a();
        int i3 = this.f10900d;
        int i10 = this.f10899b;
        Iterator it = p000a.a.D0(i10, i3 + i10).iterator();
        while (it.hasNext()) {
            int iNextInt = ((kotlin.collections.C) it).nextInt();
            if (kotlin.jvm.internal.h.b(obj, this.f10898a.get(iNextInt))) {
                return iNextInt - i10;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f10900d == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        a();
        int i3 = this.f10900d;
        int i10 = this.f10899b;
        for (int i11 = (i3 + i10) - 1; i11 >= i10; i11--) {
            if (kotlin.jvm.internal.h.b(obj, this.f10898a.get(i11))) {
                return i11 - i10;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z10 = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z10) {
                    z10 = true;
                }
            }
            return z10;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i3;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b bVar;
        g gVarK;
        boolean z10;
        a();
        p pVar = this.f10898a;
        int i10 = this.f10899b;
        int i11 = this.f10900d + i10;
        int size = pVar.size();
        do {
            Object obj = q.f10950a;
            synchronized (obj) {
                o oVar = pVar.f10949a;
                kotlin.jvm.internal.h.e(oVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                o oVar2 = (o) l.i(oVar);
                i3 = oVar2.f10947d;
                bVar = oVar2.c;
            }
            kotlin.jvm.internal.h.d(bVar);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.f fVarE = bVar.e();
            fVarE.subList(i10, i11).retainAll(collection);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b bVarA = fVarE.a();
            if (kotlin.jvm.internal.h.b(bVarA, bVar)) {
                break;
            }
            o oVar3 = pVar.f10949a;
            kotlin.jvm.internal.h.e(oVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (l.c) {
                gVarK = l.k();
                o oVar4 = (o) l.w(oVar3, pVar, gVarK);
                synchronized (obj) {
                    int i12 = oVar4.f10947d;
                    if (i12 == i3) {
                        oVar4.c = bVarA;
                        oVar4.f10947d = i12 + 1;
                        oVar4.f10948e++;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
            }
            l.n(gVarK, pVar);
        } while (!z10);
        int size2 = size - pVar.size();
        if (size2 > 0) {
            this.c = this.f10898a.d();
            this.f10900d -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i3, Object obj) {
        q.a(i3, this.f10900d);
        a();
        int i10 = i3 + this.f10899b;
        p pVar = this.f10898a;
        Object obj2 = pVar.set(i10, obj);
        this.c = pVar.d();
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f10900d;
    }

    @Override // java.util.List
    public final List subList(int i3, int i10) {
        if (!(i3 >= 0 && i3 <= i10 && i10 <= this.f10900d)) {
            C0663c.T("fromIndex or toIndex are out of bounds");
            throw null;
        }
        a();
        int i11 = this.f10899b;
        return new C(this.f10898a, i3 + i11, i10 + i11);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.g.a(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i3) {
        a();
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = i3 - 1;
        return new B(ref$IntRef, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return kotlin.jvm.internal.g.b(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i3, Collection collection) {
        a();
        int i10 = i3 + this.f10899b;
        p pVar = this.f10898a;
        boolean zAddAll = pVar.addAll(i10, collection);
        if (zAddAll) {
            this.f10900d = collection.size() + this.f10900d;
            this.c = pVar.d();
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object remove(int i3) {
        a();
        int i10 = this.f10899b + i3;
        p pVar = this.f10898a;
        Object objRemove = pVar.remove(i10);
        this.f10900d--;
        this.c = pVar.d();
        return objRemove;
    }

    @Override // java.util.List
    public final void add(int i3, Object obj) {
        a();
        int i10 = this.f10899b + i3;
        p pVar = this.f10898a;
        pVar.add(i10, obj);
        this.f10900d++;
        this.c = pVar.d();
    }
}
