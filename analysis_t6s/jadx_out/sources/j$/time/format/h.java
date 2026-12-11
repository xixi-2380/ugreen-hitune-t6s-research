package j$.time.format;

import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f33287b;

    public /* synthetic */ h(Object obj, int i3) {
        this.f33286a = i3;
        this.f33287b = obj;
    }

    @Override // j$.time.format.e
    public final boolean r(w wVar, StringBuilder sb2) {
        switch (this.f33286a) {
            case 0:
                Long lA = wVar.a(j$.time.temporal.a.OFFSET_SECONDS);
                if (lA == null) {
                    return false;
                }
                sb2.append("GMT");
                int intExact = Math.toIntExact(lA.longValue());
                if (intExact != 0) {
                    int iAbs = Math.abs((intExact / 3600) % 100);
                    int iAbs2 = Math.abs((intExact / 60) % 60);
                    int iAbs3 = Math.abs(intExact % 60);
                    sb2.append(intExact < 0 ? "-" : MqttTopic.SINGLE_LEVEL_WILDCARD);
                    if (((TextStyle) this.f33287b) == TextStyle.FULL) {
                        a(sb2, iAbs);
                        sb2.append(':');
                        a(sb2, iAbs2);
                        if (iAbs3 != 0) {
                            sb2.append(':');
                            a(sb2, iAbs3);
                        }
                    } else {
                        if (iAbs >= 10) {
                            sb2.append((char) ((iAbs / 10) + 48));
                        }
                        sb2.append((char) ((iAbs % 10) + 48));
                        if (iAbs2 != 0 || iAbs3 != 0) {
                            sb2.append(':');
                            a(sb2, iAbs2);
                            if (iAbs3 != 0) {
                                sb2.append(':');
                                a(sb2, iAbs3);
                            }
                        }
                    }
                }
                return true;
            default:
                sb2.append((String) this.f33287b);
                return true;
        }
    }

    @Override // j$.time.format.e
    public final int z(u uVar, CharSequence charSequence, int i3) {
        int i10;
        int iB;
        int i11;
        int i12;
        int i13;
        int i14;
        switch (this.f33286a) {
            case 0:
                int length = charSequence.length();
                if (uVar.g(charSequence, i3, "GMT", 0, 3)) {
                    int i15 = i3 + 3;
                    if (i15 == length) {
                        return uVar.f(j$.time.temporal.a.OFFSET_SECONDS, 0L, i3, i15);
                    }
                    char cCharAt = charSequence.charAt(i15);
                    if (cCharAt == '+') {
                        i10 = 1;
                    } else {
                        if (cCharAt != '-') {
                            return uVar.f(j$.time.temporal.a.OFFSET_SECONDS, 0L, i3, i15);
                        }
                        i10 = -1;
                    }
                    int i16 = i3 + 4;
                    int i17 = 0;
                    if (((TextStyle) this.f33287b) == TextStyle.FULL) {
                        int i18 = i3 + 5;
                        int iB2 = b(charSequence, i16);
                        int i19 = i3 + 6;
                        int iB3 = b(charSequence, i18);
                        if (iB2 >= 0 && iB3 >= 0) {
                            int i20 = i3 + 7;
                            if (charSequence.charAt(i19) == ':') {
                                iB = (iB2 * 10) + iB3;
                                int iB4 = b(charSequence, i20);
                                i14 = i3 + 9;
                                int iB5 = b(charSequence, i3 + 8);
                                if (iB4 >= 0 && iB5 >= 0) {
                                    i13 = (iB4 * 10) + iB5;
                                    int i21 = i3 + 11;
                                    if (i21 < length && charSequence.charAt(i14) == ':') {
                                        int iB6 = b(charSequence, i3 + 10);
                                        int iB7 = b(charSequence, i21);
                                        if (iB6 >= 0 && iB7 >= 0) {
                                            i17 = (iB6 * 10) + iB7;
                                            i14 = i3 + 12;
                                        }
                                    }
                                    i11 = i17;
                                    i12 = i14;
                                }
                            }
                        }
                    } else {
                        int i22 = i3 + 5;
                        iB = b(charSequence, i16);
                        if (iB >= 0) {
                            if (i22 < length) {
                                int iB8 = b(charSequence, i22);
                                if (iB8 >= 0) {
                                    iB = (iB * 10) + iB8;
                                    i22 = i3 + 6;
                                }
                                int i23 = i22 + 2;
                                if (i23 < length && charSequence.charAt(i22) == ':' && i23 < length && charSequence.charAt(i22) == ':') {
                                    int iB9 = b(charSequence, i22 + 1);
                                    int iB10 = b(charSequence, i23);
                                    if (iB9 >= 0 && iB10 >= 0) {
                                        i13 = (iB9 * 10) + iB10;
                                        int i24 = i22 + 3;
                                        int i25 = i22 + 5;
                                        if (i25 < length && charSequence.charAt(i24) == ':') {
                                            int iB11 = b(charSequence, i22 + 4);
                                            int iB12 = b(charSequence, i25);
                                            if (iB11 >= 0 && iB12 >= 0) {
                                                i17 = (iB11 * 10) + iB12;
                                                i14 = i22 + 6;
                                                i11 = i17;
                                                i12 = i14;
                                            }
                                        }
                                        i12 = i24;
                                        i11 = 0;
                                    }
                                    return uVar.f(j$.time.temporal.a.OFFSET_SECONDS, ((((long) i17) * 60) + (((long) iB) * 3600) + ((long) i11)) * ((long) i10), i3, i12);
                                }
                            }
                            i11 = 0;
                            i12 = i22;
                            return uVar.f(j$.time.temporal.a.OFFSET_SECONDS, ((((long) i17) * 60) + (((long) iB) * 3600) + ((long) i11)) * ((long) i10), i3, i12);
                        }
                    }
                    i17 = i13;
                    return uVar.f(j$.time.temporal.a.OFFSET_SECONDS, ((((long) i17) * 60) + (((long) iB) * 3600) + ((long) i11)) * ((long) i10), i3, i12);
                }
                return ~i3;
            default:
                String str = (String) this.f33287b;
                if (i3 > charSequence.length() || i3 < 0) {
                    throw new IndexOutOfBoundsException();
                }
                return !uVar.g(charSequence, i3, str, 0, str.length()) ? ~i3 : str.length() + i3;
        }
    }

    public final String toString() {
        switch (this.f33286a) {
            case 0:
                return "LocalizedOffset(" + ((TextStyle) this.f33287b) + ")";
            default:
                return "'" + ((String) this.f33287b).replace("'", "''") + "'";
        }
    }

    public static void a(StringBuilder sb2, int i3) {
        sb2.append((char) ((i3 / 10) + 48));
        sb2.append((char) ((i3 % 10) + 48));
    }

    public static int b(CharSequence charSequence, int i3) {
        char cCharAt = charSequence.charAt(i3);
        if (cCharAt < '0' || cCharAt > '9') {
            return -1;
        }
        return cCharAt - '0';
    }
}
