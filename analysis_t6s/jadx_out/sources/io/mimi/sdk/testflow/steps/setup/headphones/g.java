package io.mimi.sdk.testflow.steps.setup.headphones;

import Db.L;
import Db.S;
import Db.T;
import Db.l0;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.M;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.N;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.ugreen.iot.R;
import io.mimi.sdk.core.model.headphones.Headphone;
import io.mimi.sdk.testflow.activity.TestFlowActivity;
import io.mimi.sdk.testflow.flowfactory.MutableInterruptionData;
import io.mimi.sdk.testflow.shared.InterruptionDialogManager;
import io.mimi.sdk.testflow.shared.i;
import io.mimi.sdk.testflow.steps.analytics.Reason;
import io.mimi.sdk.ux.flow.ButtonFooterSection;
import io.mimi.sdk.ux.flow.n;
import io.mimi.sdk.ux.flow.q;
import io.mimi.sdk.ux.flow.view.StepFragment;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.InterfaceC1944d;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;
import p107i.C1754g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends Hb.a {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final /* synthetic */ int f32412G = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public x0 f32413A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f32414B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public StepFragment f32415C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public Context f32416D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public SetUpHeadphonesSelectionContentSection f32417E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public ButtonFooterSection f32418F;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function1 f32419l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Ib.a f32420m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Ib.c f32421n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Ib.c f32422o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Ib.c f32423p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Ib.c f32424q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Ib.c f32425r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Ib.c f32426s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Ib.b f32427t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Ib.b f32428u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final InterfaceC1944d f32429v;
    public final N w;
    public final N x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final b f32430y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Headphone f32431z;

    public g(TestFlowActivity testFlowActivity, Function1 function1, Ib.a aVar, Ib.c cVar, Ib.c cVar2, Ib.c cVar3, Ib.c cVar4, Ib.c cVar5, Ib.c cVar6, Ib.b bVar, Ib.b bVar2) {
        String string = testFlowActivity.getString(R.string.mimi_flow_setup_headphone_selection_header);
        String string2 = testFlowActivity.getString(R.string.mimi_flow_setup_title);
        h.f(string2, "context.getString(R.string.mimi_flow_setup_title)");
        q qVar = new q(string2, 4);
        String string3 = testFlowActivity.getString(R.string.mimi_generic_action_next);
        h.f(string, "getString(R.string.mimi_…adphone_selection_header)");
        h.f(string3, "getString(R.string.mimi_generic_action_next)");
        super(new Hb.b(new n(qVar, string, string3, 24)));
        this.f32419l = function1;
        this.f32420m = aVar;
        this.f32421n = cVar;
        this.f32422o = cVar2;
        this.f32423p = cVar3;
        this.f32424q = cVar4;
        this.f32425r = cVar5;
        this.f32426s = cVar6;
        this.f32427t = bVar;
        this.f32428u = bVar2;
        this.f32429v = k.f33897a.b(SetUpHeadphonesSelectionContentSection.class);
        this.w = new N(EmptyList.INSTANCE);
        N n6 = new N(null);
        this.x = n6;
        this.f32430y = new b(n6, new SetUpHeadphonesSelectionStep$headphonesAdapter$1(this), new Function1() { // from class: io.mimi.sdk.testflow.steps.setup.headphones.SetUpHeadphonesSelectionStep$headphonesAdapter$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return m.f33901a;
            }

            public final void invoke(int i3) {
                g gVar = this.this$0;
                N n8 = gVar.x;
                List list = (List) gVar.w.d();
                n8.h(list != null ? (Headphone) list.get(i3) : null);
            }
        });
        this.f32431z = new Headphone(null, Headphone.ConnectionType.OTHER, null, null, null, null, null);
    }

    public static final void p(final g gVar) {
        Context context = gVar.f32416D;
        if (context == null) {
            h.n("ctx");
            throw null;
        }
        C1754g c1754g = new C1754g(context, R.style.Dialog_Mimi);
        c1754g.b(R.string.mimi_flow_setup_headphone_selection_alert_retry_title);
        c1754g.a(R.string.mimi_flow_setup_headphone_selection_alert_retry_message);
        final int i3 = 0;
        c1754g.setPositiveButton(R.string.mimi_flow_setup_headphone_selection_alert_retry_action_continue, new DialogInterface.OnClickListener(gVar) { // from class: io.mimi.sdk.testflow.steps.setup.headphones.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g f32410b;

            {
                this.f32410b = gVar;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                switch (i3) {
                    case 0:
                        g this$0 = this.f32410b;
                        h.g(this$0, "this$0");
                        dialogInterface.dismiss();
                        this$0.s(true);
                        return;
                    default:
                        g this$1 = this.f32410b;
                        h.g(this$1, "this$0");
                        this$1.f32420m.c(Reason.HEADPHONE_LOAD_FAILURE);
                        dialogInterface.dismiss();
                        StepFragment stepFragment = this$1.f32415C;
                        if (stepFragment != null) {
                            stepFragment.requireActivity().finish();
                            return;
                        } else {
                            h.n("view");
                            throw null;
                        }
                }
            }
        });
        final int i10 = 1;
        c1754g.setNegativeButton(R.string.mimi_flow_setup_headphone_selection_alert_retry_action_exit, new DialogInterface.OnClickListener(gVar) { // from class: io.mimi.sdk.testflow.steps.setup.headphones.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g f32410b;

            {
                this.f32410b = gVar;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                switch (i10) {
                    case 0:
                        g this$0 = this.f32410b;
                        h.g(this$0, "this$0");
                        dialogInterface.dismiss();
                        this$0.s(true);
                        return;
                    default:
                        g this$1 = this.f32410b;
                        h.g(this$1, "this$0");
                        this$1.f32420m.c(Reason.HEADPHONE_LOAD_FAILURE);
                        dialogInterface.dismiss();
                        StepFragment stepFragment = this$1.f32415C;
                        if (stepFragment != null) {
                            stepFragment.requireActivity().finish();
                            return;
                        } else {
                            h.n("view");
                            throw null;
                        }
                }
            }
        });
        c1754g.c();
    }

    public static final void q(g gVar, boolean z10) {
        if (z10) {
            gVar.x.h(null);
        }
        SetUpHeadphonesSelectionContentSection setUpHeadphonesSelectionContentSection = gVar.f32417E;
        if (setUpHeadphonesSelectionContentSection == null) {
            h.n("contentSection");
            throw null;
        }
        Eb.d dVar = setUpHeadphonesSelectionContentSection.c;
        if (dVar == null) {
            h.n("binding");
            throw null;
        }
        ((ShimmerFrameLayout) dVar.f1367g.f1379b).setVisibility(z10 ? 0 : 8);
        ((ShimmerFrameLayout) dVar.j.f1361b).setVisibility(z10 ? 0 : 8);
        dVar.f1365e.setVisibility(!z10 ? 0 : 8);
        dVar.f1368h.setVisibility(z10 ? 8 : 0);
    }

    public static final void r(g gVar) {
        boolean zB = h.b(gVar.x.d(), gVar.f32431z);
        SetUpHeadphonesSelectionContentSection setUpHeadphonesSelectionContentSection = gVar.f32417E;
        if (setUpHeadphonesSelectionContentSection == null) {
            h.n("contentSection");
            throw null;
        }
        Eb.d dVar = setUpHeadphonesSelectionContentSection.c;
        if (dVar == null) {
            h.n("binding");
            throw null;
        }
        dVar.f1369i.setChecked(zB);
        dVar.f1368h.setSelected(zB);
        ButtonFooterSection buttonFooterSection = gVar.f32418F;
        if (buttonFooterSection == null) {
            h.n("footerSection");
            throw null;
        }
        buttonFooterSection.c(gVar.x.d() != null);
        gVar.f32430y.notifyDataSetChanged();
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f32429v;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0117 A[PHI: r5
  0x0117: PHI (r5v16 int) = (r5v15 int), (r5v17 int) binds: [B:23:0x0090, B:25:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // Hb.a, io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        super.h(activity, aVar, aVar2, aVar3);
        h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.testflow.steps.setup.headphones.SetUpHeadphonesSelectionContentSection");
        SetUpHeadphonesSelectionContentSection setUpHeadphonesSelectionContentSection = (SetUpHeadphonesSelectionContentSection) aVar2;
        this.f32417E = setUpHeadphonesSelectionContentSection;
        View viewB = setUpHeadphonesSelectionContentSection.b();
        int i3 = R.id._alert_icon;
        if (((ImageView) p095h3.d.t(R.id._alert_icon, viewB)) != null) {
            i3 = R.id._calibratedHeadphonesTitle;
            TextView textView = (TextView) p095h3.d.t(R.id._calibratedHeadphonesTitle, viewB);
            if (textView != null) {
                i3 = R.id._loadedHeadphonesView;
                if (((RelativeLayout) p095h3.d.t(R.id._loadedHeadphonesView, viewB)) != null) {
                    i3 = R.id._uncalibratedHeadphoneLayout;
                    if (((LinearLayout) p095h3.d.t(R.id._uncalibratedHeadphoneLayout, viewB)) != null) {
                        i3 = R.id._uncalibratedHeadphoneTitle;
                        TextView textView2 = (TextView) p095h3.d.t(R.id._uncalibratedHeadphoneTitle, viewB);
                        if (textView2 != null) {
                            i3 = R.id._uncalibratedHeadphonesTitle;
                            TextView textView3 = (TextView) p095h3.d.t(R.id._uncalibratedHeadphonesTitle, viewB);
                            if (textView3 != null) {
                                i3 = R.id._warning_text;
                                if (((LinearLayout) p095h3.d.t(R.id._warning_text, viewB)) != null) {
                                    i3 = R.id.calibratedHeadphonesRV;
                                    RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.calibratedHeadphonesRV, viewB);
                                    if (recyclerView != null) {
                                        i3 = R.id.headphoneModelName;
                                        TextView textView4 = (TextView) p095h3.d.t(R.id.headphoneModelName, viewB);
                                        if (textView4 != null) {
                                            int i10 = R.id.headphoneSkeletonView;
                                            View viewT = p095h3.d.t(R.id.headphoneSkeletonView, viewB);
                                            if (viewT != null) {
                                                int i11 = R.id._skeletonImg;
                                                View viewT2 = p095h3.d.t(R.id._skeletonImg, viewT);
                                                if (viewT2 != null) {
                                                    i11 = R.id._skeletonManufacturerName;
                                                    TextView textView5 = (TextView) p095h3.d.t(R.id._skeletonManufacturerName, viewT);
                                                    if (textView5 != null) {
                                                        TextView textView6 = (TextView) p095h3.d.t(R.id.headphoneModelName, viewT);
                                                        if (textView6 != null) {
                                                            i3 = R.id.headphoneRB;
                                                            View viewT3 = p095h3.d.t(R.id.headphoneRB, viewT);
                                                            if (viewT3 != null) {
                                                                Eb.f fVar = new Eb.f((ShimmerFrameLayout) viewT, viewT2, textView5, textView6, viewT3, 3);
                                                                i10 = R.id.uncalibratedHeadphoneItemView;
                                                                ConstraintLayout constraintLayout = (ConstraintLayout) p095h3.d.t(R.id.uncalibratedHeadphoneItemView, viewB);
                                                                if (constraintLayout != null) {
                                                                    i10 = R.id.uncalibratedHeadphoneRB;
                                                                    RadioButton radioButton = (RadioButton) p095h3.d.t(R.id.uncalibratedHeadphoneRB, viewB);
                                                                    if (radioButton != null) {
                                                                        i10 = R.id.uncalibratedSkeletonView;
                                                                        View viewT4 = p095h3.d.t(R.id.uncalibratedSkeletonView, viewB);
                                                                        if (viewT4 != null) {
                                                                            View viewT5 = p095h3.d.t(R.id.headphoneRB, viewT4);
                                                                            if (viewT5 == null) {
                                                                                throw new NullPointerException("Missing required view with ID: ".concat(viewT4.getResources().getResourceName(R.id.headphoneRB)));
                                                                            }
                                                                            setUpHeadphonesSelectionContentSection.c = new Eb.d((NestedScrollView) viewB, textView, textView2, textView3, recyclerView, textView4, fVar, constraintLayout, radioButton, new Eb.c((ShimmerFrameLayout) viewT4, viewT5, 4));
                                                                            h.e(aVar3, "null cannot be cast to non-null type io.mimi.sdk.ux.flow.ButtonFooterSection");
                                                                            this.f32418F = (ButtonFooterSection) aVar3;
                                                                            return;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        i3 = i11;
                                                    }
                                                } else {
                                                    i3 = i11;
                                                }
                                                throw new NullPointerException("Missing required view with ID: ".concat(viewT.getResources().getResourceName(i3)));
                                            }
                                            i3 = i10;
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
    public final void i() {
        super.i();
        this.f32414B = 0;
        x0 x0Var = this.f32413A;
        if (x0Var != null) {
            x0Var.a(null);
        }
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void k(StepFragment stepFragment) {
        this.f32415C = stepFragment;
        Context contextRequireContext = stepFragment.requireContext();
        h.f(contextRequireContext, "view.requireContext()");
        this.f32416D = contextRequireContext;
        M mRequireActivity = stepFragment.requireActivity();
        h.f(mRequireActivity, "fragment.requireActivity()");
        new InterruptionDialogManager(stepFragment, new io.mimi.sdk.testflow.shared.e(mRequireActivity), new i(), new MutableInterruptionData(null, 0, 3, null), null, this.f32427t, this.f32428u);
        SetUpHeadphonesSelectionContentSection setUpHeadphonesSelectionContentSection = this.f32417E;
        if (setUpHeadphonesSelectionContentSection == null) {
            h.n("contentSection");
            throw null;
        }
        Eb.d dVar = setUpHeadphonesSelectionContentSection.c;
        if (dVar == null) {
            h.n("binding");
            throw null;
        }
        RecyclerView recyclerView = dVar.f1365e;
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(1, false));
        recyclerView.setAdapter(this.f32430y);
        dVar.f1368h.setOnClickListener(new J7.b(this, 22));
        ButtonFooterSection buttonFooterSection = this.f32418F;
        if (buttonFooterSection == null) {
            h.n("footerSection");
            throw null;
        }
        buttonFooterSection.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.headphones.SetUpHeadphonesSelectionStep$setupViews$1$3
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m679invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m679invoke() {
                String id2;
                String displayName;
                g gVar = this.this$0;
                gVar.f32419l.invoke(gVar.x.d());
                this.this$0.d().j(io.mimi.sdk.ux.flow.i.f32578a);
                g gVar2 = this.this$0;
                boolean z10 = !h.b(gVar2.x.d(), gVar2.f32431z);
                g gVar3 = this.this$0;
                Ib.c cVar = gVar3.f32424q;
                Headphone headphone = (Headphone) gVar3.x.d();
                cVar.getClass();
                LinkedHashMap linkedHashMapU = E.U(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.N(new Pair("calibrated", Boolean.valueOf(z10)))), cVar.f2770b));
                if (headphone != null && (displayName = headphone.getDisplayName()) != null) {
                    linkedHashMapU.put("headphones", displayName);
                }
                if (headphone != null && (id2 = headphone.getId()) != null) {
                    linkedHashMapU.put("headphones_id", id2);
                }
                ((io.mimi.sdk.core.internal.analytics.d) cVar.c).a(new T(linkedHashMapU), null);
            }
        });
        StepFragment stepFragment2 = this.f32415C;
        if (stepFragment2 == null) {
            h.n("view");
            throw null;
        }
        this.w.e(stepFragment2.getViewLifecycleOwner(), new f(new Function1() { // from class: io.mimi.sdk.testflow.steps.setup.headphones.SetUpHeadphonesSelectionStep$setupObservables$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<Headphone>) obj);
                return m.f33901a;
            }

            public final void invoke(List<Headphone> list) {
                g gVar = this.this$0;
                gVar.f32430y.f32398d = list;
                g.r(gVar);
            }
        }));
        StepFragment stepFragment3 = this.f32415C;
        if (stepFragment3 == null) {
            h.n("view");
            throw null;
        }
        this.x.e(stepFragment3.getViewLifecycleOwner(), new f(new Function1() { // from class: io.mimi.sdk.testflow.steps.setup.headphones.SetUpHeadphonesSelectionStep$setupObservables$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Headphone) obj);
                return m.f33901a;
            }

            public final void invoke(Headphone headphone) {
                g.r(this.this$0);
            }
        }));
        StepFragment stepFragment4 = this.f32415C;
        if (stepFragment4 != null) {
            this.f32413A = D.A(A.h(stepFragment4), null, null, new SetUpHeadphonesSelectionStep$loadHeadphones$1(this, false, null), 3);
        } else {
            h.n("view");
            throw null;
        }
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void o() {
        Ib.c cVar = this.f32421n;
        cVar.getClass();
        S s10 = new S(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), cVar.f2770b));
        io.mimi.sdk.core.internal.analytics.d dVar = (io.mimi.sdk.core.internal.analytics.d) cVar.c;
        dVar.getClass();
        dVar.a(s10, s10.c);
    }

    public final void s(boolean z10) {
        SetUpHeadphonesSelectionContentSection setUpHeadphonesSelectionContentSection = this.f32417E;
        if (setUpHeadphonesSelectionContentSection == null) {
            h.n("contentSection");
            throw null;
        }
        Eb.d dVar = setUpHeadphonesSelectionContentSection.c;
        if (dVar == null) {
            h.n("binding");
            throw null;
        }
        dVar.f1369i.setChecked(true);
        dVar.f1368h.setSelected(true);
        this.x.h(this.f32431z);
        if (z10) {
            t(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.headphones.SetUpHeadphonesSelectionStep$selectUncalibratedHeadphones$2
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m678invoke();
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m678invoke() {
                    g gVar = this.this$0;
                    int i3 = g.f32412G;
                    gVar.d().j(io.mimi.sdk.ux.flow.i.f32578a);
                }
            });
        } else {
            t(null);
        }
    }

    public final void t(p051dc.a aVar) {
        Context context = this.f32416D;
        if (context == null) {
            h.n("ctx");
            throw null;
        }
        C1754g c1754g = new C1754g(context, R.style.Dialog_Mimi);
        c1754g.f30957a.f30920m = false;
        c1754g.b(R.string.mimi_flow_setup_headphone_selection_alert_uncalibrated_title);
        c1754g.a(R.string.mimi_flow_setup_headphone_selection_alert_uncalibrated_message);
        c1754g.setPositiveButton(R.string.mimi_flow_setup_headphone_selection_alert_uncalibrated_action_continue, new io.mimi.sdk.profile.m(aVar, 4));
        c1754g.c();
        Ib.c cVar = this.f32426s;
        cVar.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) cVar.c).a(new L(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), cVar.f2770b)), null);
    }
}
