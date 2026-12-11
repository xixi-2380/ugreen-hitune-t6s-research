package androidx.customview.widget;

import android.graphics.Rect;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f12836a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f12837b = new Rect();
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f12838d;

    public e(boolean z10, c cVar) {
        this.c = z10;
        this.f12838d = cVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        p192p2.d dVar = (p192p2.d) this.f12838d;
        dVar.getClass();
        Rect rect = this.f12836a;
        ((o0.e) obj).g(rect);
        dVar.getClass();
        Rect rect2 = this.f12837b;
        ((o0.e) obj2).g(rect2);
        int i3 = rect.top;
        int i10 = rect2.top;
        if (i3 < i10) {
            return -1;
        }
        if (i3 > i10) {
            return 1;
        }
        int i11 = rect.left;
        int i12 = rect2.left;
        boolean z10 = this.c;
        if (i11 < i12) {
            return z10 ? 1 : -1;
        }
        if (i11 > i12) {
            return z10 ? -1 : 1;
        }
        int i13 = rect.bottom;
        int i14 = rect2.bottom;
        if (i13 < i14) {
            return -1;
        }
        if (i13 > i14) {
            return 1;
        }
        int i15 = rect.right;
        int i16 = rect2.right;
        if (i15 < i16) {
            return z10 ? 1 : -1;
        }
        if (i15 > i16) {
            return z10 ? -1 : 1;
        }
        return 0;
    }
}
