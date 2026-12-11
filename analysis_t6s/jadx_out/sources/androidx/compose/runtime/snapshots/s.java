package androidx.compose.runtime.snapshots;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.collections.AbstractC1938h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements y, Map, p065ec.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f10953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f10954b;
    public final m c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f10955d;

    public s() {
        A.c cVar = A.c.f9e;
        r rVar = new r(cVar);
        if (l.f10937b.get() != null) {
            r rVar2 = new r(cVar);
            rVar2.f10894a = 1;
            rVar.f10895b = rVar2;
        }
        this.f10953a = rVar;
        this.f10954b = new m(this, 0);
        this.c = new m(this, 1);
        this.f10955d = new m(this, 2);
    }

    public final r a() {
        r rVar = this.f10953a;
        kotlin.jvm.internal.h.e(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return (r) l.t(rVar, this);
    }

    @Override // androidx.compose.runtime.snapshots.y
    public final void b(A a2) {
        this.f10953a = (r) a2;
    }

    @Override // java.util.Map
    public final void clear() {
        g gVarK;
        r rVar = this.f10953a;
        kotlin.jvm.internal.h.e(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        r rVar2 = (r) l.i(rVar);
        A.c cVar = A.c.f9e;
        if (cVar != rVar2.c) {
            r rVar3 = this.f10953a;
            kotlin.jvm.internal.h.e(rVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (l.c) {
                gVarK = l.k();
                r rVar4 = (r) l.w(rVar3, this, gVarK);
                synchronized (q.f10951b) {
                    rVar4.c = cVar;
                    rVar4.f10952d++;
                }
            }
            l.n(gVarK, this);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return a().c.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return a().c.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.f10954b;
    }

    @Override // androidx.compose.runtime.snapshots.y
    public final A f() {
        return this.f10953a;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return a().c.get(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((AbstractC1938h) a().c).isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.c;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        p296z.d dVar;
        int i3;
        Object objPut;
        g gVarK;
        boolean z10;
        do {
            Object obj3 = q.f10951b;
            synchronized (obj3) {
                r rVar = this.f10953a;
                kotlin.jvm.internal.h.e(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                r rVar2 = (r) l.i(rVar);
                dVar = rVar2.c;
                i3 = rVar2.f10952d;
            }
            kotlin.jvm.internal.h.d(dVar);
            A.e eVar = (A.e) dVar.builder();
            objPut = eVar.put(obj, obj2);
            p296z.d dVarBuild = eVar.build();
            if (kotlin.jvm.internal.h.b(dVarBuild, dVar)) {
                break;
            }
            r rVar3 = this.f10953a;
            kotlin.jvm.internal.h.e(rVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (l.c) {
                gVarK = l.k();
                r rVar4 = (r) l.w(rVar3, this, gVarK);
                synchronized (obj3) {
                    int i10 = rVar4.f10952d;
                    if (i10 == i3) {
                        rVar4.c = dVarBuild;
                        rVar4.f10952d = i10 + 1;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
            }
            l.n(gVarK, this);
        } while (!z10);
        return objPut;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0057 */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void putAll(java.util.Map r8) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = androidx.compose.runtime.snapshots.q.f10951b
            monitor-enter(r0)
            androidx.compose.runtime.snapshots.r r1 = r7.f10953a     // Catch: java.lang.Throwable -> L5e
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.h.e(r1, r2)     // Catch: java.lang.Throwable -> L5e
            androidx.compose.runtime.snapshots.A r1 = androidx.compose.runtime.snapshots.l.i(r1)     // Catch: java.lang.Throwable -> L5e
            androidx.compose.runtime.snapshots.r r1 = (androidx.compose.runtime.snapshots.r) r1     // Catch: java.lang.Throwable -> L5e
            z.d r2 = r1.c     // Catch: java.lang.Throwable -> L5e
            int r1 = r1.f10952d     // Catch: java.lang.Throwable -> L5e
            monitor-exit(r0)
            kotlin.jvm.internal.h.d(r2)
            z.c r3 = r2.builder()
            A.e r3 = (A.e) r3
            r3.putAll(r8)
            z.d r3 = r3.build()
            boolean r2 = kotlin.jvm.internal.h.b(r3, r2)
            if (r2 != 0) goto L5d
            androidx.compose.runtime.snapshots.r r2 = r7.f10953a
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.h.e(r2, r4)
            java.lang.Object r4 = androidx.compose.runtime.snapshots.l.c
            monitor-enter(r4)
            androidx.compose.runtime.snapshots.g r5 = androidx.compose.runtime.snapshots.l.k()     // Catch: java.lang.Throwable -> L57
            androidx.compose.runtime.snapshots.A r2 = androidx.compose.runtime.snapshots.l.w(r2, r7, r5)     // Catch: java.lang.Throwable -> L57
            androidx.compose.runtime.snapshots.r r2 = (androidx.compose.runtime.snapshots.r) r2     // Catch: java.lang.Throwable -> L57
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L57
            int r6 = r2.f10952d     // Catch: java.lang.Throwable -> L4c
            if (r6 != r1) goto L4e
            r2.c = r3     // Catch: java.lang.Throwable -> L4c
            int r6 = r6 + 1
            r2.f10952d = r6     // Catch: java.lang.Throwable -> L4c
            r1 = 1
            goto L4f
        L4c:
            r8 = move-exception
            goto L59
        L4e:
            r1 = 0
        L4f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L57
            monitor-exit(r4)
            androidx.compose.runtime.snapshots.l.n(r5, r7)
            if (r1 == 0) goto L0
            goto L5d
        L57:
            r8 = move-exception
            goto L5b
        L59:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L57
            throw r8     // Catch: java.lang.Throwable -> L57
        L5b:
            monitor-exit(r4)
            throw r8
        L5d:
            return
        L5e:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.s.putAll(java.util.Map):void");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        p296z.d dVar;
        int i3;
        Object objRemove;
        g gVarK;
        boolean z10;
        do {
            Object obj2 = q.f10951b;
            synchronized (obj2) {
                r rVar = this.f10953a;
                kotlin.jvm.internal.h.e(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                r rVar2 = (r) l.i(rVar);
                dVar = rVar2.c;
                i3 = rVar2.f10952d;
            }
            kotlin.jvm.internal.h.d(dVar);
            p296z.c cVarBuilder = dVar.builder();
            objRemove = cVarBuilder.remove(obj);
            p296z.d dVarBuild = cVarBuilder.build();
            if (kotlin.jvm.internal.h.b(dVarBuild, dVar)) {
                break;
            }
            r rVar3 = this.f10953a;
            kotlin.jvm.internal.h.e(rVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (l.c) {
                gVarK = l.k();
                r rVar4 = (r) l.w(rVar3, this, gVarK);
                synchronized (obj2) {
                    int i10 = rVar4.f10952d;
                    if (i10 == i3) {
                        rVar4.c = dVarBuild;
                        rVar4.f10952d = i10 + 1;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
            }
            l.n(gVarK, this);
        } while (!z10);
        return objRemove;
    }

    @Override // java.util.Map
    public final int size() {
        return ((AbstractC1938h) a().c).d();
    }

    public final String toString() {
        r rVar = this.f10953a;
        kotlin.jvm.internal.h.e(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return "SnapshotStateMap(value=" + ((r) l.i(rVar)).c + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f10955d;
    }
}
