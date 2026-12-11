package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0986j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f13479b;
    public final /* synthetic */ C0998p c;

    public /* synthetic */ RunnableC0986j(C0998p c0998p, ArrayList arrayList, int i3) {
        this.f13478a = i3;
        this.c = c0998p;
        this.f13479b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13478a) {
            case 0:
                ArrayList arrayList = this.f13479b;
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    C0998p c0998p = this.c;
                    if (!zHasNext) {
                        arrayList.clear();
                        c0998p.f13514m.remove(arrayList);
                    } else {
                        C0996o c0996o = (C0996o) it.next();
                        M0 m2 = c0996o.f13505a;
                        int i3 = c0996o.f13506b;
                        int i10 = c0996o.c;
                        int i11 = c0996o.f13507d;
                        int i12 = c0996o.f13508e;
                        c0998p.getClass();
                        View view = m2.itemView;
                        int i13 = i11 - i3;
                        int i14 = i12 - i10;
                        if (i13 != 0) {
                            view.animate().translationX(CropImageView.DEFAULT_ASPECT_RATIO);
                        }
                        if (i14 != 0) {
                            view.animate().translationY(CropImageView.DEFAULT_ASPECT_RATIO);
                        }
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        c0998p.f13517p.add(m2);
                        viewPropertyAnimatorAnimate.setDuration(c0998p.f13503e).setListener(new C0990l(c0998p, m2, i13, view, i14, viewPropertyAnimatorAnimate)).start();
                    }
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = this.f13479b;
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    boolean zHasNext2 = it2.hasNext();
                    C0998p c0998p2 = this.c;
                    if (!zHasNext2) {
                        arrayList2.clear();
                        c0998p2.f13515n.remove(arrayList2);
                        break;
                    } else {
                        C0994n c0994n = (C0994n) it2.next();
                        ArrayList arrayList3 = c0998p2.f13519r;
                        long j = c0998p2.f13504f;
                        M0 m3 = c0994n.f13495a;
                        View view2 = m3 == null ? null : m3.itemView;
                        M0 m10 = c0994n.f13496b;
                        View view3 = m10 != null ? m10.itemView : null;
                        if (view2 != null) {
                            ViewPropertyAnimator duration = view2.animate().setDuration(j);
                            arrayList3.add(c0994n.f13495a);
                            duration.translationX(c0994n.f13498e - c0994n.c);
                            duration.translationY(c0994n.f13499f - c0994n.f13497d);
                            duration.alpha(CropImageView.DEFAULT_ASPECT_RATIO).setListener(new C0992m(c0998p2, c0994n, duration, view2, 0)).start();
                        }
                        if (view3 != null) {
                            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                            arrayList3.add(c0994n.f13496b);
                            viewPropertyAnimatorAnimate2.translationX(CropImageView.DEFAULT_ASPECT_RATIO).translationY(CropImageView.DEFAULT_ASPECT_RATIO).setDuration(j).alpha(1.0f).setListener(new C0992m(c0998p2, c0994n, viewPropertyAnimatorAnimate2, view3, 1)).start();
                        }
                    }
                }
                break;
            default:
                ArrayList arrayList4 = this.f13479b;
                Iterator it3 = arrayList4.iterator();
                while (true) {
                    boolean zHasNext3 = it3.hasNext();
                    C0998p c0998p3 = this.c;
                    if (!zHasNext3) {
                        arrayList4.clear();
                        c0998p3.f13513l.remove(arrayList4);
                    } else {
                        M0 m11 = (M0) it3.next();
                        c0998p3.getClass();
                        View view4 = m11.itemView;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view4.animate();
                        c0998p3.f13516o.add(m11);
                        viewPropertyAnimatorAnimate3.alpha(1.0f).setDuration(c0998p3.c).setListener(new C0988k(c0998p3, m11, view4, viewPropertyAnimatorAnimate3)).start();
                    }
                    break;
                }
                break;
        }
    }
}
