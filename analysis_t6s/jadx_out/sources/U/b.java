package U;

import androidx.collection.E;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile E f5062a = new E(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object[] f5063b;
    public static final float c;

    static {
        Object[] objArr = new Object[0];
        f5063b = objArr;
        c = 1.05f;
        synchronized (objArr) {
            f5062a.e((int) 115.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            f5062a.e((int) 130.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            f5062a.e((int) 150.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            f5062a.e((int) 180.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            f5062a.e((int) 200.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        float f10 = (f5062a.f8033a[0] / 100.0f) - 0.02f;
        c = f10;
        if (f10 <= 1.0f) {
            throw new IllegalStateException("You should only apply non-linear scaling to font scales > 1");
        }
    }

    public static a a(float f10) {
        if (f10 < c) {
            return null;
        }
        int i3 = (int) (f10 * 100.0f);
        a aVar = (a) f5062a.d(i3);
        if (aVar != null) {
            return aVar;
        }
        E e10 = f5062a;
        int iA = p239t.a.a(e10.c, i3, e10.f8033a);
        if (iA >= 0) {
            return (a) f5062a.f8034b[iA];
        }
        int i10 = -(iA + 1);
        int i11 = i10 - 1;
        if (i11 < 0 || i10 >= f5062a.c) {
            c cVar = new c(new float[]{1.0f}, new float[]{f10});
            b(f10, cVar);
            return cVar;
        }
        float f11 = f5062a.f8033a[i11] / 100.0f;
        float f12 = f5062a.f8033a[i10] / 100.0f;
        float fMax = (Math.max(CropImageView.DEFAULT_ASPECT_RATIO, Math.min(1.0f, f11 == f12 ? 0.0f : (f10 - f11) / (f12 - f11))) * 1.0f) + CropImageView.DEFAULT_ASPECT_RATIO;
        a aVar2 = (a) f5062a.f8034b[i11];
        a aVar3 = (a) f5062a.f8034b[i10];
        float[] fArr = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
        float[] fArr2 = new float[9];
        for (int i12 = 0; i12 < 9; i12++) {
            float f13 = fArr[i12];
            float fB = aVar2.b(f13);
            fArr2[i12] = ((aVar3.b(f13) - fB) * fMax) + fB;
        }
        c cVar2 = new c(fArr, fArr2);
        b(f10, cVar2);
        return cVar2;
    }

    public static void b(float f10, c cVar) {
        synchronized (f5063b) {
            E eClone = f5062a.clone();
            eClone.e((int) (f10 * 100.0f), cVar);
            f5062a = eClone;
        }
    }
}
