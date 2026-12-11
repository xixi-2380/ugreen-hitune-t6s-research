package androidx.compose.ui.node;

import java.util.Arrays;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.snapshots.u f11725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f11726b = new Function1() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLookaheadMeasure$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((B) obj);
            return kotlin.m.f33901a;
        }

        public final void invoke(B b10) {
            if (b10.A()) {
                B.M(b10, false, 3);
            }
        }
    };
    public final Function1 c = new Function1() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingMeasure$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((B) obj);
            return kotlin.m.f33901a;
        }

        public final void invoke(B b10) {
            if (b10.A()) {
                B.O(b10, false, 3);
            }
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f11727d = new Function1() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingSemantics$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((B) obj);
            return kotlin.m.f33901a;
        }

        public final void invoke(B b10) {
            if (b10.A()) {
                b10.y();
            }
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f11728e = new Function1() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((B) obj);
            return kotlin.m.f33901a;
        }

        public final void invoke(B b10) {
            if (b10.A()) {
                b10.N(false);
            }
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f11729f = new Function1() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayoutModifier$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((B) obj);
            return kotlin.m.f33901a;
        }

        public final void invoke(B b10) {
            if (b10.A()) {
                b10.N(false);
            }
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f11730g = new Function1() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayoutModifierInLookahead$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((B) obj);
            return kotlin.m.f33901a;
        }

        public final void invoke(B b10) {
            if (b10.A()) {
                b10.L(false);
            }
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f11731h = new Function1() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLookahead$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((B) obj);
            return kotlin.m.f33901a;
        }

        public final void invoke(B b10) {
            if (b10.A()) {
                b10.L(false);
            }
        }
    };

    public h0(Function1 function1) {
        this.f11725a = new androidx.compose.runtime.snapshots.u(function1);
    }

    public final void a() {
        androidx.compose.runtime.snapshots.u uVar = this.f11725a;
        OwnerSnapshotObserver$clearInvalidObservations$1 ownerSnapshotObserver$clearInvalidObservations$1 = new Function1() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$clearInvalidObservations$1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Object obj) {
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope");
                return Boolean.valueOf(!((g0) obj).R());
            }
        };
        synchronized (uVar.f10969f) {
            try {
                androidx.compose.runtime.collection.d dVar = uVar.f10969f;
                int i3 = dVar.c;
                int i10 = 0;
                for (int i11 = 0; i11 < i3; i11++) {
                    androidx.compose.runtime.snapshots.t tVar = (androidx.compose.runtime.snapshots.t) dVar.f10719a[i11];
                    tVar.e(ownerSnapshotObserver$clearInvalidObservations$1);
                    if (!(tVar.f10960f.f8096e != 0)) {
                        i10++;
                    } else if (i10 > 0) {
                        Object[] objArr = dVar.f10719a;
                        objArr[i11 - i10] = objArr[i11];
                    }
                }
                int i12 = i3 - i10;
                Arrays.fill(dVar.f10719a, i12, i3, (Object) null);
                dVar.c = i12;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(g0 g0Var, Function1 function1, p051dc.a aVar) {
        this.f11725a.d(g0Var, function1, aVar);
    }
}
