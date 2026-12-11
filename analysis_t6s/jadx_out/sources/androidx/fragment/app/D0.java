package androidx.fragment.app;

import android.view.View;
import androidx.core.view.AbstractC0872f0;
import androidx.recyclerview.widget.AbstractC0974d;
import androidx.recyclerview.widget.C0976e;
import androidx.recyclerview.widget.C0980g;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12883a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12884b;
    public final /* synthetic */ List c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f12885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f12886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f12887f;

    public D0(int i3, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f12884b = i3;
        this.c = arrayList;
        this.f12885d = arrayList2;
        this.f12886e = arrayList3;
        this.f12887f = arrayList4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f12883a;
        Object obj = this.f12887f;
        switch (i3) {
            case 0:
                for (int i10 = 0; i10 < this.f12884b; i10++) {
                    View view = (View) ((ArrayList) this.c).get(i10);
                    String str = (String) ((ArrayList) this.f12885d).get(i10);
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    androidx.core.view.W.n(view, str);
                    androidx.core.view.W.n((View) ((ArrayList) this.f12886e).get(i10), (String) ((ArrayList) obj).get(i10));
                }
                break;
            default:
                ((C0980g) obj).c.execute(new Ba.m(3, this, AbstractC0974d.e(new C0976e(this))));
                break;
        }
    }

    public D0(C0980g c0980g, List list, List list2, int i3, Runnable runnable) {
        this.f12887f = c0980g;
        this.c = list;
        this.f12885d = list2;
        this.f12884b = i3;
        this.f12886e = runnable;
    }
}
