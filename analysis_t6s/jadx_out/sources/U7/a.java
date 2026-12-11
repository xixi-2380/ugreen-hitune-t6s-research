package U7;

import F7.c;
import K5.d;
import android.animation.FloatEvaluator;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends FloatEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f5237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f5238b;
    public Number c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Number f5239d;

    public a(d dVar, c cVar) {
        this.f5237a = dVar;
        this.f5238b = cVar;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.animation.TypeEvaluator
    public final Float evaluate(float f10, Number number, Number number2) {
        if (this.c == null) {
            this.c = (Number) this.f5237a.invoke(number);
        }
        Number number3 = this.c;
        if (this.f5239d == null) {
            this.f5238b.invoke(number2);
            this.f5239d = Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
        }
        Number number4 = this.f5239d;
        if (number3 == null || number4 == null) {
            return null;
        }
        return super.evaluate(f10, number3, number4);
    }
}
