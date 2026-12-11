package p272wb;

import com.yalantis.ucrop.view.CropImageView;
import p078fc.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends b {
    @Override // p272wb.b
    public final float b(float f10) {
        return f10 <= CropImageView.DEFAULT_ASPECT_RATIO ? CropImageView.DEFAULT_ASPECT_RATIO : (float) (Math.log(f10) / a.f30399a);
    }
}
