package p167n;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f36083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f36084b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f36086e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f36088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u f36089h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public r f36090i;
    public PopupWindow.OnDismissListener j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36087f = 8388611;
    public final s k = new s(this);

    public t(Context context, j jVar, View view, boolean z10, int i3, int i10) {
        this.f36083a = context;
        this.f36084b = jVar;
        this.f36086e = view;
        this.c = z10;
        this.f36085d = i3;
    }

    public final r a() {
        r a2;
        if (this.f36090i == null) {
            Context context = this.f36083a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                a2 = new d(context, this.f36086e, this.f36085d, this.c);
            } else {
                a2 = new A(this.f36083a, this.f36084b, this.f36086e, this.f36085d, this.c);
            }
            a2.k(this.f36084b);
            a2.r(this.k);
            a2.n(this.f36086e);
            a2.j(this.f36089h);
            a2.o(this.f36088g);
            a2.p(this.f36087f);
            this.f36090i = a2;
        }
        return this.f36090i;
    }

    public final boolean b() {
        r rVar = this.f36090i;
        return rVar != null && rVar.isShowing();
    }

    public void c() {
        this.f36090i = null;
        PopupWindow.OnDismissListener onDismissListener = this.j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i3, int i10, boolean z10, boolean z11) {
        r rVarA = a();
        rVarA.s(z11);
        if (z10) {
            if ((Gravity.getAbsoluteGravity(this.f36087f, this.f36086e.getLayoutDirection()) & 7) == 5) {
                i3 -= this.f36086e.getWidth();
            }
            rVarA.q(i3);
            rVarA.t(i10);
            int i11 = (int) ((this.f36083a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            rVarA.f36081a = new Rect(i3 - i11, i10 - i11, i3 + i11, i10 + i11);
        }
        rVarA.show();
    }
}
