package androidx.recyclerview.widget;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class X extends AbstractC0979f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0980g f13434a;

    public X(AbstractC0974d abstractC0974d) {
        W w = new W(this);
        C0972c c0972c = new C0972c(this);
        synchronized (AbstractC0974d.f13456a) {
            try {
                if (AbstractC0974d.f13457b == null) {
                    AbstractC0974d.f13457b = Executors.newFixedThreadPool(2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C0980g c0980g = new C0980g(c0972c, new X1.b(19, AbstractC0974d.f13457b, abstractC0974d));
        this.f13434a = c0980g;
        c0980g.f13466d.add(w);
    }

    public final void a(List list, Runnable runnable) {
        C0980g c0980g = this.f13434a;
        C0972c c0972c = c0980g.f13464a;
        int i3 = c0980g.f13469g + 1;
        c0980g.f13469g = i3;
        List list2 = c0980g.f13467e;
        if (list == list2) {
            runnable.run();
            return;
        }
        if (list == null) {
            int size = list2.size();
            c0980g.f13467e = null;
            c0980g.f13468f = Collections.EMPTY_LIST;
            c0972c.b(0, size);
            c0980g.a(runnable);
            return;
        }
        if (list2 != null) {
            ((Executor) c0980g.f13465b.f5600b).execute(new androidx.fragment.app.D0(c0980g, list2, list, i3, runnable));
            return;
        }
        c0980g.f13467e = list;
        c0980g.f13468f = Collections.unmodifiableList(list);
        c0972c.a(0, list.size());
        c0980g.a(runnable);
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final int getItemCount() {
        return this.f13434a.f13468f.size();
    }
}
