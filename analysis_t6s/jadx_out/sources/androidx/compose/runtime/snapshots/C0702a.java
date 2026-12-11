package androidx.compose.runtime.snapshots;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.runtime.snapshots.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0702a extends C0703b {
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    public C0702a(int i3, k kVar) {
        Function1 function1;
        synchronized (l.c) {
            final ?? r3 = l.f10943i;
            function1 = (Function1) kotlin.collections.s.V0(r3);
            function1 = function1 == null ? new Function1() { // from class: androidx.compose.runtime.snapshots.GlobalSnapshot$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m286invoke(obj);
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m286invoke(Object obj) {
                    List<Function1> list = r3;
                    int size = list.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        list.get(i10).invoke(obj);
                    }
                }
            } : function1;
        }
        super(i3, kVar, null, function1);
    }

    @Override // androidx.compose.runtime.snapshots.C0703b
    public final C0703b B(final Function1 function1, final Function1 function2) {
        return (C0703b) ((g) l.f(new SnapshotKt$takeNewSnapshot$1(new Function1() { // from class: androidx.compose.runtime.snapshots.GlobalSnapshot$takeNestedMutableSnapshot$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final C0703b invoke(k kVar) {
                int i3;
                synchronized (l.c) {
                    i3 = l.f10939e;
                    l.f10939e = i3 + 1;
                }
                return new C0703b(i3, kVar, function1, function2);
            }
        })));
    }

    @Override // androidx.compose.runtime.snapshots.C0703b, androidx.compose.runtime.snapshots.g
    public final void c() {
        synchronized (l.c) {
            int i3 = this.f10927d;
            if (i3 >= 0) {
                l.u(i3);
                this.f10927d = -1;
            }
        }
    }

    @Override // androidx.compose.runtime.snapshots.C0703b, androidx.compose.runtime.snapshots.g
    public final void k() {
        q.d();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.C0703b, androidx.compose.runtime.snapshots.g
    public final void l() {
        q.d();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.C0703b, androidx.compose.runtime.snapshots.g
    public final void m() {
        l.a();
    }

    @Override // androidx.compose.runtime.snapshots.C0703b, androidx.compose.runtime.snapshots.g
    public final g t(final Function1 function1) {
        return (g) l.f(new SnapshotKt$takeNewSnapshot$1(new Function1() { // from class: androidx.compose.runtime.snapshots.GlobalSnapshot$takeNestedSnapshot$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final C0706e invoke(k kVar) {
                int i3;
                synchronized (l.c) {
                    i3 = l.f10939e;
                    l.f10939e = i3 + 1;
                }
                return new C0706e(i3, kVar, function1);
            }
        }));
    }

    @Override // androidx.compose.runtime.snapshots.C0703b
    public final q v() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}
