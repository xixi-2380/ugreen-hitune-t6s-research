package androidx.compose.foundation;

import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: androidx.compose.foundation.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0531v implements androidx.compose.ui.graphics.W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9718a;

    @Override // androidx.compose.ui.graphics.W
    public final androidx.compose.ui.graphics.C a(long j, LayoutDirection layoutDirection, T.b bVar) {
        switch (this.f9718a) {
            case 0:
                float fL = bVar.L(AbstractC0532w.f9719a);
                return new androidx.compose.ui.graphics.K(new F.d(CropImageView.DEFAULT_ASPECT_RATIO, -fL, F.f.d(j), F.f.b(j) + fL));
            default:
                float fL2 = bVar.L(AbstractC0532w.f9719a);
                return new androidx.compose.ui.graphics.K(new F.d(-fL2, CropImageView.DEFAULT_ASPECT_RATIO, F.f.d(j) + fL2, F.f.b(j)));
        }
    }
}
