package androidx.appcompat.widget;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class V extends p081g0.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f7772h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7773i;
    public final /* synthetic */ WeakReference j;
    public final /* synthetic */ Z k;

    public V(Z z10, int i3, int i10, WeakReference weakReference) {
        this.k = z10;
        this.f7772h = i3;
        this.f7773i = i10;
        this.j = weakReference;
    }

    @Override // p081g0.b
    public final void h(Typeface typeface) {
        int i3;
        if (Build.VERSION.SDK_INT >= 28 && (i3 = this.f7772h) != -1) {
            typeface = Y.a(typeface, i3, (this.f7773i & 2) != 0);
        }
        Z z10 = this.k;
        if (z10.f7787m) {
            z10.f7786l = typeface;
            TextView textView = (TextView) this.j.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new Ba.l(textView, typeface, z10.j, 3));
                } else {
                    textView.setTypeface(typeface, z10.j);
                }
            }
        }
    }

    @Override // p081g0.b
    public final void g(int i3) {
    }
}
