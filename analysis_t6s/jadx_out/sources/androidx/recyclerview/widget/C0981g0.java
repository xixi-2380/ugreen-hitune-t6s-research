package androidx.recyclerview.widget;

import android.database.Observable;

/* JADX INFO: renamed from: androidx.recyclerview.widget.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0981g0 extends Observable {
    public final boolean a() {
        return !((Observable) this).mObservers.isEmpty();
    }

    public final void b() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC0983h0) ((Observable) this).mObservers.get(size)).onChanged();
        }
    }

    public final void c(int i3, int i10) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC0983h0) ((Observable) this).mObservers.get(size)).onItemRangeMoved(i3, i10, 1);
        }
    }

    public final void d(int i3, int i10, Object obj) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC0983h0) ((Observable) this).mObservers.get(size)).onItemRangeChanged(i3, i10, obj);
        }
    }

    public final void e(int i3, int i10) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC0983h0) ((Observable) this).mObservers.get(size)).onItemRangeInserted(i3, i10);
        }
    }

    public final void f(int i3, int i10) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC0983h0) ((Observable) this).mObservers.get(size)).onItemRangeRemoved(i3, i10);
        }
    }

    public final void g() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC0983h0) ((Observable) this).mObservers.get(size)).onStateRestorationPolicyChanged();
        }
    }
}
