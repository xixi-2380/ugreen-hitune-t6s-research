package K;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.T;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.input.pointer.o;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0682i0 f3033a = C0663c.J(Boolean.FALSE, T.f10671f);

    public static final void a(d dVar, o oVar) {
        int i3 = 0;
        if (((Boolean) f3033a.getValue()).booleanValue()) {
            boolean zA = m.a(oVar);
            long j = oVar.f11412b;
            if (zA) {
                dVar.c();
            }
            if (!m.c(oVar)) {
                List list = oVar.k;
                if (list == null) {
                    list = EmptyList.INSTANCE;
                }
                int size = list.size();
                while (i3 < size) {
                    androidx.compose.ui.input.pointer.d dVar2 = (androidx.compose.ui.input.pointer.d) list.get(i3);
                    dVar.a(dVar2.f11388a, dVar2.c);
                    i3++;
                }
                dVar.a(j, oVar.f11419l);
            }
            if (m.c(oVar) && j - dVar.f3032d > 40) {
                dVar.c();
            }
            dVar.f3032d = j;
            return;
        }
        boolean zA2 = m.a(oVar);
        long j2 = oVar.c;
        if (zA2) {
            dVar.c = j2;
            dVar.c();
        }
        long j3 = oVar.f11416g;
        List list2 = oVar.k;
        if (list2 == null) {
            list2 = EmptyList.INSTANCE;
        }
        int size2 = list2.size();
        while (i3 < size2) {
            androidx.compose.ui.input.pointer.d dVar3 = (androidx.compose.ui.input.pointer.d) list2.get(i3);
            long jF = F.c.f(dVar3.f11389b, j3);
            long j9 = dVar3.f11389b;
            long jG = F.c.g(dVar.c, jF);
            dVar.c = jG;
            dVar.a(dVar3.f11388a, jG);
            i3++;
            j3 = j9;
        }
        long jG2 = F.c.g(dVar.c, F.c.f(j2, j3));
        dVar.c = jG2;
        dVar.a(oVar.f11412b, jG2);
    }

    public static final float b(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
        for (int i3 = 0; i3 < length; i3++) {
            f10 += fArr[i3] * fArr2[i3];
        }
        return f10;
    }

    public static final void c(float[] fArr, float[] fArr2, int i3, float[] fArr3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("At least one point must be provided");
        }
        int i10 = 2 >= i3 ? i3 - 1 : 2;
        int i11 = i10 + 1;
        float[][] fArr4 = new float[i11][];
        for (int i12 = 0; i12 < i11; i12++) {
            fArr4[i12] = new float[i3];
        }
        for (int i13 = 0; i13 < i3; i13++) {
            fArr4[0][i13] = 1.0f;
            for (int i14 = 1; i14 < i11; i14++) {
                fArr4[i14][i13] = fArr4[i14 - 1][i13] * fArr[i13];
            }
        }
        float[][] fArr5 = new float[i11][];
        for (int i15 = 0; i15 < i11; i15++) {
            fArr5[i15] = new float[i3];
        }
        float[][] fArr6 = new float[i11][];
        for (int i16 = 0; i16 < i11; i16++) {
            fArr6[i16] = new float[i11];
        }
        int i17 = 0;
        while (i17 < i11) {
            float[] fArr7 = fArr5[i17];
            float[] fArr8 = fArr4[i17];
            for (int i18 = 0; i18 < i3; i18++) {
                fArr7[i18] = fArr8[i18];
            }
            for (int i19 = 0; i19 < i17; i19++) {
                float[] fArr9 = fArr5[i19];
                float fB = b(fArr7, fArr9);
                for (int i20 = 0; i20 < i3; i20++) {
                    fArr7[i20] = fArr7[i20] - (fArr9[i20] * fB);
                }
            }
            float fSqrt = (float) Math.sqrt(b(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                throw new IllegalArgumentException("Vectors are linearly dependent or zero so no solution. TODO(shepshapard), actually determine what this means");
            }
            float f10 = 1.0f / fSqrt;
            for (int i21 = 0; i21 < i3; i21++) {
                fArr7[i21] = fArr7[i21] * f10;
            }
            float[] fArr10 = fArr6[i17];
            int i22 = 0;
            while (i22 < i11) {
                fArr10[i22] = i22 < i17 ? CropImageView.DEFAULT_ASPECT_RATIO : b(fArr7, fArr4[i22]);
                i22++;
            }
            i17++;
        }
        for (int i23 = i10; -1 < i23; i23--) {
            fArr3[i23] = b(fArr5[i23], fArr2);
            int i24 = i23 + 1;
            if (i24 <= i10) {
                int i25 = i10;
                while (true) {
                    fArr3[i23] = fArr3[i23] - (fArr6[i23][i25] * fArr3[i25]);
                    if (i25 != i24) {
                        i25--;
                    }
                }
            }
            fArr3[i23] = fArr3[i23] / fArr6[i23][i23];
        }
    }
}
