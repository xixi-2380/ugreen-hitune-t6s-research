package p290y4;

import android.text.Layout;
import androidx.media3.common.d;
import com.yalantis.ucrop.view.CropImageView;
import p182o4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public CharSequence c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f39339a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f39340b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f39341d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f39342e = -3.4028235E38f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f39343f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f39344g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f39345h = -3.4028235E38f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f39346i = Integer.MIN_VALUE;
    public float j = 1.0f;
    public int k = Integer.MIN_VALUE;

    /* JADX WARN: Code duplicated, block: B:20:0x0032  */
    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    public final a a() {
        Layout.Alignment alignment;
        float f10 = this.f39345h;
        float f11 = -3.4028235E38f;
        if (f10 == -3.4028235E38f) {
            int i3 = this.f39341d;
            if (i3 != 4) {
                f10 = i3 != 5 ? 0.5f : 1.0f;
            } else {
                f10 = 0.0f;
            }
        }
        int i10 = this.f39346i;
        if (i10 == Integer.MIN_VALUE) {
            int i11 = this.f39341d;
            if (i11 == 1) {
                i10 = 0;
            } else if (i11 == 3) {
                i10 = 2;
            } else if (i11 == 4) {
                i10 = 0;
            } else if (i11 != 5) {
                i10 = 1;
            } else {
                i10 = 2;
            }
        }
        a aVar = new a();
        int i12 = this.f39341d;
        if (i12 == 1) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i12 == 2) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else if (i12 == 3) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (i12 == 4) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i12 != 5) {
            d.t(34, i12, "Unknown textAlignment: ", "WebvttCueParser");
            alignment = null;
        } else {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        }
        aVar.c = alignment;
        float f12 = this.f39342e;
        int i13 = this.f39343f;
        if (f12 != -3.4028235E38f && i13 == 0 && (f12 < CropImageView.DEFAULT_ASPECT_RATIO || f12 > 1.0f)) {
            f11 = 1.0f;
        } else if (f12 != -3.4028235E38f) {
            f11 = f12;
        } else if (i13 == 0) {
            f11 = 1.0f;
        }
        aVar.f36237e = f11;
        aVar.f36238f = i13;
        aVar.f36239g = this.f39344g;
        aVar.f36240h = f10;
        aVar.f36241i = i10;
        float f13 = this.j;
        if (i10 == 0) {
            f10 = 1.0f - f10;
        } else if (i10 == 1) {
            f10 = f10 <= 0.5f ? f10 * 2.0f : (1.0f - f10) * 2.0f;
        } else if (i10 != 2) {
            throw new IllegalStateException(String.valueOf(i10));
        }
        aVar.f36242l = Math.min(f13, f10);
        aVar.f36246p = this.k;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            aVar.f36234a = charSequence;
        }
        return aVar;
    }
}
