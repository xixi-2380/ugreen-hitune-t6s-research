package p193p4;

import A4.f;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import com.yalantis.ucrop.view.CropImageView;
import p182o4.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final f c = new f(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f37005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37006b;

    public d(SpannableStringBuilder spannableStringBuilder, Layout.Alignment alignment, float f10, int i3, float f11, int i10, boolean z10, int i11, int i12) {
        this.f37005a = new b(spannableStringBuilder, alignment, null, null, f10, 0, i3, f11, i10, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, z10, z10 ? i11 : -16777216, Integer.MIN_VALUE, CropImageView.DEFAULT_ASPECT_RATIO);
        this.f37006b = i12;
    }
}
