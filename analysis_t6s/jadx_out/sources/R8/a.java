package R8;

import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.t;
import kotlin.collections.u;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f4558a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f4559b = new HashMap();
    public static final Map c;

    static {
        List listB0 = t.b0('0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '#', '$', '%', '*', '+', Character.valueOf(StringUtil.COMMA), Character.valueOf(Soundex.SILENT_MARKER), '.', ':', ';', '=', '?', '@', '[', ']', '^', '_', '{', '|', '}', '~');
        ArrayList arrayList = new ArrayList(u.h0(listB0));
        int i3 = 0;
        for (Object obj : listB0) {
            int i10 = i3 + 1;
            if (i3 < 0) {
                t.g0();
                throw null;
            }
            Character ch = (Character) obj;
            ch.getClass();
            arrayList.add(new Pair(ch, Integer.valueOf(i3)));
            i3 = i10;
        }
        c = E.S(arrayList);
    }

    public static int a(int i3, int i10, String str) {
        int i11 = 0;
        while (i3 < i10) {
            Integer num = (Integer) c.get(Character.valueOf(str.charAt(i3)));
            int iIntValue = num != null ? num.intValue() : -1;
            if (iIntValue != -1) {
                i11 = (i11 * 83) + iIntValue;
            }
            i3++;
        }
        return i11;
    }

    public static double b(double[] dArr, boolean z10, int i3, int i10, int i11) {
        if (z10) {
            dArr[(i10 * i11) + i3] = Math.cos(((((double) i11) * 3.141592653589793d) * ((double) i3)) / ((double) 8));
        }
        return dArr[(i10 * i11) + i3];
    }

    public static int c(float f10) {
        float fPow;
        float f11;
        float fO = p000a.a.o(f10, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        if (fO <= 0.0031308f) {
            fPow = fO * 12.92f;
            f11 = 255.0f;
        } else {
            fPow = (((float) Math.pow(fO, 0.41666666f)) * 1.055f) - 0.055f;
            f11 = 255;
        }
        return (int) ((fPow * f11) + 0.5f);
    }

    public static float d(int i3) {
        float f10 = i3 / 255.0f;
        return f10 <= 0.04045f ? f10 / 12.92f : (float) Math.pow((f10 + 0.055f) / 1.055f, 2.4f);
    }
}
