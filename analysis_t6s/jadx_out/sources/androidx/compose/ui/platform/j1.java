package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.AbstractC0695p;
import androidx.compose.runtime.C0700s;
import com.ugreen.iot.R;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ViewGroup.LayoutParams f11966a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:23:0x008b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0090  */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.Collection] */
    public static final h1 a(AbstractC0794a abstractC0794a, AbstractC0695p abstractC0695p, androidx.compose.runtime.internal.a aVar) {
        r rVar;
        C0700s c0700s;
        h1 h1Var;
        if (AbstractC0815k0.f11968a.compareAndSet(false, true)) {
            final kotlinx.coroutines.channels.c cVarA = kotlinx.coroutines.channels.l.a(1, 6, null);
            kotlinx.coroutines.D.A(kotlinx.coroutines.D.c((kotlin.coroutines.h) S.f11865m.getValue()), null, null, new GlobalSnapshotManager$ensureStarted$1(cVarA, null), 3);
            Function1 function1 = new Function1() { // from class: androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$2
                {
                    super(1);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m337invoke(Object obj) {
                    if (AbstractC0815k0.f11969b.compareAndSet(false, true)) {
                        cVarA.g(kotlin.m.f33901a);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m337invoke(obj);
                    return kotlin.m.f33901a;
                }
            };
            synchronized (androidx.compose.runtime.snapshots.l.c) {
                androidx.compose.runtime.snapshots.l.f10943i = kotlin.collections.s.R0(androidx.compose.runtime.snapshots.l.f10943i, function1);
            }
            androidx.compose.runtime.snapshots.l.a();
        }
        if (abstractC0794a.getChildCount() > 0) {
            View childAt = abstractC0794a.getChildAt(0);
            if (childAt instanceof r) {
                rVar = (r) childAt;
            }
            if (rVar == null) {
                rVar = new r(abstractC0794a.getContext(), abstractC0695p.h());
                abstractC0794a.addView(rVar.getView(), f11966a);
            }
            Function1 function2 = AbstractC0825p0.f11982a;
            c0700s = new C0700s(abstractC0695p, new androidx.compose.ui.node.o0(rVar.getRoot()));
            Object tag = rVar.getView().getTag(R.id.wrapped_composition_tag);
            h1Var = tag instanceof h1 ? (h1) tag : null;
            if (h1Var == null) {
                h1Var = new h1(rVar, c0700s);
                rVar.getView().setTag(R.id.wrapped_composition_tag, h1Var);
            }
            h1Var.e(aVar);
            return h1Var;
        }
        abstractC0794a.removeAllViews();
        rVar = null;
        if (rVar == null) {
            rVar = new r(abstractC0794a.getContext(), abstractC0695p.h());
            abstractC0794a.addView(rVar.getView(), f11966a);
        }
        Function1 function3 = AbstractC0825p0.f11982a;
        c0700s = new C0700s(abstractC0695p, new androidx.compose.ui.node.o0(rVar.getRoot()));
        Object tag2 = rVar.getView().getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof h1) {
        }
        if (h1Var == null) {
            h1Var = new h1(rVar, c0700s);
            rVar.getView().setTag(R.id.wrapped_composition_tag, h1Var);
        }
        h1Var.e(aVar);
        return h1Var;
    }
}
