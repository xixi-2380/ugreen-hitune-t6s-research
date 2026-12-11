package androidx.compose.ui.graphics;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Build;
import androidx.appcompat.widget.d1;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class H extends U {
    public final ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f11121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f11122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f11123f;

    public H(ArrayList arrayList, ArrayList arrayList2, long j, long j2) {
        this.c = arrayList;
        this.f11121d = arrayList2;
        this.f11122e = j;
        this.f11123f = j2;
    }

    @Override // androidx.compose.ui.graphics.U
    public final Shader b(long j) {
        int i3;
        int[] iArr;
        int i10;
        float[] fArrC1;
        long j2 = this.f11122e;
        float fD = F.c.d(j2) == Float.POSITIVE_INFINITY ? F.f.d(j) : F.c.d(j2);
        float fB = F.c.e(j2) == Float.POSITIVE_INFINITY ? F.f.b(j) : F.c.e(j2);
        long j3 = this.f11123f;
        float fD2 = F.c.d(j3) == Float.POSITIVE_INFINITY ? F.f.d(j) : F.c.d(j3);
        float fB2 = F.c.e(j3) == Float.POSITIVE_INFINITY ? F.f.b(j) : F.c.e(j3);
        long jB = p000a.a.b(fD, fB);
        long jB2 = p000a.a.b(fD2, fB2);
        ArrayList arrayList = this.c;
        ArrayList arrayList2 = this.f11121d;
        if (arrayList2 == null) {
            if (arrayList.size() < 2) {
                throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else if (arrayList.size() != arrayList2.size()) {
            throw new IllegalArgumentException("colors and colorStops arguments must have equal length.");
        }
        int i11 = Build.VERSION.SDK_INT;
        float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (i11 >= 26) {
            i3 = 0;
        } else {
            int iA0 = kotlin.collections.t.a0(arrayList);
            i3 = 0;
            for (int i12 = 1; i12 < iA0; i12++) {
                if (C0737u.d(((C0737u) arrayList.get(i12)).f11265a) == CropImageView.DEFAULT_ASPECT_RATIO) {
                    i3++;
                }
            }
        }
        float fD3 = F.c.d(jB);
        float fE = F.c.e(jB);
        float fD4 = F.c.d(jB2);
        float fE2 = F.c.e(jB2);
        if (Build.VERSION.SDK_INT >= 26) {
            int size = arrayList.size();
            iArr = new int[size];
            for (int i13 = 0; i13 < size; i13++) {
                iArr[i13] = C.s(((C0737u) arrayList.get(i13)).f11265a);
            }
        } else {
            iArr = new int[arrayList.size() + i3];
            int iA1 = kotlin.collections.t.a0(arrayList);
            int size2 = arrayList.size();
            int i14 = 0;
            int i15 = 0;
            while (i14 < size2) {
                float f11 = f10;
                long j9 = ((C0737u) arrayList.get(i14)).f11265a;
                if (C0737u.d(j9) == f11) {
                    if (i14 == 0) {
                        i10 = i15 + 1;
                        iArr[i15] = C.s(C0737u.b(f11, ((C0737u) arrayList.get(1)).f11265a));
                    } else if (i14 == iA1) {
                        i10 = i15 + 1;
                        iArr[i15] = C.s(C0737u.b(CropImageView.DEFAULT_ASPECT_RATIO, ((C0737u) arrayList.get(i14 - 1)).f11265a));
                    } else {
                        int i16 = i15 + 1;
                        iArr[i15] = C.s(C0737u.b(CropImageView.DEFAULT_ASPECT_RATIO, ((C0737u) arrayList.get(i14 - 1)).f11265a));
                        i15 += 2;
                        iArr[i16] = C.s(C0737u.b(CropImageView.DEFAULT_ASPECT_RATIO, ((C0737u) arrayList.get(i14 + 1)).f11265a));
                    }
                    i15 = i10;
                } else {
                    iArr[i15] = C.s(j9);
                    i15++;
                }
                i14++;
                f10 = CropImageView.DEFAULT_ASPECT_RATIO;
            }
        }
        int[] iArr2 = iArr;
        if (i3 == 0) {
            fArrC1 = arrayList2 != null ? kotlin.collections.s.c1(arrayList2) : null;
        } else {
            fArrC1 = new float[arrayList.size() + i3];
            fArrC1[0] = arrayList2 != null ? ((Number) arrayList2.get(0)).floatValue() : CropImageView.DEFAULT_ASPECT_RATIO;
            int iA2 = kotlin.collections.t.a0(arrayList);
            int i17 = 1;
            for (int i18 = 1; i18 < iA2; i18++) {
                long j10 = ((C0737u) arrayList.get(i18)).f11265a;
                float fFloatValue = arrayList2 != null ? ((Number) arrayList2.get(i18)).floatValue() : i18 / kotlin.collections.t.a0(arrayList);
                int i19 = i17 + 1;
                fArrC1[i17] = fFloatValue;
                if (C0737u.d(j10) == CropImageView.DEFAULT_ASPECT_RATIO) {
                    i17 += 2;
                    fArrC1[i19] = fFloatValue;
                } else {
                    i17 = i19;
                }
            }
            fArrC1[i17] = arrayList2 != null ? ((Number) arrayList2.get(kotlin.collections.t.a0(arrayList))).floatValue() : 1.0f;
        }
        return new LinearGradient(fD3, fE, fD4, fE2, iArr2, fArrC1, C.r(0));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h10 = (H) obj;
        return kotlin.jvm.internal.h.b(this.c, h10.c) && kotlin.jvm.internal.h.b(this.f11121d, h10.f11121d) && F.c.b(this.f11122e, h10.f11122e) && F.c.b(this.f11123f, h10.f11123f);
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        ArrayList arrayList = this.f11121d;
        int iHashCode2 = (iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31;
        int i3 = F.c.f1552e;
        return Integer.hashCode(0) + d1.d(d1.d(iHashCode2, 31, this.f11122e), 31, this.f11123f);
    }

    public final String toString() {
        String str;
        long j = this.f11122e;
        String str2 = "";
        if (p000a.a.Q(j)) {
            str = "start=" + ((Object) F.c.i(j)) + ", ";
        } else {
            str = "";
        }
        long j2 = this.f11123f;
        if (p000a.a.Q(j2)) {
            str2 = "end=" + ((Object) F.c.i(j2)) + ", ";
        }
        return "LinearGradient(colors=" + this.c + ", stops=" + this.f11121d + ", " + str + str2 + "tileMode=" + ((Object) "Clamp") + ')';
    }
}
