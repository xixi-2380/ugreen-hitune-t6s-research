package A7;

import com.facebook.hermes.intl.Constants;
import com.jieli.lib.gif.GifError;
import com.squareup.moshi.C;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader$Token;
import com.squareup.moshi.k;
import com.squareup.moshi.n;
import com.squareup.moshi.o;
import com.squareup.moshi.q;
import com.squareup.moshi.r;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f134a;

    public /* synthetic */ e(int i3) {
        this.f134a = i3;
    }

    @Override // com.squareup.moshi.k
    public final Object a(n nVar) {
        long jLongValueExact;
        switch (this.f134a) {
            case 0:
                synchronized (this) {
                    if (nVar.B() != JsonReader$Token.NULL) {
                        return b.d(nVar.w());
                    }
                    nVar.v();
                    return null;
                }
            case 1:
                return nVar.w();
            case 2:
                o oVar = (o) nVar;
                int iF0 = oVar.f26004i;
                if (iF0 == 0) {
                    iF0 = oVar.f0();
                }
                boolean z10 = false;
                if (iF0 == 5) {
                    oVar.f26004i = 0;
                    int[] iArr = oVar.f25994d;
                    int i3 = oVar.f25992a - 1;
                    iArr[i3] = iArr[i3] + 1;
                    z10 = true;
                } else {
                    if (iF0 != 6) {
                        throw new JsonDataException("Expected a boolean but was " + oVar.B() + " at path " + oVar.getPath());
                    }
                    oVar.f26004i = 0;
                    int[] iArr2 = oVar.f25994d;
                    int i10 = oVar.f25992a - 1;
                    iArr2[i10] = iArr2[i10] + 1;
                }
                return Boolean.valueOf(z10);
            case 3:
                return Byte.valueOf((byte) C.f(nVar, "a byte", GifError.ERR_UNKNOWN_MODE, 255));
            case 4:
                String strW = nVar.w();
                if (strW.length() <= 1) {
                    return Character.valueOf(strW.charAt(0));
                }
                throw new JsonDataException(androidx.media3.common.d.h("Expected a char but was ", D0.c.h(StringUtil.DOUBLE_QUOTE, "\"", strW), " at path ", nVar.getPath()));
            case 5:
                return Double.valueOf(nVar.n());
            case 6:
                float fN = (float) nVar.n();
                if (nVar.f25995e || !Float.isInfinite(fN)) {
                    return Float.valueOf(fN);
                }
                throw new JsonDataException("JSON forbids NaN and infinities: " + fN + " at path " + nVar.getPath());
            case 7:
                return Integer.valueOf(nVar.r());
            case 8:
                o oVar2 = (o) nVar;
                int iF1 = oVar2.f26004i;
                if (iF1 == 0) {
                    iF1 = oVar2.f0();
                }
                if (iF1 == 16) {
                    oVar2.f26004i = 0;
                    int[] iArr3 = oVar2.f25994d;
                    int i11 = oVar2.f25992a - 1;
                    iArr3[i11] = iArr3[i11] + 1;
                    jLongValueExact = oVar2.j;
                } else {
                    if (iF1 == 17) {
                        oVar2.f26005l = oVar2.f26003h.readUtf8(oVar2.k);
                    } else if (iF1 == 9 || iF1 == 8) {
                        String strL0 = iF1 == 9 ? oVar2.l0(o.f25998n) : oVar2.l0(o.f25997m);
                        oVar2.f26005l = strL0;
                        try {
                            long j = Long.parseLong(strL0);
                            oVar2.f26004i = 0;
                            int[] iArr4 = oVar2.f25994d;
                            int i12 = oVar2.f25992a - 1;
                            iArr4[i12] = iArr4[i12] + 1;
                            jLongValueExact = j;
                        } catch (NumberFormatException unused) {
                            oVar2.f26004i = 11;
                            jLongValueExact = new BigDecimal(oVar2.f26005l).longValueExact();
                            oVar2.f26005l = null;
                            oVar2.f26004i = 0;
                            int[] iArr5 = oVar2.f25994d;
                            int i13 = oVar2.f25992a - 1;
                            iArr5[i13] = iArr5[i13] + 1;
                        }
                    } else if (iF1 != 11) {
                        throw new JsonDataException("Expected a long but was " + oVar2.B() + " at path " + oVar2.getPath());
                    }
                    oVar2.f26004i = 11;
                    try {
                        jLongValueExact = new BigDecimal(oVar2.f26005l).longValueExact();
                        oVar2.f26005l = null;
                        oVar2.f26004i = 0;
                        int[] iArr6 = oVar2.f25994d;
                        int i14 = oVar2.f25992a - 1;
                        iArr6[i14] = iArr6[i14] + 1;
                    } catch (ArithmeticException | NumberFormatException unused2) {
                        throw new JsonDataException("Expected a long but was " + oVar2.f26005l + " at path " + oVar2.getPath());
                    }
                }
                return Long.valueOf(jLongValueExact);
            default:
                return Short.valueOf((short) C.f(nVar, "a short", -32768, 32767));
        }
    }

    @Override // com.squareup.moshi.k
    public final void f(r rVar, Object obj) throws IOException {
        switch (this.f134a) {
            case 0:
                Date date = (Date) obj;
                synchronized (this) {
                    try {
                        if (date == null) {
                            rVar.m();
                        } else {
                            rVar.v(b.b(date));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case 1:
                rVar.v((String) obj);
                return;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                q qVar = (q) rVar;
                if (qVar.f26013g) {
                    throw new IllegalStateException("Boolean cannot be used as a map key in JSON at path " + qVar.getPath());
                }
                qVar.J();
                qVar.w();
                qVar.f26007i.writeUtf8(zBooleanValue ? "true" : Constants.CASEFIRST_FALSE);
                int[] iArr = qVar.f26010d;
                int i3 = qVar.f26008a - 1;
                iArr[i3] = iArr[i3] + 1;
                return;
            case 3:
                rVar.r(((Byte) obj).intValue() & 255);
                return;
            case 4:
                rVar.v(((Character) obj).toString());
                return;
            case 5:
                double dDoubleValue = ((Double) obj).doubleValue();
                q qVar2 = (q) rVar;
                if (!qVar2.f26011e && (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue))) {
                    throw new IllegalArgumentException("Numeric values must be finite, but was " + dDoubleValue);
                }
                if (qVar2.f26013g) {
                    qVar2.l(Double.toString(dDoubleValue));
                    return;
                }
                qVar2.J();
                qVar2.w();
                qVar2.f26007i.writeUtf8(Double.toString(dDoubleValue));
                int[] iArr2 = qVar2.f26010d;
                int i10 = qVar2.f26008a - 1;
                iArr2[i10] = iArr2[i10] + 1;
                return;
            case 6:
                Float f10 = (Float) obj;
                f10.getClass();
                q qVar3 = (q) rVar;
                qVar3.getClass();
                String string = f10.toString();
                if (!qVar3.f26011e && (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
                    throw new IllegalArgumentException("Numeric values must be finite, but was " + f10);
                }
                if (qVar3.f26013g) {
                    qVar3.l(string);
                    return;
                }
                qVar3.J();
                qVar3.w();
                qVar3.f26007i.writeUtf8(string);
                int[] iArr3 = qVar3.f26010d;
                int i11 = qVar3.f26008a - 1;
                iArr3[i11] = iArr3[i11] + 1;
                return;
            case 7:
                rVar.r(((Integer) obj).intValue());
                return;
            case 8:
                rVar.r(((Long) obj).longValue());
                return;
            default:
                rVar.r(((Short) obj).intValue());
                return;
        }
    }

    public String toString() {
        switch (this.f134a) {
            case 1:
                return "JsonAdapter(String)";
            case 2:
                return "JsonAdapter(Boolean)";
            case 3:
                return "JsonAdapter(Byte)";
            case 4:
                return "JsonAdapter(Character)";
            case 5:
                return "JsonAdapter(Double)";
            case 6:
                return "JsonAdapter(Float)";
            case 7:
                return "JsonAdapter(Integer)";
            case 8:
                return "JsonAdapter(Long)";
            case 9:
                return "JsonAdapter(Short)";
            default:
                return super.toString();
        }
    }
}
