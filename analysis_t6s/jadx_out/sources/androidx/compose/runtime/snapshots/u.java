package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.C0663c;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f10965a;
    public boolean c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f10970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t f10971h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f10966b = new AtomicReference(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function2 f10967d = new Function2() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$applyObserver$1
        {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Set<? extends Object>) obj, (g) obj2);
            return kotlin.m.f33901a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(Set<? extends Object> set, g gVar) {
            Set<? extends Object> setP0;
            AtomicReference atomicReference = this.this$0.f10966b;
            while (true) {
                Object obj = atomicReference.get();
                if (obj == null) {
                    setP0 = set;
                } else if (obj instanceof Set) {
                    setP0 = kotlin.collections.t.b0(obj, set);
                } else {
                    if (!(obj instanceof List)) {
                        C0663c.v("Unexpected notification");
                        throw null;
                    }
                    setP0 = kotlin.collections.s.P0(kotlin.reflect.full.a.H(set), (Collection) obj);
                }
                do {
                    if (atomicReference.compareAndSet(obj, setP0)) {
                        if (u.a(this.this$0)) {
                            final u uVar = this.this$0;
                            uVar.f10965a.invoke(new p051dc.a() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$sendNotifications$1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m290invoke();
                                    return kotlin.m.f33901a;
                                }

                                /* JADX WARN: Code duplicated, block: B:24:0x006b A[DONT_INVERT] */
                                /* JADX WARN: Code duplicated, block: B:25:0x006d A[Catch: all -> 0x0083, LOOP:2: B:14:0x0029->B:25:0x006d, LOOP_END, TryCatch #0 {all -> 0x0083, blocks: (B:8:0x000e, B:10:0x0014, B:11:0x0017, B:14:0x0029, B:16:0x003e, B:18:0x004a, B:20:0x0054, B:22:0x0062, B:27:0x0074, B:25:0x006d), top: B:46:0x000e, outer: #1 }] */
                                /* JADX WARN: Code duplicated, block: B:54:0x0074 A[EDGE_INSN: B:54:0x0074->B:27:0x0074 BREAK  A[LOOP:2: B:14:0x0029->B:25:0x006d], SYNTHETIC] */
                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m290invoke() {
                                    int i3;
                                    do {
                                        u uVar2 = uVar;
                                        synchronized (uVar2.f10969f) {
                                            try {
                                                if (!uVar2.c) {
                                                    uVar2.c = true;
                                                    try {
                                                        androidx.compose.runtime.collection.d dVar = uVar2.f10969f;
                                                        int i10 = dVar.c;
                                                        if (i10 > 0) {
                                                            Object[] objArr = dVar.f10719a;
                                                            int i11 = 0;
                                                            while (true) {
                                                                t tVar = (t) objArr[i11];
                                                                androidx.collection.w wVar = tVar.f10961g;
                                                                Function1 function1 = tVar.f10956a;
                                                                Object[] objArr2 = wVar.f8028b;
                                                                long[] jArr = wVar.f8027a;
                                                                int length = jArr.length - 2;
                                                                if (length >= 0) {
                                                                    int i12 = 0;
                                                                    while (true) {
                                                                        long j = jArr[i12];
                                                                        i3 = i10;
                                                                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                            if (i12 != length) {
                                                                                break;
                                                                                break;
                                                                            } else {
                                                                                i12++;
                                                                                i10 = i3;
                                                                            }
                                                                        } else {
                                                                            int i13 = 8;
                                                                            int i14 = 8 - ((~(i12 - length)) >>> 31);
                                                                            int i15 = 0;
                                                                            while (i15 < i14) {
                                                                                if ((j & 255) < 128) {
                                                                                    function1.invoke(objArr2[(i12 << 3) + i15]);
                                                                                }
                                                                                j >>= i13;
                                                                                i15++;
                                                                                i13 = i13;
                                                                            }
                                                                            if (i14 != i13) {
                                                                                break;
                                                                            }
                                                                            if (i12 != length) {
                                                                                break;
                                                                            }
                                                                            i12++;
                                                                            i10 = i3;
                                                                        }
                                                                    }
                                                                } else {
                                                                    i3 = i10;
                                                                }
                                                                wVar.e();
                                                                i11++;
                                                                int i16 = i3;
                                                                if (i11 >= i16) {
                                                                    break;
                                                                } else {
                                                                    i10 = i16;
                                                                }
                                                            }
                                                        }
                                                        uVar2.c = false;
                                                    } catch (Throwable th) {
                                                        uVar2.c = false;
                                                        throw th;
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                    } while (u.a(uVar));
                                }
                            });
                            return;
                        }
                        return;
                    }
                } while (atomicReference.get() == obj);
            }
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f10968e = new Function1() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$readObserver$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m289invoke(obj);
            return kotlin.m.f33901a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m289invoke(Object obj) {
            u uVar = this.this$0;
            uVar.getClass();
            synchronized (uVar.f10969f) {
                t tVar = uVar.f10971h;
                kotlin.jvm.internal.h.d(tVar);
                Object obj2 = tVar.f10957b;
                kotlin.jvm.internal.h.d(obj2);
                int i3 = tVar.f10958d;
                androidx.collection.r rVar = tVar.c;
                if (rVar == null) {
                    rVar = new androidx.collection.r();
                    tVar.c = rVar;
                    tVar.f10960f.j(obj2, rVar);
                }
                tVar.c(obj, i3, obj2, rVar);
            }
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f10969f = new androidx.compose.runtime.collection.d(new t[16]);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f10972i = -1;

    public u(Function1 function1) {
        this.f10965a = function1;
    }

    public static final boolean a(u uVar) {
        boolean z10;
        Set set;
        Set set2;
        synchronized (uVar.f10969f) {
            z10 = uVar.c;
        }
        if (z10) {
            return false;
        }
        boolean z11 = false;
        while (true) {
            AtomicReference atomicReference = uVar.f10966b;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                objSubList = null;
                Object objSubList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        C0663c.v("Unexpected notification");
                        throw null;
                    }
                    List list = (List) obj;
                    set2 = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                }
                Object obj2 = objSubList;
                do {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set = set2;
                        break;
                    }
                } while (atomicReference.get() == obj);
            }
            if (set == null) {
                return z11;
            }
            synchronized (uVar.f10969f) {
                androidx.compose.runtime.collection.d dVar = uVar.f10969f;
                int i3 = dVar.c;
                if (i3 > 0) {
                    Object[] objArr = dVar.f10719a;
                    int i10 = 0;
                    do {
                        z11 = ((t) objArr[i10]).b(set) || z11;
                        i10++;
                    } while (i10 < i3);
                }
            }
        }
    }

    public final void b() {
        synchronized (this.f10969f) {
            androidx.compose.runtime.collection.d dVar = this.f10969f;
            int i3 = dVar.c;
            if (i3 > 0) {
                Object[] objArr = dVar.f10719a;
                int i10 = 0;
                do {
                    t tVar = (t) objArr[i10];
                    ((androidx.collection.t) tVar.f10959e.f234b).c();
                    tVar.f10960f.c();
                    ((androidx.collection.t) tVar.k.f234b).c();
                    tVar.f10964l.clear();
                    i10++;
                } while (i10 < i3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0073 A[Catch: all -> 0x0093, LOOP:1: B:12:0x002e->B:23:0x0073, LOOP_END, TryCatch #0 {all -> 0x0093, blocks: (B:4:0x0007, B:6:0x000f, B:24:0x007a, B:29:0x0085, B:34:0x0095, B:31:0x008a, B:9:0x0022, B:12:0x002e, B:14:0x0043, B:16:0x0051, B:18:0x005b, B:19:0x0066, B:23:0x0073, B:35:0x009b), top: B:40:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x007a A[EDGE_INSN: B:47:0x007a->B:24:0x007a BREAK  A[LOOP:1: B:12:0x002e->B:23:0x0073], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    public final void c(Object obj) {
        int i3;
        synchronized (this.f10969f) {
            try {
                androidx.compose.runtime.collection.d dVar = this.f10969f;
                int i10 = dVar.c;
                int i11 = 0;
                int i12 = 0;
                while (i11 < i10) {
                    t tVar = (t) dVar.f10719a[i11];
                    androidx.collection.r rVar = (androidx.collection.r) tVar.f10960f.g(obj);
                    if (rVar == null) {
                        i3 = i11;
                    } else {
                        Object[] objArr = rVar.f8082b;
                        int[] iArr = rVar.c;
                        long[] jArr = rVar.f8081a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i13 = 0;
                            while (true) {
                                long j = jArr[i13];
                                i3 = i11;
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i14 = 8 - ((~(i13 - length)) >>> 31);
                                    for (int i15 = 0; i15 < i14; i15++) {
                                        if ((j & 255) < 128) {
                                            int i16 = (i13 << 3) + i15;
                                            Object obj2 = objArr[i16];
                                            int i17 = iArr[i16];
                                            tVar.d(obj, obj2);
                                        }
                                        j >>= 8;
                                    }
                                    if (i14 != 8) {
                                        break;
                                    }
                                    if (i13 != length) {
                                        break;
                                    }
                                    i13++;
                                    i11 = i3;
                                } else if (i13 != length) {
                                    break;
                                    break;
                                } else {
                                    i13++;
                                    i11 = i3;
                                }
                            }
                        } else {
                            i3 = i11;
                        }
                    }
                    if (!(tVar.f10960f.f8096e != 0)) {
                        i12++;
                    } else if (i12 > 0) {
                        Object[] objArr2 = dVar.f10719a;
                        objArr2[i3 - i12] = objArr2[i3];
                    }
                    i11 = i3 + 1;
                }
                int i18 = i10 - i12;
                Arrays.fill(dVar.f10719a, i18, i10, (Object) null);
                dVar.c = i18;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(Object obj, Function1 function1, p051dc.a aVar) {
        Object obj2;
        t tVar;
        synchronized (this.f10969f) {
            androidx.compose.runtime.collection.d dVar = this.f10969f;
            int i3 = dVar.c;
            if (i3 <= 0) {
                obj2 = null;
                break;
            }
            Object[] objArr = dVar.f10719a;
            int i10 = 0;
            while (true) {
                obj2 = objArr[i10];
                if (((t) obj2).f10956a == function1) {
                    break;
                }
                i10++;
                if (i10 >= i3) {
                    obj2 = null;
                    break;
                }
            }
            tVar = (t) obj2;
            if (tVar == null) {
                kotlin.jvm.internal.h.e(function1, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
                kotlin.jvm.internal.n.e(1, function1);
                tVar = new t(function1);
                dVar.b(tVar);
            }
        }
        t tVar2 = this.f10971h;
        long j = this.f10972i;
        if (j == -1 || j == Thread.currentThread().getId()) {
            try {
                this.f10971h = tVar;
                this.f10972i = Thread.currentThread().getId();
                tVar.a(obj, this.f10968e, aVar);
                return;
            } finally {
                this.f10971h = tVar2;
                this.f10972i = j;
            }
        }
        StringBuilder sbV = androidx.compose.foundation.text.o.v(j, "Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=");
        sbV.append(Thread.currentThread().getId());
        sbV.append(", name=");
        sbV.append(Thread.currentThread().getName());
        sbV.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
        C0663c.T(sbV.toString());
        throw null;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.Collection] */
    public final void e() {
        Function2 function2 = this.f10967d;
        l.f(l.f10936a);
        synchronized (l.c) {
            l.f10942h = kotlin.collections.s.R0(l.f10942h, function2);
        }
        this.f10970g = new f(function2);
    }
}
