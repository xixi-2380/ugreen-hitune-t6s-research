package com.google.zxing.qrcode.detector;

import com.google.zxing.h;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p208q5.b f22242a;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f22246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f22247g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h f22249i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f22243b = new ArrayList(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f22248h = new int[3];

    public b(p208q5.b bVar, int i3, int i10, int i11, int i12, float f10, h hVar) {
        this.f22242a = bVar;
        this.c = i3;
        this.f22244d = i10;
        this.f22245e = i11;
        this.f22246f = i12;
        this.f22247g = f10;
        this.f22249i = hVar;
    }

    public final boolean a(int[] iArr) {
        float f10 = this.f22247g;
        float f11 = f10 / 2.0f;
        for (int i3 = 0; i3 < 3; i3++) {
            if (Math.abs(f10 - iArr[i3]) >= f11) {
                return false;
            }
        }
        return true;
    }

    public final a b(int i3, int i10, int[] iArr) {
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        int i14 = i11 + i12 + i13;
        float f10 = (i10 - i13) - (i12 / 2.0f);
        int i15 = (int) f10;
        int i16 = i12 * 2;
        p208q5.b bVar = this.f22242a;
        int i17 = bVar.f37402b;
        int[] iArr2 = this.f22248h;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        int i18 = i3;
        while (i18 >= 0 && bVar.c(i15, i18)) {
            int i19 = iArr2[1];
            if (i19 > i16) {
                break;
            }
            iArr2[1] = i19 + 1;
            i18--;
        }
        float f11 = Float.NaN;
        if (i18 >= 0 && iArr2[1] <= i16) {
            while (i18 >= 0 && !bVar.c(i15, i18)) {
                int i20 = iArr2[0];
                if (i20 > i16) {
                    break;
                }
                iArr2[0] = i20 + 1;
                i18--;
            }
            if (iArr2[0] <= i16) {
                int i21 = i3 + 1;
                while (i21 < i17 && bVar.c(i15, i21)) {
                    int i22 = iArr2[1];
                    if (i22 > i16) {
                        break;
                    }
                    iArr2[1] = i22 + 1;
                    i21++;
                }
                if (i21 != i17 && iArr2[1] <= i16) {
                    while (i21 < i17 && !bVar.c(i15, i21)) {
                        int i23 = iArr2[2];
                        if (i23 > i16) {
                            break;
                        }
                        iArr2[2] = i23 + 1;
                        i21++;
                    }
                    int i24 = iArr2[2];
                    if (i24 <= i16 && Math.abs(((iArr2[0] + iArr2[1]) + i24) - i14) * 5 < i14 * 2 && a(iArr2)) {
                        f11 = (i21 - iArr2[2]) - (iArr2[1] / 2.0f);
                    }
                }
            }
        }
        if (Float.isNaN(f11)) {
            return null;
        }
        float f12 = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        ArrayList<a> arrayList = this.f22243b;
        for (a aVar : arrayList) {
            float f13 = aVar.c;
            float f14 = aVar.f22156a;
            float f15 = aVar.f22157b;
            if (Math.abs(f11 - f15) <= f12 && Math.abs(f10 - f14) <= f12) {
                float fAbs = Math.abs(f12 - f13);
                if (fAbs <= 1.0f || fAbs <= f13) {
                    return new a((f14 + f10) / 2.0f, (f15 + f11) / 2.0f, (aVar.c + f12) / 2.0f);
                }
            }
        }
        a aVar2 = new a(f10, f11, f12);
        arrayList.add(aVar2);
        h hVar = this.f22249i;
        if (hVar == null) {
            return null;
        }
        hVar.a(aVar2);
        return null;
    }
}
