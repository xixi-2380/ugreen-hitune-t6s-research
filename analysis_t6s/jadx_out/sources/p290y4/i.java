package p290y4;

import C4.AbstractC0166a;
import C4.AbstractC0167b;
import C4.G;
import C4.w;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.react.uimanager.ViewProps;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.common.base.h;
import com.google.common.base.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p182o4.c;
import p182o4.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends c {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final w f39350m = new w(0, (byte) 0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a f39351n = new a();

    /* JADX WARN: Code duplicated, block: B:129:0x023f  */
    /* JADX WARN: Code duplicated, block: B:130:0x024a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0253  */
    /* JADX WARN: Code duplicated, block: B:133:0x025d  */
    /* JADX WARN: Code duplicated, block: B:135:0x0265  */
    /* JADX WARN: Code duplicated, block: B:137:0x026d  */
    /* JADX WARN: Code duplicated, block: B:138:0x0271  */
    /* JADX WARN: Code duplicated, block: B:140:0x0279  */
    /* JADX WARN: Code duplicated, block: B:141:0x027e  */
    /* JADX WARN: Code duplicated, block: B:143:0x0286  */
    /* JADX WARN: Code duplicated, block: B:149:0x0299  */
    /* JADX WARN: Code duplicated, block: B:151:0x029e  */
    /* JADX WARN: Code duplicated, block: B:153:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:155:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:156:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:158:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:159:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:161:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:163:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:164:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:166:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:168:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:169:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:171:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:173:0x0305  */
    /* JADX WARN: Code duplicated, block: B:174:0x0327  */
    /* JADX WARN: Code duplicated, block: B:177:0x0338  */
    /* JADX WARN: Code duplicated, block: B:180:0x0341  */
    /* JADX WARN: Code duplicated, block: B:181:0x0343  */
    /* JADX WARN: Code duplicated, block: B:184:0x034c  */
    /* JADX WARN: Code duplicated, block: B:185:0x034e  */
    /* JADX WARN: Code duplicated, block: B:188:0x0357  */
    /* JADX WARN: Code duplicated, block: B:192:0x0361  */
    /* JADX WARN: Code duplicated, block: B:193:0x0365  */
    /* JADX WARN: Code duplicated, block: B:194:0x036a  */
    /* JADX WARN: Code duplicated, block: B:216:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:239:0x035b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x037b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x037b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x037b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x037b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x037b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x009b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // p182o4.c
    public final e f(int i3, byte[] bArr, boolean z10) throws SubtitleDecoderException {
        c cVarD;
        String strTrim;
        String string;
        Matcher matcher;
        String strGroup;
        byte b10;
        int i10;
        boolean z11;
        i iVar = this;
        w wVar = iVar.f39350m;
        wVar.y(i3, bArr);
        ArrayList arrayList = new ArrayList();
        try {
            j.c(wVar);
            while (!TextUtils.isEmpty(wVar.g())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                boolean z12 = false;
                int i11 = -1;
                int i12 = 0;
                byte b11 = -1;
                while (true) {
                    int i13 = 1;
                    if (b11 == -1) {
                        i12 = wVar.c;
                        String strG = wVar.g();
                        if (strG == null) {
                            b11 = 0;
                        } else if ("STYLE".equals(strG)) {
                            b11 = 2;
                        } else {
                            b11 = strG.startsWith("NOTE") ? (byte) 1 : (byte) 3;
                        }
                    } else {
                        wVar.A(i12);
                        if (b11 == 0) {
                            p082g1.c cVar = new p082g1.c();
                            cVar.f30464a = Collections.unmodifiableList(new ArrayList(arrayList2));
                            cVar.f30465b = new long[arrayList2.size() * 2];
                            for (int i14 = 0; i14 < arrayList2.size(); i14++) {
                                c cVar2 = (c) arrayList2.get(i14);
                                int i15 = i14 * 2;
                                long[] jArr = (long[]) cVar.f30465b;
                                jArr[i15] = cVar2.f39331b;
                                jArr[i15 + 1] = cVar2.c;
                            }
                            long[] jArr2 = (long[]) cVar.f30465b;
                            long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
                            cVar.c = jArrCopyOf;
                            Arrays.sort(jArrCopyOf);
                            return cVar;
                        }
                        if (b11 == 1) {
                            while (!TextUtils.isEmpty(wVar.g())) {
                            }
                        } else {
                            String str = null;
                            if (b11 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    throw new SubtitleDecoderException("A style block was found after the first cue.");
                                }
                                wVar.g();
                                a aVar = iVar.f39351n;
                                w wVar2 = aVar.f39314a;
                                StringBuilder sb2 = aVar.f39315b;
                                sb2.setLength(0);
                                int i16 = wVar.c;
                                while (!TextUtils.isEmpty(wVar.g())) {
                                }
                                wVar2.y(wVar.c, wVar.f646b);
                                wVar2.A(i16);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    a.c(wVar2);
                                    if (wVar2.b() >= 5 && "::cue".equals(wVar2.o(5, h.c))) {
                                        int i17 = wVar2.c;
                                        String strB = a.b(wVar2, sb2);
                                        if (strB == null) {
                                            strTrim = str;
                                        } else if ("{".equals(strB)) {
                                            wVar2.A(i17);
                                            strTrim = "";
                                        } else {
                                            if ("(".equals(strB)) {
                                                int i18 = wVar2.c;
                                                int i19 = wVar2.f647d;
                                                int i20 = z12 ? 1 : 0;
                                                while (i18 < i19 && i20 == 0) {
                                                    int i21 = i18 + 1;
                                                    i20 = ((char) wVar2.f646b[i18]) == ')' ? i13 : z12 ? 1 : 0;
                                                    i18 = i21;
                                                }
                                                strTrim = wVar2.o((i18 - 1) - wVar2.c, h.c).trim();
                                            } else {
                                                strTrim = str;
                                            }
                                            if (!")".equals(a.b(wVar2, sb2))) {
                                                strTrim = str;
                                            }
                                        }
                                    } else {
                                        strTrim = str;
                                    }
                                    if (strTrim != null && "{".equals(a.b(wVar2, sb2))) {
                                        b bVar = new b();
                                        bVar.f39316a = "";
                                        bVar.f39317b = "";
                                        bVar.c = Collections.EMPTY_SET;
                                        bVar.f39318d = "";
                                        bVar.f39319e = str;
                                        bVar.f39321g = z12;
                                        bVar.f39323i = z12;
                                        bVar.j = i11;
                                        bVar.k = i11;
                                        bVar.f39324l = i11;
                                        bVar.f39325m = i11;
                                        bVar.f39326n = i11;
                                        bVar.f39328p = i11;
                                        bVar.f39329q = z12;
                                        if (!"".equals(strTrim)) {
                                            int iIndexOf = strTrim.indexOf(91);
                                            if (iIndexOf != i11) {
                                                Matcher matcher2 = a.c.matcher(strTrim.substring(iIndexOf));
                                                if (matcher2.matches()) {
                                                    String strGroup2 = matcher2.group(i13);
                                                    strGroup2.getClass();
                                                    bVar.f39318d = strGroup2;
                                                }
                                                strTrim = strTrim.substring(z12 ? 1 : 0, iIndexOf);
                                            }
                                            int i22 = G.f575a;
                                            String[] strArrSplit = strTrim.split("\\.", i11);
                                            String str2 = strArrSplit[z12 ? 1 : 0];
                                            int iIndexOf2 = str2.indexOf(35);
                                            if (iIndexOf2 != i11) {
                                                bVar.f39317b = str2.substring(z12 ? 1 : 0, iIndexOf2);
                                                bVar.f39316a = str2.substring(iIndexOf2 + 1);
                                            } else {
                                                bVar.f39317b = str2;
                                            }
                                            if (strArrSplit.length > i13) {
                                                int length = strArrSplit.length;
                                                AbstractC0166a.e(length <= strArrSplit.length ? i13 : z12 ? 1 : 0);
                                                bVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(strArrSplit, i13, length)));
                                            }
                                        }
                                        ?? r8 = z12 ? 1 : 0;
                                        String strB2 = null;
                                        while (r8 == 0) {
                                            int i23 = wVar2.c;
                                            strB2 = a.b(wVar2, sb2);
                                            ?? r14 = (strB2 == null || "}".equals(strB2)) ? i13 : z12;
                                            if (r14 == 0) {
                                                wVar2.A(i23);
                                                a.c(wVar2);
                                                String strA = a.a(wVar2, sb2);
                                                if (!"".equals(strA) && ":".equals(a.b(wVar2, sb2))) {
                                                    a.c(wVar2);
                                                    StringBuilder sb3 = new StringBuilder();
                                                    boolean z13 = false;
                                                    while (true) {
                                                        if (z13) {
                                                            string = sb3.toString();
                                                        } else {
                                                            int i24 = wVar2.c;
                                                            boolean z14 = z13;
                                                            String strB3 = a.b(wVar2, sb2);
                                                            if (strB3 == null) {
                                                                string = null;
                                                            } else if ("}".equals(strB3) || ";".equals(strB3)) {
                                                                wVar2.A(i24);
                                                                z13 = true;
                                                            } else {
                                                                sb3.append(strB3);
                                                                z13 = z14;
                                                            }
                                                        }
                                                    }
                                                    if (string != null && !"".equals(string)) {
                                                        int i25 = wVar2.c;
                                                        String strB4 = a.b(wVar2, sb2);
                                                        if (";".equals(strB4)) {
                                                            if (ViewProps.COLOR.equals(strA)) {
                                                                bVar.f39320f = AbstractC0167b.a(string, true);
                                                                bVar.f39321g = true;
                                                            } else if ("background-color".equals(strA)) {
                                                                bVar.f39322h = AbstractC0167b.a(string, true);
                                                                bVar.f39323i = true;
                                                            } else if ("ruby-position".equals(strA)) {
                                                                if ("over".equals(string)) {
                                                                    bVar.f39328p = 1;
                                                                } else if ("under".equals(string)) {
                                                                    bVar.f39328p = 2;
                                                                }
                                                            } else if ("text-combine-upright".equals(strA)) {
                                                                if ("all".equals(string)) {
                                                                    z11 = true;
                                                                } else {
                                                                    z11 = true;
                                                                }
                                                                bVar.f39329q = z11;
                                                            } else if ("text-decoration".equals(strA)) {
                                                                if ("underline".equals(string)) {
                                                                    bVar.k = 1;
                                                                }
                                                            } else if ("font-family".equals(strA)) {
                                                                bVar.f39319e = y.B(string);
                                                            } else if ("font-weight".equals(strA)) {
                                                                if ("bold".equals(string)) {
                                                                    bVar.f39324l = 1;
                                                                }
                                                            } else if ("font-style".equals(strA)) {
                                                                if ("italic".equals(string)) {
                                                                    bVar.f39325m = 1;
                                                                }
                                                            } else if ("font-size".equals(strA)) {
                                                                matcher = a.f39313d.matcher(y.B(string));
                                                                if (matcher.matches()) {
                                                                    strGroup = matcher.group(2);
                                                                    strGroup.getClass();
                                                                    switch (strGroup.hashCode()) {
                                                                        case 37:
                                                                            if (!strGroup.equals("%")) {
                                                                                b10 = 0;
                                                                            }
                                                                            switch (b10) {
                                                                                case 0:
                                                                                    i10 = 1;
                                                                                    bVar.f39326n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i10 = 1;
                                                                                    bVar.f39326n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i10 = 1;
                                                                                    bVar.f39326n = 1;
                                                                                    break;
                                                                                default:
                                                                                    throw new IllegalStateException();
                                                                            }
                                                                            String strGroup3 = matcher.group(i10);
                                                                            strGroup3.getClass();
                                                                            bVar.f39327o = Float.parseFloat(strGroup3);
                                                                            break;
                                                                        case 3240:
                                                                            if (!strGroup.equals("em")) {
                                                                                b10 = 1;
                                                                            }
                                                                            switch (b10) {
                                                                                case 0:
                                                                                    i10 = 1;
                                                                                    bVar.f39326n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i10 = 1;
                                                                                    bVar.f39326n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i10 = 1;
                                                                                    bVar.f39326n = 1;
                                                                                    break;
                                                                                default:
                                                                                    throw new IllegalStateException();
                                                                            }
                                                                            String strGroup4 = matcher.group(i10);
                                                                            strGroup4.getClass();
                                                                            bVar.f39327o = Float.parseFloat(strGroup4);
                                                                            break;
                                                                        case 3592:
                                                                            if (!strGroup.equals("px")) {
                                                                                b10 = 2;
                                                                            }
                                                                            switch (b10) {
                                                                                case 0:
                                                                                    i10 = 1;
                                                                                    bVar.f39326n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i10 = 1;
                                                                                    bVar.f39326n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i10 = 1;
                                                                                    bVar.f39326n = 1;
                                                                                    break;
                                                                                default:
                                                                                    throw new IllegalStateException();
                                                                            }
                                                                            String strGroup5 = matcher.group(i10);
                                                                            strGroup5.getClass();
                                                                            bVar.f39327o = Float.parseFloat(strGroup5);
                                                                            break;
                                                                    }
                                                                    b10 = -1;
                                                                    switch (b10) {
                                                                        case 0:
                                                                            i10 = 1;
                                                                            bVar.f39326n = 3;
                                                                            break;
                                                                        case 1:
                                                                            i10 = 1;
                                                                            bVar.f39326n = 2;
                                                                            break;
                                                                        case 2:
                                                                            i10 = 1;
                                                                            bVar.f39326n = 1;
                                                                            break;
                                                                        default:
                                                                            throw new IllegalStateException();
                                                                    }
                                                                    String strGroup6 = matcher.group(i10);
                                                                    strGroup6.getClass();
                                                                    bVar.f39327o = Float.parseFloat(strGroup6);
                                                                } else {
                                                                    StringBuilder sb4 = new StringBuilder(string.length() + 22);
                                                                    sb4.append("Invalid font-size: '");
                                                                    sb4.append(string);
                                                                    sb4.append("'.");
                                                                    Log.w("WebvttCssParser", sb4.toString());
                                                                }
                                                            } else {
                                                                continue;
                                                            }
                                                        } else if ("}".equals(strB4)) {
                                                            wVar2.A(i25);
                                                            if (ViewProps.COLOR.equals(strA)) {
                                                                bVar.f39320f = AbstractC0167b.a(string, true);
                                                                bVar.f39321g = true;
                                                            } else if ("background-color".equals(strA)) {
                                                                bVar.f39322h = AbstractC0167b.a(string, true);
                                                                bVar.f39323i = true;
                                                            } else if ("ruby-position".equals(strA)) {
                                                                if ("over".equals(string)) {
                                                                    bVar.f39328p = 1;
                                                                } else if ("under".equals(string)) {
                                                                    bVar.f39328p = 2;
                                                                }
                                                            } else if ("text-combine-upright".equals(strA)) {
                                                                if ("all".equals(string) || string.startsWith("digits")) {
                                                                    z11 = true;
                                                                } else {
                                                                    z11 = false;
                                                                }
                                                                bVar.f39329q = z11;
                                                            } else if ("text-decoration".equals(strA)) {
                                                                if ("underline".equals(string)) {
                                                                    bVar.k = 1;
                                                                }
                                                            } else if ("font-family".equals(strA)) {
                                                                bVar.f39319e = y.B(string);
                                                            } else if ("font-weight".equals(strA)) {
                                                                if ("bold".equals(string)) {
                                                                    bVar.f39324l = 1;
                                                                }
                                                            } else if ("font-style".equals(strA)) {
                                                                if ("italic".equals(string)) {
                                                                    bVar.f39325m = 1;
                                                                }
                                                            } else if ("font-size".equals(strA)) {
                                                                matcher = a.f39313d.matcher(y.B(string));
                                                                if (matcher.matches()) {
                                                                    StringBuilder sb5 = new StringBuilder(string.length() + 22);
                                                                    sb5.append("Invalid font-size: '");
                                                                    sb5.append(string);
                                                                    sb5.append("'.");
                                                                    Log.w("WebvttCssParser", sb5.toString());
                                                                } else {
                                                                    strGroup = matcher.group(2);
                                                                    strGroup.getClass();
                                                                    switch (strGroup.hashCode()) {
                                                                        case 37:
                                                                            if (!strGroup.equals("%")) {
                                                                                b10 = 0;
                                                                            }
                                                                            switch (b10) {
                                                                                case 0:
                                                                                    i10 = 1;
                                                                                    bVar.f39326n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i10 = 1;
                                                                                    bVar.f39326n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i10 = 1;
                                                                                    bVar.f39326n = 1;
                                                                                    break;
                                                                                default:
                                                                                    throw new IllegalStateException();
                                                                            }
                                                                            String strGroup7 = matcher.group(i10);
                                                                            strGroup7.getClass();
                                                                            bVar.f39327o = Float.parseFloat(strGroup7);
                                                                            break;
                                                                        case 3240:
                                                                            if (!strGroup.equals("em")) {
                                                                                b10 = 1;
                                                                            }
                                                                            switch (b10) {
                                                                                case 0:
                                                                                    i10 = 1;
                                                                                    bVar.f39326n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i10 = 1;
                                                                                    bVar.f39326n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i10 = 1;
                                                                                    bVar.f39326n = 1;
                                                                                    break;
                                                                                default:
                                                                                    throw new IllegalStateException();
                                                                            }
                                                                            String strGroup8 = matcher.group(i10);
                                                                            strGroup8.getClass();
                                                                            bVar.f39327o = Float.parseFloat(strGroup8);
                                                                            break;
                                                                        case 3592:
                                                                            if (!strGroup.equals("px")) {
                                                                                b10 = 2;
                                                                            }
                                                                            switch (b10) {
                                                                                case 0:
                                                                                    i10 = 1;
                                                                                    bVar.f39326n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i10 = 1;
                                                                                    bVar.f39326n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i10 = 1;
                                                                                    bVar.f39326n = 1;
                                                                                    break;
                                                                                default:
                                                                                    throw new IllegalStateException();
                                                                            }
                                                                            String strGroup9 = matcher.group(i10);
                                                                            strGroup9.getClass();
                                                                            bVar.f39327o = Float.parseFloat(strGroup9);
                                                                            break;
                                                                    }
                                                                    b10 = -1;
                                                                    switch (b10) {
                                                                        case 0:
                                                                            i10 = 1;
                                                                            bVar.f39326n = 3;
                                                                            break;
                                                                        case 1:
                                                                            i10 = 1;
                                                                            bVar.f39326n = 2;
                                                                            break;
                                                                        case 2:
                                                                            i10 = 1;
                                                                            bVar.f39326n = 1;
                                                                            break;
                                                                        default:
                                                                            throw new IllegalStateException();
                                                                    }
                                                                    String strGroup10 = matcher.group(i10);
                                                                    strGroup10.getClass();
                                                                    bVar.f39327o = Float.parseFloat(strGroup10);
                                                                }
                                                            } else {
                                                                continue;
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    }
                                                }
                                            }
                                            r8 = r14;
                                            z12 = false;
                                            i13 = 1;
                                        }
                                        if ("}".equals(strB2)) {
                                            arrayList3.add(bVar);
                                        }
                                        z12 = false;
                                        i11 = -1;
                                        str = null;
                                        i13 = 1;
                                    }
                                }
                                arrayList.addAll(arrayList3);
                            } else if (b11 == 3) {
                                Pattern pattern = h.f39347a;
                                String strG2 = wVar.g();
                                if (strG2 == null) {
                                    cVarD = null;
                                } else {
                                    Pattern pattern2 = h.f39347a;
                                    Matcher matcher3 = pattern2.matcher(strG2);
                                    if (matcher3.matches()) {
                                        cVarD = h.d(null, matcher3, wVar, arrayList);
                                    } else {
                                        String strG3 = wVar.g();
                                        if (strG3 == null) {
                                            cVarD = null;
                                        } else {
                                            Matcher matcher4 = pattern2.matcher(strG3);
                                            if (matcher4.matches()) {
                                                cVarD = h.d(strG2.trim(), matcher4, wVar, arrayList);
                                            } else {
                                                cVarD = null;
                                            }
                                        }
                                    }
                                }
                                if (cVarD != null) {
                                    arrayList2.add(cVarD);
                                }
                            }
                            iVar = this;
                        }
                    }
                }
            }
        } catch (ParserException e10) {
            throw new SubtitleDecoderException(e10);
        }
    }
}
