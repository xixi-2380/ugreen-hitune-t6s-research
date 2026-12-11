package p031c5;

import J.c;
import J1.b;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends c {
    @Override // J.c
    public final void z(b bVar, float f10, float f11) {
        bVar.d(f11 * f10, 180.0f, 90.0f);
        float f12 = f11 * 2.0f * f10;
        q qVar = new q(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f12, f12);
        qVar.f14134f = 180.0f;
        qVar.f14135g = 90.0f;
        ((ArrayList) bVar.f2863f).add(qVar);
        o oVar = new o(qVar);
        bVar.a(180.0f);
        ((ArrayList) bVar.f2864g).add(oVar);
        bVar.f2861d = 270.0f;
        float f13 = (CropImageView.DEFAULT_ASPECT_RATIO + f12) * 0.5f;
        float f14 = (f12 - CropImageView.DEFAULT_ASPECT_RATIO) / 2.0f;
        double d10 = 270.0f;
        bVar.f2860b = (((float) Math.cos(Math.toRadians(d10))) * f14) + f13;
        bVar.c = (f14 * ((float) Math.sin(Math.toRadians(d10)))) + f13;
    }
}
