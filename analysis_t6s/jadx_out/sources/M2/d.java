package M2;

import com.facebook.drawee.generic.RoundingParams$RoundingMethod;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RoundingParams$RoundingMethod f3337a = RoundingParams$RoundingMethod.BITMAP_ONLY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3338b = false;
    public float[] c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3339d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3340e = CropImageView.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3341f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f3342g = CropImageView.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3343h = false;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f3338b == dVar.f3338b && this.f3339d == dVar.f3339d && Float.compare(dVar.f3340e, this.f3340e) == 0 && this.f3341f == dVar.f3341f && Float.compare(dVar.f3342g, this.f3342g) == 0 && this.f3337a == dVar.f3337a && this.f3343h == dVar.f3343h) {
            return Arrays.equals(this.c, dVar.c);
        }
        return false;
    }

    public final int hashCode() {
        RoundingParams$RoundingMethod roundingParams$RoundingMethod = this.f3337a;
        int iHashCode = (((roundingParams$RoundingMethod != null ? roundingParams$RoundingMethod.hashCode() : 0) * 31) + (this.f3338b ? 1 : 0)) * 31;
        float[] fArr = this.c;
        int iHashCode2 = (((iHashCode + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31) + this.f3339d) * 31;
        float f10 = this.f3340e;
        int iFloatToIntBits = (((iHashCode2 + (f10 != CropImageView.DEFAULT_ASPECT_RATIO ? Float.floatToIntBits(f10) : 0)) * 31) + this.f3341f) * 31;
        float f11 = this.f3342g;
        return ((iFloatToIntBits + (f11 != CropImageView.DEFAULT_ASPECT_RATIO ? Float.floatToIntBits(f11) : 0)) * 961) + (this.f3343h ? 1 : 0);
    }
}
