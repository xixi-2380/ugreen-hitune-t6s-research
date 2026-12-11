package p154m;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.t1;
import androidx.core.view.C0882k0;
import androidx.core.view.InterfaceC0884l0;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    public Interpolator c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InterfaceC0884l0 f35823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f35824e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f35822b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t1 f35825f = new t1(this);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f35821a = new ArrayList();

    public final void a() {
        if (this.f35824e) {
            Iterator it = this.f35821a.iterator();
            while (it.hasNext()) {
                ((C0882k0) it.next()).b();
            }
            this.f35824e = false;
        }
    }

    public final void b() {
        View view;
        if (this.f35824e) {
            return;
        }
        for (C0882k0 c0882k0 : this.f35821a) {
            long j = this.f35822b;
            if (j >= 0) {
                c0882k0.c(j);
            }
            Interpolator interpolator = this.c;
            if (interpolator != null && (view = (View) c0882k0.f12765a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.f35823d != null) {
                c0882k0.d(this.f35825f);
            }
            View view2 = (View) c0882k0.f12765a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f35824e = true;
    }
}
