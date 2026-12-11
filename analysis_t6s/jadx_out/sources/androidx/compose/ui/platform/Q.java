package androidx.compose.ui.platform;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Q implements Choreographer.FrameCallback, Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ S f11864a;

    public Q(S s10) {
        this.f11864a = s10;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.f11864a.f11867d.removeCallbacks(this);
        S.g0(this.f11864a);
        S s10 = this.f11864a;
        synchronized (s10.f11868e) {
            if (s10.j) {
                s10.j = false;
                ArrayList arrayList = s10.f11870g;
                s10.f11870g = s10.f11871h;
                s10.f11871h = arrayList;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((Choreographer.FrameCallback) arrayList.get(i3)).doFrame(j);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        S.g0(this.f11864a);
        S s10 = this.f11864a;
        synchronized (s10.f11868e) {
            if (s10.f11870g.isEmpty()) {
                s10.c.removeFrameCallback(this);
                s10.j = false;
            }
        }
    }
}
