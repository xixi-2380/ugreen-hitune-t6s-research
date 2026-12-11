package io.mimi.sdk.testflow.steps.setup.testtype;

import Db.C0194w;
import Db.C0195x;
import Db.C0196y;
import Db.i0;
import Db.j0;
import Db.k0;
import Db.l0;
import Q3.l;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import com.ugreen.iot.R;
import io.mimi.sdk.testflow.activity.TestType;
import io.mimi.sdk.ux.flow.n;
import io.mimi.sdk.ux.flow.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import kotlin.collections.E;
import kotlin.collections.p;
import kotlin.collections.y;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.InterfaceC1944d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends Hb.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p051dc.a f32455l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p051dc.a f32456m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final InterfaceC1944d f32457n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TestTypeDetailContentSection f32458o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final i0 f32459p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final k0 f32460q;

    /* JADX WARN: Illegal instructions before constructor call */
    public d(Context ctx, p051dc.a aVar, p051dc.a aVar2) {
        kotlin.jvm.internal.h.g(ctx, "ctx");
        String string = ctx.getString(R.string.mimi_flow_setup_title);
        kotlin.jvm.internal.h.f(string, "ctx.getString(R.string.mimi_flow_setup_title)");
        super(new Hb.b(new n(new q(string, 4), null, null, 30)));
        this.f32455l = aVar;
        this.f32456m = aVar2;
        this.f32457n = k.f33897a.b(TestTypeDetailContentSection.class);
        this.f32459p = new i0(1);
        this.f32460q = new k0(1);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f32457n;
    }

    @Override // io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d e() {
        return null;
    }

    @Override // Hb.a, io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d f() {
        return null;
    }

    @Override // Hb.a, io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        super.h(activity, aVar, aVar2, aVar3);
        kotlin.jvm.internal.h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.testflow.steps.setup.testtype.TestTypeDetailContentSection");
        this.f32458o = (TestTypeDetailContentSection) aVar2;
        final p051dc.a aVar4 = new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.testtype.TestTypeDetailStep$onCreate$btnTap$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m689invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m689invoke() {
                this.this$0.f32456m.invoke();
                d dVar = this.this$0;
                k0 k0Var = dVar.f32460q;
                TestType testType = (TestType) dVar.f32455l.invoke();
                k0Var.getClass();
                kotlin.jvm.internal.h.g(testType, "testType");
                ((io.mimi.sdk.core.internal.analytics.d) k0Var.f1021a).a(new C0196y(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), testType)), null);
            }
        };
        final TestTypeDetailContentSection testTypeDetailContentSection = this.f32458o;
        if (testTypeDetailContentSection == null) {
            kotlin.jvm.internal.h.n("contentSection");
            throw null;
        }
        final TestType type = (TestType) this.f32455l.invoke();
        kotlin.jvm.internal.h.g(type, "type");
        b bVarC = l.c(type);
        View viewB = testTypeDetailContentSection.b();
        int i3 = R.id.actionBtn;
        Button button = (Button) p095h3.d.t(R.id.actionBtn, viewB);
        if (button != null) {
            i3 = R.id.explainerTv;
            TextView textView = (TextView) p095h3.d.t(R.id.explainerTv, viewB);
            if (textView != null) {
                i3 = R.id.mtAnnotationAboveTv;
                if (((TextView) p095h3.d.t(R.id.mtAnnotationAboveTv, viewB)) != null) {
                    i3 = R.id.mtAnnotationBelowTv;
                    if (((TextView) p095h3.d.t(R.id.mtAnnotationBelowTv, viewB)) != null) {
                        i3 = R.id.mtBottomIv;
                        if (((ImageView) p095h3.d.t(R.id.mtBottomIv, viewB)) != null) {
                            i3 = R.id.mtGirlIv;
                            if (((ImageView) p095h3.d.t(R.id.mtGirlIv, viewB)) != null) {
                                i3 = R.id.mtMiddle;
                                if (((Guideline) p095h3.d.t(R.id.mtMiddle, viewB)) != null) {
                                    i3 = R.id.mtSmallGirlIv;
                                    if (((ImageView) p095h3.d.t(R.id.mtSmallGirlIv, viewB)) != null) {
                                        i3 = R.id.mtSmallGuyIv;
                                        if (((ImageView) p095h3.d.t(R.id.mtSmallGuyIv, viewB)) != null) {
                                            i3 = R.id.mtTopIv;
                                            if (((ImageView) p095h3.d.t(R.id.mtTopIv, viewB)) != null) {
                                                i3 = R.id.pttAnnotationAboveTv;
                                                if (((TextView) p095h3.d.t(R.id.pttAnnotationAboveTv, viewB)) != null) {
                                                    i3 = R.id.pttAnnotationBelowTv;
                                                    if (((TextView) p095h3.d.t(R.id.pttAnnotationBelowTv, viewB)) != null) {
                                                        i3 = R.id.pttBottomIv;
                                                        if (((ImageView) p095h3.d.t(R.id.pttBottomIv, viewB)) != null) {
                                                            i3 = R.id.pttGirlIv;
                                                            if (((ImageView) p095h3.d.t(R.id.pttGirlIv, viewB)) != null) {
                                                                i3 = R.id.pttMiddle;
                                                                if (((Guideline) p095h3.d.t(R.id.pttMiddle, viewB)) != null) {
                                                                    i3 = R.id.pttTopIv;
                                                                    if (((ImageView) p095h3.d.t(R.id.pttTopIv, viewB)) != null) {
                                                                        i3 = R.id.subtitleTv;
                                                                        TextView textView2 = (TextView) p095h3.d.t(R.id.subtitleTv, viewB);
                                                                        if (textView2 != null) {
                                                                            i3 = R.id.titleTv;
                                                                            TextView textView3 = (TextView) p095h3.d.t(R.id.titleTv, viewB);
                                                                            if (textView3 != null) {
                                                                                textView3.setText(bVarC.f32451a);
                                                                                textView2.setText(bVarC.f32452b);
                                                                                textView.setText(bVarC.c);
                                                                                Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
                                                                                io.mimi.sdk.ux.util.e.c(button, new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.testtype.TestTypeDetailContentSection$init$1$1
                                                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                                    {
                                                                                        super(0);
                                                                                    }

                                                                                    @Override // p051dc.a
                                                                                    public /* bridge */ /* synthetic */ Object invoke() {
                                                                                        m688invoke();
                                                                                        return m.f33901a;
                                                                                    }

                                                                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                                                    public final void m688invoke() {
                                                                                        aVar4.invoke();
                                                                                        j0 j0Var = testTypeDetailContentSection.c;
                                                                                        TestType testType = type;
                                                                                        j0Var.getClass();
                                                                                        kotlin.jvm.internal.h.g(testType, "testType");
                                                                                        ((io.mimi.sdk.core.internal.analytics.d) j0Var.f1018a).a(new C0195x(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), testType)), null);
                                                                                    }
                                                                                });
                                                                                TestType[] testTypeArrValues = TestType.values();
                                                                                ArrayList arrayList = new ArrayList();
                                                                                for (TestType testType : testTypeArrValues) {
                                                                                    if (testType != type) {
                                                                                        arrayList.add(testType);
                                                                                    }
                                                                                }
                                                                                ArrayList arrayList2 = new ArrayList();
                                                                                Iterator it = arrayList.iterator();
                                                                                while (it.hasNext()) {
                                                                                    y.l0(p.P0(l.c((TestType) it.next()).f32453d), arrayList2);
                                                                                }
                                                                                Iterator it2 = arrayList2.iterator();
                                                                                while (it2.hasNext()) {
                                                                                    View viewFindViewById = testTypeDetailContentSection.f32602a.findViewById(((Number) it2.next()).intValue());
                                                                                    kotlin.jvm.internal.h.f(viewFindViewById, "view.findViewById<View>(viewIdToHide)");
                                                                                    viewFindViewById.setVisibility(8);
                                                                                }
                                                                                return;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewB.getResources().getResourceName(i3)));
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void o() {
        i0 i0Var = this.f32459p;
        i0Var.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) i0Var.f1015a).a(new C0194w(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J())), null);
    }
}
