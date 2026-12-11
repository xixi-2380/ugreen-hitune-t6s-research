package androidx.compose.material3.pulltorefresh;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0674e0;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.T;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0674e0 f10405b = C0663c.H(CropImageView.DEFAULT_ASPECT_RATIO);
    public final C0674e0 c = C0663c.H(CropImageView.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0682i0 f10406d;

    public f(float f10, boolean z10) {
        this.f10404a = f10;
        this.f10406d = C0663c.J(Boolean.valueOf(z10), T.f10671f);
    }

    public final boolean a() {
        return ((Boolean) this.f10406d.getValue()).booleanValue();
    }
}
