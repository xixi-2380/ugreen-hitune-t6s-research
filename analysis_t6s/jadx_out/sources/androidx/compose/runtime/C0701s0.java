package androidx.compose.runtime;

import android.util.Log;
import androidx.compose.runtime.snapshots.C0703b;
import androidx.core.view.C0878i0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.C2134x;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.InterfaceC2121j;
import kotlinx.coroutines.flow.AbstractC2086k;

/* JADX INFO: renamed from: androidx.compose.runtime.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0701s0 extends AbstractC0695p {
    public static final kotlinx.coroutines.flow.U0 x = AbstractC2086k.c(C.b.f515d);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final AtomicReference f10859y = new AtomicReference(Boolean.FALSE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0675f f10860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10861b;
    public InterfaceC2117g0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f10862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f10863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f10864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.collection.w f10865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f10866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f10867i;
    public final ArrayList j;
    public final LinkedHashMap k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f10868l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f10869m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LinkedHashSet f10870n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C2122k f10871o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10872p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f10873q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Ac.e f10874r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f10875s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final kotlinx.coroutines.flow.U0 f10876t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final kotlinx.coroutines.i0 f10877u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final kotlin.coroutines.h f10878v;
    public final T w;

    public C0701s0(kotlin.coroutines.h hVar) {
        C0675f c0675f = new C0675f(new p051dc.a() { // from class: androidx.compose.runtime.Recomposer$broadcastFrameClock$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m279invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m279invoke() {
                InterfaceC2121j interfaceC2121jX;
                C0701s0 c0701s0 = this.this$0;
                synchronized (c0701s0.f10861b) {
                    interfaceC2121jX = c0701s0.x();
                    if (((Recomposer$State) c0701s0.f10876t.getValue()).compareTo(Recomposer$State.ShuttingDown) <= 0) {
                        throw kotlinx.coroutines.D.a("Recomposer shutdown; frame clock awaiter will never resume", c0701s0.f10862d);
                    }
                }
                if (interfaceC2121jX != null) {
                    ((C2122k) interfaceC2121jX).resumeWith(Result.m708constructorimpl(kotlin.m.f33901a));
                }
            }
        });
        this.f10860a = c0675f;
        this.f10861b = new Object();
        this.f10863e = new ArrayList();
        this.f10865g = new androidx.collection.w();
        this.f10866h = new androidx.compose.runtime.collection.d(new InterfaceC0715z[16]);
        this.f10867i = new ArrayList();
        this.j = new ArrayList();
        this.k = new LinkedHashMap();
        this.f10868l = new LinkedHashMap();
        this.f10876t = AbstractC2086k.c(Recomposer$State.Inactive);
        kotlinx.coroutines.i0 i0Var = new kotlinx.coroutines.i0((InterfaceC2117g0) hVar.get(C2134x.f35418b));
        i0Var.C(new Function1() { // from class: androidx.compose.runtime.Recomposer$effectJob$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(final Throwable th) {
                C2122k c2122k;
                C2122k c2122k2;
                CancellationException cancellationExceptionA = kotlinx.coroutines.D.a("Recomposer effect job completed", th);
                final C0701s0 c0701s0 = this.this$0;
                synchronized (c0701s0.f10861b) {
                    try {
                        InterfaceC2117g0 interfaceC2117g0 = c0701s0.c;
                        c2122k = null;
                        if (interfaceC2117g0 != null) {
                            c0701s0.f10876t.k(Recomposer$State.ShuttingDown);
                            if (c0701s0.f10873q) {
                                c2122k2 = c0701s0.f10871o;
                                if (c2122k2 != null) {
                                }
                                c0701s0.f10871o = null;
                                interfaceC2117g0.C(new Function1() { // from class: androidx.compose.runtime.Recomposer$effectJob$1$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((Throwable) obj);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(Throwable th2) {
                                        C0701s0 c0701s1 = c0701s0;
                                        Object obj = c0701s1.f10861b;
                                        Throwable th3 = th;
                                        synchronized (obj) {
                                            if (th3 == null) {
                                                th3 = null;
                                            } else if (th2 != null) {
                                                try {
                                                    if (th2 instanceof CancellationException) {
                                                        th2 = null;
                                                    }
                                                    if (th2 != null) {
                                                        kotlin.d.a(th3, th2);
                                                    }
                                                } catch (Throwable th4) {
                                                    throw th4;
                                                }
                                            }
                                            c0701s1.f10862d = th3;
                                            c0701s1.f10876t.k(Recomposer$State.ShutDown);
                                        }
                                    }
                                });
                                c2122k = c2122k2;
                            } else {
                                interfaceC2117g0.a(cancellationExceptionA);
                            }
                            c2122k2 = null;
                            c0701s0.f10871o = null;
                            interfaceC2117g0.C(new Function1() { // from class: androidx.compose.runtime.Recomposer$effectJob$1$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((Throwable) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(Throwable th2) {
                                    C0701s0 c0701s1 = c0701s0;
                                    Object obj = c0701s1.f10861b;
                                    Throwable th3 = th;
                                    synchronized (obj) {
                                        if (th3 == null) {
                                            th3 = null;
                                        } else if (th2 != null) {
                                            try {
                                                if (th2 instanceof CancellationException) {
                                                    th2 = null;
                                                }
                                                if (th2 != null) {
                                                    kotlin.d.a(th3, th2);
                                                }
                                            } catch (Throwable th4) {
                                                throw th4;
                                            }
                                        }
                                        c0701s1.f10862d = th3;
                                        c0701s1.f10876t.k(Recomposer$State.ShutDown);
                                    }
                                }
                            });
                            c2122k = c2122k2;
                        } else {
                            c0701s0.f10862d = cancellationExceptionA;
                            c0701s0.f10876t.k(Recomposer$State.ShutDown);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (c2122k != null) {
                    c2122k.resumeWith(Result.m708constructorimpl(kotlin.m.f33901a));
                }
            }
        });
        this.f10877u = i0Var;
        this.f10878v = hVar.plus(c0675f).plus(i0Var);
        this.w = new T(8);
    }

    public static final void C(ArrayList arrayList, C0701s0 c0701s0, C0700s c0700s) {
        arrayList.clear();
        synchronized (c0701s0.f10861b) {
            Iterator it = c0701s0.j.iterator();
            if (it.hasNext()) {
                ((X) it.next()).getClass();
                throw null;
            }
        }
    }

    public static final Object q(C0701s0 c0701s0, SuspendLambda suspendLambda) {
        C2122k c2122k;
        if (c0701s0.z()) {
            return kotlin.m.f33901a;
        }
        C2122k c2122k2 = new C2122k(1, J.c.J(suspendLambda));
        c2122k2.r();
        synchronized (c0701s0.f10861b) {
            if (c0701s0.z()) {
                c2122k = c2122k2;
            } else {
                c0701s0.f10871o = c2122k2;
                c2122k = null;
            }
        }
        if (c2122k != null) {
            c2122k.resumeWith(Result.m708constructorimpl(kotlin.m.f33901a));
        }
        Object objQ = c2122k2.q();
        return objQ == CoroutineSingletons.COROUTINE_SUSPENDED ? objQ : kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [kotlin.coroutines.jvm.internal.RestrictedSuspendLambda, kotlin.jvm.functions.Function2] */
    public static final boolean r(C0701s0 c0701s0) {
        boolean z10;
        synchronized (c0701s0.f10861b) {
            z10 = c0701s0.f10873q;
        }
        if (!z10) {
            return true;
        }
        kotlin.sequences.k kVarI = p289y3.a.I((RestrictedSuspendLambda) ((C0878i0) c0701s0.f10877u.getChildren()).f12761b);
        while (kVarI.hasNext()) {
            if (((InterfaceC2117g0) kVarI.next()).isActive()) {
                return true;
            }
        }
        return false;
    }

    public static final InterfaceC0715z s(C0701s0 c0701s0, final InterfaceC0715z interfaceC0715z, final androidx.collection.w wVar) {
        LinkedHashSet linkedHashSet;
        C0703b c0703bB;
        c0701s0.getClass();
        C0700s c0700s = (C0700s) interfaceC0715z;
        if (!c0700s.f10856q.f10787E && !c0700s.f10857r && ((linkedHashSet = c0701s0.f10870n) == null || !linkedHashSet.contains(interfaceC0715z))) {
            Recomposer$readObserverOf$1 recomposer$readObserverOf$1 = new Recomposer$readObserverOf$1(interfaceC0715z);
            Recomposer$writeObserverOf$1 recomposer$writeObserverOf$1 = new Recomposer$writeObserverOf$1(interfaceC0715z, wVar);
            androidx.compose.runtime.snapshots.g gVarK = androidx.compose.runtime.snapshots.l.k();
            C0703b c0703b = gVarK instanceof C0703b ? (C0703b) gVarK : null;
            if (c0703b == null || (c0703bB = c0703b.B(recomposer$readObserverOf$1, recomposer$writeObserverOf$1)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                androidx.compose.runtime.snapshots.g gVarJ = c0703bB.j();
                if (wVar != null) {
                    try {
                        if (wVar.c()) {
                            p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.runtime.Recomposer$performRecompose$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m280invoke();
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m280invoke() {
                                    androidx.collection.w wVar2 = wVar;
                                    InterfaceC0715z interfaceC0715z2 = interfaceC0715z;
                                    Object[] objArr = wVar2.f8028b;
                                    long[] jArr = wVar2.f8027a;
                                    int length = jArr.length - 2;
                                    if (length < 0) {
                                        return;
                                    }
                                    int i3 = 0;
                                    while (true) {
                                        long j = jArr[i3];
                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i10 = 8 - ((~(i3 - length)) >>> 31);
                                            for (int i11 = 0; i11 < i10; i11++) {
                                                if ((255 & j) < 128) {
                                                    ((C0700s) interfaceC0715z2).w(objArr[(i3 << 3) + i11]);
                                                }
                                                j >>= 8;
                                            }
                                            if (i10 != 8) {
                                                return;
                                            }
                                        }
                                        if (i3 == length) {
                                            return;
                                        } else {
                                            i3++;
                                        }
                                    }
                                }
                            };
                            C0691n c0691n = ((C0700s) interfaceC0715z).f10856q;
                            if (c0691n.f10787E) {
                                C0663c.u("Preparing a composition while composing is not supported");
                                throw null;
                            }
                            c0691n.f10787E = true;
                            try {
                                aVar.invoke();
                                c0691n.f10787E = false;
                            } catch (Throwable th) {
                                c0691n.f10787E = false;
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        androidx.compose.runtime.snapshots.g.p(gVarJ);
                        throw th2;
                    }
                }
                boolean zT = ((C0700s) interfaceC0715z).t();
                androidx.compose.runtime.snapshots.g.p(gVarJ);
                v(c0703bB);
                if (zT) {
                    return interfaceC0715z;
                }
            } catch (Throwable th3) {
                v(c0703bB);
                throw th3;
            }
        }
        return null;
    }

    public static final boolean t(C0701s0 c0701s0) {
        List listA;
        synchronized (c0701s0.f10861b) {
            boolean z10 = true;
            if (c0701s0.f10865g.b()) {
                if (!c0701s0.f10866h.k() && !c0701s0.y()) {
                    z10 = false;
                }
                return z10;
            }
            androidx.compose.runtime.collection.e eVar = new androidx.compose.runtime.collection.e(c0701s0.f10865g);
            c0701s0.f10865g = new androidx.collection.w();
            synchronized (c0701s0.f10861b) {
                listA = c0701s0.A();
            }
            try {
                int size = listA.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((C0700s) ((InterfaceC0715z) listA.get(i3))).u(eVar);
                    if (((Recomposer$State) c0701s0.f10876t.getValue()).compareTo(Recomposer$State.ShuttingDown) <= 0) {
                        break;
                    }
                }
                synchronized (c0701s0.f10861b) {
                    c0701s0.f10865g = new androidx.collection.w();
                }
                synchronized (c0701s0.f10861b) {
                    if (c0701s0.x() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    if (!c0701s0.f10866h.k() && !c0701s0.y()) {
                        z10 = false;
                    }
                }
                return z10;
            } catch (Throwable th) {
                synchronized (c0701s0.f10861b) {
                    androidx.collection.w wVar = c0701s0.f10865g;
                    wVar.getClass();
                    for (Object obj : eVar) {
                        wVar.f8028b[wVar.f(obj)] = obj;
                    }
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008b A[Catch: all -> 0x0093, TRY_LEAVE, TryCatch #0 {, blocks: (B:20:0x0085, B:22:0x008b), top: B:54:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0095 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a7 A[Catch: all -> 0x00ad, TryCatch #1 {all -> 0x00ad, blocks: (B:30:0x00a3, B:32:0x00a7, B:35:0x00af), top: B:56:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00af A[Catch: all -> 0x00ad, TRY_LEAVE, TryCatch #1 {all -> 0x00ad, blocks: (B:30:0x00a3, B:32:0x00a7, B:35:0x00af), top: B:56:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:54:0x0085 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e5, code lost:
    
        if (r2.B(r12, r0) == r1) goto L49;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00e5 -> B:13:0x0040). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.coroutines.intrinsics.CoroutineSingletons u(androidx.compose.runtime.C0701s0 r9, androidx.compose.runtime.U r10, final androidx.compose.runtime.C0690m0 r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.C0701s0.u(androidx.compose.runtime.s0, androidx.compose.runtime.U, androidx.compose.runtime.m0, kotlin.coroutines.jvm.internal.ContinuationImpl):kotlin.coroutines.intrinsics.CoroutineSingletons");
    }

    public static void v(C0703b c0703b) {
        try {
            if (c0703b.v() instanceof androidx.compose.runtime.snapshots.h) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            c0703b.c();
        } catch (Throwable th) {
            c0703b.c();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final List A() {
        Object obj = this.f10864f;
        ?? r3 = obj;
        if (obj == null) {
            ArrayList arrayList = this.f10863e;
            Object arrayList2 = arrayList.isEmpty() ? EmptyList.INSTANCE : new ArrayList(arrayList);
            this.f10864f = arrayList2;
            r3 = arrayList2;
        }
        return r3;
    }

    public final Object B(SuspendLambda suspendLambda) {
        Object objN = AbstractC2086k.n(this.f10876t, new Recomposer$join$2(null), suspendLambda);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : kotlin.m.f33901a;
    }

    public final List D(List list, androidx.collection.w wVar) {
        C0703b c0703bB;
        ArrayList arrayList;
        Object obj;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        int i3 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            Object obj2 = list.get(i10);
            ((X) obj2).getClass();
            Object arrayList2 = map.get(null);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(null, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj2);
        }
        for (Map.Entry entry : map.entrySet()) {
            InterfaceC0715z interfaceC0715z = (InterfaceC0715z) entry.getKey();
            List list2 = (List) entry.getValue();
            C0663c.P(!((C0700s) interfaceC0715z).f10856q.f10787E);
            Recomposer$readObserverOf$1 recomposer$readObserverOf$1 = new Recomposer$readObserverOf$1(interfaceC0715z);
            Recomposer$writeObserverOf$1 recomposer$writeObserverOf$1 = new Recomposer$writeObserverOf$1(interfaceC0715z, wVar);
            androidx.compose.runtime.snapshots.g gVarK = androidx.compose.runtime.snapshots.l.k();
            Object obj3 = null;
            C0703b c0703b = gVarK instanceof C0703b ? (C0703b) gVarK : null;
            if (c0703b == null || (c0703bB = c0703b.B(recomposer$readObserverOf$1, recomposer$writeObserverOf$1)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                androidx.compose.runtime.snapshots.g gVarJ = c0703bB.j();
                try {
                    synchronized (this.f10861b) {
                        arrayList = new ArrayList(list2.size());
                        int size2 = list2.size();
                        int i11 = i3;
                        while (i11 < size2) {
                            X x8 = (X) list2.get(i11);
                            LinkedHashMap linkedHashMap = this.k;
                            x8.getClass();
                            List list3 = (List) linkedHashMap.get(obj3);
                            if (list3 == null) {
                                obj3 = null;
                                obj = null;
                            } else {
                                if (list3.isEmpty()) {
                                    throw new NoSuchElementException("List is empty.");
                                }
                                Object objRemove = list3.remove(i3);
                                if (list3.isEmpty()) {
                                    obj3 = null;
                                    linkedHashMap.remove(null);
                                } else {
                                    obj3 = null;
                                }
                                obj = objRemove;
                            }
                            arrayList.add(new Pair(x8, obj));
                            i11++;
                            i3 = 0;
                        }
                    }
                    int size3 = arrayList.size();
                    for (int i12 = 0; i12 < size3; i12++) {
                        if (((Pair) arrayList.get(i12)).getSecond() != null) {
                            int size4 = arrayList.size();
                            for (int i13 = 0; i13 < size4; i13++) {
                                if (((Pair) arrayList.get(i13)).getSecond() == null) {
                                    ArrayList arrayList3 = new ArrayList(arrayList.size());
                                    int size5 = arrayList.size();
                                    for (int i14 = 0; i14 < size5; i14++) {
                                        Pair pair = (Pair) arrayList.get(i14);
                                        if (pair.getSecond() == null) {
                                        }
                                    }
                                    synchronized (this.f10861b) {
                                        kotlin.collections.y.l0(arrayList3, this.j);
                                    }
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size6 = arrayList.size();
                                    for (int i15 = 0; i15 < size6; i15++) {
                                        Object obj4 = arrayList.get(i15);
                                        if (((Pair) obj4).getSecond() != null) {
                                            arrayList4.add(obj4);
                                        }
                                    }
                                    arrayList = arrayList4;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    ((C0700s) interfaceC0715z).o(arrayList);
                    androidx.compose.runtime.snapshots.g.p(gVarJ);
                    v(c0703bB);
                    i3 = 0;
                } catch (Throwable th) {
                    androidx.compose.runtime.snapshots.g.p(gVarJ);
                    throw th;
                }
            } catch (Throwable th2) {
                v(c0703bB);
                throw th2;
            }
        }
        return kotlin.collections.s.e1(map.keySet());
    }

    public final void E(Exception exc, C0700s c0700s) throws Exception {
        int i3 = 22;
        if (!((Boolean) f10859y.get()).booleanValue() || (exc instanceof ComposeRuntimeError)) {
            synchronized (this.f10861b) {
                Ac.e eVar = this.f10874r;
                if (eVar != null) {
                    throw ((Exception) eVar.f161b);
                }
                this.f10874r = new Ac.e(exc, i3);
            }
            throw exc;
        }
        synchronized (this.f10861b) {
            try {
                Lazy lazy = AbstractC0659a.f10673a;
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", exc);
                this.f10867i.clear();
                this.f10866h.f();
                this.f10865g = new androidx.collection.w();
                this.j.clear();
                this.k.clear();
                this.f10868l.clear();
                this.f10874r = new Ac.e(exc, i3);
                if (c0700s != null) {
                    F(c0700s);
                }
                x();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void F(InterfaceC0715z interfaceC0715z) {
        ArrayList arrayList = this.f10869m;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f10869m = arrayList;
        }
        if (!arrayList.contains(interfaceC0715z)) {
            arrayList.add(interfaceC0715z);
        }
        this.f10863e.remove(interfaceC0715z);
        this.f10864f = null;
    }

    public final Object G(SuspendLambda suspendLambda) throws Throwable {
        Object objN = kotlinx.coroutines.D.N(this.f10860a, new Recomposer$recompositionRunner$2(this, new Recomposer$runRecomposeAndApplyChanges$2(this, null), C0663c.C(suspendLambda.getContext()), null), suspendLambda);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.m mVar = kotlin.m.f33901a;
        if (objN != coroutineSingletons) {
            objN = mVar;
        }
        return objN == coroutineSingletons ? objN : mVar;
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final void a(C0700s c0700s, androidx.compose.runtime.internal.a aVar) throws Exception {
        C0703b c0703bB;
        boolean z10 = c0700s.f10856q.f10787E;
        try {
            Recomposer$readObserverOf$1 recomposer$readObserverOf$1 = new Recomposer$readObserverOf$1(c0700s);
            Recomposer$writeObserverOf$1 recomposer$writeObserverOf$1 = new Recomposer$writeObserverOf$1(c0700s, null);
            androidx.compose.runtime.snapshots.g gVarK = androidx.compose.runtime.snapshots.l.k();
            C0703b c0703b = gVarK instanceof C0703b ? (C0703b) gVarK : null;
            if (c0703b == null || (c0703bB = c0703b.B(recomposer$readObserverOf$1, recomposer$writeObserverOf$1)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                androidx.compose.runtime.snapshots.g gVarJ = c0703bB.j();
                try {
                    c0700s.i(aVar);
                    androidx.compose.runtime.snapshots.g.p(gVarJ);
                    v(c0703bB);
                    if (!z10) {
                        androidx.compose.runtime.snapshots.l.k().m();
                    }
                    synchronized (this.f10861b) {
                        if (((Recomposer$State) this.f10876t.getValue()).compareTo(Recomposer$State.ShuttingDown) > 0 && !A().contains(c0700s)) {
                            this.f10863e.add(c0700s);
                            this.f10864f = null;
                        }
                    }
                    try {
                        synchronized (this.f10861b) {
                            ArrayList arrayList = this.j;
                            if (arrayList.size() > 0) {
                                ((X) arrayList.get(0)).getClass();
                                throw null;
                            }
                        }
                        try {
                            c0700s.d();
                            c0700s.f();
                            if (z10) {
                                return;
                            }
                            androidx.compose.runtime.snapshots.l.k().m();
                        } catch (Exception e10) {
                            E(e10, null);
                        }
                    } catch (Exception e11) {
                        E(e11, c0700s);
                    }
                } catch (Throwable th) {
                    androidx.compose.runtime.snapshots.g.p(gVarJ);
                    throw th;
                }
            } catch (Throwable th2) {
                v(c0703bB);
                throw th2;
            }
        } catch (Exception e12) {
            E(e12, c0700s);
        }
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final boolean c() {
        return ((Boolean) f10859y.get()).booleanValue();
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final boolean d() {
        return false;
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final boolean e() {
        return false;
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final int g() {
        return 1000;
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final kotlin.coroutines.h h() {
        return this.f10878v;
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final kotlin.coroutines.h i() {
        return EmptyCoroutineContext.INSTANCE;
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final void j(C0700s c0700s) {
        InterfaceC2121j interfaceC2121jX;
        synchronized (this.f10861b) {
            if (this.f10866h.g(c0700s)) {
                interfaceC2121jX = null;
            } else {
                this.f10866h.b(c0700s);
                interfaceC2121jX = x();
            }
        }
        if (interfaceC2121jX != null) {
            ((C2122k) interfaceC2121jX).resumeWith(Result.m708constructorimpl(kotlin.m.f33901a));
        }
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final void m(C0700s c0700s) {
        synchronized (this.f10861b) {
            try {
                LinkedHashSet linkedHashSet = this.f10870n;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.f10870n = linkedHashSet;
                }
                linkedHashSet.add(c0700s);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final void p(C0700s c0700s) {
        synchronized (this.f10861b) {
            this.f10863e.remove(c0700s);
            this.f10864f = null;
            this.f10866h.l(c0700s);
            this.f10867i.remove(c0700s);
        }
    }

    public final void w() {
        synchronized (this.f10861b) {
            if (((Recomposer$State) this.f10876t.getValue()).compareTo(Recomposer$State.Idle) >= 0) {
                this.f10876t.k(Recomposer$State.ShuttingDown);
            }
        }
        this.f10877u.a(null);
    }

    public final InterfaceC2121j x() {
        Recomposer$State recomposer$State;
        kotlinx.coroutines.flow.U0 u3 = this.f10876t;
        int iCompareTo = ((Recomposer$State) u3.getValue()).compareTo(Recomposer$State.ShuttingDown);
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = this.f10867i;
        androidx.compose.runtime.collection.d dVar = this.f10866h;
        if (iCompareTo <= 0) {
            this.f10863e.clear();
            this.f10864f = EmptyList.INSTANCE;
            this.f10865g = new androidx.collection.w();
            dVar.f();
            arrayList2.clear();
            arrayList.clear();
            this.f10869m = null;
            C2122k c2122k = this.f10871o;
            if (c2122k != null) {
                c2122k.h(null);
            }
            this.f10871o = null;
            this.f10874r = null;
            return null;
        }
        if (this.f10874r != null) {
            recomposer$State = Recomposer$State.Inactive;
        } else if (this.c == null) {
            this.f10865g = new androidx.collection.w();
            dVar.f();
            recomposer$State = y() ? Recomposer$State.InactivePendingWork : Recomposer$State.Inactive;
        } else {
            recomposer$State = (dVar.k() || this.f10865g.c() || !arrayList2.isEmpty() || !arrayList.isEmpty() || this.f10872p > 0 || y()) ? Recomposer$State.PendingWork : Recomposer$State.Idle;
        }
        u3.k(recomposer$State);
        if (recomposer$State != Recomposer$State.PendingWork) {
            return null;
        }
        C2122k c2122k2 = this.f10871o;
        this.f10871o = null;
        return c2122k2;
    }

    public final boolean y() {
        return (this.f10875s || this.f10860a.f10751f.get() == 0) ? false : true;
    }

    public final boolean z() {
        boolean z10;
        synchronized (this.f10861b) {
            z10 = this.f10865g.c() || this.f10866h.k() || y();
        }
        return z10;
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final void k(Set set) {
    }
}
