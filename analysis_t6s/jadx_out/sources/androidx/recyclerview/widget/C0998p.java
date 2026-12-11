package androidx.recyclerview.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.recyclerview.widget.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0998p extends AbstractC0995n0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f13509s;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13510g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f13511h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f13512i;
    public ArrayList j;
    public ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f13513l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f13514m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f13515n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f13516o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList f13517p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f13518q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f13519r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((M0) arrayList.get(size)).itemView.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0995n0
    public final boolean a(M0 m2, M0 m3, C0993m0 c0993m0, C0993m0 c0993m1) {
        int i3;
        int i10;
        int i11 = c0993m0.f13493a;
        int i12 = c0993m0.f13494b;
        if (m3.shouldIgnore()) {
            int i13 = c0993m0.f13493a;
            i10 = c0993m0.f13494b;
            i3 = i13;
        } else {
            i3 = c0993m1.f13493a;
            i10 = c0993m1.f13494b;
        }
        if (m2 == m3) {
            return g(m2, i11, i12, i3, i10);
        }
        float translationX = m2.itemView.getTranslationX();
        float translationY = m2.itemView.getTranslationY();
        float alpha = m2.itemView.getAlpha();
        l(m2);
        m2.itemView.setTranslationX(translationX);
        m2.itemView.setTranslationY(translationY);
        m2.itemView.setAlpha(alpha);
        l(m3);
        m3.itemView.setTranslationX(-((int) ((i3 - i11) - translationX)));
        m3.itemView.setTranslationY(-((int) ((i10 - i12) - translationY)));
        m3.itemView.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
        ArrayList arrayList = this.k;
        C0994n c0994n = new C0994n();
        c0994n.f13495a = m2;
        c0994n.f13496b = m3;
        c0994n.c = i11;
        c0994n.f13497d = i12;
        c0994n.f13498e = i3;
        c0994n.f13499f = i10;
        arrayList.add(c0994n);
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC0995n0
    public final void d(M0 m2) {
        ArrayList arrayList = this.f13513l;
        ArrayList arrayList2 = this.f13514m;
        ArrayList arrayList3 = this.f13515n;
        View view = m2.itemView;
        view.animate().cancel();
        ArrayList arrayList4 = this.j;
        int size = arrayList4.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((C0996o) arrayList4.get(size)).f13505a == m2) {
                view.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
                view.setTranslationX(CropImageView.DEFAULT_ASPECT_RATIO);
                c(m2);
                arrayList4.remove(size);
            }
        }
        j(this.k, m2);
        if (this.f13511h.remove(m2)) {
            view.setAlpha(1.0f);
            c(m2);
        }
        if (this.f13512i.remove(m2)) {
            view.setAlpha(1.0f);
            c(m2);
        }
        for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList5 = (ArrayList) arrayList3.get(size2);
            j(arrayList5, m2);
            if (arrayList5.isEmpty()) {
                arrayList3.remove(size2);
            }
        }
        for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList6 = (ArrayList) arrayList2.get(size3);
            for (int size4 = arrayList6.size() - 1; size4 >= 0; size4--) {
                if (((C0996o) arrayList6.get(size4)).f13505a == m2) {
                    view.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
                    view.setTranslationX(CropImageView.DEFAULT_ASPECT_RATIO);
                    c(m2);
                    arrayList6.remove(size4);
                    if (!arrayList6.isEmpty()) {
                        break;
                    }
                    arrayList2.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList.get(size5);
            if (arrayList7.remove(m2)) {
                view.setAlpha(1.0f);
                c(m2);
                if (arrayList7.isEmpty()) {
                    arrayList.remove(size5);
                }
            }
        }
        this.f13518q.remove(m2);
        this.f13516o.remove(m2);
        this.f13519r.remove(m2);
        this.f13517p.remove(m2);
        i();
    }

    @Override // androidx.recyclerview.widget.AbstractC0995n0
    public final void e() {
        ArrayList arrayList = this.f13515n;
        ArrayList arrayList2 = this.f13513l;
        ArrayList arrayList3 = this.f13514m;
        ArrayList arrayList4 = this.k;
        ArrayList arrayList5 = this.f13512i;
        ArrayList arrayList6 = this.f13511h;
        ArrayList arrayList7 = this.j;
        int size = arrayList7.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C0996o c0996o = (C0996o) arrayList7.get(size);
            View view = c0996o.f13505a.itemView;
            view.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
            view.setTranslationX(CropImageView.DEFAULT_ASPECT_RATIO);
            c(c0996o.f13505a);
            arrayList7.remove(size);
        }
        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
            c((M0) arrayList6.get(size2));
            arrayList6.remove(size2);
        }
        int size3 = arrayList5.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            M0 m2 = (M0) arrayList5.get(size3);
            m2.itemView.setAlpha(1.0f);
            c(m2);
            arrayList5.remove(size3);
        }
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            C0994n c0994n = (C0994n) arrayList4.get(size4);
            M0 m3 = c0994n.f13495a;
            if (m3 != null) {
                k(c0994n, m3);
            }
            M0 m10 = c0994n.f13496b;
            if (m10 != null) {
                k(c0994n, m10);
            }
        }
        arrayList4.clear();
        if (f()) {
            for (int size5 = arrayList3.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList8 = (ArrayList) arrayList3.get(size5);
                for (int size6 = arrayList8.size() - 1; size6 >= 0; size6--) {
                    C0996o c0996o2 = (C0996o) arrayList8.get(size6);
                    View view2 = c0996o2.f13505a.itemView;
                    view2.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
                    view2.setTranslationX(CropImageView.DEFAULT_ASPECT_RATIO);
                    c(c0996o2.f13505a);
                    arrayList8.remove(size6);
                    if (arrayList8.isEmpty()) {
                        arrayList3.remove(arrayList8);
                    }
                }
            }
            for (int size7 = arrayList2.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList9 = (ArrayList) arrayList2.get(size7);
                for (int size8 = arrayList9.size() - 1; size8 >= 0; size8--) {
                    M0 m11 = (M0) arrayList9.get(size8);
                    m11.itemView.setAlpha(1.0f);
                    c(m11);
                    arrayList9.remove(size8);
                    if (arrayList9.isEmpty()) {
                        arrayList2.remove(arrayList9);
                    }
                }
            }
            for (int size9 = arrayList.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    C0994n c0994n2 = (C0994n) arrayList10.get(size10);
                    M0 m12 = c0994n2.f13495a;
                    if (m12 != null) {
                        k(c0994n2, m12);
                    }
                    M0 m13 = c0994n2.f13496b;
                    if (m13 != null) {
                        k(c0994n2, m13);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList.remove(arrayList10);
                    }
                }
            }
            h(this.f13518q);
            h(this.f13517p);
            h(this.f13516o);
            h(this.f13519r);
            ArrayList arrayList11 = this.f13501b;
            if (arrayList11.size() > 0) {
                arrayList11.get(0).getClass();
                throw new ClassCastException();
            }
            arrayList11.clear();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0995n0
    public final boolean f() {
        return (this.f13512i.isEmpty() && this.k.isEmpty() && this.j.isEmpty() && this.f13511h.isEmpty() && this.f13517p.isEmpty() && this.f13518q.isEmpty() && this.f13516o.isEmpty() && this.f13519r.isEmpty() && this.f13514m.isEmpty() && this.f13513l.isEmpty() && this.f13515n.isEmpty()) ? false : true;
    }

    public final boolean g(M0 m2, int i3, int i10, int i11, int i12) {
        View view = m2.itemView;
        int translationX = i3 + ((int) view.getTranslationX());
        int translationY = i10 + ((int) m2.itemView.getTranslationY());
        l(m2);
        int i13 = i11 - translationX;
        int i14 = i12 - translationY;
        if (i13 == 0 && i14 == 0) {
            c(m2);
            return false;
        }
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        ArrayList arrayList = this.j;
        C0996o c0996o = new C0996o();
        c0996o.f13505a = m2;
        c0996o.f13506b = translationX;
        c0996o.c = translationY;
        c0996o.f13507d = i11;
        c0996o.f13508e = i12;
        arrayList.add(c0996o);
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.f13501b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    public final void j(ArrayList arrayList, M0 m2) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0994n c0994n = (C0994n) arrayList.get(size);
            if (k(c0994n, m2) && c0994n.f13495a == null && c0994n.f13496b == null) {
                arrayList.remove(c0994n);
            }
        }
    }

    public final boolean k(C0994n c0994n, M0 m2) {
        if (c0994n.f13496b == m2) {
            c0994n.f13496b = null;
        } else {
            if (c0994n.f13495a != m2) {
                return false;
            }
            c0994n.f13495a = null;
        }
        m2.itemView.setAlpha(1.0f);
        m2.itemView.setTranslationX(CropImageView.DEFAULT_ASPECT_RATIO);
        m2.itemView.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
        c(m2);
        return true;
    }

    public final void l(M0 m2) {
        if (f13509s == null) {
            f13509s = new ValueAnimator().getInterpolator();
        }
        m2.itemView.animate().setInterpolator(f13509s);
        d(m2);
    }
}
