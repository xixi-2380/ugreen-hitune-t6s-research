package org.joda.time.format;

import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.jieli.lib.gif.GifError;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.joda.time.DateTime;
import org.joda.time.DateTimeFieldType;

/* JADX INFO: renamed from: org.joda.time.format.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2162a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f36794a;

    static {
        final int i3 = 7;
        f36794a = new LinkedHashMap<String, C2163b>(i3) { // from class: org.joda.time.format.DateTimeFormat$1
            private static final long serialVersionUID = 23;

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, C2163b> entry) {
                return size() > 500;
            }
        };
    }

    public static C2163b a(String str) {
        C2163b c2163bP0;
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Invalid pattern specification");
        }
        Map map = f36794a;
        synchronized (map) {
            try {
                c2163bP0 = (C2163b) ((LinkedHashMap) map).get(str);
                if (c2163bP0 == null) {
                    kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
                    b(zVar, str);
                    c2163bP0 = zVar.p0();
                    ((HashMap) map).put(str, c2163bP0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2163bP0;
    }

    /* JADX WARN: Code duplicated, block: B:158:0x022f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:68:0x010b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0113 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0115 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:73:0x0117  */
    /* JADX WARN: Code duplicated, block: B:75:0x011f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0122  */
    /* JADX WARN: Code duplicated, block: B:78:0x013b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0154  */
    /* JADX WARN: Code duplicated, block: B:81:0x015a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0169  */
    /* JADX WARN: Code duplicated, block: B:86:0x0171 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0173 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:91:0x017d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x017f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0185  */
    /* JADX WARN: Code duplicated, block: B:96:0x018e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0197  */
    /* JADX WARN: Switch 'out' block B:62:0x00f4 for B:37:0x0065 already processed. Defaulting to fallback option. */
    public static void b(kotlin.reflect.jvm.internal.impl.load.java.z zVar, String str) {
        int i3;
        String strC;
        int length;
        boolean z10;
        String strC2;
        int length2;
        boolean z11;
        int length3 = str.length();
        int[] iArr = new int[1];
        int i10 = 0;
        while (i10 < length3) {
            iArr[0] = i10;
            String strC3 = c(str, iArr);
            int i11 = iArr[0];
            int length4 = strC3.length();
            if (length4 == 0) {
                return;
            }
            char cCharAt = strC3.charAt(0);
            if (cCharAt == '\'') {
                String strSubstring = strC3.substring(1);
                if (strSubstring.length() == 1) {
                    zVar.I(strSubstring.charAt(0));
                } else {
                    zVar.J(new String(strSubstring));
                }
            } else if (cCharAt == 'K') {
                zVar.F(DateTimeFieldType.hourOfHalfday(), length4, 2);
            } else if (cCharAt != 'M') {
                if (cCharAt == 'S') {
                    zVar.H(DateTimeFieldType.secondOfDay(), length4, length4);
                } else if (cCharAt == 'a') {
                    zVar.M(DateTimeFieldType.halfdayOfDay());
                } else if (cCharAt == 'h') {
                    zVar.F(DateTimeFieldType.clockhourOfHalfday(), length4, 2);
                } else if (cCharAt == 'k') {
                    zVar.F(DateTimeFieldType.clockhourOfDay(), length4, 2);
                } else if (cCharAt == 'm') {
                    zVar.F(DateTimeFieldType.minuteOfHour(), length4, 2);
                } else if (cCharAt == 's') {
                    zVar.F(DateTimeFieldType.secondOfMinute(), length4, 2);
                } else if (cCharAt == 'G') {
                    zVar.M(DateTimeFieldType.era());
                } else if (cCharAt == 'H') {
                    zVar.F(DateTimeFieldType.hourOfDay(), length4, 2);
                } else if (cCharAt == 'Y') {
                    if (length4 != 2) {
                        if (i11 + 1 < length3) {
                            iArr[0] = iArr[0] + 1;
                            strC2 = c(str, iArr);
                            length2 = strC2.length();
                            if (length2 > 0) {
                                switch (strC2.charAt(0)) {
                                    case 'M':
                                        if (length2 <= 2) {
                                            z11 = false;
                                            break;
                                        }
                                    case 'C':
                                    case 'D':
                                    case 'F':
                                    case 'H':
                                    case 'K':
                                    case 'S':
                                    case 'W':
                                    case Opcodes.DUP /* 89 */:
                                    case 'c':
                                    case 'd':
                                    case 'e':
                                    case 'h':
                                    case GifError.ERR_WRONG_RECORD /* 107 */:
                                    case GifError.ERR_D_NOT_ENOUGH_MEM /* 109 */:
                                    case 's':
                                    case 'w':
                                    case 'x':
                                    case 'y':
                                        z11 = true;
                                        break;
                                    default:
                                        z11 = false;
                                        break;
                                }
                            } else {
                                z11 = false;
                            }
                            z10 = !z11;
                            iArr[0] = iArr[0] - 1;
                        } else {
                            z10 = true;
                        }
                        if (cCharAt == 'x') {
                            zVar.B(new n(DateTimeFieldType.year(), new DateTime().getYear() - 30, z10));
                        } else {
                            zVar.B(new n(DateTimeFieldType.weekyear(), new DateTime().getWeekyear() - 30, z10));
                        }
                    } else {
                        i3 = 9;
                        if (i11 + 1 < length3) {
                            iArr[0] = iArr[0] + 1;
                            strC = c(str, iArr);
                            length = strC.length();
                            if (length > 0) {
                                switch (strC.charAt(0)) {
                                    case 'M':
                                        if (length <= 2) {
                                        }
                                    case 'C':
                                    case 'D':
                                    case 'F':
                                    case 'H':
                                    case 'K':
                                    case 'S':
                                    case 'W':
                                    case Opcodes.DUP /* 89 */:
                                    case 'c':
                                    case 'd':
                                    case 'e':
                                    case 'h':
                                    case GifError.ERR_WRONG_RECORD /* 107 */:
                                    case GifError.ERR_D_NOT_ENOUGH_MEM /* 109 */:
                                    case 's':
                                    case 'w':
                                    case 'x':
                                    case 'y':
                                        i3 = length4;
                                        break;
                                }
                            }
                            iArr[0] = iArr[0] - 1;
                        }
                        if (cCharAt != 'Y') {
                            zVar.F(DateTimeFieldType.yearOfEra(), length4, i3);
                        } else if (cCharAt != 'x') {
                            zVar.L(DateTimeFieldType.weekyear(), length4, i3);
                        } else if (cCharAt != 'y') {
                            zVar.L(DateTimeFieldType.year(), length4, i3);
                        }
                    }
                } else if (cCharAt != 'Z') {
                    if (cCharAt == 'd') {
                        zVar.D(length4);
                    } else if (cCharAt != 'e') {
                        switch (cCharAt) {
                            case 'C':
                                zVar.L(DateTimeFieldType.centuryOfEra(), length4, length4);
                                continue;
                            case 'D':
                                zVar.F(DateTimeFieldType.dayOfYear(), length4, 3);
                                continue;
                            case 'E':
                                if (length4 >= 4) {
                                    zVar.M(DateTimeFieldType.dayOfWeek());
                                    continue;
                                } else {
                                    DateTimeFieldType dateTimeFieldTypeDayOfWeek = DateTimeFieldType.dayOfWeek();
                                    if (dateTimeFieldTypeDayOfWeek == null) {
                                        throw new IllegalArgumentException("Field type must not be null");
                                    }
                                    zVar.B(new k(dateTimeFieldTypeDayOfWeek, true));
                                }
                                break;
                            default:
                                switch (cCharAt) {
                                    case 'w':
                                        zVar.F(DateTimeFieldType.weekOfWeekyear(), length4, 2);
                                        break;
                                    case 'x':
                                    case 'y':
                                        if (length4 != 2) {
                                            i3 = 9;
                                            if (i11 + 1 < length3) {
                                                iArr[0] = iArr[0] + 1;
                                                strC = c(str, iArr);
                                                length = strC.length();
                                                if (length > 0) {
                                                    switch (strC.charAt(0)) {
                                                        case 'M':
                                                            if (length <= 2) {
                                                            }
                                                        case 'C':
                                                        case 'D':
                                                        case 'F':
                                                        case 'H':
                                                        case 'K':
                                                        case 'S':
                                                        case 'W':
                                                        case Opcodes.DUP /* 89 */:
                                                        case 'c':
                                                        case 'd':
                                                        case 'e':
                                                        case 'h':
                                                        case GifError.ERR_WRONG_RECORD /* 107 */:
                                                        case GifError.ERR_D_NOT_ENOUGH_MEM /* 109 */:
                                                        case 's':
                                                        case 'w':
                                                        case 'x':
                                                        case 'y':
                                                            i3 = length4;
                                                            break;
                                                    }
                                                }
                                                iArr[0] = iArr[0] - 1;
                                            }
                                            if (cCharAt != 'Y') {
                                                zVar.F(DateTimeFieldType.yearOfEra(), length4, i3);
                                            } else if (cCharAt != 'x') {
                                                zVar.L(DateTimeFieldType.weekyear(), length4, i3);
                                            } else if (cCharAt != 'y') {
                                                zVar.L(DateTimeFieldType.year(), length4, i3);
                                            }
                                        } else {
                                            if (i11 + 1 < length3) {
                                                iArr[0] = iArr[0] + 1;
                                                strC2 = c(str, iArr);
                                                length2 = strC2.length();
                                                if (length2 > 0) {
                                                    switch (strC2.charAt(0)) {
                                                        case 'M':
                                                            if (length2 <= 2) {
                                                                z11 = false;
                                                                break;
                                                            }
                                                        case 'C':
                                                        case 'D':
                                                        case 'F':
                                                        case 'H':
                                                        case 'K':
                                                        case 'S':
                                                        case 'W':
                                                        case Opcodes.DUP /* 89 */:
                                                        case 'c':
                                                        case 'd':
                                                        case 'e':
                                                        case 'h':
                                                        case GifError.ERR_WRONG_RECORD /* 107 */:
                                                        case GifError.ERR_D_NOT_ENOUGH_MEM /* 109 */:
                                                        case 's':
                                                        case 'w':
                                                        case 'x':
                                                        case 'y':
                                                            z11 = true;
                                                            break;
                                                        default:
                                                            z11 = false;
                                                            break;
                                                    }
                                                } else {
                                                    z11 = false;
                                                }
                                                z10 = !z11;
                                                iArr[0] = iArr[0] - 1;
                                            } else {
                                                z10 = true;
                                            }
                                            if (cCharAt == 'x') {
                                                zVar.B(new n(DateTimeFieldType.weekyear(), new DateTime().getWeekyear() - 30, z10));
                                            } else {
                                                zVar.B(new n(DateTimeFieldType.year(), new DateTime().getYear() - 30, z10));
                                            }
                                        }
                                        break;
                                    case LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL /* 122 */:
                                        if (length4 < 4) {
                                            l lVar = new l(1);
                                            zVar.C(lVar, lVar);
                                        } else {
                                            zVar.C(new l(0), null);
                                            continue;
                                        }
                                        break;
                                    default:
                                        throw new IllegalArgumentException("Illegal pattern component: ".concat(strC3));
                                }
                                break;
                        }
                    } else {
                        zVar.E(length4);
                    }
                } else if (length4 == 1) {
                    zVar.B(new m(null, "Z", false, 2));
                } else if (length4 == 2) {
                    zVar.B(new m(null, "Z", true, 2));
                } else {
                    DateTimeFormatterBuilder$TimeZoneId dateTimeFormatterBuilder$TimeZoneId = DateTimeFormatterBuilder$TimeZoneId.INSTANCE;
                    zVar.C(dateTimeFormatterBuilder$TimeZoneId, dateTimeFormatterBuilder$TimeZoneId);
                }
            } else if (length4 < 3) {
                zVar.F(DateTimeFieldType.monthOfYear(), length4, 2);
            } else if (length4 >= 4) {
                zVar.M(DateTimeFieldType.monthOfYear());
            } else {
                DateTimeFieldType dateTimeFieldTypeMonthOfYear = DateTimeFieldType.monthOfYear();
                if (dateTimeFieldTypeMonthOfYear == null) {
                    throw new IllegalArgumentException("Field type must not be null");
                }
                zVar.B(new k(dateTimeFieldTypeMonthOfYear, true));
            }
            i10 = i11 + 1;
        }
    }

    public static String c(String str, int[] iArr) {
        StringBuilder sb2 = new StringBuilder();
        int i3 = iArr[0];
        int length = str.length();
        char cCharAt = str.charAt(i3);
        if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
            sb2.append('\'');
            boolean z10 = false;
            while (i3 < length) {
                char cCharAt2 = str.charAt(i3);
                if (cCharAt2 != '\'') {
                    if (!z10 && ((cCharAt2 >= 'A' && cCharAt2 <= 'Z') || (cCharAt2 >= 'a' && cCharAt2 <= 'z'))) {
                        i3--;
                        break;
                    }
                    sb2.append(cCharAt2);
                } else {
                    int i10 = i3 + 1;
                    if (i10 >= length || str.charAt(i10) != '\'') {
                        z10 = !z10;
                    } else {
                        sb2.append(cCharAt2);
                        i3 = i10;
                    }
                }
                i3++;
            }
        } else {
            sb2.append(cCharAt);
            while (true) {
                int i11 = i3 + 1;
                if (i11 >= length || str.charAt(i11) != cCharAt) {
                    break;
                }
                sb2.append(cCharAt);
                i3 = i11;
            }
        }
        iArr[0] = i3;
        return sb2.toString();
    }
}
