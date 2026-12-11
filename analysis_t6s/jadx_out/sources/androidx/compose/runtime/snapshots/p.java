package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.C0663c;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p implements y, List, RandomAccess, p065ec.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f10949a;

    public p() {
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.i iVar = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.i.f10743b;
        o oVar = new o(iVar);
        if (l.f10937b.get() != null) {
            o oVar2 = new o(iVar);
            oVar2.f10894a = 1;
            oVar.f10895b = oVar2;
        }
        this.f10949a = oVar;
    }

    public final o a() {
        o oVar = this.f10949a;
        kotlin.jvm.internal.h.e(oVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return (o) l.t(oVar, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i3;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b bVar;
        boolean z10;
        g gVarK;
        do {
            Object obj2 = q.f10950a;
            synchronized (obj2) {
                o oVar = this.f10949a;
                kotlin.jvm.internal.h.e(oVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                o oVar2 = (o) l.i(oVar);
                i3 = oVar2.f10947d;
                bVar = oVar2.c;
            }
            kotlin.jvm.internal.h.d(bVar);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b bVarB = bVar.b(obj);
            z10 = false;
            if (bVarB.equals(bVar)) {
                return false;
            }
            o oVar3 = this.f10949a;
            kotlin.jvm.internal.h.e(oVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (l.c) {
                gVarK = l.k();
                o oVar4 = (o) l.w(oVar3, this, gVarK);
                synchronized (obj2) {
                    int i10 = oVar4.f10947d;
                    if (i10 == i3) {
                        oVar4.c = bVarB;
                        oVar4.f10948e++;
                        oVar4.f10947d = i10 + 1;
                        z10 = true;
                    }
                }
            }
            l.n(gVarK, this);
        } while (!z10);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(final int i3, final Collection collection) {
        return e(new Function1() { // from class: androidx.compose.runtime.snapshots.SnapshotStateList$addAll$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(List<Object> list) {
                return Boolean.valueOf(list.addAll(i3, collection));
            }
        });
    }

    @Override // androidx.compose.runtime.snapshots.y
    public final void b(A a2) {
        a2.f10895b = this.f10949a;
        this.f10949a = (o) a2;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        g gVarK;
        o oVar = this.f10949a;
        kotlin.jvm.internal.h.e(oVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        synchronized (l.c) {
            gVarK = l.k();
            o oVar2 = (o) l.w(oVar, this, gVarK);
            synchronized (q.f10950a) {
                oVar2.c = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.i.f10743b;
                oVar2.f10947d++;
                oVar2.f10948e++;
            }
        }
        l.n(gVarK, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return a().c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return a().c.containsAll(collection);
    }

    public final int d() {
        o oVar = this.f10949a;
        kotlin.jvm.internal.h.e(oVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((o) l.i(oVar)).f10948e;
    }

    public final boolean e(Function1 function1) {
        int i3;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b bVar;
        Object objInvoke;
        g gVarK;
        boolean z10;
        do {
            Object obj = q.f10950a;
            synchronized (obj) {
                o oVar = this.f10949a;
                kotlin.jvm.internal.h.e(oVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                o oVar2 = (o) l.i(oVar);
                i3 = oVar2.f10947d;
                bVar = oVar2.c;
            }
            kotlin.jvm.internal.h.d(bVar);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.f fVarE = bVar.e();
            objInvoke = function1.invoke(fVarE);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b bVarA = fVarE.a();
            if (kotlin.jvm.internal.h.b(bVarA, bVar)) {
                break;
            }
            o oVar3 = this.f10949a;
            kotlin.jvm.internal.h.e(oVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (l.c) {
                gVarK = l.k();
                o oVar4 = (o) l.w(oVar3, this, gVarK);
                synchronized (obj) {
                    int i10 = oVar4.f10947d;
                    if (i10 == i3) {
                        oVar4.c = bVarA;
                        oVar4.f10947d = i10 + 1;
                        z10 = true;
                        oVar4.f10948e++;
                    } else {
                        z10 = false;
                    }
                }
            }
            l.n(gVarK, this);
        } while (!z10);
        return ((Boolean) objInvoke).booleanValue();
    }

    @Override // androidx.compose.runtime.snapshots.y
    public final A f() {
        return this.f10949a;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        return a().c.get(i3);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return a().c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return a().c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return a().c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new v(this, 0);
    }

    @Override // java.util.List
    public final Object remove(int i3) {
        int i10;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b bVar;
        g gVarK;
        boolean z10;
        Object obj = get(i3);
        do {
            Object obj2 = q.f10950a;
            synchronized (obj2) {
                o oVar = this.f10949a;
                kotlin.jvm.internal.h.e(oVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                o oVar2 = (o) l.i(oVar);
                i10 = oVar2.f10947d;
                bVar = oVar2.c;
            }
            kotlin.jvm.internal.h.d(bVar);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b bVarH = bVar.h(i3);
            if (bVarH.equals(bVar)) {
                break;
            }
            o oVar3 = this.f10949a;
            kotlin.jvm.internal.h.e(oVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (l.c) {
                gVarK = l.k();
                o oVar4 = (o) l.w(oVar3, this, gVarK);
                synchronized (obj2) {
                    int i11 = oVar4.f10947d;
                    if (i11 == i10) {
                        oVar4.c = bVarH;
                        z10 = true;
                        oVar4.f10948e++;
                        oVar4.f10947d = i11 + 1;
                    } else {
                        z10 = false;
                    }
                }
            }
            l.n(gVarK, this);
        } while (!z10);
        return obj;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i3;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b bVar;
        boolean z10;
        g gVarK;
        do {
            Object obj = q.f10950a;
            synchronized (obj) {
                o oVar = this.f10949a;
                kotlin.jvm.internal.h.e(oVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                o oVar2 = (o) l.i(oVar);
                i3 = oVar2.f10947d;
                bVar = oVar2.c;
            }
            kotlin.jvm.internal.h.d(bVar);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b bVarF = bVar.f(collection);
            z10 = false;
            if (kotlin.jvm.internal.h.b(bVarF, bVar)) {
                return false;
            }
            o oVar3 = this.f10949a;
            kotlin.jvm.internal.h.e(oVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (l.c) {
                gVarK = l.k();
                o oVar4 = (o) l.w(oVar3, this, gVarK);
                synchronized (obj) {
                    int i10 = oVar4.f10947d;
                    if (i10 == i3) {
                        oVar4.c = bVarF;
                        oVar4.f10948e++;
                        oVar4.f10947d = i10 + 1;
                        z10 = true;
                    }
                }
            }
            l.n(gVarK, this);
        } while (!z10);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(final Collection collection) {
        return e(new Function1() { // from class: androidx.compose.runtime.snapshots.SnapshotStateList$retainAll$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(List<Object> list) {
                return Boolean.valueOf(list.retainAll(collection));
            }
        });
    }

    @Override // java.util.List
    public final Object set(int i3, Object obj) {
        int i10;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b bVar;
        g gVarK;
        boolean z10;
        Object obj2 = get(i3);
        do {
            Object obj3 = q.f10950a;
            synchronized (obj3) {
                o oVar = this.f10949a;
                kotlin.jvm.internal.h.e(oVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                o oVar2 = (o) l.i(oVar);
                i10 = oVar2.f10947d;
                bVar = oVar2.c;
            }
            kotlin.jvm.internal.h.d(bVar);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b bVarI = bVar.i(i3, obj);
            if (bVarI.equals(bVar)) {
                break;
            }
            o oVar3 = this.f10949a;
            kotlin.jvm.internal.h.e(oVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (l.c) {
                gVarK = l.k();
                o oVar4 = (o) l.w(oVar3, this, gVarK);
                synchronized (obj3) {
                    int i11 = oVar4.f10947d;
                    if (i11 == i10) {
                        oVar4.c = bVarI;
                        oVar4.f10947d = i11 + 1;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
            }
            l.n(gVarK, this);
        } while (!z10);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return a().c.size();
    }

    @Override // java.util.List
    public final List subList(int i3, int i10) {
        if (i3 >= 0 && i3 <= i10 && i10 <= size()) {
            return new C(this, i3, i10);
        }
        C0663c.T("fromIndex or toIndex are out of bounds");
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.g.a(this);
    }

    public final String toString() {
        o oVar = this.f10949a;
        kotlin.jvm.internal.h.e(oVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((o) l.i(oVar)).c + ")@" + hashCode();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i3;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b bVar;
        boolean z10;
        g gVarK;
        do {
            Object obj = q.f10950a;
            synchronized (obj) {
                o oVar = this.f10949a;
                kotlin.jvm.internal.h.e(oVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                o oVar2 = (o) l.i(oVar);
                i3 = oVar2.f10947d;
                bVar = oVar2.c;
            }
            kotlin.jvm.internal.h.d(bVar);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b bVarD = bVar.d(collection);
            z10 = false;
            if (kotlin.jvm.internal.h.b(bVarD, bVar)) {
                return false;
            }
            o oVar3 = this.f10949a;
            kotlin.jvm.internal.h.e(oVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (l.c) {
                gVarK = l.k();
                o oVar4 = (o) l.w(oVar3, this, gVarK);
                synchronized (obj) {
                    int i10 = oVar4.f10947d;
                    if (i10 == i3) {
                        oVar4.c = bVarD;
                        oVar4.f10948e++;
                        oVar4.f10947d = i10 + 1;
                        z10 = true;
                    }
                }
            }
            l.n(gVarK, this);
        } while (!z10);
        return true;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i3) {
        return new v(this, i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return kotlin.jvm.internal.g.b(this, objArr);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0054 */
    @Override // java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void add(int r8, java.lang.Object r9) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = androidx.compose.runtime.snapshots.q.f10950a
            monitor-enter(r0)
            androidx.compose.runtime.snapshots.o r1 = r7.f10949a     // Catch: java.lang.Throwable -> L5a
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.h.e(r1, r2)     // Catch: java.lang.Throwable -> L5a
            androidx.compose.runtime.snapshots.A r1 = androidx.compose.runtime.snapshots.l.i(r1)     // Catch: java.lang.Throwable -> L5a
            androidx.compose.runtime.snapshots.o r1 = (androidx.compose.runtime.snapshots.o) r1     // Catch: java.lang.Throwable -> L5a
            int r2 = r1.f10947d     // Catch: java.lang.Throwable -> L5a
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b r1 = r1.c     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r0)
            kotlin.jvm.internal.h.d(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b r3 = r1.a(r8, r9)
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L23
            goto L53
        L23:
            androidx.compose.runtime.snapshots.o r1 = r7.f10949a
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.h.e(r1, r4)
            java.lang.Object r4 = androidx.compose.runtime.snapshots.l.c
            monitor-enter(r4)
            androidx.compose.runtime.snapshots.g r5 = androidx.compose.runtime.snapshots.l.k()     // Catch: java.lang.Throwable -> L54
            androidx.compose.runtime.snapshots.A r1 = androidx.compose.runtime.snapshots.l.w(r1, r7, r5)     // Catch: java.lang.Throwable -> L54
            androidx.compose.runtime.snapshots.o r1 = (androidx.compose.runtime.snapshots.o) r1     // Catch: java.lang.Throwable -> L54
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L54
            int r6 = r1.f10947d     // Catch: java.lang.Throwable -> L49
            if (r6 != r2) goto L4b
            r1.c = r3     // Catch: java.lang.Throwable -> L49
            int r2 = r1.f10948e     // Catch: java.lang.Throwable -> L49
            r3 = 1
            int r2 = r2 + r3
            r1.f10948e = r2     // Catch: java.lang.Throwable -> L49
            int r6 = r6 + 1
            r1.f10947d = r6     // Catch: java.lang.Throwable -> L49
            goto L4c
        L49:
            r8 = move-exception
            goto L56
        L4b:
            r3 = 0
        L4c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            monitor-exit(r4)
            androidx.compose.runtime.snapshots.l.n(r5, r7)
            if (r3 == 0) goto L0
        L53:
            return
        L54:
            r8 = move-exception
            goto L58
        L56:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            throw r8     // Catch: java.lang.Throwable -> L54
        L58:
            monitor-exit(r4)
            throw r8
        L5a:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.p.add(int, java.lang.Object):void");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i3;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b bVar;
        boolean z10;
        g gVarK;
        do {
            Object obj2 = q.f10950a;
            synchronized (obj2) {
                o oVar = this.f10949a;
                kotlin.jvm.internal.h.e(oVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                o oVar2 = (o) l.i(oVar);
                i3 = oVar2.f10947d;
                bVar = oVar2.c;
            }
            kotlin.jvm.internal.h.d(bVar);
            int iIndexOf = bVar.indexOf(obj);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b bVarH = iIndexOf != -1 ? bVar.h(iIndexOf) : bVar;
            z10 = false;
            if (bVarH.equals(bVar)) {
                return false;
            }
            o oVar3 = this.f10949a;
            kotlin.jvm.internal.h.e(oVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (l.c) {
                gVarK = l.k();
                o oVar4 = (o) l.w(oVar3, this, gVarK);
                synchronized (obj2) {
                    int i10 = oVar4.f10947d;
                    if (i10 == i3) {
                        oVar4.c = bVarH;
                        oVar4.f10948e++;
                        oVar4.f10947d = i10 + 1;
                        z10 = true;
                    }
                }
            }
            l.n(gVarK, this);
        } while (!z10);
        return true;
    }
}
