package H3;

import android.graphics.Bitmap;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bitmap f2413b;
    public final RectF c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2415e;

    public b(int i3, Bitmap bitmap, RectF rectF, boolean z10, int i10) {
        this.f2412a = i3;
        this.f2413b = bitmap;
        this.c = rectF;
        this.f2414d = z10;
        this.f2415e = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (bVar.f2412a == this.f2412a) {
            RectF rectF = bVar.c;
            float f10 = rectF.left;
            RectF rectF2 = this.c;
            if (f10 == rectF2.left && rectF.right == rectF2.right && rectF.top == rectF2.top && rectF.bottom == rectF2.bottom) {
                return true;
            }
        }
        return false;
    }
}
