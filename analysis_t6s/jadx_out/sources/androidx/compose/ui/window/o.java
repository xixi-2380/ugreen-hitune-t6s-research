package androidx.compose.ui.window;

import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.compose.runtime.AbstractC0695p;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.D;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.T;
import androidx.compose.runtime.snapshots.u;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.platform.AbstractC0794a;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.p011lifecycle.A;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o extends AbstractC0794a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final Function1 f12528A = new Function1() { // from class: androidx.compose.ui.window.PopupLayout$Companion$onCommitAffectingPopupPosition$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((o) obj);
            return kotlin.m.f33901a;
        }

        public final void invoke(o oVar) {
            if (oVar.isAttachedToWindow()) {
                oVar.m();
            }
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p051dc.a f12529i;
    public s j;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final View f12530l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q f12531m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final WindowManager f12532n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final WindowManager.LayoutParams f12533o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public r f12534p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public LayoutDirection f12535q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0682i0 f12536r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0682i0 f12537s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public T.j f12538t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final D f12539u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Rect f12540v;
    public final u w;
    public final C0682i0 x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f12541y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int[] f12542z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p051dc.a aVar, s sVar, String str, View view, T.b bVar, r rVar, UUID uuid) {
        super(view.getContext());
        q pVar = Build.VERSION.SDK_INT >= 29 ? new p() : new q();
        this.f12529i = aVar;
        this.j = sVar;
        this.k = str;
        this.f12530l = view;
        this.f12531m = pVar;
        Object systemService = view.getContext().getSystemService("window");
        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f12532n = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        layoutParams.flags = (layoutParams.flags & (-8552473)) | 262144;
        layoutParams.type = 1002;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.f12533o = layoutParams;
        this.f12534p = rVar;
        this.f12535q = LayoutDirection.Ltr;
        T t3 = T.f10671f;
        this.f12536r = C0663c.J(null, t3);
        this.f12537s = C0663c.J(null, t3);
        this.f12539u = C0663c.A(new p051dc.a() { // from class: androidx.compose.ui.window.PopupLayout$canCalculatePosition$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Boolean invoke() {
                return Boolean.valueOf((this.this$0.getParentLayoutCoordinates() == null || this.this$0.m373getPopupContentSizebOM6tXw() == null) ? false : true);
            }
        });
        this.f12540v = new Rect();
        this.w = new u(new PopupLayout$snapshotStateObserver$1(this));
        setId(android.R.id.content);
        A.m(this, A.e(view));
        A.n(this, A.f(view));
        androidx.p012savedstate.i.b(this, androidx.p012savedstate.i.a(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(bVar.k0((float) 8));
        setOutlineProvider(new androidx.compose.material3.internal.e(3));
        this.x = C0663c.J(h.f12513a, t3);
        this.f12542z = new int[2];
    }

    private final Function2 getContent() {
        return (Function2) this.x.getValue();
    }

    private final int getDisplayHeight() {
        return p078fc.b.X(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density);
    }

    private final int getDisplayWidth() {
        return p078fc.b.X(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC0759p getParentLayoutCoordinates() {
        return (InterfaceC0759p) this.f12537s.getValue();
    }

    private final void setClippingEnabled(boolean z10) {
        WindowManager.LayoutParams layoutParams = this.f12533o;
        layoutParams.flags = z10 ? layoutParams.flags & (-513) : layoutParams.flags | 512;
        this.f12531m.getClass();
        this.f12532n.updateViewLayout(this, layoutParams);
    }

    private final void setContent(Function2 function2) {
        this.x.setValue(function2);
    }

    private final void setIsFocusable(boolean z10) {
        WindowManager.LayoutParams layoutParams = this.f12533o;
        layoutParams.flags = !z10 ? layoutParams.flags | 8 : layoutParams.flags & (-9);
        this.f12531m.getClass();
        this.f12532n.updateViewLayout(this, layoutParams);
    }

    private final void setParentLayoutCoordinates(InterfaceC0759p interfaceC0759p) {
        this.f12537s.setValue(interfaceC0759p);
    }

    private final void setSecurePolicy(SecureFlagPolicy secureFlagPolicy) {
        boolean zB = f.b(this.f12530l);
        int i3 = t.f12548a[secureFlagPolicy.ordinal()];
        if (i3 == 1) {
            zB = false;
        } else if (i3 == 2) {
            zB = true;
        } else if (i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        WindowManager.LayoutParams layoutParams = this.f12533o;
        layoutParams.flags = zB ? layoutParams.flags | 8192 : layoutParams.flags & (-8193);
        this.f12531m.getClass();
        this.f12532n.updateViewLayout(this, layoutParams);
    }

    @Override // androidx.compose.ui.platform.AbstractC0794a
    public final void a(InterfaceC0683j interfaceC0683j, final int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-857613600);
        getContent().invoke(c0691n, 0);
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.window.PopupLayout$Content$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i10) {
                    this.$tmp0_rcvr.a(interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (keyEvent.getKeyCode() == 4 && this.j.f12544b) {
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                p051dc.a aVar = this.f12529i;
                if (aVar != null) {
                    aVar.invoke();
                }
            }
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // androidx.compose.ui.platform.AbstractC0794a
    public final void e(int i3, int i10, int i11, int i12, boolean z10) {
        super.e(i3, i10, i11, i12, z10);
        this.j.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        WindowManager.LayoutParams layoutParams = this.f12533o;
        layoutParams.width = measuredWidth;
        layoutParams.height = childAt.getMeasuredHeight();
        this.f12531m.getClass();
        this.f12532n.updateViewLayout(this, layoutParams);
    }

    @Override // androidx.compose.ui.platform.AbstractC0794a
    public final void f(int i3, int i10) {
        this.j.getClass();
        super.f(View.MeasureSpec.makeMeasureSpec(getDisplayWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getDisplayHeight(), Integer.MIN_VALUE));
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.f12539u.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui_release() {
        return this.f12533o;
    }

    public final LayoutDirection getParentLayoutDirection() {
        return this.f12535q;
    }

    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final T.k m373getPopupContentSizebOM6tXw() {
        return (T.k) this.f12536r.getValue();
    }

    public final r getPositionProvider() {
        return this.f12534p;
    }

    @Override // androidx.compose.ui.platform.AbstractC0794a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f12541y;
    }

    public final String getTestTag() {
        return this.k;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    public final void i(AbstractC0695p abstractC0695p, Function2 function2) {
        setParentCompositionContext(abstractC0695p);
        setContent(function2);
        this.f12541y = true;
    }

    public final void j(p051dc.a aVar, s sVar, String str, LayoutDirection layoutDirection) {
        this.f12529i = aVar;
        sVar.getClass();
        this.j = sVar;
        this.k = str;
        setIsFocusable(sVar.f12543a);
        setSecurePolicy(sVar.f12545d);
        setClippingEnabled(sVar.f12547f);
        int i3 = m.f12526a[layoutDirection.ordinal()];
        int i10 = 1;
        if (i3 == 1) {
            i10 = 0;
        } else if (i3 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        super.setLayoutDirection(i10);
    }

    public final void k() {
        InterfaceC0759p parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates == null) {
            return;
        }
        long jK = parentLayoutCoordinates.k();
        long jU = parentLayoutCoordinates.u(F.c.f1550b);
        T.j jVarA = p289y3.a.a(ve.a.k(p078fc.b.X(F.c.d(jU)), p078fc.b.X(F.c.e(jU))), jK);
        if (jVarA.equals(this.f12538t)) {
            return;
        }
        this.f12538t = jVarA;
        m();
    }

    public final void l(InterfaceC0759p interfaceC0759p) {
        setParentLayoutCoordinates(interfaceC0759p);
        k();
    }

    public final void m() {
        T.k kVarM373getPopupContentSizebOM6tXw;
        final T.j jVar = this.f12538t;
        if (jVar == null || (kVarM373getPopupContentSizebOM6tXw = m373getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        final long j = kVarM373getPopupContentSizebOM6tXw.f4796a;
        q qVar = this.f12531m;
        qVar.getClass();
        View view = this.f12530l;
        Rect rect = this.f12540v;
        view.getWindowVisibleDisplayFrame(rect);
        final long jA = F0.a.a(rect.right - rect.left, rect.bottom - rect.top);
        final Ref$LongRef ref$LongRef = new Ref$LongRef();
        ref$LongRef.element = T.i.f4791b;
        this.w.d(this, f12528A, new p051dc.a() { // from class: androidx.compose.ui.window.PopupLayout$updatePosition$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m372invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m372invoke() {
                ref$LongRef.element = this.getPositionProvider().a(jVar, jA, this.getParentLayoutDirection(), j);
            }
        });
        long j2 = ref$LongRef.element;
        WindowManager.LayoutParams layoutParams = this.f12533o;
        layoutParams.x = (int) (j2 >> 32);
        layoutParams.y = (int) (j2 & 4294967295L);
        if (this.j.f12546e) {
            qVar.a(this, (int) (jA >> 32), (int) (jA & 4294967295L));
        }
        this.f12532n.updateViewLayout(this, layoutParams);
    }

    @Override // androidx.compose.ui.platform.AbstractC0794a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w.e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u uVar = this.w;
        androidx.compose.runtime.snapshots.f fVar = uVar.f10970g;
        if (fVar != null) {
            fVar.a();
        }
        uVar.b();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.j.c) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < CropImageView.DEFAULT_ASPECT_RATIO || motionEvent.getX() >= getWidth() || motionEvent.getY() < CropImageView.DEFAULT_ASPECT_RATIO || motionEvent.getY() >= getHeight())) {
            p051dc.a aVar = this.f12529i;
            if (aVar != null) {
                aVar.invoke();
                return true;
            }
        } else {
            if (motionEvent == null || motionEvent.getAction() != 4) {
                return super.onTouchEvent(motionEvent);
            }
            p051dc.a aVar2 = this.f12529i;
            if (aVar2 != null) {
                aVar2.invoke();
            }
        }
        return true;
    }

    public final void setParentLayoutDirection(LayoutDirection layoutDirection) {
        this.f12535q = layoutDirection;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m374setPopupContentSizefhxjrPA(T.k kVar) {
        this.f12536r.setValue(kVar);
    }

    public final void setPositionProvider(r rVar) {
        this.f12534p = rVar;
    }

    public final void setTestTag(String str) {
        this.k = str;
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    public AbstractC0794a getSubCompositionView() {
        return this;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i3) {
    }
}
