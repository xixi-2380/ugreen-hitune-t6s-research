package androidx.compose.runtime.snapshots;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.AbstractC1938h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m implements Set, p065ec.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f10945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10946b;

    public m(s sVar, int i3) {
        this.f10946b = i3;
        this.f10945a = sVar;
    }

    private final boolean a(Collection collection) {
        p296z.d dVar;
        int i3;
        boolean z10;
        g gVarK;
        Collection<Map.Entry> collection2 = collection;
        int iM = kotlin.collections.E.M(kotlin.collections.u.h0(collection2));
        if (iM < 16) {
            iM = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM);
        for (Map.Entry entry : collection2) {
            Pair pair = new Pair(entry.getKey(), entry.getValue());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        s sVar = this.f10945a;
        boolean z11 = false;
        do {
            synchronized (q.f10951b) {
                r rVar = sVar.f10953a;
                kotlin.jvm.internal.h.e(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                r rVar2 = (r) l.i(rVar);
                dVar = rVar2.c;
                i3 = rVar2.f10952d;
            }
            kotlin.jvm.internal.h.d(dVar);
            p296z.c cVarBuilder = dVar.builder();
            Iterator it = sVar.f10954b.iterator();
            while (true) {
                z10 = true;
                if (!((x) it).hasNext()) {
                    break;
                }
                Map.Entry entry2 = (Map.Entry) ((x) it).next();
                if (!linkedHashMap.containsKey(entry2.getKey()) || !kotlin.jvm.internal.h.b(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                    cVarBuilder.remove(entry2.getKey());
                    z11 = true;
                }
            }
            p296z.d dVarBuild = cVarBuilder.build();
            if (kotlin.jvm.internal.h.b(dVarBuild, dVar)) {
                break;
            }
            r rVar3 = sVar.f10953a;
            kotlin.jvm.internal.h.e(rVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (l.c) {
                gVarK = l.k();
                r rVar4 = (r) l.w(rVar3, sVar, gVarK);
                synchronized (q.f10951b) {
                    int i10 = rVar4.f10952d;
                    if (i10 == i3) {
                        rVar4.c = dVarBuild;
                        rVar4.f10952d = i10 + 1;
                    } else {
                        z10 = false;
                    }
                }
            }
            l.n(gVarK, sVar);
        } while (!z10);
        return z11;
    }

    private final boolean b(Collection collection) {
        p296z.d dVar;
        int i3;
        boolean z10;
        g gVarK;
        Set setJ1 = kotlin.collections.s.j1(collection);
        s sVar = this.f10945a;
        boolean z11 = false;
        do {
            synchronized (q.f10951b) {
                r rVar = sVar.f10953a;
                kotlin.jvm.internal.h.e(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                r rVar2 = (r) l.i(rVar);
                dVar = rVar2.c;
                i3 = rVar2.f10952d;
            }
            kotlin.jvm.internal.h.d(dVar);
            p296z.c cVarBuilder = dVar.builder();
            Iterator it = sVar.f10954b.iterator();
            while (true) {
                z10 = true;
                if (!((x) it).hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) ((x) it).next();
                if (!setJ1.contains(entry.getKey())) {
                    cVarBuilder.remove(entry.getKey());
                    z11 = true;
                }
            }
            p296z.d dVarBuild = cVarBuilder.build();
            if (kotlin.jvm.internal.h.b(dVarBuild, dVar)) {
                break;
            }
            r rVar3 = sVar.f10953a;
            kotlin.jvm.internal.h.e(rVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (l.c) {
                gVarK = l.k();
                r rVar4 = (r) l.w(rVar3, sVar, gVarK);
                synchronized (q.f10951b) {
                    int i10 = rVar4.f10952d;
                    if (i10 == i3) {
                        rVar4.c = dVarBuild;
                        rVar4.f10952d = i10 + 1;
                    } else {
                        z10 = false;
                    }
                }
            }
            l.n(gVarK, sVar);
        } while (!z10);
        return z11;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f10946b) {
            case 0:
                q.d();
                throw null;
            case 1:
                q.d();
                throw null;
            default:
                q.d();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f10946b) {
            case 0:
                q.d();
                throw null;
            case 1:
                q.d();
                throw null;
            default:
                q.d();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f10945a.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f10946b) {
            case 0:
                if (!(obj instanceof Map.Entry) || ((obj instanceof p065ec.a) && !(obj instanceof p065ec.d))) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return kotlin.jvm.internal.h.b(this.f10945a.get(entry.getKey()), entry.getValue());
            case 1:
                return this.f10945a.containsKey(obj);
            default:
                return this.f10945a.containsValue(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.f10946b) {
            case 0:
                Collection collection2 = collection;
                if ((collection2 instanceof Collection) && collection2.isEmpty()) {
                    return true;
                }
                Iterator it = collection2.iterator();
                while (it.hasNext()) {
                    if (!contains((Map.Entry) it.next())) {
                        return false;
                    }
                }
                return true;
            case 1:
                Collection collection3 = collection;
                if ((collection3 instanceof Collection) && collection3.isEmpty()) {
                    return true;
                }
                Iterator it2 = collection3.iterator();
                while (it2.hasNext()) {
                    if (!this.f10945a.containsKey(it2.next())) {
                        return false;
                    }
                }
                return true;
            default:
                Collection collection4 = collection;
                if ((collection4 instanceof Collection) && collection4.isEmpty()) {
                    return true;
                }
                Iterator it3 = collection4.iterator();
                while (it3.hasNext()) {
                    if (!this.f10945a.containsValue(it3.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f10945a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f10946b) {
            case 0:
                s sVar = this.f10945a;
                return new x(sVar, ((p296z.b) ((AbstractC1938h) sVar.a().c).a()).iterator(), 0);
            case 1:
                s sVar2 = this.f10945a;
                return new x(sVar2, ((p296z.b) ((AbstractC1938h) sVar2.a().c).a()).iterator(), 1);
            default:
                s sVar3 = this.f10945a;
                return new x(sVar3, ((p296z.b) ((AbstractC1938h) sVar3.a().c).a()).iterator(), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    /* JADX WARN: Code duplicated, block: B:14:0x0039 A[ORIG_RETURN, RETURN] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v8 java.lang.Object, still in use, count: 2, list:
          (r2v8 java.lang.Object) from 0x002c: PHI (r2 I:??) = (r2v3 java.lang.Object), (r2v8 java.lang.Object) binds: [B:10:0x002b, B:32:0x002c] A[DONT_GENERATE, DONT_INLINE]
          (r2v8 java.lang.Object) from 0x001e: CHECK_CAST (java.util.Map$Entry) (r2v8 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // java.util.Set, java.util.Collection
    public final boolean remove(java.lang.Object r5) {
        /*
            r4 = this;
            int r0 = r4.f10946b
            switch(r0) {
                case 0: goto L47;
                case 1: goto L3b;
                default: goto L5;
            }
        L5:
            androidx.compose.runtime.snapshots.s r0 = r4.f10945a
            androidx.compose.runtime.snapshots.m r1 = r0.f10954b
            java.util.Iterator r1 = r1.iterator()
        Ld:
            r2 = r1
            androidx.compose.runtime.snapshots.x r2 = (androidx.compose.runtime.snapshots.x) r2
            boolean r2 = r2.hasNext()
            if (r2 == 0) goto L2b
            r2 = r1
            androidx.compose.runtime.snapshots.x r2 = (androidx.compose.runtime.snapshots.x) r2
            java.lang.Object r2 = r2.next()
            r3 = r2
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getValue()
            boolean r3 = kotlin.jvm.internal.h.b(r3, r5)
            if (r3 == 0) goto Ld
            goto L2c
        L2b:
            r2 = 0
        L2c:
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            if (r2 == 0) goto L39
            java.lang.Object r5 = r2.getKey()
            r0.remove(r5)
            r5 = 1
            goto L3a
        L39:
            r5 = 0
        L3a:
            return r5
        L3b:
            androidx.compose.runtime.snapshots.s r0 = r4.f10945a
            java.lang.Object r5 = r0.remove(r5)
            if (r5 == 0) goto L45
            r5 = 1
            goto L46
        L45:
            r5 = 0
        L46:
            return r5
        L47:
            boolean r0 = r5 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 == 0) goto L63
            boolean r0 = r5 instanceof p065ec.a
            if (r0 == 0) goto L54
            boolean r0 = r5 instanceof p065ec.d
            if (r0 == 0) goto L63
        L54:
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            androidx.compose.runtime.snapshots.s r0 = r4.f10945a
            java.lang.Object r5 = r5.getKey()
            java.lang.Object r5 = r0.remove(r5)
            if (r5 == 0) goto L63
            r1 = 1
        L63:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.m.remove(java.lang.Object):boolean");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        p296z.d dVar;
        int i3;
        boolean z10;
        g gVarK;
        switch (this.f10946b) {
            case 0:
                Iterator it = collection.iterator();
                while (true) {
                    boolean z11 = false;
                    while (it.hasNext()) {
                        if (this.f10945a.remove(((Map.Entry) it.next()).getKey()) != null || z11) {
                            z11 = true;
                        }
                    }
                    return z11;
                }
            case 1:
                Iterator it2 = collection.iterator();
                while (true) {
                    boolean z12 = false;
                    while (it2.hasNext()) {
                        if (this.f10945a.remove(it2.next()) != null || z12) {
                            z12 = true;
                        }
                    }
                    return z12;
                }
            default:
                Set setJ1 = kotlin.collections.s.j1(collection);
                s sVar = this.f10945a;
                boolean z13 = false;
                do {
                    synchronized (q.f10951b) {
                        r rVar = sVar.f10953a;
                        kotlin.jvm.internal.h.e(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        r rVar2 = (r) l.i(rVar);
                        dVar = rVar2.c;
                        i3 = rVar2.f10952d;
                    }
                    kotlin.jvm.internal.h.d(dVar);
                    p296z.c cVarBuilder = dVar.builder();
                    Iterator it3 = sVar.f10954b.iterator();
                    while (true) {
                        z10 = true;
                        if (!((x) it3).hasNext()) {
                            p296z.d dVarBuild = cVarBuilder.build();
                            if (!kotlin.jvm.internal.h.b(dVarBuild, dVar)) {
                                r rVar3 = sVar.f10953a;
                                kotlin.jvm.internal.h.e(rVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                                synchronized (l.c) {
                                    gVarK = l.k();
                                    r rVar4 = (r) l.w(rVar3, sVar, gVarK);
                                    synchronized (q.f10951b) {
                                        int i10 = rVar4.f10952d;
                                        if (i10 == i3) {
                                            rVar4.c = dVarBuild;
                                            rVar4.f10952d = i10 + 1;
                                        } else {
                                            z10 = false;
                                        }
                                        break;
                                    }
                                }
                                l.n(gVarK, sVar);
                            }
                            return z13;
                        }
                        Map.Entry entry = (Map.Entry) ((x) it3).next();
                        if (setJ1.contains(entry.getValue())) {
                            cVarBuilder.remove(entry.getKey());
                            z13 = true;
                        }
                    }
                } while (!z10);
                return z13;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        p296z.d dVar;
        int i3;
        boolean z10;
        g gVarK;
        switch (this.f10946b) {
            case 0:
                return a(collection);
            case 1:
                return b(collection);
            default:
                Set setJ1 = kotlin.collections.s.j1(collection);
                s sVar = this.f10945a;
                boolean z11 = false;
                do {
                    synchronized (q.f10951b) {
                        r rVar = sVar.f10953a;
                        kotlin.jvm.internal.h.e(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        r rVar2 = (r) l.i(rVar);
                        dVar = rVar2.c;
                        i3 = rVar2.f10952d;
                    }
                    kotlin.jvm.internal.h.d(dVar);
                    p296z.c cVarBuilder = dVar.builder();
                    Iterator it = sVar.f10954b.iterator();
                    while (true) {
                        z10 = true;
                        if (!((x) it).hasNext()) {
                            p296z.d dVarBuild = cVarBuilder.build();
                            if (!kotlin.jvm.internal.h.b(dVarBuild, dVar)) {
                                r rVar3 = sVar.f10953a;
                                kotlin.jvm.internal.h.e(rVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                                synchronized (l.c) {
                                    gVarK = l.k();
                                    r rVar4 = (r) l.w(rVar3, sVar, gVarK);
                                    synchronized (q.f10951b) {
                                        int i10 = rVar4.f10952d;
                                        if (i10 == i3) {
                                            rVar4.c = dVarBuild;
                                            rVar4.f10952d = i10 + 1;
                                        } else {
                                            z10 = false;
                                        }
                                        break;
                                    }
                                }
                                l.n(gVarK, sVar);
                            }
                            return z11;
                        }
                        Map.Entry entry = (Map.Entry) ((x) it).next();
                        if (!setJ1.contains(entry.getValue())) {
                            cVarBuilder.remove(entry.getKey());
                            z11 = true;
                        }
                    }
                } while (!z10);
                return z11;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f10945a.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.g.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return kotlin.jvm.internal.g.b(this, objArr);
    }
}
