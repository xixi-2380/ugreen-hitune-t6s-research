package androidx.compose.ui.platform;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Function1 f11848a = new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView_androidKt$platformTextInputServiceInterceptor$1
        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.ui.text.input.r invoke(androidx.compose.ui.text.input.r rVar) {
            return rVar;
        }
    };

    public static final float a(int i3, int i10, float[] fArr, float[] fArr2) {
        int i11 = i3 * 4;
        return (fArr[i11 + 3] * fArr2[12 + i10]) + (fArr[i11 + 2] * fArr2[8 + i10]) + (fArr[i11 + 1] * fArr2[4 + i10]) + (fArr[i11] * fArr2[i10]);
    }

    public static final void b(float[] fArr, float[] fArr2) {
        float fA = a(0, 0, fArr2, fArr);
        float fA2 = a(0, 1, fArr2, fArr);
        float fA3 = a(0, 2, fArr2, fArr);
        float fA4 = a(0, 3, fArr2, fArr);
        float fA5 = a(1, 0, fArr2, fArr);
        float fA6 = a(1, 1, fArr2, fArr);
        float fA7 = a(1, 2, fArr2, fArr);
        float fA8 = a(1, 3, fArr2, fArr);
        float fA9 = a(2, 0, fArr2, fArr);
        float fA10 = a(2, 1, fArr2, fArr);
        float fA11 = a(2, 2, fArr2, fArr);
        float fA12 = a(2, 3, fArr2, fArr);
        float fA13 = a(3, 0, fArr2, fArr);
        float fA14 = a(3, 1, fArr2, fArr);
        float fA15 = a(3, 2, fArr2, fArr);
        float fA16 = a(3, 3, fArr2, fArr);
        fArr[0] = fA;
        fArr[1] = fA2;
        fArr[2] = fA3;
        fArr[3] = fA4;
        fArr[4] = fA5;
        fArr[5] = fA6;
        fArr[6] = fA7;
        fArr[7] = fA8;
        fArr[8] = fA9;
        fArr[9] = fA10;
        fArr[10] = fA11;
        fArr[11] = fA12;
        fArr[12] = fA13;
        fArr[13] = fA14;
        fArr[14] = fA15;
        fArr[15] = fA16;
    }
}
