package org.joda.time.format;

import com.startburst.sdk.common.okhttp.OkHttpUtils;
import java.io.IOException;
import java.util.Locale;
import okhttp3.internal.connection.RealConnection;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.field.MillisDurationField;

/* JADX INFO: renamed from: org.joda.time.format.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2167f implements t, p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DateTimeFieldType f36804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36805b;
    public final int c;

    public C2167f(DateTimeFieldType dateTimeFieldType, int i3, int i10) {
        this.f36804a = dateTimeFieldType;
        i10 = i10 > 18 ? 18 : i10;
        this.f36805b = i3;
        this.c = i10;
    }

    public final void a(StringBuffer stringBuffer, long j, org.joda.time.a aVar) {
        long j2;
        org.joda.time.b field = this.f36804a.getField(aVar);
        int i3 = this.f36805b;
        try {
            long jRemainder = field.remainder(j);
            if (jRemainder == 0) {
                while (true) {
                    i3--;
                    if (i3 < 0) {
                        return;
                    } else {
                        stringBuffer.append('0');
                    }
                }
            } else {
                long unitMillis = field.getDurationField().getUnitMillis();
                int i10 = this.c;
                while (true) {
                    switch (i10) {
                        case 1:
                            j2 = 10;
                            break;
                        case 2:
                            j2 = 100;
                            break;
                        case 3:
                            j2 = 1000;
                            break;
                        case 4:
                            j2 = OkHttpUtils.DEFAULT_MILLISECONDS;
                            break;
                        case 5:
                            j2 = 100000;
                            break;
                        case 6:
                            j2 = 1000000;
                            break;
                        case 7:
                            j2 = 10000000;
                            break;
                        case 8:
                            j2 = 100000000;
                            break;
                        case 9:
                            j2 = 1000000000;
                            break;
                        case 10:
                            j2 = RealConnection.IDLE_CONNECTION_HEALTHY_NS;
                            break;
                        case 11:
                            j2 = 100000000000L;
                            break;
                        case 12:
                            j2 = 1000000000000L;
                            break;
                        case 13:
                            j2 = 10000000000000L;
                            break;
                        case 14:
                            j2 = 100000000000000L;
                            break;
                        case 15:
                            j2 = 1000000000000000L;
                            break;
                        case 16:
                            j2 = 10000000000000000L;
                            break;
                        case 17:
                            j2 = 100000000000000000L;
                            break;
                        case 18:
                            j2 = 1000000000000000000L;
                            break;
                        default:
                            j2 = 1;
                            break;
                    }
                    if ((unitMillis * j2) / j2 == unitMillis) {
                        long[] jArr = {(jRemainder * j2) / unitMillis, i10};
                        long j3 = jArr[0];
                        int i11 = (int) jArr[1];
                        String string = (2147483647L & j3) == j3 ? Integer.toString((int) j3) : Long.toString(j3);
                        int length = string.length();
                        while (length < i11) {
                            stringBuffer.append('0');
                            i3--;
                            i11--;
                        }
                        if (i3 < i11) {
                            while (i3 < i11 && length > 1 && string.charAt(length - 1) == '0') {
                                i11--;
                                length--;
                            }
                            if (length < string.length()) {
                                for (int i12 = 0; i12 < length; i12++) {
                                    stringBuffer.append(string.charAt(i12));
                                }
                                return;
                            }
                        }
                        stringBuffer.append(string);
                        return;
                    }
                    i10--;
                }
            }
        } catch (RuntimeException unused) {
            kotlin.reflect.jvm.internal.impl.load.java.z.N(stringBuffer, i3);
        }
    }

    @Override // org.joda.time.format.p
    public final int estimateParsedLength() {
        return this.c;
    }

    @Override // org.joda.time.format.t
    public final int estimatePrintedLength() {
        return this.c;
    }

    @Override // org.joda.time.format.p
    public final int parseInto(s sVar, String str, int i3) {
        org.joda.time.b field = this.f36804a.getField(sVar.f36828a);
        int iMin = Math.min(this.c, str.length() - i3);
        long unitMillis = field.getDurationField().getUnitMillis() * 10;
        long j = 0;
        int i10 = 0;
        while (i10 < iMin) {
            char cCharAt = str.charAt(i3 + i10);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            i10++;
            unitMillis /= 10;
            j += ((long) (cCharAt - '0')) * unitMillis;
        }
        long j2 = j / 10;
        if (i10 == 0) {
            return ~i3;
        }
        if (j2 > 2147483647L) {
            return ~i3;
        }
        sVar.e(new q(new org.joda.time.field.g(DateTimeFieldType.millisOfSecond(), MillisDurationField.INSTANCE, field.getDurationField()), (int) j2));
        return i3 + i10;
    }

    @Override // org.joda.time.format.t
    public final void printTo(StringBuffer stringBuffer, long j, org.joda.time.a aVar, int i3, DateTimeZone dateTimeZone, Locale locale) {
        try {
            a(stringBuffer, j, aVar);
        } catch (IOException unused) {
        }
    }

    @Override // org.joda.time.format.t
    public final void printTo(StringBuffer stringBuffer, org.joda.time.i iVar, Locale locale) {
        try {
            a(stringBuffer, iVar.getChronology().set(iVar, 0L), iVar.getChronology());
        } catch (IOException unused) {
        }
    }
}
