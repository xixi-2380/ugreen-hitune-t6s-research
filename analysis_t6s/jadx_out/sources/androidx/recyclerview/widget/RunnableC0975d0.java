package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.AbstractC0872f0;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: androidx.recyclerview.widget.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0975d0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f13459b;

    public /* synthetic */ RunnableC0975d0(RecyclerView recyclerView, int i3) {
        this.f13458a = i3;
        this.f13459b = recyclerView;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0119  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        int i3 = this.f13458a;
        RecyclerView recyclerView = this.f13459b;
        switch (i3) {
            case 0:
                if (recyclerView.mFirstLayoutComplete && !recyclerView.isLayoutRequested()) {
                    if (!recyclerView.mIsAttached) {
                        recyclerView.requestLayout();
                    } else if (recyclerView.mLayoutSuppressed) {
                        recyclerView.mLayoutWasDefered = true;
                    } else {
                        recyclerView.consumePendingUpdateOperations();
                    }
                    break;
                }
                break;
            default:
                AbstractC0995n0 abstractC0995n0 = recyclerView.mItemAnimator;
                if (abstractC0995n0 != null) {
                    C0998p c0998p = (C0998p) abstractC0995n0;
                    long j = c0998p.f13502d;
                    ArrayList<M0> arrayList = c0998p.f13511h;
                    boolean zIsEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = c0998p.j;
                    boolean zIsEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = c0998p.k;
                    boolean zIsEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = c0998p.f13512i;
                    boolean zIsEmpty4 = arrayList4.isEmpty();
                    if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
                        z10 = false;
                    } else {
                        for (M0 m2 : arrayList) {
                            View view = m2.itemView;
                            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                            c0998p.f13518q.add(m2);
                            viewPropertyAnimatorAnimate.setDuration(j).alpha(CropImageView.DEFAULT_ASPECT_RATIO).setListener(new C0988k(c0998p, m2, viewPropertyAnimatorAnimate, view)).start();
                            arrayList = arrayList;
                            zIsEmpty = zIsEmpty;
                        }
                        boolean z11 = zIsEmpty;
                        arrayList.clear();
                        if (!zIsEmpty2) {
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.addAll(arrayList2);
                            c0998p.f13514m.add(arrayList5);
                            arrayList2.clear();
                            RunnableC0986j runnableC0986j = new RunnableC0986j(c0998p, arrayList5, 0);
                            if (z11) {
                                runnableC0986j.run();
                            } else {
                                View view2 = ((C0996o) arrayList5.get(0)).f13505a.itemView;
                                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                                view2.postOnAnimationDelayed(runnableC0986j, j);
                            }
                        }
                        if (!zIsEmpty3) {
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.addAll(arrayList3);
                            c0998p.f13515n.add(arrayList6);
                            arrayList3.clear();
                            RunnableC0986j runnableC0986j2 = new RunnableC0986j(c0998p, arrayList6, 1);
                            if (z11) {
                                runnableC0986j2.run();
                            } else {
                                View view3 = ((C0994n) arrayList6.get(0)).f13495a.itemView;
                                WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
                                view3.postOnAnimationDelayed(runnableC0986j2, j);
                            }
                        }
                        if (zIsEmpty4) {
                            z10 = false;
                        } else {
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.addAll(arrayList4);
                            c0998p.f13513l.add(arrayList7);
                            arrayList4.clear();
                            RunnableC0986j runnableC0986j3 = new RunnableC0986j(c0998p, arrayList7, 2);
                            if (z11 && zIsEmpty2 && zIsEmpty3) {
                                runnableC0986j3.run();
                                z10 = false;
                            } else {
                                if (z11) {
                                    j = 0;
                                }
                                long jMax = Math.max(!zIsEmpty2 ? c0998p.f13503e : 0L, zIsEmpty3 ? 0L : c0998p.f13504f) + j;
                                z10 = false;
                                View view4 = ((M0) arrayList7.get(0)).itemView;
                                WeakHashMap weakHashMap3 = AbstractC0872f0.f12745a;
                                view4.postOnAnimationDelayed(runnableC0986j3, jMax);
                            }
                        }
                    }
                } else {
                    z10 = false;
                }
                recyclerView.mPostedAnimatorRunner = z10;
                break;
        }
    }
}
