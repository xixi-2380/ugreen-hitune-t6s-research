package v4;

import C4.w;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Log;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import p182o4.b;
import p182o4.c;
import p182o4.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Pattern f37933o = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Pattern f37934p = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final StringBuilder f37935m = new StringBuilder();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f37936n = new ArrayList();

    public static long h(Matcher matcher, int i3) {
        String strGroup = matcher.group(i3 + 1);
        long j = strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L;
        String strGroup2 = matcher.group(i3 + 2);
        strGroup2.getClass();
        long j2 = (Long.parseLong(strGroup2) * 60000) + j;
        String strGroup3 = matcher.group(i3 + 3);
        strGroup3.getClass();
        long j3 = (Long.parseLong(strGroup3) * 1000) + j2;
        String strGroup4 = matcher.group(i3 + 4);
        if (strGroup4 != null) {
            j3 += Long.parseLong(strGroup4);
        }
        return j3 * 1000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:62:0x0159  */
    /* JADX WARN: Code duplicated, block: B:66:0x0166  */
    /* JADX WARN: Code duplicated, block: B:67:0x0168  */
    /* JADX WARN: Code duplicated, block: B:79:0x0185  */
    /* JADX WARN: Code duplicated, block: B:91:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ac  */
    @Override // p182o4.c
    public final e f(int i3, byte[] bArr, boolean z10) {
        String str;
        int i10;
        int i11;
        int i12;
        int i13;
        float f10;
        float f11;
        b bVar;
        this = this;
        ArrayList arrayList = new ArrayList();
        long[] jArrCopyOf = new long[32];
        w wVar = new w(bArr, i3);
        int i14 = 0;
        int i15 = 0;
        while (true) {
            String strG = wVar.g();
            if (strG != null) {
                if (strG.length() != 0) {
                    try {
                        Integer.parseInt(strG);
                        String strG2 = wVar.g();
                        if (strG2 == null) {
                            Log.w("SubripDecoder", "Unexpected end");
                        } else {
                            Matcher matcher = f37933o.matcher(strG2);
                            if (matcher.matches()) {
                                long jH = h(matcher, 1);
                                if (i15 == jArrCopyOf.length) {
                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i15 * 2);
                                }
                                int i16 = i15 + 1;
                                jArrCopyOf[i15] = jH;
                                long jH2 = h(matcher, 6);
                                if (i16 == jArrCopyOf.length) {
                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i16 * 2);
                                }
                                i15 += 2;
                                jArrCopyOf[i16] = jH2;
                                StringBuilder sb2 = this.f37935m;
                                sb2.setLength(i14);
                                ArrayList arrayList2 = this.f37936n;
                                arrayList2.clear();
                                String strG3 = wVar.g();
                                while (!TextUtils.isEmpty(strG3)) {
                                    if (sb2.length() > 0) {
                                        sb2.append("<br>");
                                    }
                                    String strTrim = strG3.trim();
                                    StringBuilder sb3 = new StringBuilder(strTrim);
                                    Matcher matcher2 = f37934p.matcher(strTrim);
                                    int i17 = i14;
                                    while (matcher2.find()) {
                                        String strGroup = matcher2.group();
                                        arrayList2.add(strGroup);
                                        int iStart = matcher2.start() - i17;
                                        int length = strGroup.length();
                                        sb3.replace(iStart, iStart + length, "");
                                        i17 += length;
                                    }
                                    sb2.append(sb3.toString());
                                    strG3 = wVar.g();
                                    i14 = 0;
                                }
                                Spanned spannedFromHtml = Html.fromHtml(sb2.toString());
                                int i18 = 0;
                                while (true) {
                                    if (i18 < arrayList2.size()) {
                                        str = (String) arrayList2.get(i18);
                                        if (!str.matches("\\{\\\\an[1-9]\\}")) {
                                            i18++;
                                        }
                                    } else {
                                        str = null;
                                    }
                                }
                                if (str == null) {
                                    bVar = new b(spannedFromHtml, null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, CropImageView.DEFAULT_ASPECT_RATIO);
                                } else {
                                    switch (str.hashCode()) {
                                        case -685620710:
                                            if (!str.equals("{\\an1}")) {
                                                i10 = 1;
                                            } else {
                                                i10 = 0;
                                            }
                                            break;
                                        case -685620679:
                                            str.equals("{\\an2}");
                                            i10 = 1;
                                            break;
                                        case -685620648:
                                            if (!str.equals("{\\an3}")) {
                                                i10 = 1;
                                            } else {
                                                i10 = 2;
                                            }
                                            break;
                                        case -685620617:
                                            if (!str.equals("{\\an4}")) {
                                                i10 = 1;
                                            } else {
                                                i10 = 0;
                                            }
                                            break;
                                        case -685620586:
                                            str.equals("{\\an5}");
                                            i10 = 1;
                                            break;
                                        case -685620555:
                                            if (!str.equals("{\\an6}")) {
                                                i10 = 1;
                                            } else {
                                                i10 = 2;
                                            }
                                            break;
                                        case -685620524:
                                            if (!str.equals("{\\an7}")) {
                                                i10 = 1;
                                            } else {
                                                i10 = 0;
                                            }
                                            break;
                                        case -685620493:
                                            str.equals("{\\an8}");
                                            i10 = 1;
                                            break;
                                        case -685620462:
                                            if (!str.equals("{\\an9}")) {
                                                i10 = 1;
                                            } else {
                                                i10 = 2;
                                            }
                                            break;
                                        default:
                                            i10 = 1;
                                            break;
                                    }
                                    switch (str.hashCode()) {
                                        case -685620710:
                                            if (!str.equals("{\\an1}")) {
                                                i11 = 1;
                                            } else {
                                                i11 = 2;
                                            }
                                            break;
                                        case -685620679:
                                            if (!str.equals("{\\an2}")) {
                                                i11 = 1;
                                            } else {
                                                i11 = 2;
                                            }
                                            break;
                                        case -685620648:
                                            if (!str.equals("{\\an3}")) {
                                                i11 = 1;
                                            } else {
                                                i11 = 2;
                                            }
                                            break;
                                        case -685620617:
                                            str.equals("{\\an4}");
                                            i11 = 1;
                                            break;
                                        case -685620586:
                                            str.equals("{\\an5}");
                                            i11 = 1;
                                            break;
                                        case -685620555:
                                            str.equals("{\\an6}");
                                            i11 = 1;
                                            break;
                                        case -685620524:
                                            if (!str.equals("{\\an7}")) {
                                                i11 = 1;
                                            } else {
                                                i11 = 0;
                                            }
                                            break;
                                        case -685620493:
                                            if (!str.equals("{\\an8}")) {
                                                i11 = 1;
                                            } else {
                                                i11 = 0;
                                            }
                                            break;
                                        case -685620462:
                                            if (!str.equals("{\\an9}")) {
                                                i11 = 1;
                                            } else {
                                                i11 = 0;
                                            }
                                            break;
                                        default:
                                            i11 = 1;
                                            break;
                                    }
                                    if (i10 != 0) {
                                        i12 = 1;
                                        if (i10 != 1) {
                                            i13 = 2;
                                            if (i10 != 2) {
                                                throw new IllegalArgumentException();
                                            }
                                            f10 = 0.92f;
                                        } else {
                                            i13 = 2;
                                            f10 = 0.5f;
                                        }
                                    } else {
                                        i12 = 1;
                                        i13 = 2;
                                        f10 = 0.08f;
                                    }
                                    if (i11 == 0) {
                                        f11 = 0.08f;
                                    } else if (i11 == i12) {
                                        f11 = 0.5f;
                                    } else {
                                        if (i11 != i13) {
                                            throw new IllegalArgumentException();
                                        }
                                        f11 = 0.92f;
                                    }
                                    bVar = new b(spannedFromHtml, null, null, null, f11, 0, i11, f10, i10, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, CropImageView.DEFAULT_ASPECT_RATIO);
                                }
                                arrayList.add(bVar);
                                arrayList.add(b.f36248r);
                                jArrCopyOf = jArrCopyOf;
                            } else {
                                Log.w("SubripDecoder", strG2.length() != 0 ? "Skipping invalid timing: ".concat(strG2) : new String("Skipping invalid timing: "));
                            }
                            i14 = 0;
                        }
                    } catch (NumberFormatException unused) {
                        Log.w("SubripDecoder", strG.length() != 0 ? "Skipping invalid index: ".concat(strG) : new String("Skipping invalid index: "));
                    }
                }
            }
        }
        return new z(21, (b[]) arrayList.toArray(new b[i14]), Arrays.copyOf(jArrCopyOf, i15));
    }
}
