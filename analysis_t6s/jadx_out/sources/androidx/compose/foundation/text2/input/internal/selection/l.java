package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.foundation.gestures.B;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.selection.AbstractC0508a;
import androidx.compose.foundation.text.selection.AbstractC0526t;
import androidx.compose.foundation.text.selection.C0521n;
import androidx.compose.foundation.text.selection.C0523p;
import androidx.compose.foundation.text.selection.InterfaceC0524q;
import androidx.compose.foundation.text.selection.J;
import androidx.compose.foundation.text2.input.internal.A;
import androidx.compose.foundation.text2.input.internal.AbstractC0529c;
import androidx.compose.foundation.text2.input.internal.C;
import androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.D;
import androidx.compose.runtime.T;
import androidx.compose.ui.input.pointer.o;
import androidx.compose.ui.input.pointer.s;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.platform.C0810i;
import androidx.compose.ui.platform.InterfaceC0795a0;
import androidx.compose.ui.platform.J0;
import androidx.compose.ui.platform.TextToolbarStatus;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.text.x;
import androidx.compose.ui.text.z;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f9662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f9663b;
    public T.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public H.a f9667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public J0 f9668h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public InterfaceC0795a0 f9669i;
    public final C0682i0 j;
    public final C0682i0 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0682i0 f9670l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0682i0 f9671m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0682i0 f9672n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0682i0 f9673o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public J f9674p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f9675q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final D f9676r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final D f9677s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final D f9678t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final D f9679u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final D f9680v;

    public l(C c, A a2, T.b bVar, boolean z10, boolean z11, boolean z12) {
        this.f9662a = c;
        this.f9663b = a2;
        this.c = bVar;
        this.f9664d = z10;
        this.f9665e = z11;
        this.f9666f = z12;
        Boolean bool = Boolean.TRUE;
        T t3 = T.f10671f;
        this.j = C0663c.J(bool, t3);
        long j = F.c.f1551d;
        this.k = C0663c.J(new F.c(j), t3);
        this.f9670l = C0663c.J(new F.c(j), t3);
        this.f9671m = C0663c.J(null, t3);
        this.f9672n = C0663c.J(Boolean.FALSE, t3);
        this.f9673o = C0663c.J(TextToolbarState.None, t3);
        this.f9675q = -1;
        this.f9676r = C0663c.A(new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$cursorHandle$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final d invoke() {
                androidx.compose.foundation.text2.input.i iVarC = this.this$0.f9662a.c();
                if (((Boolean) this.this$0.f9672n.getValue()).booleanValue()) {
                    androidx.compose.foundation.text2.input.j jVar = (androidx.compose.foundation.text2.input.j) iVarC;
                    if (androidx.compose.ui.text.A.c(jVar.f9709b) && jVar.f9708a.length() > 0 && (this.this$0.m() == Handle.Cursor || ((Boolean) this.this$0.f9677s.getValue()).booleanValue())) {
                        return new d(true, this.this$0.l().b(), ResolvedTextDirection.Ltr, false);
                    }
                }
                return d.f9643e;
            }
        });
        this.f9677s = C0663c.z(t3, new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$cursorHandleInBounds$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Boolean invoke() {
                l lVar = this.this$0;
                androidx.compose.runtime.snapshots.g gVarH = androidx.compose.runtime.snapshots.l.h((androidx.compose.runtime.snapshots.g) androidx.compose.runtime.snapshots.l.f10937b.get(), null, false);
                try {
                    androidx.compose.runtime.snapshots.g gVarJ = gVarH.j();
                    try {
                        long jB = lVar.l().b();
                        androidx.compose.runtime.snapshots.g.p(gVarJ);
                        gVarH.c();
                        InterfaceC0759p interfaceC0759pP = this.this$0.p();
                        return Boolean.valueOf(interfaceC0759pP != null ? AbstractC0508a.o(AbstractC0508a.C(interfaceC0759pP), jB) : false);
                    } catch (Throwable th) {
                        androidx.compose.runtime.snapshots.g.p(gVarJ);
                        throw th;
                    }
                } catch (Throwable th2) {
                    gVarH.c();
                    throw th2;
                }
            }
        });
        this.f9678t = C0663c.A(new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$cursorRect$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final F.d invoke() {
                float f10;
                z zVarB = this.this$0.f9663b.b();
                F.d dVar = F.d.f1554e;
                if (zVarB == null) {
                    return dVar;
                }
                androidx.compose.foundation.text2.input.i iVarC = this.this$0.f9662a.c();
                if (!androidx.compose.ui.text.A.c(((androidx.compose.foundation.text2.input.j) iVarC).f9709b)) {
                    return dVar;
                }
                F.d dVarC = zVarB.c((int) (((androidx.compose.foundation.text2.input.j) iVarC).f9709b >> 32));
                float fK0 = this.this$0.c.k0(androidx.compose.foundation.text.A.f9173b);
                if (zVarB.f12468a.f12466h == LayoutDirection.Ltr) {
                    f10 = (fK0 / 2) + dVarC.f1555a;
                } else {
                    f10 = dVarC.c - (fK0 / 2);
                }
                float f11 = fK0 / 2;
                float f12 = ((int) (zVarB.c >> 32)) - f11;
                if (f10 > f12) {
                    f10 = f12;
                }
                if (f10 < f11) {
                    f10 = f11;
                }
                return new F.d(f10 - f11, dVarC.f1556b, f10 + f11, dVarC.f1557d);
            }
        });
        this.f9679u = C0663c.A(new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$startSelectionHandle$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final d invoke() {
                return l.d(this.this$0, true);
            }
        });
        this.f9680v = C0663c.A(new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$endSelectionHandle$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final d invoke() {
                return l.d(this.this$0, false);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public static final Object a(final l lVar, s sVar, ContinuationImpl continuationImpl) throws Throwable {
        TextFieldSelectionState$detectCursorHandleDragGestures$1 textFieldSelectionState$detectCursorHandleDragGestures$1;
        Throwable th;
        Ref$LongRef ref$LongRef;
        l lVar2;
        Ref$LongRef ref$LongRef2;
        lVar.getClass();
        if (continuationImpl instanceof TextFieldSelectionState$detectCursorHandleDragGestures$1) {
            textFieldSelectionState$detectCursorHandleDragGestures$1 = (TextFieldSelectionState$detectCursorHandleDragGestures$1) continuationImpl;
            int i3 = textFieldSelectionState$detectCursorHandleDragGestures$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                textFieldSelectionState$detectCursorHandleDragGestures$1.label = i3 - Integer.MIN_VALUE;
            } else {
                textFieldSelectionState$detectCursorHandleDragGestures$1 = new TextFieldSelectionState$detectCursorHandleDragGestures$1(lVar, continuationImpl);
            }
        } else {
            textFieldSelectionState$detectCursorHandleDragGestures$1 = new TextFieldSelectionState$detectCursorHandleDragGestures$1(lVar, continuationImpl);
        }
        TextFieldSelectionState$detectCursorHandleDragGestures$1 textFieldSelectionState$detectCursorHandleDragGestures$2 = textFieldSelectionState$detectCursorHandleDragGestures$1;
        Object obj = textFieldSelectionState$detectCursorHandleDragGestures$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = textFieldSelectionState$detectCursorHandleDragGestures$2.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$LongRef2 = (Ref$LongRef) textFieldSelectionState$detectCursorHandleDragGestures$2.L$2;
            ref$LongRef = (Ref$LongRef) textFieldSelectionState$detectCursorHandleDragGestures$2.L$1;
            lVar2 = (l) textFieldSelectionState$detectCursorHandleDragGestures$2.L$0;
            try {
                kotlin.f.b(obj);
                j(ref$LongRef, lVar2, ref$LongRef2);
                return m.f33901a;
            } catch (Throwable th2) {
                th = th2;
                j(ref$LongRef, lVar2, ref$LongRef2);
                throw th;
            }
        }
        kotlin.f.b(obj);
        final Ref$LongRef ref$LongRef3 = new Ref$LongRef();
        long j = F.c.f1551d;
        ref$LongRef3.element = j;
        final Ref$LongRef ref$LongRef4 = new Ref$LongRef();
        ref$LongRef4.element = j;
        try {
            Function1 function1 = new Function1() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* synthetic */ Object invoke(Object obj2) {
                    m175invokek4lQ0M(((F.c) obj2).f1553a);
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
                public final void m175invokek4lQ0M(long j2) {
                    ref$LongRef3.element = AbstractC0526t.a(lVar.l().b());
                    ref$LongRef4.element = F.c.f1550b;
                    lVar.j.setValue(Boolean.TRUE);
                    l lVar3 = lVar;
                    InterfaceC0759p interfaceC0759pP = lVar3.p();
                    lVar3.k.setValue(new F.c(interfaceC0759pP != null ? AbstractC0508a.C(interfaceC0759pP).f() : F.c.f1551d));
                    l.e(lVar, Handle.Cursor, ref$LongRef3.element);
                }
            };
            p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m176invoke();
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m176invoke() {
                    l.j(ref$LongRef3, lVar, ref$LongRef4);
                }
            };
            p051dc.a aVar2 = new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m177invoke();
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m177invoke() {
                    l.j(ref$LongRef3, lVar, ref$LongRef4);
                }
            };
            Function2 function2 = new Function2() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m178invokeUv8p0NA((o) obj2, ((F.c) obj3).f1553a);
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
                public final void m178invokeUv8p0NA(o oVar, long j2) {
                    Ref$LongRef ref$LongRef5 = ref$LongRef4;
                    ref$LongRef5.element = F.c.g(ref$LongRef5.element, j2);
                    l.e(lVar, Handle.Cursor, F.c.g(ref$LongRef3.element, ref$LongRef4.element));
                    z zVarB = lVar.f9663b.b();
                    if (zVarB == null) {
                        return;
                    }
                    int iB = zVarB.f12469b.b(lVar.n());
                    long jB = x.b(iB, iB);
                    if (androidx.compose.ui.text.A.b(jB, ((androidx.compose.foundation.text2.input.j) lVar.f9662a.c()).f9709b)) {
                        return;
                    }
                    oVar.a();
                    H.a aVar3 = lVar.f9667g;
                    if (aVar3 != null) {
                        ((H.b) aVar3).a();
                    }
                    lVar.f9662a.g(jB);
                }
            };
            textFieldSelectionState$detectCursorHandleDragGestures$2.L$0 = lVar;
            textFieldSelectionState$detectCursorHandleDragGestures$2.L$1 = ref$LongRef3;
            textFieldSelectionState$detectCursorHandleDragGestures$2.L$2 = ref$LongRef4;
            textFieldSelectionState$detectCursorHandleDragGestures$2.label = 1;
            if (B.e(sVar, function1, aVar, aVar2, function2, textFieldSelectionState$detectCursorHandleDragGestures$2) == coroutineSingletons) {
                return coroutineSingletons;
            }
            lVar2 = lVar;
            ref$LongRef = ref$LongRef3;
            ref$LongRef2 = ref$LongRef4;
            j(ref$LongRef, lVar2, ref$LongRef2);
            return m.f33901a;
        } catch (Throwable th3) {
            th = th3;
            ref$LongRef = ref$LongRef3;
            lVar2 = lVar;
            ref$LongRef2 = ref$LongRef4;
            j(ref$LongRef, lVar2, ref$LongRef2);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00af  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    public static final Object b(final l lVar, s sVar, final boolean z10, ContinuationImpl continuationImpl) throws Throwable {
        TextFieldSelectionState$detectSelectionHandleDragGestures$1 textFieldSelectionState$detectSelectionHandleDragGestures$1;
        final Handle handle;
        Ref$LongRef ref$LongRef;
        Ref$LongRef ref$LongRef2;
        lVar.getClass();
        if (continuationImpl instanceof TextFieldSelectionState$detectSelectionHandleDragGestures$1) {
            textFieldSelectionState$detectSelectionHandleDragGestures$1 = (TextFieldSelectionState$detectSelectionHandleDragGestures$1) continuationImpl;
            int i3 = textFieldSelectionState$detectSelectionHandleDragGestures$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                textFieldSelectionState$detectSelectionHandleDragGestures$1.label = i3 - Integer.MIN_VALUE;
            } else {
                textFieldSelectionState$detectSelectionHandleDragGestures$1 = new TextFieldSelectionState$detectSelectionHandleDragGestures$1(lVar, continuationImpl);
            }
        } else {
            textFieldSelectionState$detectSelectionHandleDragGestures$1 = new TextFieldSelectionState$detectSelectionHandleDragGestures$1(lVar, continuationImpl);
        }
        TextFieldSelectionState$detectSelectionHandleDragGestures$1 textFieldSelectionState$detectSelectionHandleDragGestures$2 = textFieldSelectionState$detectSelectionHandleDragGestures$1;
        Object obj = textFieldSelectionState$detectSelectionHandleDragGestures$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = textFieldSelectionState$detectSelectionHandleDragGestures$2.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Handle handle2 = (Handle) textFieldSelectionState$detectSelectionHandleDragGestures$2.L$3;
            ref$LongRef2 = (Ref$LongRef) textFieldSelectionState$detectSelectionHandleDragGestures$2.L$2;
            ref$LongRef = (Ref$LongRef) textFieldSelectionState$detectSelectionHandleDragGestures$2.L$1;
            l lVar2 = (l) textFieldSelectionState$detectSelectionHandleDragGestures$2.L$0;
            try {
                kotlin.f.b(obj);
                handle = handle2;
                lVar = lVar2;
                new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final String invoke() {
                        return "Selection Handle drag cancelled for draggingHandle: " + this.this$0.m() + " definedOn: " + handle;
                    }
                };
                if (lVar.m() == handle) {
                    k(ref$LongRef, lVar, ref$LongRef2);
                }
                return m.f33901a;
            } catch (Throwable th) {
                th = th;
                handle = handle2;
                lVar = lVar2;
                new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final String invoke() {
                        return "Selection Handle drag cancelled for draggingHandle: " + this.this$0.m() + " definedOn: " + handle;
                    }
                };
                if (lVar.m() == handle) {
                    k(ref$LongRef, lVar, ref$LongRef2);
                }
                throw th;
            }
        }
        kotlin.f.b(obj);
        final Ref$LongRef ref$LongRef3 = new Ref$LongRef();
        ref$LongRef3.element = F.c.f1551d;
        final Ref$LongRef ref$LongRef4 = new Ref$LongRef();
        ref$LongRef4.element = F.c.f1550b;
        handle = z10 ? Handle.SelectionStart : Handle.SelectionEnd;
        try {
            try {
                Function1 function1 = new Function1() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* synthetic */ Object invoke(Object obj2) {
                        m179invokek4lQ0M(((F.c) obj2).f1553a);
                        return m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
                    public final void m179invokek4lQ0M(long j) {
                        ref$LongRef3.element = AbstractC0526t.a(lVar.o(z10));
                        l.e(lVar, handle, ref$LongRef3.element);
                        Ref$LongRef ref$LongRef5 = ref$LongRef4;
                        int i11 = F.c.f1552e;
                        ref$LongRef5.element = F.c.f1550b;
                        lVar.f9675q = -1;
                    }
                };
                handle = handle;
                ref$LongRef3 = ref$LongRef3;
                p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m180invoke();
                        return m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m180invoke() {
                        l.k(ref$LongRef3, lVar, ref$LongRef4);
                    }
                };
                p051dc.a aVar2 = new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m181invoke();
                        return m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m181invoke() {
                        l.k(ref$LongRef3, lVar, ref$LongRef4);
                    }
                };
                try {
                    Function2 function2 = new Function2() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m182invokeUv8p0NA((o) obj2, ((F.c) obj3).f1553a);
                            return m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
                        public final void m182invokeUv8p0NA(o oVar, long j) {
                            int iB;
                            int iB2;
                            Ref$LongRef ref$LongRef5 = ref$LongRef4;
                            ref$LongRef5.element = F.c.g(ref$LongRef5.element, j);
                            z zVarB = lVar.f9663b.b();
                            if (zVarB == null) {
                                return;
                            }
                            androidx.compose.ui.text.i iVar = zVarB.f12469b;
                            l.e(lVar, handle, F.c.g(ref$LongRef3.element, ref$LongRef4.element));
                            if (z10) {
                                iB = iVar.b(lVar.n());
                            } else {
                                long j2 = ((androidx.compose.foundation.text2.input.j) lVar.f9662a.c()).f9709b;
                                int i11 = androidx.compose.ui.text.A.c;
                                iB = (int) (j2 >> 32);
                            }
                            int i12 = iB;
                            if (z10) {
                                long j3 = ((androidx.compose.foundation.text2.input.j) lVar.f9662a.c()).f9709b;
                                int i13 = androidx.compose.ui.text.A.c;
                                iB2 = (int) (j3 & 4294967295L);
                            } else {
                                iB2 = iVar.b(lVar.n());
                            }
                            int i14 = iB2;
                            long j9 = ((androidx.compose.foundation.text2.input.j) lVar.f9662a.c()).f9709b;
                            l lVar3 = lVar;
                            long jY = lVar3.y(lVar3.f9662a.c(), i12, i14, z10, C0523p.f9469h);
                            if (androidx.compose.ui.text.A.c(j9) || !androidx.compose.ui.text.A.c(jY)) {
                                lVar.f9662a.g(jY);
                            }
                        }
                    };
                    ref$LongRef4 = ref$LongRef4;
                    textFieldSelectionState$detectSelectionHandleDragGestures$2.L$0 = lVar;
                    textFieldSelectionState$detectSelectionHandleDragGestures$2.L$1 = ref$LongRef3;
                    textFieldSelectionState$detectSelectionHandleDragGestures$2.L$2 = ref$LongRef4;
                    textFieldSelectionState$detectSelectionHandleDragGestures$2.L$3 = handle;
                    textFieldSelectionState$detectSelectionHandleDragGestures$2.label = 1;
                    if (B.e(sVar, function1, aVar, aVar2, function2, textFieldSelectionState$detectSelectionHandleDragGestures$2) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    ref$LongRef = ref$LongRef3;
                    ref$LongRef2 = ref$LongRef4;
                    new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final String invoke() {
                            return "Selection Handle drag cancelled for draggingHandle: " + this.this$0.m() + " definedOn: " + handle;
                        }
                    };
                    if (lVar.m() == handle) {
                        k(ref$LongRef, lVar, ref$LongRef2);
                    }
                    return m.f33901a;
                } catch (Throwable th2) {
                    th = th2;
                    ref$LongRef4 = ref$LongRef4;
                    ref$LongRef = ref$LongRef3;
                    ref$LongRef2 = ref$LongRef4;
                    new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final String invoke() {
                            return "Selection Handle drag cancelled for draggingHandle: " + this.this$0.m() + " definedOn: " + handle;
                        }
                    };
                    if (lVar.m() == handle) {
                        k(ref$LongRef, lVar, ref$LongRef2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                handle = handle;
                ref$LongRef3 = ref$LongRef3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static final Object c(l lVar, s sVar, SuspendLambda suspendLambda) {
        lVar.getClass();
        Object objM0 = ((androidx.compose.ui.input.pointer.A) sVar).M0(new TextFieldSelectionState$detectTouchMode$2(lVar, null), suspendLambda);
        return objM0 == CoroutineSingletons.COROUTINE_SUSPENDED ? objM0 : m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    public static final d d(l lVar, boolean z10) {
        boolean z11;
        lVar.getClass();
        Handle handle = z10 ? Handle.SelectionStart : Handle.SelectionEnd;
        z zVarB = lVar.f9663b.b();
        if (zVarB == null) {
            return d.f9643e;
        }
        long j = ((androidx.compose.foundation.text2.input.j) lVar.f9662a.c()).f9709b;
        if (androidx.compose.ui.text.A.c(j)) {
            return d.f9643e;
        }
        long jO = lVar.o(z10);
        if (lVar.m() == handle) {
            z11 = true;
        } else {
            InterfaceC0759p interfaceC0759pP = lVar.p();
            if (interfaceC0759pP != null ? AbstractC0508a.o(AbstractC0508a.C(interfaceC0759pP), jO) : false) {
                z11 = true;
            } else {
                z11 = false;
            }
        }
        if (!z11) {
            return d.f9643e;
        }
        ResolvedTextDirection resolvedTextDirectionA = zVarB.a(z10 ? (int) (j >> 32) : Math.max(((int) (4294967295L & j)) - 1, 0));
        boolean zG = androidx.compose.ui.text.A.g(j);
        InterfaceC0759p interfaceC0759pP2 = lVar.p();
        if (interfaceC0759pP2 != null) {
            jO = AbstractC0529c.b(jO, AbstractC0508a.C(interfaceC0759pP2));
        }
        return new d(true, jO, resolvedTextDirectionA, zG);
    }

    public static final void e(l lVar, Handle handle, long j) {
        lVar.f9671m.setValue(handle);
        lVar.f9670l.setValue(new F.c(j));
    }

    public static final void j(Ref$LongRef ref$LongRef, l lVar, Ref$LongRef ref$LongRef2) {
        if (p000a.a.Y(ref$LongRef.element)) {
            int i3 = F.c.f1552e;
            long j = F.c.f1551d;
            ref$LongRef.element = j;
            ref$LongRef2.element = j;
            lVar.f();
        }
    }

    public static final void k(Ref$LongRef ref$LongRef, l lVar, Ref$LongRef ref$LongRef2) {
        if (p000a.a.Y(ref$LongRef.element)) {
            lVar.f();
            int i3 = F.c.f1552e;
            ref$LongRef.element = F.c.f1551d;
            ref$LongRef2.element = F.c.f1550b;
            lVar.f9675q = -1;
        }
    }

    public final void f() {
        this.f9671m.setValue(null);
        long j = F.c.f1551d;
        this.f9670l.setValue(new F.c(j));
        this.k.setValue(new F.c(j));
    }

    public final void g(boolean z10) {
        C c = this.f9662a;
        androidx.compose.foundation.text2.input.i iVarC = c.c();
        if (androidx.compose.ui.text.A.c(((androidx.compose.foundation.text2.input.j) iVarC).f9709b)) {
            return;
        }
        InterfaceC0795a0 interfaceC0795a0 = this.f9669i;
        if (interfaceC0795a0 != null) {
            ((C0810i) interfaceC0795a0).b(new androidx.compose.ui.text.f(6, com.facebook.imagepipeline.nativecode.b.E(iVarC).toString(), null));
        }
        if (z10) {
            c.a();
        }
    }

    public final Object h(s sVar, Continuation continuation) {
        Object objL = kotlinx.coroutines.D.l(new TextFieldSelectionState$cursorHandleGestures$2(this, sVar, null), continuation);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : m.f33901a;
    }

    public final void i() {
        C c = this.f9662a;
        androidx.compose.foundation.text2.input.i iVarC = c.c();
        if (androidx.compose.ui.text.A.c(((androidx.compose.foundation.text2.input.j) iVarC).f9709b)) {
            return;
        }
        InterfaceC0795a0 interfaceC0795a0 = this.f9669i;
        if (interfaceC0795a0 != null) {
            ((C0810i) interfaceC0795a0).b(new androidx.compose.ui.text.f(6, com.facebook.imagepipeline.nativecode.b.E(iVarC).toString(), null));
        }
        androidx.compose.foundation.text2.input.o oVar = c.f9558a;
        androidx.compose.foundation.text2.input.e eVar = c.f9559b;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.NeverMerge;
        androidx.compose.foundation.text2.input.i iVarB = oVar.b();
        oVar.f9713b.f9594b.t();
        androidx.compose.foundation.text2.input.internal.h hVar = oVar.f9713b;
        hVar.c(androidx.compose.ui.text.A.f(hVar.e()), androidx.compose.ui.text.A.e(hVar.e()));
        hVar.h(androidx.compose.ui.text.A.f(hVar.e()), androidx.compose.ui.text.A.f(hVar.e()));
        androidx.compose.foundation.text2.input.internal.h hVar2 = oVar.f9713b;
        if (((androidx.compose.runtime.collection.d) hVar2.f9594b.f5600b).c == 0) {
            androidx.compose.foundation.text2.input.j jVar = (androidx.compose.foundation.text2.input.j) iVarB;
            if (androidx.compose.ui.text.A.b(jVar.f9709b, hVar2.e()) && kotlin.jvm.internal.h.b(jVar.c, oVar.f9713b.d())) {
                return;
            }
        }
        androidx.compose.foundation.text2.input.o.a(oVar, iVarB, eVar, true, textFieldEditUndoBehavior);
    }

    public final F.d l() {
        return (F.d) this.f9678t.getValue();
    }

    public final Handle m() {
        return (Handle) this.f9671m.getValue();
    }

    public final long n() {
        C0682i0 c0682i0 = this.f9670l;
        if (p000a.a.Z(((F.c) c0682i0.getValue()).f1553a)) {
            return F.c.f1551d;
        }
        C0682i0 c0682i1 = this.k;
        if (p000a.a.Z(((F.c) c0682i1.getValue()).f1553a)) {
            return AbstractC0529c.d(this.f9663b, ((F.c) c0682i0.getValue()).f1553a);
        }
        long j = ((F.c) c0682i0.getValue()).f1553a;
        InterfaceC0759p interfaceC0759pP = p();
        return F.c.f(F.c.g(j, interfaceC0759pP != null ? AbstractC0508a.C(interfaceC0759pP).f() : F.c.f1551d), ((F.c) c0682i1.getValue()).f1553a);
    }

    public final long o(boolean z10) {
        long j;
        z zVarB = this.f9663b.b();
        if (zVarB == null) {
            int i3 = F.c.f1552e;
            return F.c.f1550b;
        }
        long j2 = ((androidx.compose.foundation.text2.input.j) this.f9662a.c()).f9709b;
        if (z10) {
            int i10 = androidx.compose.ui.text.A.c;
            j = j2 >> 32;
        } else {
            int i11 = androidx.compose.ui.text.A.c;
            j = 4294967295L & j2;
        }
        return AbstractC0508a.t(zVarB, (int) j, z10, androidx.compose.ui.text.A.g(j2));
    }

    public final InterfaceC0759p p() {
        InterfaceC0759p interfaceC0759pD = this.f9663b.d();
        if (interfaceC0759pD == null || !interfaceC0759pD.j()) {
            return null;
        }
        return interfaceC0759pD;
    }

    public final TextToolbarState q() {
        return (TextToolbarState) this.f9673o.getValue();
    }

    public final void r() {
        J0 j2;
        J0 j3 = this.f9668h;
        if ((j3 != null ? j3.getStatus() : null) != TextToolbarStatus.Shown || (j2 = this.f9668h) == null) {
            return;
        }
        j2.hide();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(ContinuationImpl continuationImpl) throws Throwable {
        TextFieldSelectionState$observeChanges$1 textFieldSelectionState$observeChanges$1;
        l lVar;
        if (continuationImpl instanceof TextFieldSelectionState$observeChanges$1) {
            textFieldSelectionState$observeChanges$1 = (TextFieldSelectionState$observeChanges$1) continuationImpl;
            int i3 = textFieldSelectionState$observeChanges$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                textFieldSelectionState$observeChanges$1.label = i3 - Integer.MIN_VALUE;
            } else {
                textFieldSelectionState$observeChanges$1 = new TextFieldSelectionState$observeChanges$1(this, continuationImpl);
            }
        } else {
            textFieldSelectionState$observeChanges$1 = new TextFieldSelectionState$observeChanges$1(this, continuationImpl);
        }
        Object obj = textFieldSelectionState$observeChanges$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = textFieldSelectionState$observeChanges$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lVar = (l) textFieldSelectionState$observeChanges$1.L$0;
            try {
                kotlin.f.b(obj);
                lVar.v(false);
                if (lVar.q() != TextToolbarState.None) {
                    lVar.r();
                }
                return m.f33901a;
            } catch (Throwable th) {
                th = th;
                lVar.v(false);
                if (lVar.q() != TextToolbarState.None) {
                    lVar.r();
                }
                throw th;
            }
        }
        kotlin.f.b(obj);
        try {
            TextFieldSelectionState$observeChanges$2 textFieldSelectionState$observeChanges$2 = new TextFieldSelectionState$observeChanges$2(this, null);
            textFieldSelectionState$observeChanges$1.L$0 = this;
            textFieldSelectionState$observeChanges$1.label = 1;
            if (kotlinx.coroutines.D.l(textFieldSelectionState$observeChanges$2, textFieldSelectionState$observeChanges$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            lVar = this;
            lVar.v(false);
            if (lVar.q() != TextToolbarState.None) {
                lVar.r();
            }
            return m.f33901a;
        } catch (Throwable th2) {
            th = th2;
            lVar = this;
            lVar.v(false);
            if (lVar.q() != TextToolbarState.None) {
                lVar.r();
            }
            throw th;
        }
    }

    public final void t() {
        androidx.compose.ui.text.f fVarA;
        String str;
        InterfaceC0795a0 interfaceC0795a0 = this.f9669i;
        if (interfaceC0795a0 == null || (fVarA = ((C0810i) interfaceC0795a0).a()) == null || (str = fVarA.f12237a) == null) {
            return;
        }
        C.e(this.f9662a, str, TextFieldEditUndoBehavior.NeverMerge, 2);
    }

    public final Object u(s sVar, boolean z10, SuspendLambda suspendLambda) {
        Object objL = kotlinx.coroutines.D.l(new TextFieldSelectionState$selectionHandleGestures$2(this, sVar, z10, null), suspendLambda);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : m.f33901a;
    }

    public final void v(boolean z10) {
        this.f9672n.setValue(Boolean.valueOf(z10));
    }

    public final void w(TextToolbarState textToolbarState) {
        this.f9673o.setValue(textToolbarState);
    }

    public final Object x(s sVar, p051dc.a aVar, p051dc.a aVar2, Continuation continuation) {
        Object objL = kotlinx.coroutines.D.l(new TextFieldSelectionState$textFieldGestures$2(this, sVar, aVar, aVar2, null), continuation);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : m.f33901a;
    }

    public final long y(androidx.compose.foundation.text2.input.i iVar, int i3, int i10, boolean z10, InterfaceC0524q interfaceC0524q) {
        long jB;
        H.a aVar;
        androidx.compose.foundation.text2.input.j jVar = (androidx.compose.foundation.text2.input.j) iVar;
        long j = jVar.f9709b;
        androidx.compose.ui.text.A a2 = new androidx.compose.ui.text.A(j);
        if (androidx.compose.ui.text.A.c(j)) {
            a2 = null;
        }
        z zVarB = this.f9663b.b();
        boolean z11 = false;
        if (zVarB == null) {
            jB = androidx.compose.ui.text.A.f12167b;
        } else if (a2 == null && interfaceC0524q.equals(C0523p.f9466e)) {
            jB = x.b(i3, i10);
        } else {
            J jV = AbstractC0508a.v(zVarB, i3, i10, this.f9675q, a2 != null ? a2.f12168a : androidx.compose.ui.text.A.f12167b, a2 == null, z10);
            if (a2 == null || jV.j(this.f9674p)) {
                C0521n c0521nA = interfaceC0524q.a(jV);
                long jB2 = x.b(c0521nA.f9461a.f9460b, c0521nA.f9462b.f9460b);
                this.f9674p = jV;
                if (!z10) {
                    i3 = i10;
                }
                this.f9675q = i3;
                jB = jB2;
            } else {
                jB = a2.f12168a;
            }
        }
        long j2 = jVar.f9709b;
        if (!androidx.compose.ui.text.A.b(jB, j2)) {
            if (androidx.compose.ui.text.A.g(jB) != androidx.compose.ui.text.A.g(j2) && androidx.compose.ui.text.A.b(x.b((int) (4294967295L & jB), (int) (jB >> 32)), j2)) {
                z11 = true;
            }
            if (((Boolean) this.j.getValue()).booleanValue() && !z11 && (aVar = this.f9667g) != null) {
                ((H.b) aVar).a();
            }
        }
        return jB;
    }
}
