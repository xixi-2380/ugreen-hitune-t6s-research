package R8;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewProps;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.h;
import okhttp3.Headers;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThemedReactContext f4568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4569b;
    public Headers c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f4570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f4571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f4572f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f4573g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f4574h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HashMap f4575i;
    public Boolean j;
    public coil.p039size.f k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Boolean f4576l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Integer f4577m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Integer f4578n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Integer f4579o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Boolean f4580p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f4581q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f4582r;

    public e(ThemedReactContext themedReactContext) {
        super(themedReactContext, null);
        this.f4568a = themedReactContext;
        this.f4571e = "urlCache";
        this.f4575i = new HashMap();
    }

    public final Boolean getAllowHardware() {
        return this.f4580p;
    }

    public final Integer getBlur() {
        return this.f4577m;
    }

    public final String getBlurhash() {
        return this.f4573g;
    }

    public final Drawable getBlurhashDrawable() {
        double[] dArr;
        double[] dArr2;
        int i3;
        int i10;
        char c;
        float[] fArr;
        String str = this.f4573g;
        Bitmap bitmapCreateBitmap = null;
        if (str == null) {
            return null;
        }
        HashMap map = a.f4558a;
        int i11 = 6;
        if (str.length() >= 6) {
            int i12 = 0;
            char c10 = 1;
            int iA = a.a(0, 1, str);
            int i13 = (iA % 9) + 1;
            int i14 = (iA / 9) + 1;
            if (str.length() == (i13 * 2 * i14) + 4) {
                int i15 = 2;
                float fA = (a.a(1, 2, str) + 1) / 166.0f;
                int i16 = i13 * i14;
                float[][] fArr2 = new float[i16][];
                int i17 = 0;
                while (i17 < i16) {
                    if (i17 == 0) {
                        int iA2 = a.a(i15, i11, str);
                        float fD = a.d(iA2 >> 16);
                        float fD2 = a.d((iA2 >> 8) & 255);
                        float fD3 = a.d(iA2 & 255);
                        fArr = new float[3];
                        fArr[i12] = fD;
                        fArr[c10] = fD2;
                        fArr[i15] = fD3;
                        i3 = i15;
                        i10 = i12;
                        c = c10;
                    } else {
                        int i18 = i17 * 2;
                        int iA3 = a.a(i18 + 4, i18 + i11, str);
                        float f10 = 1.0f * fA;
                        float f11 = ((iA3 / 361) - 9) / 9.0f;
                        i3 = i15;
                        i10 = i12;
                        c = c10;
                        double d10 = 2.0f;
                        float fCopySign = Math.copySign((float) Math.pow(f11, d10), f11) * f10;
                        float f12 = (((iA3 / 19) % 19) - 9) / 9.0f;
                        float fCopySign2 = Math.copySign((float) Math.pow(f12, d10), f12) * f10;
                        float f13 = ((iA3 % 19) - 9) / 9.0f;
                        float fCopySign3 = Math.copySign((float) Math.pow(f13, d10), f13) * f10;
                        fArr = new float[3];
                        fArr[i10] = fCopySign;
                        fArr[c] = fCopySign2;
                        fArr[i3] = fCopySign3;
                    }
                    fArr2[i17] = fArr;
                    i17++;
                    str = str;
                    i12 = i10;
                    i15 = i3;
                    c10 = c;
                    i14 = i14;
                    i11 = 6;
                }
                int i19 = i15;
                int i20 = i12;
                char c11 = c10;
                int i21 = i14;
                HashMap map2 = a.f4559b;
                HashMap map3 = a.f4558a;
                int[] iArr = new int[64];
                int i22 = 8;
                int i23 = 8 * i13;
                boolean zContainsKey = map3.containsKey(Integer.valueOf(i23));
                boolean z10 = !zContainsKey;
                if (zContainsKey) {
                    Object obj = map3.get(Integer.valueOf(i23));
                    h.d(obj);
                    dArr = (double[]) obj;
                } else {
                    dArr = new double[i23];
                    map3.put(Integer.valueOf(i23), dArr);
                }
                int i24 = 8 * i21;
                boolean zContainsKey2 = map2.containsKey(Integer.valueOf(i24));
                boolean z11 = !zContainsKey2;
                if (zContainsKey2) {
                    Object obj2 = map2.get(Integer.valueOf(i24));
                    h.d(obj2);
                    dArr2 = (double[]) obj2;
                } else {
                    dArr2 = new double[i24];
                    map2.put(Integer.valueOf(i24), dArr2);
                }
                for (int i25 = i20; i25 < i22; i25++) {
                    int i26 = i20;
                    while (i26 < i22) {
                        float f14 = CropImageView.DEFAULT_ASPECT_RATIO;
                        float f15 = 0.0f;
                        float f16 = 0.0f;
                        int i27 = i21;
                        for (int i28 = i20; i28 < i27; i28++) {
                            int i29 = i20;
                            while (i29 < i13) {
                                int i30 = i22;
                                double[] dArr3 = dArr2;
                                float fB = (float) (a.b(dArr2, z11, i28, i27, i25) * a.b(dArr, z10, i29, i13, i26));
                                float[] fArr3 = fArr2[(i28 * i13) + i29];
                                f14 = (fArr3[i20] * fB) + f14;
                                f15 = (fArr3[c11] * fB) + f15;
                                f16 += fArr3[i19] * fB;
                                i29++;
                                i22 = i30;
                                dArr2 = dArr3;
                            }
                        }
                        int i31 = i22;
                        iArr[(i31 * i25) + i26] = Color.rgb(a.c(f14), a.c(f15), a.c(f16));
                        i26++;
                        i21 = i27;
                        i22 = i31;
                        dArr2 = dArr2;
                    }
                }
                int i32 = i22;
                bitmapCreateBitmap = Bitmap.createBitmap(iArr, i32, i32, Bitmap.Config.ARGB_8888);
                h.f(bitmapCreateBitmap, "createBitmap(...)");
            }
        }
        return new BitmapDrawable(getContext().getResources(), bitmapCreateBitmap);
    }

    public final String getCacheKey() {
        return this.f4570d;
    }

    public final String getCachePolicy() {
        return this.f4571e;
    }

    public final androidx.swiperefreshlayout.widget.e getCircleProgressDrawable() {
        HashMap map = this.f4575i;
        Object obj = map.get("style");
        if (h.b(obj, "medium")) {
            androidx.swiperefreshlayout.widget.e eVar = new androidx.swiperefreshlayout.widget.e(getContext());
            eVar.c(1);
            Object obj2 = map.get(ViewProps.COLOR);
            if (obj2 != null) {
                int[] iArr = {((Integer) obj2).intValue()};
                androidx.swiperefreshlayout.widget.d dVar = eVar.f13712a;
                dVar.f13698i = iArr;
                dVar.a(0);
                dVar.a(0);
                eVar.invalidateSelf();
            }
            return eVar;
        }
        if (!h.b(obj, "large")) {
            return null;
        }
        androidx.swiperefreshlayout.widget.e eVar2 = new androidx.swiperefreshlayout.widget.e(getContext());
        eVar2.c(0);
        Object obj3 = map.get(ViewProps.COLOR);
        if (obj3 != null) {
            int[] iArr2 = {((Integer) obj3).intValue()};
            androidx.swiperefreshlayout.widget.d dVar2 = eVar2.f13712a;
            dVar2.f13698i = iArr2;
            dVar2.a(0);
            dVar2.a(0);
            eVar2.invalidateSelf();
        }
        return eVar2;
    }

    public final Integer getCrossfade() {
        return this.f4572f;
    }

    public final String getFormat() {
        return this.f4581q;
    }

    public final Headers getHeaders() {
        return this.c;
    }

    public final HashMap<String, Object> getIndicator() {
        return this.f4575i;
    }

    public final String getMemoryCacheKey() {
        return this.f4582r;
    }

    public final Integer getMonochrome() {
        return this.f4578n;
    }

    public final coil.p039size.f getResize() {
        return this.k;
    }

    public final Boolean getRounded() {
        return this.f4576l;
    }

    public final Boolean getShowPlaceholderOnFailure() {
        return this.j;
    }

    public final String getThumbhash() {
        return this.f4574h;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0226  */
    /* JADX WARN: Code duplicated, block: B:115:0x0228  */
    /* JADX WARN: Code duplicated, block: B:118:0x0230  */
    /* JADX WARN: Code duplicated, block: B:121:0x023d  */
    /* JADX WARN: Code duplicated, block: B:122:0x023f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0246  */
    /* JADX WARN: Code duplicated, block: B:126:0x0248  */
    /* JADX WARN: Code duplicated, block: B:129:0x0258  */
    /* JADX WARN: Code duplicated, block: B:131:0x025d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0269 A[LOOP:14: B:132:0x0260->B:134:0x0269, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:137:0x028e A[LOOP:15: B:136:0x028c->B:137:0x028e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:141:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:143:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:144:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:148:0x02cb A[LOOP:17: B:146:0x02c1->B:148:0x02cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:153:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:155:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:156:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:160:0x02fe A[LOOP:19: B:158:0x02f8->B:160:0x02fe, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:164:0x031d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0324  */
    /* JADX WARN: Code duplicated, block: B:169:0x032a  */
    /* JADX WARN: Code duplicated, block: B:170:0x032d  */
    /* JADX WARN: Code duplicated, block: B:174:0x0337 A[LOOP:21: B:172:0x0331->B:174:0x0337, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:177:0x0351  */
    /* JADX WARN: Code duplicated, block: B:182:0x03f3 A[LOOP:22: B:181:0x03f1->B:182:0x03f3, LOOP_END] */
    public final Drawable getThumbhashDrawable() {
        int i3;
        int i10;
        float f10;
        float f11;
        Ac.e eVar;
        float[] fArr;
        int i11;
        float f12;
        float f13;
        int iRound;
        int iRound2;
        byte[] bArr;
        int i12;
        int iMax;
        int i13;
        int iMax2;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        int i14;
        int i15;
        byte[] bArr2;
        int i16;
        int[] iArr;
        int iMin;
        byte[] bArr3;
        int i17;
        boolean z10;
        int i18;
        float f14;
        int i19;
        float f15;
        int i20;
        int i21;
        float f16;
        float f17;
        int i22;
        int i23;
        float f18;
        float f19;
        int i24;
        int i25;
        float f20;
        int i26;
        int i27;
        int i28;
        float f21;
        int i29;
        int i30;
        int i31;
        float f22;
        float f23;
        int i32;
        int i33;
        float f24;
        int i34;
        byte[] bArr4;
        String str = this.f4574h;
        if (str == null) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        h.f(bArrDecode, "decode(...)");
        int i35 = (bArrDecode[0] & 255) | ((bArrDecode[1] & 255) << 8) | ((bArrDecode[2] & 255) << 16);
        int i36 = (bArrDecode[3] & 255) | ((bArrDecode[4] & 255) << 8);
        float f25 = (i35 & 63) / 63.0f;
        float f26 = (((i35 >> 6) & 63) / 31.5f) - 1.0f;
        float f27 = (((i35 >> 12) & 63) / 31.5f) - 1.0f;
        float f28 = ((i35 >> 18) & 31) / 31.0f;
        boolean z11 = (i35 >> 23) != 0;
        float f29 = ((i36 >> 3) & 63) / 63.0f;
        float f30 = ((i36 >> 9) & 63) / 63.0f;
        boolean z12 = (i36 >> 15) != 0;
        int i37 = 7;
        if (z12) {
            i3 = 1;
            i10 = z11 ? 5 : 7;
        } else {
            i3 = 1;
            i10 = i36 & 7;
        }
        int iMax3 = Math.max(3, i10);
        int iMax4 = Math.max(3, z12 ? i36 & 7 : z11 ? 5 : 7);
        if (z11) {
            f10 = 15.0f;
            f11 = (bArrDecode[5] & 15) / 15.0f;
        } else {
            f10 = 15.0f;
            f11 = 1.0f;
        }
        float f31 = ((bArrDecode[5] >> 4) & 15) / f10;
        int i38 = z11 ? 6 : 5;
        float f32 = 1.0f;
        int i39 = 0;
        int i40 = 0;
        while (i40 < iMax4) {
            for (int i41 = i40 > 0 ? 0 : i3; i41 * iMax4 < (iMax4 - i40) * iMax3; i41++) {
                i39++;
            }
            i40++;
        }
        float[] fArr5 = new float[i39];
        int i42 = 0;
        int i43 = 0;
        while (true) {
            char c = 3;
            if (i42 >= 3) {
                break;
            }
            int i44 = i42 > 0 ? 0 : i3;
            while (true) {
                bArr4 = bArrDecode;
                if (i44 * 3 < (3 - i42) * 3) {
                    i43++;
                    i44++;
                    bArrDecode = bArr4;
                    c = 3;
                }
            }
            i42++;
            bArrDecode = bArr4;
        }
        byte[] bArr5 = bArrDecode;
        float[] fArr6 = new float[i43];
        int i45 = 0;
        int i46 = 0;
        while (true) {
            char c10 = 3;
            if (i45 >= 3) {
                break;
            }
            int i47 = i45 > 0 ? 0 : i3;
            while (true) {
                i34 = i45;
                if (i47 * 3 < (3 - i45) * 3) {
                    i46++;
                    i47++;
                    i45 = i34;
                    c10 = 3;
                }
            }
            i45 = i34 + 1;
        }
        float[] fArr7 = new float[i46];
        int i48 = 0;
        int i49 = 0;
        while (i48 < i39) {
            fArr5[i48] = ((((bArr5[i38 + (i49 >> 1)] >> ((i49 & 1) << 2)) & 15) / 7.5f) - 1.0f) * f28;
            i49++;
            i48++;
            fArr7 = fArr7;
        }
        float[] fArr8 = fArr7;
        float f33 = f29 * 1.25f;
        for (int i50 = 0; i50 < i43; i50++) {
            fArr6[i50] = ((((bArr5[i38 + (i49 >> 1)] >> ((i49 & 1) << 2)) & 15) / 7.5f) - 1.0f) * f33;
            i49++;
        }
        float f34 = f30 * 1.25f;
        for (int i51 = 0; i51 < i46; i51++) {
            fArr8[i51] = ((((bArr5[i38 + (i49 >> 1)] >> ((i49 & 1) << 2)) & 15) / 7.5f) - 1.0f) * f34;
            i49++;
        }
        if (z11) {
            eVar = new Ac.e(14, false);
            int i52 = 0;
            int i53 = 0;
            while (true) {
                if (i52 >= 5) {
                    break;
                }
                int i54 = i52 > 0 ? 0 : i3;
                for (int i55 = 5; i54 * 5 < (5 - i52) * i55; i55 = 5) {
                    i53++;
                    i54++;
                }
                i52++;
            }
            float[] fArr9 = new float[i53];
            eVar.f161b = fArr9;
            int length = fArr9.length;
            for (int i56 = 0; i56 < length; i56++) {
                fArr9[i56] = ((((bArr5[i38 + (i49 >> 1)] >> ((i49 & 1) << 2)) & 15) / 7.5f) - 1.0f) * f31;
                i49++;
            }
        } else {
            eVar = null;
        }
        if (z11) {
            h.d(eVar);
            fArr = (float[]) eVar.f161b;
        } else {
            fArr = null;
        }
        byte b10 = bArr5[3];
        int i57 = (bArr5[2] & 128) != 0 ? i3 : 0;
        int i58 = (bArr5[4] & 128) != 0 ? i3 : 0;
        int i59 = i58 != 0 ? i57 != 0 ? 5 : 7 : b10 & 7;
        if (i58 == 0) {
            if (i57 != 0) {
                i11 = 5;
            }
            f12 = i59 / i11;
            if (f12 > 1.0f) {
                f13 = 32.0f;
            } else {
                f13 = f12 * 32.0f;
            }
            iRound = Math.round(f13);
            iRound2 = Math.round(f12 > 1.0f ? 32.0f / f12 : 32.0f);
            int i60 = iRound * iRound2;
            bArr = new byte[i60 * 4];
            if (z11) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            iMax = Math.max(iMax3, i12);
            if (z11) {
                i13 = 5;
            } else {
                i13 = 3;
            }
            iMax2 = Math.max(iMax4, i13);
            fArr2 = new float[iMax];
            fArr3 = new float[iMax2];
            fArr4 = fArr;
            i14 = 0;
            i15 = 0;
            while (i14 < iRound2) {
                bArr3 = bArr;
                i17 = 0;
                while (i17 < iRound) {
                    z10 = z11;
                    i18 = 0;
                    while (i18 < iMax) {
                        fArr2[i18] = (float) Math.cos((3.141592653589793d / ((double) iRound)) * ((double) (i17 + 0.5f)) * ((double) i18));
                        i18++;
                        f25 = f25;
                        f11 = f11;
                    }
                    float f35 = f25;
                    f14 = f11;
                    i19 = 0;
                    while (i19 < iMax2) {
                        fArr3[i19] = (float) Math.cos((3.141592653589793d / ((double) iRound2)) * ((double) (i14 + 0.5f)) * ((double) i19));
                        i19++;
                        i17 = i17;
                        i14 = i14;
                    }
                    int i61 = i14;
                    int i62 = i17;
                    f15 = f35;
                    i20 = 0;
                    i21 = 0;
                    while (i20 < iMax4) {
                        f23 = fArr3[i20] * 2.0f;
                        if (i20 > 0) {
                            i32 = 0;
                        } else {
                            i32 = i3;
                        }
                        i33 = i20;
                        while (true) {
                            f24 = f15;
                            if (i32 * iMax4 < (iMax4 - i33) * iMax3) {
                                f15 = (fArr5[i21] * fArr2[i32] * f23) + f24;
                                i32++;
                                i21++;
                            }
                        }
                        i20 = i33 + 1;
                        f15 = f24;
                    }
                    f16 = f26;
                    f17 = f27;
                    i22 = 0;
                    i23 = 0;
                    while (i22 < 3) {
                        f21 = fArr3[i22] * 2.0f;
                        if (i22 > 0) {
                            i29 = 0;
                        } else {
                            i29 = i3;
                        }
                        int i63 = i29;
                        i30 = i22;
                        i31 = i63;
                        while (true) {
                            f22 = f15;
                            if (i31 < 3 - i30) {
                                float f36 = fArr2[i31] * f21;
                                f16 = (fArr6[i23] * f36) + f16;
                                f17 = (fArr8[i23] * f36) + f17;
                                i31++;
                                i23++;
                                f15 = f22;
                            }
                        }
                        i22 = i30 + 1;
                        f15 = f22;
                    }
                    float f37 = f15;
                    if (z10) {
                        f19 = f14;
                        i24 = 0;
                        i25 = 0;
                        while (i24 < 5) {
                            f20 = fArr3[i24] * 2.0f;
                            if (i24 > 0) {
                                i26 = 0;
                            } else {
                                i26 = i3;
                            }
                            i27 = i26;
                            while (true) {
                                i28 = i24;
                                if (i27 < 5 - i28) {
                                    h.d(fArr4);
                                    f19 = (fArr4[i25] * fArr2[i27] * f20) + f19;
                                    i27++;
                                    i25++;
                                    i24 = i28;
                                }
                            }
                            i24 = i28 + 1;
                        }
                        f18 = f19;
                    } else {
                        f18 = f14;
                    }
                    float f38 = f37 - (f16 * 0.6666667f);
                    float f39 = (((3.0f * f37) - f38) + f17) / 2.0f;
                    bArr3[i15] = (byte) Math.max(0, Math.round(Math.min(f32, f39) * 255.0f));
                    bArr3[i15 + 1] = (byte) Math.max(0, Math.round(Math.min(1.0f, f39 - f17) * 255.0f));
                    bArr3[i15 + 2] = (byte) Math.max(0, Math.round(Math.min(1.0f, f38) * 255.0f));
                    bArr3[i15 + 3] = (byte) Math.max(0, Math.round(Math.min(1.0f, f18) * 255.0f));
                    i17 = i62 + 1;
                    i15 += 4;
                    f32 = 1.0f;
                    z11 = z10;
                    f25 = f35;
                    f11 = f14;
                    i14 = i61;
                }
                i14++;
                bArr = bArr3;
                f25 = f25;
                f11 = f11;
            }
            bArr2 = bArr;
            int i64 = i3;
            int iMax5 = Math.max(iRound, i64);
            int iMax6 = Math.max(iRound2, i64);
            int i65 = iMax5 * iMax6;
            iArr = new int[i65];
            iMin = Math.min(i60, i65);
            for (i16 = 0; i16 < iMin; i16++) {
                int i66 = i16 * 4;
                iArr[i16] = ((bArr2[i66 + 3] & 255) << 24) | ((bArr2[i66] & 255) << 16) | ((bArr2[i66 + 1] & 255) << 8) | (bArr2[i66 + 2] & 255);
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, iMax5, iMax6, Bitmap.Config.ARGB_8888);
            h.f(bitmapCreateBitmap, "createBitmap(...)");
            return new BitmapDrawable(getContext().getResources(), bitmapCreateBitmap);
        }
        i37 = b10 & 7;
        i11 = i37;
        f12 = i59 / i11;
        if (f12 > 1.0f) {
            f13 = 32.0f;
        } else {
            f13 = f12 * 32.0f;
        }
        iRound = Math.round(f13);
        iRound2 = Math.round(f12 > 1.0f ? 32.0f / f12 : 32.0f);
        int i67 = iRound * iRound2;
        bArr = new byte[i67 * 4];
        if (z11) {
            i12 = 5;
        } else {
            i12 = 3;
        }
        iMax = Math.max(iMax3, i12);
        if (z11) {
            i13 = 5;
        } else {
            i13 = 3;
        }
        iMax2 = Math.max(iMax4, i13);
        fArr2 = new float[iMax];
        fArr3 = new float[iMax2];
        fArr4 = fArr;
        i14 = 0;
        i15 = 0;
        while (i14 < iRound2) {
            bArr3 = bArr;
            i17 = 0;
            while (i17 < iRound) {
                z10 = z11;
                i18 = 0;
                while (i18 < iMax) {
                    fArr2[i18] = (float) Math.cos((3.141592653589793d / ((double) iRound)) * ((double) (i17 + 0.5f)) * ((double) i18));
                    i18++;
                    f25 = f25;
                    f11 = f11;
                }
                float f310 = f25;
                f14 = f11;
                i19 = 0;
                while (i19 < iMax2) {
                    fArr3[i19] = (float) Math.cos((3.141592653589793d / ((double) iRound2)) * ((double) (i14 + 0.5f)) * ((double) i19));
                    i19++;
                    i17 = i17;
                    i14 = i14;
                }
                int i68 = i14;
                int i69 = i17;
                f15 = f310;
                i20 = 0;
                i21 = 0;
                while (i20 < iMax4) {
                    f23 = fArr3[i20] * 2.0f;
                    if (i20 > 0) {
                        i32 = 0;
                    } else {
                        i32 = i3;
                    }
                    i33 = i20;
                    while (true) {
                        f24 = f15;
                        if (i32 * iMax4 < (iMax4 - i33) * iMax3) {
                            f15 = (fArr5[i21] * fArr2[i32] * f23) + f24;
                            i32++;
                            i21++;
                        }
                    }
                    i20 = i33 + 1;
                    f15 = f24;
                }
                f16 = f26;
                f17 = f27;
                i22 = 0;
                i23 = 0;
                while (i22 < 3) {
                    f21 = fArr3[i22] * 2.0f;
                    if (i22 > 0) {
                        i29 = 0;
                    } else {
                        i29 = i3;
                    }
                    int i610 = i29;
                    i30 = i22;
                    i31 = i610;
                    while (true) {
                        f22 = f15;
                        if (i31 < 3 - i30) {
                            float f311 = fArr2[i31] * f21;
                            f16 = (fArr6[i23] * f311) + f16;
                            f17 = (fArr8[i23] * f311) + f17;
                            i31++;
                            i23++;
                            f15 = f22;
                        }
                    }
                    i22 = i30 + 1;
                    f15 = f22;
                }
                float f312 = f15;
                if (z10) {
                    f19 = f14;
                    i24 = 0;
                    i25 = 0;
                    while (i24 < 5) {
                        f20 = fArr3[i24] * 2.0f;
                        if (i24 > 0) {
                            i26 = 0;
                        } else {
                            i26 = i3;
                        }
                        i27 = i26;
                        while (true) {
                            i28 = i24;
                            if (i27 < 5 - i28) {
                                h.d(fArr4);
                                f19 = (fArr4[i25] * fArr2[i27] * f20) + f19;
                                i27++;
                                i25++;
                                i24 = i28;
                            }
                        }
                        i24 = i28 + 1;
                    }
                    f18 = f19;
                } else {
                    f18 = f14;
                }
                float f313 = f312 - (f16 * 0.6666667f);
                float f314 = (((3.0f * f312) - f313) + f17) / 2.0f;
                bArr3[i15] = (byte) Math.max(0, Math.round(Math.min(f32, f314) * 255.0f));
                bArr3[i15 + 1] = (byte) Math.max(0, Math.round(Math.min(1.0f, f314 - f17) * 255.0f));
                bArr3[i15 + 2] = (byte) Math.max(0, Math.round(Math.min(1.0f, f313) * 255.0f));
                bArr3[i15 + 3] = (byte) Math.max(0, Math.round(Math.min(1.0f, f18) * 255.0f));
                i17 = i69 + 1;
                i15 += 4;
                f32 = 1.0f;
                z11 = z10;
                f25 = f310;
                f11 = f14;
                i14 = i68;
            }
            i14++;
            bArr = bArr3;
            f25 = f25;
            f11 = f11;
        }
        bArr2 = bArr;
        int i611 = i3;
        int iMax7 = Math.max(iRound, i611);
        int iMax8 = Math.max(iRound2, i611);
        int i612 = iMax7 * iMax8;
        iArr = new int[i612];
        iMin = Math.min(i67, i612);
        while (i16 < iMin) {
            int i613 = i16 * 4;
            iArr[i16] = ((bArr2[i613 + 3] & 255) << 24) | ((bArr2[i613] & 255) << 16) | ((bArr2[i613 + 1] & 255) << 8) | (bArr2[i613 + 2] & 255);
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iArr, iMax7, iMax8, Bitmap.Config.ARGB_8888);
        h.f(bitmapCreateBitmap2, "createBitmap(...)");
        return new BitmapDrawable(getContext().getResources(), bitmapCreateBitmap2);
    }

    public final Integer getTint() {
        return this.f4579o;
    }

    public final List<p218r1.b> getTransformations() {
        ArrayList arrayList = new ArrayList();
        if (this.f4576l != null) {
            arrayList.add(new p218r1.a());
        }
        Integer num = this.f4577m;
        if (num != null) {
            arrayList.add(new p145l2.a(this.f4568a, num.intValue()));
        }
        Integer num2 = this.f4578n;
        if (num2 != null) {
            arrayList.add(new b(num2.intValue()));
        }
        Integer num3 = this.f4579o;
        if (num3 != null) {
            arrayList.add(new p145l2.b(num3.intValue()));
        }
        return arrayList;
    }

    public final String getUri() {
        return this.f4569b;
    }

    public final void setAllowHardware(Boolean bool) {
        this.f4580p = bool;
    }

    public final void setBlur(Integer num) {
        this.f4577m = num;
    }

    public final void setBlurhash(String str) {
        this.f4573g = str;
    }

    public final void setCacheKey(String str) {
        this.f4570d = str;
    }

    public final void setCachePolicy(String str) {
        this.f4571e = str;
    }

    public final void setCrossfade(Integer num) {
        this.f4572f = num;
    }

    public final void setFormat(String str) {
        this.f4581q = str;
    }

    public final void setHeaders(Headers headers) {
        this.c = headers;
    }

    public final void setIndicator(HashMap<String, Object> map) {
        h.g(map, "<set-?>");
        this.f4575i = map;
    }

    public final void setMemoryCacheKey(String str) {
        this.f4582r = str;
    }

    public final void setMonochrome(Integer num) {
        this.f4578n = num;
    }

    public final void setResize(coil.p039size.f fVar) {
        this.k = fVar;
    }

    public final void setRounded(Boolean bool) {
        this.f4576l = bool;
    }

    public final void setShowPlaceholderOnFailure(Boolean bool) {
        this.j = bool;
    }

    public final void setThumbhash(String str) {
        this.f4574h = str;
    }

    public final void setTint(Integer num) {
        this.f4579o = num;
    }

    public final void setUri(String str) {
        this.f4569b = str;
    }
}
