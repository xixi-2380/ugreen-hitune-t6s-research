package com.ugreen.iot.ui.fragment.datamanager;

import F9.H;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.F;
import androidx.activity.G;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.M;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.C0963v;
import androidx.p011lifecycle.InterfaceC0956n;
import androidx.p011lifecycle.n0;
import androidx.p011lifecycle.o0;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.ugreen.common.aiutils.AiPathConstants;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.C1560y;
import com.ugreen.iot.viewModel.V;
import com.ugreen.uikit.widget.UCheckBox;
import com.ugreen.uikit.widget.UPageTitleLayout;
import com.ugreen.uikit.widget.UStateView;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.y;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.flow.T0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/fragment/datamanager/LanguagePackFragment;", "Lcom/ugreen/iot/base/p;", "LF9/H;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LanguagePackFragment extends com.ugreen.iot.base.p<H> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C1560y f28687i;
    public final I2.b j;
    public final Lazy k;

    public LanguagePackFragment() {
        j jVar = new j(0);
        final p051dc.a aVar = new p051dc.a() { // from class: com.ugreen.iot.ui.fragment.datamanager.LanguagePackFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.fragment.app.H invoke() {
                return this;
            }
        };
        final Lazy lazyC = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: com.ugreen.iot.ui.fragment.datamanager.LanguagePackFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final o0 invoke() {
                return (o0) aVar.invoke();
            }
        });
        final p051dc.a aVar2 = null;
        this.j = new I2.b(kotlin.jvm.internal.k.f33897a.b(V.class), new p051dc.a() { // from class: com.ugreen.iot.ui.fragment.datamanager.LanguagePackFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return ((o0) lazyC.getValue()).getViewModelStore();
            }
        }, jVar, new p051dc.a() { // from class: com.ugreen.iot.ui.fragment.datamanager.LanguagePackFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar3 = aVar2;
                if (aVar3 != null && (cVar = (C0.c) aVar3.invoke()) != null) {
                    return cVar;
                }
                o0 o0Var = (o0) lazyC.getValue();
                InterfaceC0956n interfaceC0956n = o0Var instanceof InterfaceC0956n ? (InterfaceC0956n) o0Var : null;
                return interfaceC0956n != null ? interfaceC0956n.getDefaultViewModelCreationExtras() : C0.a.f521b;
            }
        });
        this.k = kotlin.d.b(new p051dc.a() { // from class: com.ugreen.iot.ui.fragment.datamanager.k
            @Override // p051dc.a
            public final Object invoke() {
                AiPathConstants aiPathConstants = AiPathConstants.INSTANCE;
                Context contextRequireContext = this.f28708a.requireContext();
                kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
                return aiPathConstants.getLanguagePackParentDir(contextRequireContext);
            }
        });
    }

    @Override // com.ugreen.iot.ui.fragment.c
    public final void m() {
        D.A(A.h(this), null, null, new LanguagePackFragment$initObserver$1(this, null), 3);
        D.A(A.h(this), null, null, new LanguagePackFragment$initObserver$2(this, null), 3);
        D.A(A.h(this), null, null, new LanguagePackFragment$initObserver$3(this, null), 3);
    }

    @Override // com.ugreen.iot.base.p, com.ugreen.iot.ui.fragment.c
    public final void n() {
        F onBackPressedDispatcher;
        super.n();
        String string = getString(R.string.language_packs);
        Lazy lazy = this.f28374g;
        ((UPageTitleLayout) lazy.getValue()).setTitle(string);
        ((UPageTitleLayout) lazy.getValue()).setRightFirstIconRes(R.drawable.ic_uikit_more);
        ((UPageTitleLayout) lazy.getValue()).setOnRightFirstClickListener(new m(this, 1));
        p015b1.a aVar = this.f28375h;
        kotlin.jvm.internal.h.d(aVar);
        H h10 = (H) aVar;
        Eb.f fVar = h10.c;
        ((LinearLayout) fVar.c).setOnClickListener(new l(this, h10, 0));
        ((UCheckBox) fVar.f1382f).setOnClickListener(new l(this, h10, 1));
        SmartRefreshLayout smartRefreshLayout = h10.f1816e;
        smartRefreshLayout.f25884B = true;
        smartRefreshLayout.s(false);
        smartRefreshLayout.f25912W = new a(this, smartRefreshLayout);
        RecyclerView recyclerView = h10.f1815d;
        com.ugreen.common.utils.g.j(recyclerView, k(8), 6);
        C1560y c1560y = new C1560y();
        this.f28687i = c1560y;
        c1560y.f28332e = new LanguagePackFragment$initView$1$4$1(this);
        c1560y.c = new b(this, 1);
        c1560y.f28331d = new LanguagePackFragment$initView$1$4$3(this);
        recyclerView.setAdapter(c1560y);
        if (((Number) ((T0) u().f29187i.getValue()).getValue()).intValue() == 2) {
            u().f29183e.d(1, "pageTypeFlow");
            u().n(0);
        }
        p015b1.a aVar2 = this.f28375h;
        kotlin.jvm.internal.h.d(aVar2);
        ((H) aVar2).f1817f.setOnClickListener(new m(this, 0));
        M activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.a(this, new G(this, 5));
    }

    @Override // com.ugreen.iot.base.p
    public final p015b1.a q(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_language_pack, (ViewGroup) null, false);
        int i3 = R.id.barrierBottom;
        if (((Barrier) p095h3.d.t(R.id.barrierBottom, viewInflate)) != null) {
            i3 = R.id.barrierTop;
            if (((Barrier) p095h3.d.t(R.id.barrierTop, viewInflate)) != null) {
                i3 = R.id.bottomAction;
                ConstraintLayout constraintLayout = (ConstraintLayout) p095h3.d.t(R.id.bottomAction, viewInflate);
                if (constraintLayout != null) {
                    i3 = R.id.layoutSelect;
                    View viewT = p095h3.d.t(R.id.layoutSelect, viewInflate);
                    if (viewT != null) {
                        int i10 = R.id.flowSelectAll;
                        LinearLayout linearLayout = (LinearLayout) p095h3.d.t(R.id.flowSelectAll, viewT);
                        if (linearLayout != null) {
                            i10 = R.id.rbCheckItem;
                            UCheckBox uCheckBox = (UCheckBox) p095h3.d.t(R.id.rbCheckItem, viewT);
                            if (uCheckBox != null) {
                                i10 = R.id.selectSubTitle;
                                TextView textView = (TextView) p095h3.d.t(R.id.selectSubTitle, viewT);
                                if (textView != null) {
                                    i10 = R.id.tvSelectFile;
                                    TextView textView2 = (TextView) p095h3.d.t(R.id.tvSelectFile, viewT);
                                    if (textView2 != null) {
                                        Eb.f fVar = new Eb.f(viewT, (Object) linearLayout, (View) uCheckBox, textView, textView2, 7);
                                        i3 = R.id.recyclerView;
                                        RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.recyclerView, viewInflate);
                                        if (recyclerView != null) {
                                            i3 = R.id.refreshLayout;
                                            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) p095h3.d.t(R.id.refreshLayout, viewInflate);
                                            if (smartRefreshLayout != null) {
                                                i3 = R.id.tvBottom;
                                                AppCompatTextView appCompatTextView = (AppCompatTextView) p095h3.d.t(R.id.tvBottom, viewInflate);
                                                if (appCompatTextView != null) {
                                                    i3 = R.id.tvNotice;
                                                    TextView textView3 = (TextView) p095h3.d.t(R.id.tvNotice, viewInflate);
                                                    if (textView3 != null) {
                                                        i3 = R.id.usvEmpty;
                                                        UStateView uStateView = (UStateView) p095h3.d.t(R.id.usvEmpty, viewInflate);
                                                        if (uStateView != null) {
                                                            return new H((ConstraintLayout) viewInflate, constraintLayout, fVar, recyclerView, smartRefreshLayout, appCompatTextView, textView3, uStateView);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        throw new NullPointerException("Missing required view with ID: ".concat(viewT.getResources().getResourceName(i10)));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // com.ugreen.iot.base.p
    public final void r() {
        s();
    }

    public final void s() {
        if (((Number) ((T0) u().f29187i.getValue()).getValue()).intValue() == 2) {
            t();
            return;
        }
        M activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final void t() {
        Lazy lazy = this.f28374g;
        ((UPageTitleLayout) lazy.getValue()).setRightFirstIconRes(R.drawable.ic_uikit_more);
        ((UPageTitleLayout) lazy.getValue()).setOnRightFirstClickListener(new m(this, 1));
        p015b1.a aVar = this.f28375h;
        kotlin.jvm.internal.h.d(aVar);
        ((ConstraintLayout) ((H) aVar).c.f1379b).setVisibility(8);
        p015b1.a aVar2 = this.f28375h;
        kotlin.jvm.internal.h.d(aVar2);
        ((H) aVar2).f1818g.setVisibility(0);
        p015b1.a aVar3 = this.f28375h;
        kotlin.jvm.internal.h.d(aVar3);
        RecyclerView recyclerView = ((H) aVar3).f1815d;
        recyclerView.setPadding(recyclerView.getPaddingLeft(), k(16), recyclerView.getPaddingRight(), recyclerView.getPaddingBottom());
        C1560y c1560y = this.f28687i;
        if (c1560y == null) {
            kotlin.jvm.internal.h.n("adapter");
            throw null;
        }
        c1560y.f28333f = false;
        c1560y.notifyDataSetChanged();
        p015b1.a aVar4 = this.f28375h;
        kotlin.jvm.internal.h.d(aVar4);
        SmartRefreshLayout smartRefreshLayout = ((H) aVar4).f1816e;
        smartRefreshLayout.f25884B = true;
        smartRefreshLayout.s(false);
        p015b1.a aVar5 = this.f28375h;
        kotlin.jvm.internal.h.d(aVar5);
        ((H) aVar5).f1814b.setVisibility(8);
        u().n(0);
        u().f29183e.d(1, "pageTypeFlow");
    }

    public final V u() {
        return (V) this.j.getValue();
    }

    public final void v(List positionList, List list) {
        kotlin.jvm.internal.h.g(positionList, "positionList");
        C0963v c0963vH = A.h(this);
        Zc.e eVar = L.f35054a;
        D.A(c0963vH, kotlinx.coroutines.internal.m.f35302a, null, new LanguagePackFragment$showDeleteDialog$1(this, list, null), 2);
    }

    public final void w(boolean z10) {
        C1560y c1560y = this.f28687i;
        if (c1560y == null) {
            kotlin.jvm.internal.h.n("adapter");
            throw null;
        }
        TreeSet treeSet = c1560y.f28334g;
        if (z10) {
            CopyOnWriteArrayList copyOnWriteArrayList = c1560y.f27552a;
            if (copyOnWriteArrayList != null) {
                y.l0(p000a.a.D0(0, copyOnWriteArrayList.size()), treeSet);
            }
        } else {
            treeSet.clear();
        }
        c1560y.notifyDataSetChanged();
        V vU = u();
        C1560y c1560y2 = this.f28687i;
        if (c1560y2 != null) {
            vU.n(c1560y2.f28334g.size());
        } else {
            kotlin.jvm.internal.h.n("adapter");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0055  */
    public final void x() {
        boolean z10;
        if (this.f28687i == null) {
            return;
        }
        int iIntValue = ((Number) ((T0) u().f29186h.getValue()).getValue()).intValue();
        p015b1.a aVar = this.f28375h;
        kotlin.jvm.internal.h.d(aVar);
        ((TextView) ((H) aVar).c.f1381e).setText(getString(R.string.data_manager_select_file, Integer.valueOf(iIntValue)));
        if (iIntValue == 0) {
            z10 = false;
        } else {
            C1560y c1560y = this.f28687i;
            if (c1560y == null) {
                kotlin.jvm.internal.h.n("adapter");
                throw null;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = c1560y.f27552a;
            if (copyOnWriteArrayList == null || iIntValue != copyOnWriteArrayList.size()) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        p015b1.a aVar2 = this.f28375h;
        kotlin.jvm.internal.h.d(aVar2);
        ((UCheckBox) ((H) aVar2).c.f1382f).setChecked(z10);
        p015b1.a aVar3 = this.f28375h;
        kotlin.jvm.internal.h.d(aVar3);
        ((TextView) ((H) aVar3).c.f1380d).setText(getString(z10 ? R.string.data_manager_select_cancel : R.string.at_audio_filemanager_chooseall));
        p015b1.a aVar4 = this.f28375h;
        kotlin.jvm.internal.h.d(aVar4);
        ((H) aVar4).f1817f.setAlpha(iIntValue == 0 ? 0.3f : 1.0f);
        p015b1.a aVar5 = this.f28375h;
        kotlin.jvm.internal.h.d(aVar5);
        ((H) aVar5).f1817f.setEnabled(iIntValue > 0);
    }
}
