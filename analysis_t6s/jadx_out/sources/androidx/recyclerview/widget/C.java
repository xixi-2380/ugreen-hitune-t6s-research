package androidx.recyclerview.widget;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadLocal f13275e = new ThreadLocal();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1000q f13276f = new C1000q(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f13278b;
    public long c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f13277a = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f13279d = new ArrayList();

    public static M0 c(RecyclerView recyclerView, int i3, long j) {
        int iH = recyclerView.mChildHelper.h();
        for (int i10 = 0; i10 < iH; i10++) {
            M0 childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.g(i10));
            if (childViewHolderInt.mPosition == i3 && !childViewHolderInt.isInvalid()) {
                return null;
            }
        }
        A0 a2 = recyclerView.mRecycler;
        if (j == Long.MAX_VALUE) {
            try {
                if (androidx.core.os.h.a()) {
                    Trace.beginSection("RV Prefetch forced - needed next frame");
                }
            } finally {
                recyclerView.onExitLayoutOrScroll(false);
                Trace.endSection();
            }
        }
        recyclerView.onEnterLayoutOrScroll();
        M0 m0L = a2.l(i3, j);
        if (m0L != null) {
            if (!m0L.isBound() || m0L.isInvalid()) {
                a2.a(m0L, false);
            } else {
                a2.i(m0L.itemView);
            }
        }
        return m0L;
    }

    public final void a(RecyclerView recyclerView, int i3, int i10) {
        if (recyclerView.isAttachedToWindow()) {
            if (RecyclerView.sDebugAssertionsEnabled && !this.f13277a.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            }
            if (this.f13278b == 0) {
                this.f13278b = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        A a2 = recyclerView.mPrefetchRegistry;
        a2.f13261a = i3;
        a2.f13262b = i10;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00d0  */
    public final void b(long j) {
        B b10;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        B b11;
        ArrayList arrayList = this.f13277a;
        int size = arrayList.size();
        int i3 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList.get(i11);
            if (recyclerView3.getWindowVisibility() == 0) {
                recyclerView3.mPrefetchRegistry.b(recyclerView3, false);
                i10 += recyclerView3.mPrefetchRegistry.f13263d;
            }
        }
        ArrayList arrayList2 = this.f13279d;
        arrayList2.ensureCapacity(i10);
        int i12 = 0;
        int i13 = 0;
        while (i12 < size) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList.get(i12);
            if (recyclerView4.getWindowVisibility() == 0) {
                A a2 = recyclerView4.mPrefetchRegistry;
                int iAbs = Math.abs(a2.f13262b) + Math.abs(a2.f13261a);
                for (int i14 = i3; i14 < a2.f13263d * 2; i14 += 2) {
                    if (i13 >= arrayList2.size()) {
                        b11 = new B();
                        arrayList2.add(b11);
                    } else {
                        b11 = (B) arrayList2.get(i13);
                    }
                    int[] iArr = a2.c;
                    int i15 = iArr[i14 + 1];
                    b11.f13271a = i15 <= iAbs;
                    b11.f13272b = iAbs;
                    b11.c = i15;
                    b11.f13273d = recyclerView4;
                    b11.f13274e = iArr[i14];
                    i13++;
                }
            }
            i12++;
            i3 = 0;
        }
        Collections.sort(arrayList2, f13276f);
        for (int i16 = 0; i16 < arrayList2.size() && (recyclerView = (b10 = (B) arrayList2.get(i16)).f13273d) != null; i16++) {
            M0 m0C = c(recyclerView, b10.f13274e, b10.f13271a ? Long.MAX_VALUE : j);
            if (m0C != null && m0C.mNestedRecyclerView != null && m0C.isBound() && !m0C.isInvalid() && (recyclerView2 = m0C.mNestedRecyclerView.get()) != null) {
                if (recyclerView2.mDataSetHasChangedAfterLayout && recyclerView2.mChildHelper.h() != 0) {
                    recyclerView2.removeAndRecycleViews();
                }
                A a10 = recyclerView2.mPrefetchRegistry;
                a10.b(recyclerView2, true);
                if (a10.f13263d != 0) {
                    try {
                        Trace.beginSection(j == Long.MAX_VALUE ? "RV Nested Prefetch" : "RV Nested Prefetch forced - needed next frame");
                        I0 i17 = recyclerView2.mState;
                        AbstractC0979f0 abstractC0979f0 = recyclerView2.mAdapter;
                        i17.f13315d = 1;
                        i17.f13316e = abstractC0979f0.getItemCount();
                        i17.f13318g = false;
                        i17.f13319h = false;
                        i17.f13320i = false;
                        for (int i18 = 0; i18 < a10.f13263d * 2; i18 += 2) {
                            c(recyclerView2, a10.c[i18], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            b10.f13271a = false;
            b10.f13272b = 0;
            b10.c = 0;
            b10.f13273d = null;
            b10.f13274e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f13277a;
        try {
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long jMax = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i3);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.c);
                }
            }
        } finally {
            this.f13278b = 0L;
            Trace.endSection();
        }
    }
}
