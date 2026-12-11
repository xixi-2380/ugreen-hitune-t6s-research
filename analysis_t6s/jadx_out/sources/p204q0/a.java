package p204q0;

import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37326b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f37327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f37328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f37329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f37330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f37331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f37332i;

    public final float a(long j) {
        long j2 = this.f37328e;
        if (j < j2) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        long j3 = this.f37330g;
        if (j3 < 0 || j < j3) {
            return d.b((j - j2) / this.f37325a, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f) * 0.5f;
        }
        float f10 = this.f37331h;
        return (d.b((j - j3) / this.f37332i, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f) * f10) + (1.0f - f10);
    }
}
