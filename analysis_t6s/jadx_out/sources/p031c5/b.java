package p031c5;

import android.graphics.RectF;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f14064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f14065b;

    public b(float f10, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f14064a;
            f10 += ((b) cVar).f14065b;
        }
        this.f14064a = cVar;
        this.f14065b = f10;
    }

    @Override // p031c5.c
    public final float a(RectF rectF) {
        return Math.max(CropImageView.DEFAULT_ASPECT_RATIO, this.f14064a.a(rectF) + this.f14065b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f14064a.equals(bVar.f14064a) && this.f14065b == bVar.f14065b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f14064a, Float.valueOf(this.f14065b)});
    }
}
