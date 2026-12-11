package C4;

import android.app.UiModeManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPConstant;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.android.exoplayer2.AbstractC1141j;
import com.jieli.bluetooth_connect.constant.GattError;
import com.jieli.jl_rcsp.constant.Command;
import com.jieli.lib.gif.GifError;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.commonsdk.statistics.UMErrorCode;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import okhttp3.internal.http.HttpStatusCodesKt;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f576b;
    public static final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static HashMap f580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f582i;
    public static final int[] j;
    public static final int[] k;

    static {
        int i3;
        String str = Build.VERSION.CODENAME;
        if ("S".equals(str)) {
            i3 = 31;
        } else {
            i3 = "R".equals(str) ? 30 : Build.VERSION.SDK_INT;
        }
        f575a = i3;
        String str2 = Build.DEVICE;
        f576b = str2;
        String str3 = Build.MANUFACTURER;
        c = str3;
        String str4 = Build.MODEL;
        f577d = str4;
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(AbstractC1141j.b(AbstractC1141j.b(17, str2), str4), str3));
        sb2.append(str2);
        sb2.append(", ");
        sb2.append(str4);
        sb2.append(", ");
        sb2.append(str3);
        sb2.append(", ");
        sb2.append(i3);
        f578e = sb2.toString();
        f579f = new byte[0];
        Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        Pattern.compile("%([A-Fa-f0-9]{2})");
        Pattern.compile(".*\\.isml?(?:/(manifest(.*))?)?");
        f581h = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", MapBundleKey.MapObjKey.OBJ_GEO, "ka", "ice", az.f24049ae, "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f582i = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        j = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        k = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, GifError.ERR_D_DATA_TOO_BIG, GifError.ERR_WRONG_RECORD, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE, 245, Command.CMD_SET_DEVICE_STORAGE, 223, Command.CMD_GET_EXTERNAL_FLASH_MSG, 209, 196, 195, HttpStatusCodesKt.HTTP_ACCEPTED, HttpStatusCodesKt.HTTP_RESET_CONTENT, 144, Opcodes.DCMPL, Opcodes.IFLE, Opcodes.IFEQ, OptionNumberRegistry.RESERVED_4, 139, 130, GattError.GATT_ERROR, 168, 175, 166, 161, Opcodes.GETFIELD, 179, 186, 189, Opcodes.IFNONNULL, 192, HttpStatusCodesKt.HTTP_CREATED, HttpStatusCodesKt.HTTP_PARTIAL_CONTENT, 219, 220, Command.CMD_GET_LOW_LATENCY_SETTINGS, Command.CMD_RECEIVE_SPEECH_CANCEL, 255, 248, Command.CMD_PHONE_NUMBER_PLAY_MODE, 246, 227, 228, 237, 234, Opcodes.INVOKESPECIAL, Opcodes.ARETURN, Opcodes.INVOKEINTERFACE, 190, 171, 172, 165, 162, 143, OptionNumberRegistry.RESERVED_3, 129, 134, 147, Opcodes.LCMP, 157, Opcodes.IFNE, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL, 137, 142, 135, 128, Opcodes.FCMPL, 146, 155, 156, Opcodes.RETURN, Opcodes.INVOKEVIRTUAL, AlcsCoAPConstant.MessageFormat.RESPONSE_CODE_UPPER_BOUND, Opcodes.INVOKESTATIC, 173, 170, 163, Command.CMD_NFC_OPERATION, 249, 254, 247, 240, 229, 226, 235, 236, 193, Opcodes.IFNULL, HttpStatusCodesKt.HTTP_MULTI_STATUS, 200, 221, 218, 211, 212, GifError.ERR_NO_IMAG_DSCR, 110, 103, 96, 117, UMErrorCode.E_UM_BE_FILE_OVERSIZE, LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, GifError.ERR_D_NO_COLOR_MAP, GifError.ERR_D_NOT_ENOUGH_MEM, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, Opcodes.RET, 160, 167, Opcodes.GETSTATIC, Opcodes.PUTFIELD, 188, Opcodes.NEW, 150, 145, 152, Opcodes.IF_ICMPEQ, 138, 141, OptionNumberRegistry.RESERVED_2, 131, 222, Command.CMD_GET_DEVICE_CONFIG_INFO, 208, 215, 194, 197, 204, HttpStatusCodesKt.HTTP_NOT_AUTHORITATIVE, 230, 225, 232, 239, 250, 253, 244, 243};
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static int b(long[] jArr, long j2, boolean z10) {
        int i3;
        int iBinarySearch = Arrays.binarySearch(jArr, j2);
        if (iBinarySearch < 0) {
            return ~iBinarySearch;
        }
        while (true) {
            i3 = iBinarySearch + 1;
            if (i3 >= jArr.length || jArr[i3] != j2) {
                break;
            }
            iBinarySearch = i3;
        }
        return z10 ? iBinarySearch : i3;
    }

    public static int c(int i3, int[] iArr) {
        int iBinarySearch = Arrays.binarySearch(iArr, i3);
        if (iBinarySearch < 0) {
            return -(iBinarySearch + 2);
        }
        do {
            iBinarySearch--;
            if (iBinarySearch < 0) {
                break;
            }
        } while (iArr[iBinarySearch] == i3);
        return iBinarySearch;
    }

    public static int d(long[] jArr, long j2, boolean z10) {
        int i3;
        int iBinarySearch = Arrays.binarySearch(jArr, j2);
        if (iBinarySearch < 0) {
            i3 = -(iBinarySearch + 2);
        } else {
            while (true) {
                int i10 = iBinarySearch - 1;
                if (i10 < 0 || jArr[i10] != j2) {
                    break;
                }
                iBinarySearch = i10;
            }
            i3 = iBinarySearch;
        }
        return z10 ? Math.max(0, i3) : i3;
    }

    public static int e(int i3, int i10) {
        return ((i3 + i10) - 1) / i10;
    }

    public static float f(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f10, f12));
    }

    public static int g(int i3, int i10, int i11) {
        return Math.max(i10, Math.min(i3, i11));
    }

    public static long h(long j2, long j3, long j9) {
        return Math.max(j3, Math.min(j2, j9));
    }

    public static Handler i(D4.h hVar) {
        Looper looperMyLooper = Looper.myLooper();
        AbstractC0166a.j(looperMyLooper);
        return new Handler(looperMyLooper, hVar);
    }

    public static int j(int i3) {
        switch (i3) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return 204;
            case 5:
                return 220;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                int i10 = f575a;
                return (i10 < 23 && i10 < 21) ? 0 : 6396;
            default:
                return 0;
        }
    }

    public static long k(float f10, long j2) {
        return f10 == 1.0f ? j2 : Math.round(j2 * ((double) f10));
    }

    public static int l(int i3) {
        if (i3 == 8) {
            return 3;
        }
        if (i3 == 16) {
            return 2;
        }
        if (i3 != 24) {
            return i3 != 32 ? 0 : 805306368;
        }
        return 536870912;
    }

    public static int m(int i3, int i10) {
        if (i3 != 2) {
            if (i3 == 3) {
                return i10;
            }
            if (i3 != 4) {
                if (i3 != 268435456) {
                    if (i3 == 536870912) {
                        return i10 * 3;
                    }
                    if (i3 != 805306368) {
                        throw new IllegalArgumentException();
                    }
                }
            }
            return i10 * 4;
        }
        return i10 * 2;
    }

    public static String n(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(TmpConstant.PROPERTY_IDENTIFIER_GET, String.class).invoke(cls, str);
        } catch (Exception e10) {
            AbstractC0166a.l("Util", str.length() != 0 ? "Failed to read system property ".concat(str) : new String("Failed to read system property "), e10);
            return null;
        }
    }

    public static boolean o(w wVar, w wVar2, Inflater inflater) {
        if (wVar.b() <= 0) {
            return false;
        }
        if (wVar2.f646b.length < wVar.b()) {
            wVar2.c(wVar.b() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(wVar.f646b, wVar.c, wVar.b());
        int iInflate = 0;
        while (true) {
            try {
                byte[] bArr = wVar2.f646b;
                iInflate += inflater.inflate(bArr, iInflate, bArr.length - iInflate);
                if (inflater.finished()) {
                    wVar2.z(iInflate);
                    inflater.reset();
                    return true;
                }
                if (!inflater.needsDictionary() && !inflater.needsInput()) {
                    byte[] bArr2 = wVar2.f646b;
                    if (iInflate == bArr2.length) {
                        wVar2.c(bArr2.length * 2);
                    }
                }
                inflater.reset();
                return false;
            } catch (DataFormatException unused) {
                inflater.reset();
                return false;
            } catch (Throwable th) {
                inflater.reset();
                throw th;
            }
        }
    }

    public static boolean p(int i3) {
        return i3 == 3 || i3 == 2 || i3 == 268435456 || i3 == 536870912 || i3 == 805306368 || i3 == 4;
    }

    public static boolean q(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    public static String r(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', Soundex.SILENT_MARKER);
        if (!strReplace.isEmpty() && !strReplace.equals("und")) {
            str = strReplace;
        }
        String strB = com.google.common.base.y.B(str);
        int i3 = 0;
        String str2 = strB.split("-", 2)[0];
        if (f580g == null) {
            String[] iSOLanguages = Locale.getISOLanguages();
            int length = iSOLanguages.length;
            String[] strArr = f581h;
            HashMap map = new HashMap(length + strArr.length);
            for (String str3 : iSOLanguages) {
                try {
                    String iSO3Language = new Locale(str3).getISO3Language();
                    if (!TextUtils.isEmpty(iSO3Language)) {
                        map.put(iSO3Language, str3);
                    }
                } catch (MissingResourceException unused) {
                }
            }
            for (int i10 = 0; i10 < strArr.length; i10 += 2) {
                map.put(strArr[i10], strArr[i10 + 1]);
            }
            f580g = map;
        }
        String str4 = (String) f580g.get(str2);
        if (str4 != null) {
            String strValueOf = String.valueOf(strB.substring(str2.length()));
            strB = strValueOf.length() != 0 ? str4.concat(strValueOf) : new String(str4);
            str2 = str4;
        }
        if (!"no".equals(str2) && !az.aC.equals(str2) && !"zh".equals(str2)) {
            return strB;
        }
        while (true) {
            String[] strArr2 = f582i;
            if (i3 >= strArr2.length) {
                return strB;
            }
            if (strB.startsWith(strArr2[i3])) {
                String strValueOf2 = String.valueOf(strArr2[i3 + 1]);
                String strValueOf3 = String.valueOf(strB.substring(strArr2[i3].length()));
                return strValueOf3.length() != 0 ? strValueOf2.concat(strValueOf3) : new String(strValueOf2);
            }
            i3 += 2;
        }
    }

    public static Object[] s(Object[] objArr, int i3) {
        AbstractC0166a.e(i3 <= objArr.length);
        return Arrays.copyOf(objArr, i3);
    }

    public static void t(Handler handler, Runnable runnable) {
        if (handler.getLooper().getThread().isAlive()) {
            if (handler.getLooper() == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }
    }

    public static long u(long j2, long j3, long j9) {
        if (j9 >= j3 && j9 % j3 == 0) {
            return j2 / (j9 / j3);
        }
        if (j9 < j3 && j3 % j9 == 0) {
            return (j3 / j9) * j2;
        }
        return (long) (j2 * (j3 / j9));
    }

    public static void v(long[] jArr, long j2) {
        int i3 = 0;
        if (j2 >= 1000000 && j2 % 1000000 == 0) {
            long j3 = j2 / 1000000;
            while (i3 < jArr.length) {
                jArr[i3] = jArr[i3] / j3;
                i3++;
            }
            return;
        }
        if (j2 >= 1000000 || 1000000 % j2 != 0) {
            double d10 = 1000000 / j2;
            while (i3 < jArr.length) {
                jArr[i3] = (long) (jArr[i3] * d10);
                i3++;
            }
            return;
        }
        long j9 = 1000000 / j2;
        while (i3 < jArr.length) {
            jArr[i3] = jArr[i3] * j9;
            i3++;
        }
    }
}
