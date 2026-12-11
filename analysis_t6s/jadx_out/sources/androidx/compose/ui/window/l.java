package androidx.compose.ui.window;

import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.AbstractC0880j0;
import androidx.p011lifecycle.A;
import com.ugreen.iot.R;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends androidx.activity.p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p051dc.a f12521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f12522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f12523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f12524g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f12525h;

    public l(p051dc.a aVar, j jVar, View view, LayoutDirection layoutDirection, T.b bVar, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), (Build.VERSION.SDK_INT >= 31 || jVar.f12519e) ? R.style.DialogWindowTheme : R.style.FloatingDialogWindowTheme), 0);
        this.f12521d = aVar;
        this.f12522e = jVar;
        this.f12523f = view;
        float f10 = 8;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        this.f12525h = window.getAttributes().softInputMode & 240;
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        AbstractC0880j0.k(window, this.f12522e.f12519e);
        i iVar = new i(getContext(), window);
        iVar.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        iVar.setClipChildren(false);
        iVar.setElevation(bVar.k0(f10));
        iVar.setOutlineProvider(new androidx.compose.material3.internal.e(2));
        this.f12524g = iVar;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            c(viewGroup);
        }
        setContentView(iVar);
        A.m(iVar, A.e(view));
        A.n(iVar, A.f(view));
        androidx.p012savedstate.i.b(iVar, androidx.p012savedstate.i.a(view));
        d(this.f12521d, this.f12522e, layoutDirection);
        J.c.h(this.c, this, new Function1() { // from class: androidx.compose.ui.window.DialogWrapper$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.activity.A) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(androidx.activity.A a2) {
                l lVar = this.this$0;
                if (lVar.f12522e.f12516a) {
                    lVar.f12521d.invoke();
                }
            }
        });
    }

    public static final void c(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof i) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                c(viewGroup2);
            }
        }
    }

    public final void d(p051dc.a aVar, j jVar, LayoutDirection layoutDirection) {
        Window window;
        this.f12521d = aVar;
        this.f12522e = jVar;
        SecureFlagPolicy secureFlagPolicy = jVar.c;
        boolean z10 = jVar.f12518d;
        boolean zB = f.b(this.f12523f);
        int i3 = t.f12548a[secureFlagPolicy.ordinal()];
        int i10 = 0;
        if (i3 == 1) {
            zB = false;
        } else if (i3 == 2) {
            zB = true;
        } else if (i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        Window window2 = getWindow();
        kotlin.jvm.internal.h.d(window2);
        window2.setFlags(zB ? 8192 : -8193, 8192);
        int i11 = k.f12520a[layoutDirection.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i10 = 1;
        }
        i iVar = this.f12524g;
        iVar.setLayoutDirection(i10);
        if (z10 && !iVar.k && (window = getWindow()) != null) {
            window.setLayout(-2, -2);
        }
        iVar.k = z10;
        if (Build.VERSION.SDK_INT < 31) {
            if (jVar.f12519e) {
                Window window3 = getWindow();
                if (window3 != null) {
                    window3.setSoftInputMode(this.f12525h);
                    return;
                }
                return;
            }
            Window window4 = getWindow();
            if (window4 != null) {
                window4.setSoftInputMode(16);
            }
        }
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent && this.f12522e.f12517b) {
            this.f12521d.invoke();
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}
