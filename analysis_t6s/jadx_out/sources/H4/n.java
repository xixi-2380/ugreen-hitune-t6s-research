package H4;

import android.view.View;
import androidx.core.view.AbstractC0872f0;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f2445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2446b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2447d;

    public n(View view) {
        this.f2445a = view;
    }

    public final void a() {
        int i3 = this.f2447d;
        View view = this.f2445a;
        int top = i3 - (view.getTop() - this.f2446b);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        view.offsetTopAndBottom(top);
        view.offsetLeftAndRight(0 - (view.getLeft() - this.c));
    }

    public final boolean b(int i3) {
        if (this.f2447d == i3) {
            return false;
        }
        this.f2447d = i3;
        a();
        return true;
    }
}
