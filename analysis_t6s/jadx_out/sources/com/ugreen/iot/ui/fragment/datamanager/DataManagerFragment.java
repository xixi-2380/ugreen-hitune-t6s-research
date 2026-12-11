package com.ugreen.iot.ui.fragment.datamanager;

import F9.E;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.F;
import androidx.activity.G;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.C0963v;
import androidx.p011lifecycle.InterfaceC0956n;
import androidx.p011lifecycle.n0;
import androidx.p011lifecycle.o0;
import androidx.recyclerview.widget.RecyclerView;
import com.jieli.jl_rcsp.constant.Command;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.ugreen.db.room.base.db.AppDatabase;
import com.ugreen.db.room.base.model.datamanager.DMFile;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.C1546j;
import com.ugreen.iot.viewModel.C1630n;
import com.ugreen.uikit.widget.UPageTitleLayout;
import com.ugreen.uikit.widget.UStateView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.flow.T0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/fragment/datamanager/DataManagerFragment;", "Lcom/ugreen/iot/base/p;", "LF9/E;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DataManagerFragment extends com.ugreen.iot.base.p<E> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C1546j f28686i;
    public final I2.b j;

    /* JADX INFO: renamed from: com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment$onResume$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment$onResume$1", f = "DataManagerFragment.kt", l = {Command.CMD_RECEIVE_SPEECH_CANCEL, 211, 212}, m = "invokeSuspend")
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = DataManagerFragment.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x008f, code lost:
        
            if (com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment.s(r1, (java.util.List) r10, r9) == r0) goto L36;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r9.label
                kotlin.m r2 = kotlin.m.f33901a
                r3 = 0
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L36
                if (r1 == r6) goto L2a
                if (r1 == r5) goto L22
                if (r1 != r4) goto L1a
                kotlin.f.b(r10)     // Catch: java.lang.Throwable -> L17
                goto L92
            L17:
                r10 = move-exception
                goto L9d
            L1a:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L22:
                java.lang.Object r1 = r9.L$0
                com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment r1 = (com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment) r1
                kotlin.f.b(r10)     // Catch: java.lang.Throwable -> L17
                goto L85
            L2a:
                java.lang.Object r1 = r9.L$1
                android.view.View r1 = (android.view.View) r1
                java.lang.Object r6 = r9.L$0
                com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment r6 = (com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment) r6
                kotlin.f.b(r10)     // Catch: java.lang.Throwable -> L17
                goto L64
            L36:
                kotlin.f.b(r10)
                java.lang.Object r10 = r9.L$0
                kotlinx.coroutines.B r10 = (kotlinx.coroutines.B) r10
                com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment r10 = com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment.this
                b1.a r1 = r10.f28375h     // Catch: java.lang.Throwable -> L17
                kotlin.jvm.internal.h.d(r1)     // Catch: java.lang.Throwable -> L17
                F9.E r1 = (F9.E) r1     // Catch: java.lang.Throwable -> L17
                androidx.constraintlayout.widget.Group r1 = r1.f1791d     // Catch: java.lang.Throwable -> L17
                com.ugreen.iot.viewModel.n r7 = r10.u()     // Catch: java.lang.Throwable -> L17
                r9.L$0 = r10     // Catch: java.lang.Throwable -> L17
                r9.L$1 = r1     // Catch: java.lang.Throwable -> L17
                r9.label = r6     // Catch: java.lang.Throwable -> L17
                com.ugreen.db.room.base.db.DataManagerDB r6 = r7.f29249f     // Catch: java.lang.Throwable -> L17
                if (r6 == 0) goto L97
                com.ugreen.db.room.base.dao.datamanager.DMDao r6 = r6.dmDao()     // Catch: java.lang.Throwable -> L17
                java.lang.Object r6 = r6.getAll(r9)     // Catch: java.lang.Throwable -> L17
                if (r6 != r0) goto L61
                goto L91
            L61:
                r8 = r6
                r6 = r10
                r10 = r8
            L64:
                java.util.Collection r10 = (java.util.Collection) r10     // Catch: java.lang.Throwable -> L17
                boolean r10 = r10.isEmpty()     // Catch: java.lang.Throwable -> L17
                if (r10 != 0) goto L6e
                r10 = 0
                goto L70
            L6e:
                r10 = 8
            L70:
                r1.setVisibility(r10)     // Catch: java.lang.Throwable -> L17
                com.ugreen.iot.viewModel.n r10 = r6.u()     // Catch: java.lang.Throwable -> L17
                r9.L$0 = r6     // Catch: java.lang.Throwable -> L17
                r9.L$1 = r3     // Catch: java.lang.Throwable -> L17
                r9.label = r5     // Catch: java.lang.Throwable -> L17
                java.lang.Object r10 = com.ugreen.iot.viewModel.C1630n.v(r10, r9)     // Catch: java.lang.Throwable -> L17
                if (r10 != r0) goto L84
                goto L91
            L84:
                r1 = r6
            L85:
                java.util.List r10 = (java.util.List) r10     // Catch: java.lang.Throwable -> L17
                r9.L$0 = r3     // Catch: java.lang.Throwable -> L17
                r9.label = r4     // Catch: java.lang.Throwable -> L17
                java.lang.Object r10 = com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment.s(r1, r10, r9)     // Catch: java.lang.Throwable -> L17
                if (r10 != r0) goto L92
            L91:
                return r0
            L92:
                java.lang.Object r10 = kotlin.Result.m708constructorimpl(r2)     // Catch: java.lang.Throwable -> L17
                goto La5
            L97:
                java.lang.String r10 = "db"
                kotlin.jvm.internal.h.n(r10)     // Catch: java.lang.Throwable -> L17
                throw r3     // Catch: java.lang.Throwable -> L17
            L9d:
                kotlin.Result$Failure r10 = kotlin.f.a(r10)
                java.lang.Object r10 = kotlin.Result.m708constructorimpl(r10)
            La5:
                java.lang.Throwable r10 = kotlin.Result.m711exceptionOrNullimpl(r10)
                if (r10 == 0) goto Lb8
                boolean r0 = com.ugreen.common.l.f27667a
                java.lang.String r10 = r10.getMessage()
                java.lang.String r0 = "onResume refresh fail: "
                java.lang.String r1 = "DataManagerFragment"
                D0.c.B(r0, r10, r1)
            Lb8:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    public DataManagerFragment() {
        E9.a aVar = new E9.a(29);
        final p051dc.a aVar2 = new p051dc.a() { // from class: com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final H invoke() {
                return this;
            }
        };
        final Lazy lazyC = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final o0 invoke() {
                return (o0) aVar2.invoke();
            }
        });
        final p051dc.a aVar3 = null;
        this.j = new I2.b(kotlin.jvm.internal.k.f33897a.b(C1630n.class), new p051dc.a() { // from class: com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return ((o0) lazyC.getValue()).getViewModelStore();
            }
        }, aVar, new p051dc.a() { // from class: com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar4 = aVar3;
                if (aVar4 != null && (cVar = (C0.c) aVar4.invoke()) != null) {
                    return cVar;
                }
                o0 o0Var = (o0) lazyC.getValue();
                InterfaceC0956n interfaceC0956n = o0Var instanceof InterfaceC0956n ? (InterfaceC0956n) o0Var : null;
                return interfaceC0956n != null ? interfaceC0956n.getDefaultViewModelCreationExtras() : C0.a.f521b;
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0079  */
    /* JADX WARN: Code duplicated, block: B:25:0x009d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x009e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009e -> B:27:0x00a4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object s(com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment r12, java.util.List r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment.s(com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ugreen.iot.ui.fragment.c
    public final void m() {
        D.A(A.h(this), null, null, new DataManagerFragment$initObserver$1(this, null), 3);
        D.A(A.h(this), null, null, new DataManagerFragment$initObserver$2(this, null), 3);
        D.A(A.h(this), null, null, new DataManagerFragment$initObserver$3(this, null), 3);
        D.A(A.h(this), null, null, new DataManagerFragment$initObserver$4(this, null), 3);
        D.A(A.h(this), null, null, new DataManagerFragment$initObserver$5(this, null), 3);
        D.A(A.h(this), null, null, new DataManagerFragment$initObserver$6(this, null), 3);
    }

    @Override // com.ugreen.iot.base.p, com.ugreen.iot.ui.fragment.c
    public final void n() {
        F onBackPressedDispatcher;
        super.n();
        C1630n c1630nU = u();
        kotlin.jvm.internal.h.f(requireContext(), "requireContext(...)");
        c1630nU.f29249f = com.ugreen.db.room.base.db.e.c(AppDatabase.Companion, null, null, 7);
        String string = getString(R.string.data_manager);
        kotlin.jvm.internal.h.d(string);
        ((UPageTitleLayout) this.f28374g.getValue()).setTitle(string);
        p015b1.a aVar = this.f28375h;
        kotlin.jvm.internal.h.d(aVar);
        E e10 = (E) aVar;
        RecyclerView recyclerView = e10.f1794g;
        final int i3 = 2;
        e10.f1792e.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.fragment.datamanager.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DataManagerFragment f28693b;

            {
                this.f28693b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        DataManagerFragment dataManagerFragment = this.f28693b;
                        D.A(A.h(dataManagerFragment), null, null, new DataManagerFragment$showDeviceFilterActionSheet$1(dataManagerFragment, null), 3);
                        return;
                    case 1:
                        DataManagerFragment dataManagerFragment2 = this.f28693b;
                        D.A(A.h(dataManagerFragment2), null, null, new DataManagerFragment$showFileTypeFilterActionSheet$1(dataManagerFragment2, null), 3);
                        return;
                    case 2:
                        DataManagerFragment dataManagerFragment3 = this.f28693b;
                        p015b1.a aVar2 = dataManagerFragment3.f28375h;
                        kotlin.jvm.internal.h.d(aVar2);
                        ((E) aVar2).f1791d.setVisibility(8);
                        p015b1.a aVar3 = dataManagerFragment3.f28375h;
                        kotlin.jvm.internal.h.d(aVar3);
                        ((ConstraintLayout) ((E) aVar3).f1793f.f1379b).setVisibility(0);
                        C1546j c1546j = dataManagerFragment3.f28686i;
                        if (c1546j == null) {
                            kotlin.jvm.internal.h.n("adapter");
                            throw null;
                        }
                        c1546j.f28299g = true;
                        c1546j.f28300h.clear();
                        c1546j.notifyDataSetChanged();
                        dataManagerFragment3.w();
                        p015b1.a aVar4 = dataManagerFragment3.f28375h;
                        kotlin.jvm.internal.h.d(aVar4);
                        SmartRefreshLayout smartRefreshLayout = ((E) aVar4).f1795h;
                        smartRefreshLayout.f25884B = false;
                        smartRefreshLayout.s(false);
                        p015b1.a aVar5 = dataManagerFragment3.f28375h;
                        kotlin.jvm.internal.h.d(aVar5);
                        ((E) aVar5).c.setVisibility(0);
                        dataManagerFragment3.u().f29248e.d(2, "pageTypeFlow");
                        return;
                    default:
                        DataManagerFragment dataManagerFragment4 = this.f28693b;
                        C1546j c1546j2 = dataManagerFragment4.f28686i;
                        if (c1546j2 == null) {
                            kotlin.jvm.internal.h.n("adapter");
                            throw null;
                        }
                        List listE1 = s.e1(c1546j2.f28300h);
                        C1546j c1546j3 = dataManagerFragment4.f28686i;
                        if (c1546j3 == null) {
                            kotlin.jvm.internal.h.n("adapter");
                            throw null;
                        }
                        TreeSet treeSet = c1546j3.f28300h;
                        ArrayList arrayList = new ArrayList(u.h0(treeSet));
                        Iterator it = treeSet.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            C1546j c1546j4 = dataManagerFragment4.f28686i;
                            if (c1546j4 == null) {
                                kotlin.jvm.internal.h.n("adapter");
                                throw null;
                            }
                            CopyOnWriteArrayList copyOnWriteArrayList = c1546j4.f27552a;
                            kotlin.jvm.internal.h.d(copyOnWriteArrayList);
                            arrayList.add((DMFile) copyOnWriteArrayList.get(iIntValue));
                        }
                        dataManagerFragment4.v(listE1, arrayList);
                        return;
                }
            }
        });
        ((Flow) e10.f1793f.c).setOnClickListener(new l(this, e10, i3));
        SmartRefreshLayout smartRefreshLayout = e10.f1795h;
        smartRefreshLayout.f25884B = false;
        smartRefreshLayout.f25914a0 = new a(this, smartRefreshLayout);
        smartRefreshLayout.f25885C = smartRefreshLayout.f25885C || !smartRefreshLayout.V;
        com.ugreen.common.utils.g.j(recyclerView, k(8), 6);
        C1546j c1546j = new C1546j();
        this.f28686i = c1546j;
        c1546j.c = new DataManagerFragment$initView$1$4$1(this);
        c1546j.f28298f = new DataManagerFragment$initView$1$4$2(this);
        c1546j.f28296d = new b(this, 0);
        c1546j.f28297e = new DataManagerFragment$initView$1$4$4(this);
        recyclerView.setAdapter(c1546j);
        recyclerView.setItemAnimator(null);
        if (((Number) ((T0) u().f29257p.getValue()).getValue()).intValue() == 2) {
            u().f29248e.d(1, "pageTypeFlow");
            u().f29248e.d(0, "selectCountFlow");
        }
        p015b1.a aVar2 = this.f28375h;
        kotlin.jvm.internal.h.d(aVar2);
        E e11 = (E) aVar2;
        final int i10 = 0;
        e11.j.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.fragment.datamanager.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DataManagerFragment f28693b;

            {
                this.f28693b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i10) {
                    case 0:
                        DataManagerFragment dataManagerFragment = this.f28693b;
                        D.A(A.h(dataManagerFragment), null, null, new DataManagerFragment$showDeviceFilterActionSheet$1(dataManagerFragment, null), 3);
                        return;
                    case 1:
                        DataManagerFragment dataManagerFragment2 = this.f28693b;
                        D.A(A.h(dataManagerFragment2), null, null, new DataManagerFragment$showFileTypeFilterActionSheet$1(dataManagerFragment2, null), 3);
                        return;
                    case 2:
                        DataManagerFragment dataManagerFragment3 = this.f28693b;
                        p015b1.a aVar3 = dataManagerFragment3.f28375h;
                        kotlin.jvm.internal.h.d(aVar3);
                        ((E) aVar3).f1791d.setVisibility(8);
                        p015b1.a aVar4 = dataManagerFragment3.f28375h;
                        kotlin.jvm.internal.h.d(aVar4);
                        ((ConstraintLayout) ((E) aVar4).f1793f.f1379b).setVisibility(0);
                        C1546j c1546j2 = dataManagerFragment3.f28686i;
                        if (c1546j2 == null) {
                            kotlin.jvm.internal.h.n("adapter");
                            throw null;
                        }
                        c1546j2.f28299g = true;
                        c1546j2.f28300h.clear();
                        c1546j2.notifyDataSetChanged();
                        dataManagerFragment3.w();
                        p015b1.a aVar5 = dataManagerFragment3.f28375h;
                        kotlin.jvm.internal.h.d(aVar5);
                        SmartRefreshLayout smartRefreshLayout2 = ((E) aVar5).f1795h;
                        smartRefreshLayout2.f25884B = false;
                        smartRefreshLayout2.s(false);
                        p015b1.a aVar6 = dataManagerFragment3.f28375h;
                        kotlin.jvm.internal.h.d(aVar6);
                        ((E) aVar6).c.setVisibility(0);
                        dataManagerFragment3.u().f29248e.d(2, "pageTypeFlow");
                        return;
                    default:
                        DataManagerFragment dataManagerFragment4 = this.f28693b;
                        C1546j c1546j3 = dataManagerFragment4.f28686i;
                        if (c1546j3 == null) {
                            kotlin.jvm.internal.h.n("adapter");
                            throw null;
                        }
                        List listE1 = s.e1(c1546j3.f28300h);
                        C1546j c1546j4 = dataManagerFragment4.f28686i;
                        if (c1546j4 == null) {
                            kotlin.jvm.internal.h.n("adapter");
                            throw null;
                        }
                        TreeSet treeSet = c1546j4.f28300h;
                        ArrayList arrayList = new ArrayList(u.h0(treeSet));
                        Iterator it = treeSet.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            C1546j c1546j5 = dataManagerFragment4.f28686i;
                            if (c1546j5 == null) {
                                kotlin.jvm.internal.h.n("adapter");
                                throw null;
                            }
                            CopyOnWriteArrayList copyOnWriteArrayList = c1546j5.f27552a;
                            kotlin.jvm.internal.h.d(copyOnWriteArrayList);
                            arrayList.add((DMFile) copyOnWriteArrayList.get(iIntValue));
                        }
                        dataManagerFragment4.v(listE1, arrayList);
                        return;
                }
            }
        });
        final int i11 = 1;
        e11.k.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.fragment.datamanager.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DataManagerFragment f28693b;

            {
                this.f28693b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i11) {
                    case 0:
                        DataManagerFragment dataManagerFragment = this.f28693b;
                        D.A(A.h(dataManagerFragment), null, null, new DataManagerFragment$showDeviceFilterActionSheet$1(dataManagerFragment, null), 3);
                        return;
                    case 1:
                        DataManagerFragment dataManagerFragment2 = this.f28693b;
                        D.A(A.h(dataManagerFragment2), null, null, new DataManagerFragment$showFileTypeFilterActionSheet$1(dataManagerFragment2, null), 3);
                        return;
                    case 2:
                        DataManagerFragment dataManagerFragment3 = this.f28693b;
                        p015b1.a aVar3 = dataManagerFragment3.f28375h;
                        kotlin.jvm.internal.h.d(aVar3);
                        ((E) aVar3).f1791d.setVisibility(8);
                        p015b1.a aVar4 = dataManagerFragment3.f28375h;
                        kotlin.jvm.internal.h.d(aVar4);
                        ((ConstraintLayout) ((E) aVar4).f1793f.f1379b).setVisibility(0);
                        C1546j c1546j2 = dataManagerFragment3.f28686i;
                        if (c1546j2 == null) {
                            kotlin.jvm.internal.h.n("adapter");
                            throw null;
                        }
                        c1546j2.f28299g = true;
                        c1546j2.f28300h.clear();
                        c1546j2.notifyDataSetChanged();
                        dataManagerFragment3.w();
                        p015b1.a aVar5 = dataManagerFragment3.f28375h;
                        kotlin.jvm.internal.h.d(aVar5);
                        SmartRefreshLayout smartRefreshLayout2 = ((E) aVar5).f1795h;
                        smartRefreshLayout2.f25884B = false;
                        smartRefreshLayout2.s(false);
                        p015b1.a aVar6 = dataManagerFragment3.f28375h;
                        kotlin.jvm.internal.h.d(aVar6);
                        ((E) aVar6).c.setVisibility(0);
                        dataManagerFragment3.u().f29248e.d(2, "pageTypeFlow");
                        return;
                    default:
                        DataManagerFragment dataManagerFragment4 = this.f28693b;
                        C1546j c1546j3 = dataManagerFragment4.f28686i;
                        if (c1546j3 == null) {
                            kotlin.jvm.internal.h.n("adapter");
                            throw null;
                        }
                        List listE1 = s.e1(c1546j3.f28300h);
                        C1546j c1546j4 = dataManagerFragment4.f28686i;
                        if (c1546j4 == null) {
                            kotlin.jvm.internal.h.n("adapter");
                            throw null;
                        }
                        TreeSet treeSet = c1546j4.f28300h;
                        ArrayList arrayList = new ArrayList(u.h0(treeSet));
                        Iterator it = treeSet.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            C1546j c1546j5 = dataManagerFragment4.f28686i;
                            if (c1546j5 == null) {
                                kotlin.jvm.internal.h.n("adapter");
                                throw null;
                            }
                            CopyOnWriteArrayList copyOnWriteArrayList = c1546j5.f27552a;
                            kotlin.jvm.internal.h.d(copyOnWriteArrayList);
                            arrayList.add((DMFile) copyOnWriteArrayList.get(iIntValue));
                        }
                        dataManagerFragment4.v(listE1, arrayList);
                        return;
                }
            }
        });
        p015b1.a aVar3 = this.f28375h;
        kotlin.jvm.internal.h.d(aVar3);
        final int i12 = 3;
        ((E) aVar3).f1796i.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.fragment.datamanager.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DataManagerFragment f28693b;

            {
                this.f28693b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i12) {
                    case 0:
                        DataManagerFragment dataManagerFragment = this.f28693b;
                        D.A(A.h(dataManagerFragment), null, null, new DataManagerFragment$showDeviceFilterActionSheet$1(dataManagerFragment, null), 3);
                        return;
                    case 1:
                        DataManagerFragment dataManagerFragment2 = this.f28693b;
                        D.A(A.h(dataManagerFragment2), null, null, new DataManagerFragment$showFileTypeFilterActionSheet$1(dataManagerFragment2, null), 3);
                        return;
                    case 2:
                        DataManagerFragment dataManagerFragment3 = this.f28693b;
                        p015b1.a aVar4 = dataManagerFragment3.f28375h;
                        kotlin.jvm.internal.h.d(aVar4);
                        ((E) aVar4).f1791d.setVisibility(8);
                        p015b1.a aVar5 = dataManagerFragment3.f28375h;
                        kotlin.jvm.internal.h.d(aVar5);
                        ((ConstraintLayout) ((E) aVar5).f1793f.f1379b).setVisibility(0);
                        C1546j c1546j2 = dataManagerFragment3.f28686i;
                        if (c1546j2 == null) {
                            kotlin.jvm.internal.h.n("adapter");
                            throw null;
                        }
                        c1546j2.f28299g = true;
                        c1546j2.f28300h.clear();
                        c1546j2.notifyDataSetChanged();
                        dataManagerFragment3.w();
                        p015b1.a aVar6 = dataManagerFragment3.f28375h;
                        kotlin.jvm.internal.h.d(aVar6);
                        SmartRefreshLayout smartRefreshLayout2 = ((E) aVar6).f1795h;
                        smartRefreshLayout2.f25884B = false;
                        smartRefreshLayout2.s(false);
                        p015b1.a aVar7 = dataManagerFragment3.f28375h;
                        kotlin.jvm.internal.h.d(aVar7);
                        ((E) aVar7).c.setVisibility(0);
                        dataManagerFragment3.u().f29248e.d(2, "pageTypeFlow");
                        return;
                    default:
                        DataManagerFragment dataManagerFragment4 = this.f28693b;
                        C1546j c1546j3 = dataManagerFragment4.f28686i;
                        if (c1546j3 == null) {
                            kotlin.jvm.internal.h.n("adapter");
                            throw null;
                        }
                        List listE1 = s.e1(c1546j3.f28300h);
                        C1546j c1546j4 = dataManagerFragment4.f28686i;
                        if (c1546j4 == null) {
                            kotlin.jvm.internal.h.n("adapter");
                            throw null;
                        }
                        TreeSet treeSet = c1546j4.f28300h;
                        ArrayList arrayList = new ArrayList(u.h0(treeSet));
                        Iterator it = treeSet.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            C1546j c1546j5 = dataManagerFragment4.f28686i;
                            if (c1546j5 == null) {
                                kotlin.jvm.internal.h.n("adapter");
                                throw null;
                            }
                            CopyOnWriteArrayList copyOnWriteArrayList = c1546j5.f27552a;
                            kotlin.jvm.internal.h.d(copyOnWriteArrayList);
                            arrayList.add((DMFile) copyOnWriteArrayList.get(iIntValue));
                        }
                        dataManagerFragment4.v(listE1, arrayList);
                        return;
                }
            }
        });
        M activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.a(this, new G(this, 4));
    }

    @Override // androidx.fragment.app.H
    public final void onResume() {
        super.onResume();
        if (u().f29250g) {
            u().f29250g = false;
        } else {
            D.A(A.h(this), null, null, new AnonymousClass1(null), 3);
        }
    }

    @Override // com.ugreen.iot.base.p
    public final p015b1.a q(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_data_manager, (ViewGroup) null, false);
        int i3 = R.id.barrier_bottom;
        if (((Barrier) p095h3.d.t(R.id.barrier_bottom, viewInflate)) != null) {
            i3 = R.id.barrier_top;
            if (((Barrier) p095h3.d.t(R.id.barrier_top, viewInflate)) != null) {
                i3 = R.id.bg_bottom;
                View viewT = p095h3.d.t(R.id.bg_bottom, viewInflate);
                if (viewT != null) {
                    i3 = R.id.group_bottom;
                    Group group = (Group) p095h3.d.t(R.id.group_bottom, viewInflate);
                    if (group != null) {
                        i3 = R.id.group_device;
                        Group group2 = (Group) p095h3.d.t(R.id.group_device, viewInflate);
                        if (group2 != null) {
                            i3 = R.id.iv_more;
                            ImageView imageView = (ImageView) p095h3.d.t(R.id.iv_more, viewInflate);
                            if (imageView != null) {
                                i3 = R.id.layout_select;
                                View viewT2 = p095h3.d.t(R.id.layout_select, viewInflate);
                                if (viewT2 != null) {
                                    int i10 = R.id.flow_select_all;
                                    Flow flow = (Flow) p095h3.d.t(R.id.flow_select_all, viewT2);
                                    if (flow != null) {
                                        i10 = R.id.rb_check_item;
                                        ImageView imageView2 = (ImageView) p095h3.d.t(R.id.rb_check_item, viewT2);
                                        if (imageView2 != null) {
                                            i10 = R.id.select_sub_title;
                                            AppCompatTextView appCompatTextView = (AppCompatTextView) p095h3.d.t(R.id.select_sub_title, viewT2);
                                            if (appCompatTextView != null) {
                                                i10 = R.id.tv_all_title;
                                                if (((AppCompatTextView) p095h3.d.t(R.id.tv_all_title, viewT2)) != null) {
                                                    i10 = R.id.tv_select_file;
                                                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) p095h3.d.t(R.id.tv_select_file, viewT2);
                                                    if (appCompatTextView2 != null) {
                                                        Eb.f fVar = new Eb.f((ViewGroup) viewT2, (View) flow, (View) imageView2, (View) appCompatTextView, (View) appCompatTextView2, 6);
                                                        i3 = R.id.recy;
                                                        RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.recy, viewInflate);
                                                        if (recyclerView != null) {
                                                            i3 = R.id.refreshLayout;
                                                            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) p095h3.d.t(R.id.refreshLayout, viewInflate);
                                                            if (smartRefreshLayout != null) {
                                                                i3 = R.id.tvBottom;
                                                                AppCompatTextView appCompatTextView3 = (AppCompatTextView) p095h3.d.t(R.id.tvBottom, viewInflate);
                                                                if (appCompatTextView3 != null) {
                                                                    i3 = R.id.tv_device;
                                                                    TextView textView = (TextView) p095h3.d.t(R.id.tv_device, viewInflate);
                                                                    if (textView != null) {
                                                                        i3 = R.id.tv_file_type;
                                                                        TextView textView2 = (TextView) p095h3.d.t(R.id.tv_file_type, viewInflate);
                                                                        if (textView2 != null) {
                                                                            i3 = R.id.tv_notice;
                                                                            TextView textView3 = (TextView) p095h3.d.t(R.id.tv_notice, viewInflate);
                                                                            if (textView3 != null) {
                                                                                i3 = R.id.usvEmpty;
                                                                                UStateView uStateView = (UStateView) p095h3.d.t(R.id.usvEmpty, viewInflate);
                                                                                if (uStateView != null) {
                                                                                    return new E((ConstraintLayout) viewInflate, viewT, group, group2, imageView, fVar, recyclerView, smartRefreshLayout, appCompatTextView3, textView, textView2, textView3, uStateView);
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
                                    throw new NullPointerException("Missing required view with ID: ".concat(viewT2.getResources().getResourceName(i10)));
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // com.ugreen.iot.base.p
    public final void r() {
        t();
    }

    public final void t() {
        if (((Number) ((T0) u().f29257p.getValue()).getValue()).intValue() != 2) {
            M activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        p015b1.a aVar = this.f28375h;
        kotlin.jvm.internal.h.d(aVar);
        ((E) aVar).f1791d.setVisibility(0);
        p015b1.a aVar2 = this.f28375h;
        kotlin.jvm.internal.h.d(aVar2);
        ((ConstraintLayout) ((E) aVar2).f1793f.f1379b).setVisibility(8);
        C1546j c1546j = this.f28686i;
        if (c1546j == null) {
            kotlin.jvm.internal.h.n("adapter");
            throw null;
        }
        c1546j.f28299g = false;
        c1546j.notifyDataSetChanged();
        p015b1.a aVar3 = this.f28375h;
        kotlin.jvm.internal.h.d(aVar3);
        SmartRefreshLayout smartRefreshLayout = ((E) aVar3).f1795h;
        smartRefreshLayout.f25884B = false;
        smartRefreshLayout.s(true);
        p015b1.a aVar4 = this.f28375h;
        kotlin.jvm.internal.h.d(aVar4);
        ((E) aVar4).c.setVisibility(8);
        u().f29248e.d(1, "pageTypeFlow");
    }

    public final C1630n u() {
        return (C1630n) this.j.getValue();
    }

    public final void v(List positionList, List list) {
        kotlin.jvm.internal.h.g(positionList, "positionList");
        C0963v c0963vH = A.h(this);
        Zc.e eVar = L.f35054a;
        D.A(c0963vH, kotlinx.coroutines.internal.m.f35302a, null, new DataManagerFragment$showDeleteDialog$1(this, list, positionList, null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0050  */
    public final void w() {
        boolean z10;
        int iIntValue = ((Number) ((T0) u().f29256o.getValue()).getValue()).intValue();
        p015b1.a aVar = this.f28375h;
        kotlin.jvm.internal.h.d(aVar);
        ((AppCompatTextView) ((E) aVar).f1793f.f1382f).setText(getString(R.string.data_manager_select_file, Integer.valueOf(iIntValue)));
        if (iIntValue == 0) {
            z10 = false;
        } else {
            C1546j c1546j = this.f28686i;
            if (c1546j == null) {
                kotlin.jvm.internal.h.n("adapter");
                throw null;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = c1546j.f27552a;
            if (copyOnWriteArrayList == null || iIntValue != copyOnWriteArrayList.size()) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        p015b1.a aVar2 = this.f28375h;
        kotlin.jvm.internal.h.d(aVar2);
        ((ImageView) ((E) aVar2).f1793f.f1380d).setSelected(z10);
        p015b1.a aVar3 = this.f28375h;
        kotlin.jvm.internal.h.d(aVar3);
        ((AppCompatTextView) ((E) aVar3).f1793f.f1381e).setText(getString(z10 ? R.string.data_manager_select_cancel : R.string.at_audio_filemanager_chooseall));
        p015b1.a aVar4 = this.f28375h;
        kotlin.jvm.internal.h.d(aVar4);
        ((E) aVar4).f1796i.setAlpha(iIntValue == 0 ? 0.3f : 1.0f);
        p015b1.a aVar5 = this.f28375h;
        kotlin.jvm.internal.h.d(aVar5);
        ((E) aVar5).f1796i.setEnabled(iIntValue > 0);
    }
}
