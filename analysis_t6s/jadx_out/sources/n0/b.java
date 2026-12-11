package n0;

import C4.C0171f;
import android.text.SpannableStringBuilder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f36095b;
    public static final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f36096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f36097e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f36098a;

    static {
        C0171f c0171f = f.c;
        f36095b = Character.toString((char) 8206);
        c = Character.toString((char) 8207);
        f36096d = new b(false);
        f36097e = new b(true);
    }

    public b(boolean z10) {
        C0171f c0171f = f.f36103a;
        this.f36098a = z10;
    }

    public static int a(CharSequence charSequence) {
        byte directionality;
        a aVar = new a(charSequence);
        aVar.c = 0;
        int i3 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = aVar.c;
            if (i12 < aVar.f36093b && i3 == 0) {
                CharSequence charSequence2 = aVar.f36092a;
                char cCharAt = charSequence2.charAt(i12);
                aVar.f36094d = cCharAt;
                if (Character.isHighSurrogate(cCharAt)) {
                    int iCodePointAt = Character.codePointAt(charSequence2, aVar.c);
                    aVar.c = Character.charCount(iCodePointAt) + aVar.c;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    aVar.c++;
                    char c10 = aVar.f36094d;
                    directionality = c10 < 1792 ? a.f36091e[c10] : Character.getDirectionality(c10);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i11 == 0) {
                            return 1;
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i11++;
                                i10 = -1;
                                continue;
                            case 16:
                            case 17:
                                i11++;
                                i10 = 1;
                                continue;
                            case 18:
                                i11--;
                                i10 = 0;
                                continue;
                        }
                    }
                } else if (i11 == 0) {
                    return -1;
                }
                i3 = i11;
            }
        }
        if (i3 != 0) {
            if (i10 == 0) {
                while (aVar.c > 0) {
                    switch (aVar.a()) {
                        case 14:
                        case 15:
                            if (i3 == i11) {
                                return -1;
                            }
                            i11--;
                            break;
                        case 16:
                        case 17:
                            if (i3 == i11) {
                                return 1;
                            }
                            i11--;
                            break;
                        case 18:
                            i11++;
                            break;
                        default:
                            break;
                    }
                }
            } else {
                return i10;
            }
        }
        return 0;
    }

    public static int b(CharSequence charSequence) {
        a aVar = new a(charSequence);
        aVar.c = aVar.f36093b;
        int i3 = 0;
        while (true) {
            int i10 = i3;
            while (aVar.c > 0) {
                byte bA = aVar.a();
                if (bA == 0) {
                    if (i3 == 0) {
                        return -1;
                    }
                    if (i10 == 0) {
                    }
                } else if (bA == 1 || bA == 2) {
                    if (i3 == 0) {
                        return 1;
                    }
                    if (i10 == 0) {
                    }
                } else if (bA != 9) {
                    switch (bA) {
                        case 14:
                        case 15:
                            if (i10 == i3) {
                                return -1;
                            }
                            i3--;
                            break;
                        case 16:
                        case 17:
                            if (i10 == i3) {
                                return 1;
                            }
                            i3--;
                            break;
                        case 18:
                            i3++;
                            break;
                        default:
                            if (i10 != 0) {
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }
    }

    public final SpannableStringBuilder c(CharSequence charSequence) {
        String str;
        C0171f c0171f = f.c;
        if (charSequence == null) {
            return null;
        }
        boolean zH = c0171f.h(charSequence, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean zH2 = (zH ? f.f36104b : f.f36103a).h(charSequence, charSequence.length());
        String str2 = "";
        String str3 = c;
        String str4 = f36095b;
        boolean z10 = this.f36098a;
        if (z10 || !(zH2 || a(charSequence) == 1)) {
            str = (!z10 || (zH2 && a(charSequence) != -1)) ? "" : str3;
        } else {
            str = str4;
        }
        spannableStringBuilder.append((CharSequence) str);
        if (zH != z10) {
            spannableStringBuilder.append(zH ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean zH3 = (zH ? f.f36104b : f.f36103a).h(charSequence, charSequence.length());
        if (!z10 && (zH3 || b(charSequence) == 1)) {
            str2 = str4;
        } else if (z10 && (!zH3 || b(charSequence) == -1)) {
            str2 = str3;
        }
        spannableStringBuilder.append((CharSequence) str2);
        return spannableStringBuilder;
    }
}
