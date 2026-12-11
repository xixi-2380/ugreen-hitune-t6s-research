package androidx.compose.material3.internal;

import T.j;
import T.k;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.D;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.T;
import androidx.compose.ui.platform.AbstractC0794a;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.r;
import androidx.p011lifecycle.A;
import androidx.p012savedstate.i;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends AbstractC0794a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p051dc.a f10283i;
    public final View j;
    public final r k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final WindowManager f10284l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final WindowManager.LayoutParams f10285m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LayoutDirection f10286n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0682i0 f10287o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0682i0 f10288p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final D f10289q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Rect f10290r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Rect f10291s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0682i0 f10292t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f10293u;

    public g(p051dc.a aVar, View view, r rVar, boolean z10, T.b bVar, UUID uuid) {
        super(view.getContext());
        this.f10283i = aVar;
        this.j = view;
        this.k = rVar;
        Object systemService = view.getContext().getSystemService("window");
        h.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f10284l = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        layoutParams.flags = 393248;
        layoutParams.flags = z10 ? 393216 : 393248;
        layoutParams.softInputMode = 1;
        layoutParams.type = 1000;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.f10285m = layoutParams;
        this.f10286n = LayoutDirection.Ltr;
        T t3 = T.f10671f;
        this.f10287o = C0663c.J(null, t3);
        this.f10288p = C0663c.J(null, t3);
        this.f10289q = C0663c.A(new p051dc.a() { // from class: androidx.compose.material3.internal.PopupLayout$canCalculatePosition$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Boolean invoke() {
                return Boolean.valueOf((((j) this.this$0.f10287o.getValue()) == null || ((k) this.this$0.f10288p.getValue()) == null) ? false : true);
            }
        });
        this.f10290r = new Rect();
        this.f10291s = new Rect();
        setId(android.R.id.content);
        A.m(this, A.e(view));
        A.n(this, A.f(view));
        i.b(this, i.a(view));
        view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(bVar.k0((float) 8));
        setOutlineProvider(new e(0));
        this.f10292t = C0663c.J(a.f10277a, t3);
    }

    @Override // androidx.compose.ui.platform.AbstractC0794a
    public final void a(InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1284481754);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.h(this) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i10 & 3) == 2 && c0691n.z()) {
            c0691n.N();
        } else {
            ((Function2) this.f10292t.getValue()).invoke(c0691n, 0);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.internal.PopupLayout$Content$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i11) {
                    this.$tmp0_rcvr.a(interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (keyEvent.getKeyCode() == 4) {
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                }
                return true;
            }
            if (keyEvent.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                p051dc.a aVar = this.f10283i;
                if (aVar != null) {
                    aVar.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // androidx.compose.ui.platform.AbstractC0794a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f10293u;
    }

    public final void h(p051dc.a aVar, LayoutDirection layoutDirection) {
        this.f10283i = aVar;
        int i3 = f.f10282a[layoutDirection.ordinal()];
        int i10 = 1;
        if (i3 == 1) {
            i10 = 0;
        } else if (i3 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        super.setLayoutDirection(i10);
    }

    public final void i() {
        k kVar;
        j jVar = (j) this.f10287o.getValue();
        if (jVar == null || (kVar = (k) this.f10288p.getValue()) == null) {
            return;
        }
        long j = kVar.f4796a;
        View view = this.j;
        Rect rect = this.f10290r;
        view.getWindowVisibleDisplayFrame(rect);
        long jA = this.k.a(jVar, F0.a.a(rect.right - rect.left, rect.bottom - rect.top), this.f10286n, j);
        int i3 = T.i.c;
        WindowManager.LayoutParams layoutParams = this.f10285m;
        layoutParams.x = (int) (jA >> 32);
        layoutParams.y = (int) (jA & 4294967295L);
        this.f10284l.updateViewLayout(this, layoutParams);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        View view = this.j;
        Rect rect = this.f10291s;
        view.getWindowVisibleDisplayFrame(rect);
        if (h.b(rect, this.f10290r)) {
            return;
        }
        i();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 4 || (motionEvent.getAction() == 0 && (motionEvent.getX() < CropImageView.DEFAULT_ASPECT_RATIO || motionEvent.getX() >= getWidth() || motionEvent.getY() < CropImageView.DEFAULT_ASPECT_RATIO || motionEvent.getY() >= getHeight()))) {
            boolean z10 = motionEvent.getRawX() == CropImageView.DEFAULT_ASPECT_RATIO && motionEvent.getRawY() == CropImageView.DEFAULT_ASPECT_RATIO;
            if (((j) this.f10287o.getValue()) == null || !z10) {
                p051dc.a aVar = this.f10283i;
                if (aVar != null) {
                    aVar.invoke();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setLayoutDirection(int i3) {
    }
}
