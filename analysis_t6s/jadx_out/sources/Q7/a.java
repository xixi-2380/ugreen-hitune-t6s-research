package Q7;

import androidx.appcompat.widget.d1;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f4282e = new a(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4284b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4285d;

    public a(float f10, float f11, float f12, float f13) {
        this.f4283a = f10;
        this.f4284b = f11;
        this.c = f12;
        this.f4285d = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f4283a, aVar.f4283a) == 0 && Float.compare(this.f4284b, aVar.f4284b) == 0 && Float.compare(this.c, aVar.c) == 0 && Float.compare(this.f4285d, aVar.f4285d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4285d) + d1.b(d1.b(Float.hashCode(this.f4283a) * 31, this.f4284b, 31), this.c, 31);
    }

    public final String toString() {
        return "EdgeInsets(left=" + this.f4283a + ", top=" + this.f4284b + ", right=" + this.c + ", bottom=" + this.f4285d + ")";
    }
}
