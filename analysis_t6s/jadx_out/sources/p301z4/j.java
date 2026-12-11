package p301z4;

import A4.f;
import Ac.c;
import C4.G;
import android.content.Context;
import android.graphics.Point;
import android.os.Parcelable;
import android.text.TextUtils;
import b3.s;
import com.google.android.exoplayer2.C1155y;
import com.google.common.collect.AbstractC1253n3;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import p146l4.K;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f39555e = new int[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AbstractC1253n3 f39556f = AbstractC1253n3.from(new f(20));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AbstractC1253n3 f39557g = AbstractC1253n3.from(new f(21));
    public final s c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference f39558d;

    public j(Context context) {
        s sVar = new s(28);
        Parcelable.Creator<e> creator = e.CREATOR;
        e eVar = new e(new f(context));
        super(17);
        this.c = sVar;
        this.f39558d = new AtomicReference(eVar);
    }

    public static int E1(C1155y c1155y, String str, boolean z10) {
        if (!TextUtils.isEmpty(str) && str.equals(c1155y.c)) {
            return 4;
        }
        String strI1 = I1(str);
        String strI2 = I1(c1155y.c);
        if (strI2 == null || strI1 == null) {
            return (z10 && strI2 == null) ? 1 : 0;
        }
        if (strI2.startsWith(strI1) || strI1.startsWith(strI2)) {
            return 3;
        }
        int i3 = G.f575a;
        return strI2.split("-", 2)[0].equals(strI1.split("-", 2)[0]) ? 2 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    public static ArrayList F1(K k, int i3, int i10, boolean z10) {
        int i11;
        int i12;
        int i13;
        int i14 = k.f35554a;
        C1155y[] c1155yArr = k.f35555b;
        ArrayList arrayList = new ArrayList(i14);
        for (int i15 = 0; i15 < i14; i15++) {
            arrayList.add(Integer.valueOf(i15));
        }
        if (i3 != Integer.MAX_VALUE && i10 != Integer.MAX_VALUE) {
            int i16 = 0;
            int i17 = Integer.MAX_VALUE;
            while (true) {
                if (i16 >= i14) {
                    break;
                }
                C1155y c1155y = c1155yArr[i16];
                int i18 = c1155y.f20974q;
                int i19 = c1155y.f20975r;
                if (i18 > 0 && i19 > 0) {
                    if (!z10) {
                        i12 = i3;
                        i13 = i10;
                    } else if ((i18 > i19) != (i3 > i10)) {
                        i13 = i3;
                        i12 = i10;
                    } else {
                        i12 = i3;
                        i13 = i10;
                    }
                    int i20 = i18 * i13;
                    int i21 = i19 * i12;
                    Point point = i20 >= i21 ? new Point(i12, G.e(i21, i18)) : new Point(G.e(i20, i19), i13);
                    int i22 = c1155y.f20974q;
                    int i23 = i22 * i19;
                    if (i22 >= ((int) (point.x * 0.98f)) && i19 >= ((int) (point.y * 0.98f)) && i23 < i17) {
                        i17 = i23;
                    }
                }
                i16++;
            }
            if (i17 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    C1155y c1155y2 = c1155yArr[((Integer) arrayList.get(size)).intValue()];
                    int i24 = c1155y2.f20974q;
                    int i25 = (i24 == -1 || (i11 = c1155y2.f20975r) == -1) ? -1 : i24 * i11;
                    if (i25 == -1 || i25 > i17) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean G1(int i3, boolean z10) {
        int i10 = i3 & 7;
        if (i10 != 4) {
            return z10 && i10 == 3;
        }
        return true;
    }

    public static boolean H1(C1155y c1155y, String str, int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        int i19;
        int i20;
        int i21;
        if ((c1155y.f20964e & 16384) == 0 && G1(i3, false) && (i3 & i10) != 0 && ((str == null || G.a(c1155y.f20969l, str)) && (((i19 = c1155y.f20974q) == -1 || (i15 <= i19 && i19 <= i11)) && ((i20 = c1155y.f20975r) == -1 || (i16 <= i20 && i20 <= i12))))) {
            float f10 = c1155y.f20976s;
            if ((f10 == -1.0f || (i17 <= f10 && f10 <= i13)) && (i21 = c1155y.f20967h) != -1 && i18 <= i21 && i21 <= i14) {
                return true;
            }
        }
        return false;
    }

    public static String I1(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }
}
