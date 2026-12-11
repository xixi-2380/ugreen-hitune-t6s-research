package org.joda.time.format;

import org.apache.commons.codec.language.Soundex;
import org.joda.time.DurationFieldType;
import org.joda.time.MutablePeriod;
import org.joda.time.PeriodType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class z implements F, E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36897b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z[] f36899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B f36900f;

    public z(int i3, z[] zVarArr) {
        this.f36896a = 1;
        this.f36897b = 2;
        this.c = 10;
        this.f36898d = i3;
        this.f36899e = zVarArr;
        this.f36900f = null;
    }

    public static boolean f(PeriodType periodType, int i3) {
        switch (i3) {
            case 0:
                return periodType.isSupported(DurationFieldType.years());
            case 1:
                return periodType.isSupported(DurationFieldType.months());
            case 2:
                return periodType.isSupported(DurationFieldType.weeks());
            case 3:
                return periodType.isSupported(DurationFieldType.days());
            case 4:
                return periodType.isSupported(DurationFieldType.hours());
            case 5:
                return periodType.isSupported(DurationFieldType.minutes());
            case 6:
                return periodType.isSupported(DurationFieldType.seconds());
            case 7:
                return periodType.isSupported(DurationFieldType.millis());
            case 8:
            case 9:
                return periodType.isSupported(DurationFieldType.seconds()) || periodType.isSupported(DurationFieldType.millis());
            default:
                return false;
        }
    }

    public static int g(String str, int i3, int i10) {
        if (i10 >= 10) {
            return Integer.parseInt(str.substring(i3, i10 + i3));
        }
        boolean z10 = false;
        if (i10 > 0) {
            int i11 = i3 + 1;
            char cCharAt = str.charAt(i3);
            int i12 = i10 - 1;
            if (cCharAt == '-') {
                i12 = i10 - 2;
                if (i12 >= 0) {
                    cCharAt = str.charAt(i11);
                    z10 = true;
                    i11 = i3 + 2;
                }
            }
            int i13 = cCharAt - '0';
            while (true) {
                int i14 = i12 - 1;
                if (i12 <= 0) {
                    break;
                }
                int iCharAt = (str.charAt(i11) + ((i13 << 3) + (i13 << 1))) - 48;
                i12 = i14;
                i11++;
                i13 = iCharAt;
            }
            return z10 ? -i13 : i13;
        }
        return 0;
    }

    public static void h(MutablePeriod mutablePeriod, int i3, int i10) {
        switch (i3) {
            case 0:
                mutablePeriod.setYears(i10);
                break;
            case 1:
                mutablePeriod.setMonths(i10);
                break;
            case 2:
                mutablePeriod.setWeeks(i10);
                break;
            case 3:
                mutablePeriod.setDays(i10);
                break;
            case 4:
                mutablePeriod.setHours(i10);
                break;
            case 5:
                mutablePeriod.setMinutes(i10);
                break;
            case 6:
                mutablePeriod.setSeconds(i10);
                break;
            case 7:
                mutablePeriod.setMillis(i10);
                break;
        }
    }

    @Override // org.joda.time.format.F
    public final void a(StringBuffer stringBuffer, ye.f fVar) {
        long jE = e(fVar);
        if (jE == Long.MAX_VALUE) {
            return;
        }
        int i3 = (int) jE;
        int i10 = this.f36898d;
        if (i10 >= 8) {
            i3 = (int) (jE / 1000);
        }
        int length = stringBuffer.length();
        int i11 = this.f36896a;
        if (i11 <= 1) {
            u.b(stringBuffer, i3);
        } else {
            u.a(stringBuffer, i3, i11);
        }
        if (i10 >= 8) {
            int iAbs = (int) (Math.abs(jE) % 1000);
            if (i10 == 8 || iAbs > 0) {
                if (jE < 0 && jE > -1000) {
                    stringBuffer.insert(length, Soundex.SILENT_MARKER);
                }
                stringBuffer.append('.');
                u.a(stringBuffer, iAbs, 3);
            }
        }
        B b10 = this.f36900f;
        if (b10 != null) {
            b10.n(stringBuffer, i3);
        }
    }

    @Override // org.joda.time.format.F
    public final int b(ye.f fVar) {
        long jE = e(fVar);
        if (jE == Long.MAX_VALUE) {
            return 0;
        }
        int iMax = Math.max(u.c(jE), this.f36896a);
        int i3 = this.f36898d;
        if (i3 >= 8) {
            int iMax2 = Math.max(iMax, jE < 0 ? 5 : 4);
            iMax = (i3 == 9 && Math.abs(jE) % 1000 == 0) ? iMax2 - 3 : iMax2 + 1;
            jE /= 1000;
        }
        int i10 = (int) jE;
        B b10 = this.f36900f;
        return b10 != null ? b10.f(i10) + iMax : iMax;
    }

    @Override // org.joda.time.format.F
    public final int c(ye.f fVar, int i3) {
        if (i3 <= 0) {
            return 0;
        }
        return (this.f36897b == 4 || e(fVar) != Long.MAX_VALUE) ? 1 : 0;
    }

    @Override // org.joda.time.format.E
    public final int d(MutablePeriod mutablePeriod, String str, int i3) {
        int iO;
        int i10;
        int iG;
        char cCharAt;
        int i11 = i3;
        boolean z10 = this.f36897b == 4;
        if (i11 < str.length()) {
            B b10 = this.f36900f;
            int i12 = -1;
            if (b10 == null || z10) {
                iO = -1;
            } else {
                iO = b10.o(i11, str);
                if (iO < 0) {
                    return !z10 ? ~iO : iO;
                }
                z10 = true;
            }
            int i13 = this.f36898d;
            if (z10 || f(mutablePeriod.getPeriodType(), i13)) {
                int i14 = this.c;
                int iMin = iO > 0 ? Math.min(i14, iO - i11) : Math.min(i14, str.length() - i11);
                int i15 = 0;
                boolean z11 = false;
                while (true) {
                    if (i15 >= iMin) {
                        i10 = 1;
                        break;
                    }
                    int i16 = i11 + i15;
                    i10 = 1;
                    char cCharAt2 = str.charAt(i16);
                    if (i15 == 0 && (cCharAt2 == '-' || cCharAt2 == '+')) {
                        boolean z12 = cCharAt2 == '-';
                        int i17 = i15 + 1;
                        if (i17 >= iMin || (cCharAt = str.charAt(i16 + 1)) < '0' || cCharAt > '9') {
                            break;
                        }
                        if (z12) {
                            i15 = i17;
                        } else {
                            i11++;
                        }
                        iMin = Math.min(iMin + 1, str.length() - i11);
                    } else {
                        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                            z11 = true;
                        } else {
                            if ((cCharAt2 != '.' && cCharAt2 != ',') || ((i13 != 8 && i13 != 9) || i12 >= 0)) {
                                break;
                            }
                            iMin = Math.min(iMin + 1, str.length() - i11);
                            i12 = i16 + 1;
                        }
                        i15++;
                    }
                }
                if (!z11) {
                    return ~i11;
                }
                if (iO >= 0 && i11 + i15 != iO) {
                    return i11;
                }
                if (i13 != 8 && i13 != 9) {
                    h(mutablePeriod, i13, g(str, i11, i15));
                } else if (i12 < 0) {
                    h(mutablePeriod, 6, g(str, i11, i15));
                    h(mutablePeriod, 7, 0);
                } else {
                    int iG2 = g(str, i11, (i12 - i11) - 1);
                    h(mutablePeriod, 6, iG2);
                    int i18 = (i11 + i15) - i12;
                    if (i18 <= 0) {
                        iG = 0;
                    } else {
                        if (i18 >= 3) {
                            iG = g(str, i12, 3);
                        } else {
                            int iG3 = g(str, i12, i18);
                            iG = i18 == i10 ? iG3 * 100 : iG3 * 10;
                        }
                        if (iG2 < 0) {
                            iG = -iG;
                        }
                    }
                    h(mutablePeriod, 7, iG);
                }
                int i19 = i11 + i15;
                return (i19 < 0 || b10 == null) ? i19 : b10.k(i19, str);
            }
        } else if (z10) {
            return ~i11;
        }
        return i11;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0082  */
    /* JADX WARN: Code duplicated, block: B:27:0x008a  */
    /* JADX WARN: Code duplicated, block: B:29:0x008d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0091  */
    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    /* JADX WARN: Code duplicated, block: B:37:0x009e A[LOOP:0: B:33:0x0095->B:37:0x009e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c3 A[LOOP:2: B:49:0x00ba->B:53:0x00c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:64:0x00e0 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00b3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public final long e(ye.f fVar) {
        int i3;
        long j;
        int i10;
        z[] zVarArr;
        int size;
        int iMin;
        int size2;
        int i11;
        int i12 = this.f36897b;
        PeriodType periodType = i12 == 4 ? null : fVar.getPeriodType();
        int i13 = this.f36898d;
        if (periodType != null && !f(periodType, i13)) {
            return Long.MAX_VALUE;
        }
        switch (i13) {
            case 0:
                i3 = fVar.get(DurationFieldType.years());
                j = i3;
                if (j == 0) {
                    i10 = 0;
                    zVarArr = this.f36899e;
                    if (i12 == 1) {
                        size = fVar.size();
                        while (i10 < size) {
                            if (fVar.getValue(i10) != 0) {
                                return Long.MAX_VALUE;
                            }
                            i10++;
                        }
                        if (zVarArr[i13] != this) {
                            return Long.MAX_VALUE;
                        }
                        iMin = Math.min(i13, 8);
                        while (true) {
                            iMin--;
                            if (iMin < 0 && iMin <= 9) {
                                if (f(periodType, iMin) && zVarArr[iMin] != null) {
                                    return Long.MAX_VALUE;
                                }
                            }
                        }
                    } else if (i12 == 2) {
                        size2 = fVar.size();
                        while (i10 < size2) {
                            if (fVar.getValue(i10) != 0) {
                                return Long.MAX_VALUE;
                            }
                            i10++;
                        }
                        if (zVarArr[i13] != this) {
                            return Long.MAX_VALUE;
                        }
                        for (i11 = i13 + 1; i11 <= 9; i11++) {
                            if (!f(periodType, i11) && zVarArr[i11] != null) {
                                return Long.MAX_VALUE;
                            }
                        }
                    } else if (i12 == 5) {
                        return Long.MAX_VALUE;
                    }
                }
                return j;
            case 1:
                i3 = fVar.get(DurationFieldType.months());
                j = i3;
                if (j == 0) {
                    i10 = 0;
                    zVarArr = this.f36899e;
                    if (i12 == 1) {
                        size = fVar.size();
                        while (i10 < size) {
                            if (fVar.getValue(i10) != 0) {
                                return Long.MAX_VALUE;
                            }
                            i10++;
                        }
                        if (zVarArr[i13] != this) {
                            return Long.MAX_VALUE;
                        }
                        iMin = Math.min(i13, 8);
                        while (true) {
                            iMin--;
                            if (iMin < 0) {
                            }
                        }
                    } else if (i12 == 2) {
                        size2 = fVar.size();
                        while (i10 < size2) {
                            if (fVar.getValue(i10) != 0) {
                                return Long.MAX_VALUE;
                            }
                            i10++;
                        }
                        if (zVarArr[i13] != this) {
                            return Long.MAX_VALUE;
                        }
                        while (i11 <= 9) {
                            if (!f(periodType, i11)) {
                            }
                        }
                    } else if (i12 == 5) {
                        return Long.MAX_VALUE;
                    }
                }
                return j;
            case 2:
                i3 = fVar.get(DurationFieldType.weeks());
                j = i3;
                if (j == 0) {
                    i10 = 0;
                    zVarArr = this.f36899e;
                    if (i12 == 1) {
                        size = fVar.size();
                        while (i10 < size) {
                            if (fVar.getValue(i10) != 0) {
                                return Long.MAX_VALUE;
                            }
                            i10++;
                        }
                        if (zVarArr[i13] != this) {
                            return Long.MAX_VALUE;
                        }
                        iMin = Math.min(i13, 8);
                        while (true) {
                            iMin--;
                            if (iMin < 0) {
                            }
                        }
                    } else if (i12 == 2) {
                        size2 = fVar.size();
                        while (i10 < size2) {
                            if (fVar.getValue(i10) != 0) {
                                return Long.MAX_VALUE;
                            }
                            i10++;
                        }
                        if (zVarArr[i13] != this) {
                            return Long.MAX_VALUE;
                        }
                        while (i11 <= 9) {
                            if (!f(periodType, i11)) {
                            }
                        }
                    } else if (i12 == 5) {
                        return Long.MAX_VALUE;
                    }
                }
                return j;
            case 3:
                i3 = fVar.get(DurationFieldType.days());
                j = i3;
                if (j == 0) {
                    i10 = 0;
                    zVarArr = this.f36899e;
                    if (i12 == 1) {
                        size = fVar.size();
                        while (i10 < size) {
                            if (fVar.getValue(i10) != 0) {
                                return Long.MAX_VALUE;
                            }
                            i10++;
                        }
                        if (zVarArr[i13] != this) {
                            return Long.MAX_VALUE;
                        }
                        iMin = Math.min(i13, 8);
                        while (true) {
                            iMin--;
                            if (iMin < 0) {
                            }
                        }
                    } else if (i12 == 2) {
                        size2 = fVar.size();
                        while (i10 < size2) {
                            if (fVar.getValue(i10) != 0) {
                                return Long.MAX_VALUE;
                            }
                            i10++;
                        }
                        if (zVarArr[i13] != this) {
                            return Long.MAX_VALUE;
                        }
                        while (i11 <= 9) {
                            if (!f(periodType, i11)) {
                            }
                        }
                    } else if (i12 == 5) {
                        return Long.MAX_VALUE;
                    }
                }
                return j;
            case 4:
                i3 = fVar.get(DurationFieldType.hours());
                j = i3;
                if (j == 0) {
                    i10 = 0;
                    zVarArr = this.f36899e;
                    if (i12 == 1) {
                        size = fVar.size();
                        while (i10 < size) {
                            if (fVar.getValue(i10) != 0) {
                                return Long.MAX_VALUE;
                            }
                            i10++;
                        }
                        if (zVarArr[i13] != this) {
                            return Long.MAX_VALUE;
                        }
                        iMin = Math.min(i13, 8);
                        while (true) {
                            iMin--;
                            if (iMin < 0) {
                            }
                        }
                    } else if (i12 == 2) {
                        size2 = fVar.size();
                        while (i10 < size2) {
                            if (fVar.getValue(i10) != 0) {
                                return Long.MAX_VALUE;
                            }
                            i10++;
                        }
                        if (zVarArr[i13] != this) {
                            return Long.MAX_VALUE;
                        }
                        while (i11 <= 9) {
                            if (!f(periodType, i11)) {
                            }
                        }
                    } else if (i12 == 5) {
                        return Long.MAX_VALUE;
                    }
                }
                return j;
            case 5:
                i3 = fVar.get(DurationFieldType.minutes());
                j = i3;
                if (j == 0) {
                    i10 = 0;
                    zVarArr = this.f36899e;
                    if (i12 == 1) {
                        size = fVar.size();
                        while (i10 < size) {
                            if (fVar.getValue(i10) != 0) {
                                return Long.MAX_VALUE;
                            }
                            i10++;
                        }
                        if (zVarArr[i13] != this) {
                            return Long.MAX_VALUE;
                        }
                        iMin = Math.min(i13, 8);
                        while (true) {
                            iMin--;
                            if (iMin < 0) {
                            }
                        }
                    } else if (i12 == 2) {
                        size2 = fVar.size();
                        while (i10 < size2) {
                            if (fVar.getValue(i10) != 0) {
                                return Long.MAX_VALUE;
                            }
                            i10++;
                        }
                        if (zVarArr[i13] != this) {
                            return Long.MAX_VALUE;
                        }
                        while (i11 <= 9) {
                            if (!f(periodType, i11)) {
                            }
                        }
                    } else if (i12 == 5) {
                        return Long.MAX_VALUE;
                    }
                }
                return j;
            case 6:
                i3 = fVar.get(DurationFieldType.seconds());
                j = i3;
                if (j == 0) {
                    i10 = 0;
                    zVarArr = this.f36899e;
                    if (i12 == 1) {
                        size = fVar.size();
                        while (i10 < size) {
                            if (fVar.getValue(i10) != 0) {
                                return Long.MAX_VALUE;
                            }
                            i10++;
                        }
                        if (zVarArr[i13] != this) {
                            return Long.MAX_VALUE;
                        }
                        iMin = Math.min(i13, 8);
                        while (true) {
                            iMin--;
                            if (iMin < 0) {
                            }
                        }
                    } else if (i12 == 2) {
                        size2 = fVar.size();
                        while (i10 < size2) {
                            if (fVar.getValue(i10) != 0) {
                                return Long.MAX_VALUE;
                            }
                            i10++;
                        }
                        if (zVarArr[i13] != this) {
                            return Long.MAX_VALUE;
                        }
                        while (i11 <= 9) {
                            if (!f(periodType, i11)) {
                            }
                        }
                    } else if (i12 == 5) {
                        return Long.MAX_VALUE;
                    }
                }
                return j;
            case 7:
                i3 = fVar.get(DurationFieldType.millis());
                j = i3;
                if (j == 0) {
                    i10 = 0;
                    zVarArr = this.f36899e;
                    if (i12 == 1) {
                        size = fVar.size();
                        while (i10 < size) {
                            if (fVar.getValue(i10) != 0) {
                                return Long.MAX_VALUE;
                            }
                            i10++;
                        }
                        if (zVarArr[i13] != this) {
                            return Long.MAX_VALUE;
                        }
                        iMin = Math.min(i13, 8);
                        while (true) {
                            iMin--;
                            if (iMin < 0) {
                            }
                        }
                    } else if (i12 == 2) {
                        size2 = fVar.size();
                        while (i10 < size2) {
                            if (fVar.getValue(i10) != 0) {
                                return Long.MAX_VALUE;
                            }
                            i10++;
                        }
                        if (zVarArr[i13] != this) {
                            return Long.MAX_VALUE;
                        }
                        while (i11 <= 9) {
                            if (!f(periodType, i11)) {
                            }
                        }
                    } else if (i12 == 5) {
                        return Long.MAX_VALUE;
                    }
                }
                return j;
            case 8:
            case 9:
                j = (((long) fVar.get(DurationFieldType.seconds())) * 1000) + ((long) fVar.get(DurationFieldType.millis()));
                if (j == 0) {
                    i10 = 0;
                    zVarArr = this.f36899e;
                    if (i12 == 1) {
                        size = fVar.size();
                        while (i10 < size) {
                            if (fVar.getValue(i10) != 0) {
                                return Long.MAX_VALUE;
                            }
                            i10++;
                        }
                        if (zVarArr[i13] != this) {
                            return Long.MAX_VALUE;
                        }
                        iMin = Math.min(i13, 8);
                        while (true) {
                            iMin--;
                            if (iMin < 0) {
                            }
                        }
                    } else if (i12 == 2) {
                        size2 = fVar.size();
                        while (i10 < size2) {
                            if (fVar.getValue(i10) != 0) {
                                return Long.MAX_VALUE;
                            }
                            i10++;
                        }
                        if (zVarArr[i13] != this) {
                            return Long.MAX_VALUE;
                        }
                        while (i11 <= 9) {
                            if (!f(periodType, i11)) {
                            }
                        }
                    } else if (i12 == 5) {
                        return Long.MAX_VALUE;
                    }
                }
                return j;
            default:
                return Long.MAX_VALUE;
        }
    }

    public z(z zVar, D d10) {
        this.f36896a = zVar.f36896a;
        this.f36897b = zVar.f36897b;
        this.c = zVar.c;
        this.f36898d = zVar.f36898d;
        this.f36899e = zVar.f36899e;
        B b10 = zVar.f36900f;
        this.f36900f = b10 != null ? new kotlin.reflect.jvm.internal.impl.load.java.z(11, b10, d10) : d10;
    }
}
