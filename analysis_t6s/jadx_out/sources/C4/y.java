package C4;

import com.google.android.exoplayer2.AbstractC1141j;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class y {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final A4.f f650h = new A4.f(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final A4.f f651i = new A4.f(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f652a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f657g;
    public final x[] c = new x[5];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f653b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f654d = -1;

    public y(int i3) {
        this.f652a = i3;
    }

    public final void a(float f10, int i3) {
        x xVar;
        int i10 = this.f654d;
        ArrayList arrayList = this.f653b;
        if (i10 != 1) {
            Collections.sort(arrayList, f650h);
            this.f654d = 1;
        }
        int i11 = this.f657g;
        x[] xVarArr = this.c;
        if (i11 > 0) {
            int i12 = i11 - 1;
            this.f657g = i12;
            xVar = xVarArr[i12];
        } else {
            xVar = new x();
        }
        int i13 = this.f655e;
        this.f655e = i13 + 1;
        xVar.f648a = i13;
        xVar.f649b = i3;
        xVar.c = f10;
        arrayList.add(xVar);
        this.f656f += i3;
        while (true) {
            int i14 = this.f656f;
            int i15 = this.f652a;
            if (i14 <= i15) {
                return;
            }
            int i16 = i14 - i15;
            x xVar2 = (x) arrayList.get(0);
            int i17 = xVar2.f649b;
            if (i17 <= i16) {
                this.f656f -= i17;
                arrayList.remove(0);
                int i18 = this.f657g;
                if (i18 < 5) {
                    this.f657g = i18 + 1;
                    xVarArr[i18] = xVar2;
                }
            } else {
                xVar2.f649b = i17 - i16;
                this.f656f -= i16;
            }
        }
    }

    public final float b() {
        int i3 = this.f654d;
        ArrayList arrayList = this.f653b;
        if (i3 != 0) {
            Collections.sort(arrayList, f651i);
            this.f654d = 0;
        }
        float f10 = 0.5f * this.f656f;
        int i10 = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            x xVar = (x) arrayList.get(i11);
            i10 += xVar.f649b;
            if (i10 >= f10) {
                return xVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((x) AbstractC1141j.k(1, arrayList)).c;
    }
}
