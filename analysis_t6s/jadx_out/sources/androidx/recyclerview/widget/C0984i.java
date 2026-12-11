package androidx.recyclerview.widget;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.recyclerview.widget.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0984i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0977e0 f13474a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f13477e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13476d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Gb.a f13475b = new Gb.a(5);
    public final ArrayList c = new ArrayList();

    public C0984i(C0977e0 c0977e0) {
        this.f13474a = c0977e0;
    }

    public final void a(View view, int i3, boolean z10) {
        RecyclerView recyclerView = this.f13474a.f13461a;
        int childCount = i3 < 0 ? recyclerView.getChildCount() : f(i3);
        this.f13475b.t(childCount, z10);
        if (z10) {
            i(view);
        }
        recyclerView.addView(view, childCount);
        recyclerView.dispatchChildAttached(view);
    }

    public final void b(View view, int i3, ViewGroup.LayoutParams layoutParams, boolean z10) {
        RecyclerView recyclerView = this.f13474a.f13461a;
        int childCount = i3 < 0 ? recyclerView.getChildCount() : f(i3);
        this.f13475b.t(childCount, z10);
        if (z10) {
            i(view);
        }
        M0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (!childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                StringBuilder sb2 = new StringBuilder("Called attach on a child which is not detached: ");
                sb2.append(childViewHolderInt);
                throw new IllegalArgumentException(androidx.media3.common.d.e(recyclerView, sb2));
            }
            if (RecyclerView.sVerboseLoggingEnabled) {
                Log.d("RecyclerView", "reAttach " + childViewHolderInt);
            }
            childViewHolderInt.clearTmpDetachFlag();
        } else if (RecyclerView.sDebugAssertionsEnabled) {
            StringBuilder sb3 = new StringBuilder("No ViewHolder found for child: ");
            sb3.append(view);
            sb3.append(", index: ");
            sb3.append(childCount);
            throw new IllegalArgumentException(androidx.media3.common.d.e(recyclerView, sb3));
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public final void c(int i3) {
        int iF = f(i3);
        this.f13475b.u(iF);
        RecyclerView recyclerView = this.f13474a.f13461a;
        View childAt = recyclerView.getChildAt(iF);
        if (childAt != null) {
            M0 childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt);
            if (childViewHolderInt != null) {
                if (childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                    StringBuilder sb2 = new StringBuilder("called detach on an already detached child ");
                    sb2.append(childViewHolderInt);
                    throw new IllegalArgumentException(androidx.media3.common.d.e(recyclerView, sb2));
                }
                if (RecyclerView.sVerboseLoggingEnabled) {
                    Log.d("RecyclerView", "tmpDetach " + childViewHolderInt);
                }
                childViewHolderInt.addFlags(256);
            }
        } else if (RecyclerView.sDebugAssertionsEnabled) {
            StringBuilder sb3 = new StringBuilder("No view at offset ");
            sb3.append(iF);
            throw new IllegalArgumentException(androidx.media3.common.d.e(recyclerView, sb3));
        }
        recyclerView.detachViewFromParent(iF);
    }

    public final View d(int i3) {
        return this.f13474a.f13461a.getChildAt(f(i3));
    }

    public final int e() {
        return this.f13474a.f13461a.getChildCount() - this.c.size();
    }

    public final int f(int i3) {
        if (i3 < 0) {
            return -1;
        }
        int childCount = this.f13474a.f13461a.getChildCount();
        int i10 = i3;
        while (i10 < childCount) {
            Gb.a aVar = this.f13475b;
            int iQ = i3 - (i10 - aVar.q(i10));
            if (iQ == 0) {
                while (aVar.s(i10)) {
                    i10++;
                }
                return i10;
            }
            i10 += iQ;
        }
        return -1;
    }

    public final View g(int i3) {
        return this.f13474a.f13461a.getChildAt(i3);
    }

    public final int h() {
        return this.f13474a.f13461a.getChildCount();
    }

    public final void i(View view) {
        this.c.add(view);
        M0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            childViewHolderInt.onEnteredHiddenState(this.f13474a.f13461a);
        }
    }

    public final int j(View view) {
        int iIndexOfChild = this.f13474a.f13461a.indexOfChild(view);
        if (iIndexOfChild == -1) {
            return -1;
        }
        Gb.a aVar = this.f13475b;
        if (aVar.s(iIndexOfChild)) {
            return -1;
        }
        return iIndexOfChild - aVar.q(iIndexOfChild);
    }

    public final void k(int i3) {
        C0977e0 c0977e0 = this.f13474a;
        int i10 = this.f13476d;
        if (i10 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i10 == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            int iF = f(i3);
            View childAt = c0977e0.f13461a.getChildAt(iF);
            if (childAt != null) {
                this.f13476d = 1;
                this.f13477e = childAt;
                if (this.f13475b.u(iF)) {
                    l(childAt);
                }
                c0977e0.e(iF);
            }
        } finally {
            this.f13476d = 0;
            this.f13477e = null;
        }
    }

    public final void l(View view) {
        M0 childViewHolderInt;
        if (!this.c.remove(view) || (childViewHolderInt = RecyclerView.getChildViewHolderInt(view)) == null) {
            return;
        }
        childViewHolderInt.onLeftHiddenState(this.f13474a.f13461a);
    }

    public final String toString() {
        return this.f13475b.toString() + ", hidden list:" + this.c.size();
    }
}
