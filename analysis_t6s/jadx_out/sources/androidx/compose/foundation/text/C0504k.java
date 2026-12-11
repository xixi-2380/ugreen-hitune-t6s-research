package androidx.compose.foundation.text;

import androidx.compose.ui.layout.AbstractC0745b;
import androidx.compose.ui.layout.InterfaceC0756m;
import androidx.compose.ui.layout.U;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.foundation.text.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0504k implements androidx.compose.ui.layout.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I f9243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f9244b;
    public final /* synthetic */ androidx.compose.ui.text.input.w c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.text.input.q f9245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ T.b f9246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f9247f;

    public C0504k(I i3, Function1 function1, androidx.compose.ui.text.input.w wVar, androidx.compose.ui.text.input.q qVar, T.b bVar, int i10) {
        this.f9243a = i3;
        this.f9244b = function1;
        this.c = wVar;
        this.f9245d = qVar;
        this.f9246e = bVar;
        this.f9247f = i10;
    }

    @Override // androidx.compose.ui.layout.H
    public final androidx.compose.ui.layout.I a(androidx.compose.ui.layout.J j, List list, long j2) {
        I i3 = this.f9243a;
        androidx.compose.runtime.snapshots.g gVarH = androidx.compose.runtime.snapshots.l.h((androidx.compose.runtime.snapshots.g) androidx.compose.runtime.snapshots.l.f10937b.get(), null, false);
        try {
            androidx.compose.runtime.snapshots.g gVarJ = gVarH.j();
            try {
                J jD = i3.d();
                androidx.compose.ui.text.z zVar = jD != null ? jD.f9217a : null;
                androidx.compose.runtime.snapshots.g.p(gVarJ);
                gVarH.c();
                androidx.compose.ui.text.z zVarA = i3.f9198a.a(j2, j.getLayoutDirection(), zVar);
                long j3 = zVarA.c;
                Triple triple = new Triple(Integer.valueOf((int) (j3 >> 32)), Integer.valueOf((int) (j3 & 4294967295L)), zVarA);
                int iIntValue = ((Number) triple.component1()).intValue();
                int iIntValue2 = ((Number) triple.component2()).intValue();
                androidx.compose.ui.text.z zVar2 = (androidx.compose.ui.text.z) triple.component3();
                if (!kotlin.jvm.internal.h.b(zVar, zVar2)) {
                    i3.f9205i.setValue(new J(zVar2));
                    i3.f9210p = false;
                    this.f9244b.invoke(zVar2);
                    AbstractC0498e.t(i3, this.c, this.f9245d);
                }
                i3.f9203g.setValue(new T.e(this.f9246e.b0(this.f9247f == 1 ? AbstractC0498e.m(zVar2.e(0)) : 0)));
                return j.S(iIntValue, iIntValue2, kotlin.collections.E.O(new Pair(AbstractC0745b.f11493a, Integer.valueOf(p078fc.b.X(zVar2.f12470d))), new Pair(AbstractC0745b.f11494b, Integer.valueOf(p078fc.b.X(zVar2.f12471e)))), new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1$1$2$measure$2
                    public final void invoke(U u3) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((U) obj);
                        return kotlin.m.f33901a;
                    }
                });
            } catch (Throwable th) {
                androidx.compose.runtime.snapshots.g.p(gVarJ);
                throw th;
            }
        } catch (Throwable th2) {
            gVarH.c();
            throw th2;
        }
    }

    @Override // androidx.compose.ui.layout.H
    public final int b(InterfaceC0756m interfaceC0756m, List list, int i3) {
        I i10 = this.f9243a;
        i10.f9198a.b(interfaceC0756m.getLayoutDirection());
        androidx.compose.ui.text.j jVar = i10.f9198a.j;
        if (jVar != null) {
            return AbstractC0498e.m(jVar.b());
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }
}
