package com.caverock.androidsvg;

import android.util.Log;
import androidx.compose.runtime.P0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: com.caverock.androidsvg.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1064m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CSSParser$MediaType f19784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CSSParser$Source f19785b;
    public boolean c;

    public static int a(ArrayList arrayList, int i3, W w) {
        int i10 = 0;
        if (i3 < 0) {
            return 0;
        }
        Object obj = arrayList.get(i3);
        U u3 = w.f19745b;
        if (obj != u3) {
            return -1;
        }
        Iterator it = u3.getChildren().iterator();
        while (it.hasNext()) {
            if (((Y) it.next()) == w) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static ArrayList c(C1047c c1047c) {
        ArrayList arrayList = new ArrayList();
        while (!c1047c.m()) {
            String str = (String) c1047c.c;
            String strSubstring = null;
            if (!c1047c.m()) {
                int i3 = c1047c.f19657a;
                char cCharAt = str.charAt(i3);
                if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
                    c1047c.f19657a = i3;
                } else {
                    int iG = c1047c.g();
                    while (true) {
                        if ((iG < 65 || iG > 90) && (iG < 97 || iG > 122)) {
                            break;
                        }
                        iG = c1047c.g();
                    }
                    strSubstring = str.substring(i3, c1047c.f19657a);
                }
            }
            if (strSubstring == null) {
                break;
            }
            try {
                arrayList.add(CSSParser$MediaType.valueOf(strSubstring));
            } catch (IllegalArgumentException unused) {
            }
            if (!c1047c.x()) {
                break;
            }
        }
        return arrayList;
    }

    public static boolean f(C1062k c1062k, int i3, ArrayList arrayList, int i10, W w) {
        C1063l c1063l = (C1063l) c1062k.f19772a.get(i3);
        if (!i(c1063l, w)) {
            return false;
        }
        CSSParser$Combinator cSSParser$Combinator = c1063l.f19777a;
        if (cSSParser$Combinator == CSSParser$Combinator.DESCENDANT) {
            if (i3 != 0) {
                while (i10 >= 0) {
                    if (!h(c1062k, i3 - 1, arrayList, i10)) {
                        i10--;
                    }
                }
                return false;
            }
            return true;
        }
        if (cSSParser$Combinator == CSSParser$Combinator.CHILD) {
            return h(c1062k, i3 - 1, arrayList, i10);
        }
        int iA = a(arrayList, i10, w);
        if (iA <= 0) {
            return false;
        }
        return f(c1062k, i3 - 1, arrayList, i10, (W) w.f19745b.getChildren().get(iA - 1));
    }

    public static boolean g(C1062k c1062k, W w) {
        ArrayList arrayList = new ArrayList();
        Object obj = w.f19745b;
        while (true) {
            if (obj == null) {
                break;
            }
            arrayList.add(0, obj);
            obj = ((Y) obj).f19745b;
        }
        int size = arrayList.size() - 1;
        ArrayList arrayList2 = c1062k.f19772a;
        if ((arrayList2 == null ? 0 : arrayList2.size()) == 1) {
            return i((C1063l) c1062k.f19772a.get(0), w);
        }
        ArrayList arrayList3 = c1062k.f19772a;
        return f(c1062k, (arrayList3 != null ? arrayList3.size() : 0) - 1, arrayList, size, w);
    }

    public static boolean h(C1062k c1062k, int i3, ArrayList arrayList, int i10) {
        C1063l c1063l = (C1063l) c1062k.f19772a.get(i3);
        W w = (W) arrayList.get(i10);
        if (!i(c1063l, w)) {
            return false;
        }
        CSSParser$Combinator cSSParser$Combinator = c1063l.f19777a;
        if (cSSParser$Combinator == CSSParser$Combinator.DESCENDANT) {
            if (i3 != 0) {
                while (i10 > 0) {
                    i10--;
                    if (h(c1062k, i3 - 1, arrayList, i10)) {
                    }
                }
                return false;
            }
            return true;
        }
        if (cSSParser$Combinator == CSSParser$Combinator.CHILD) {
            return h(c1062k, i3 - 1, arrayList, i10 - 1);
        }
        int iA = a(arrayList, i10, w);
        if (iA <= 0) {
            return false;
        }
        return f(c1062k, i3 - 1, arrayList, i10, (W) w.f19745b.getChildren().get(iA - 1));
    }

    public static boolean i(C1063l c1063l, W w) {
        ArrayList arrayList;
        String str = c1063l.f19778b;
        if (str != null && !str.equals(w.n().toLowerCase(Locale.US))) {
            return false;
        }
        ArrayList<C1045b> arrayList2 = c1063l.c;
        if (arrayList2 != null) {
            for (C1045b c1045b : arrayList2) {
                String str2 = c1045b.f19749a;
                String str3 = c1045b.c;
                if (str2.equals("id")) {
                    if (!str3.equals(w.c)) {
                        return false;
                    }
                } else if (!str2.equals("class") || (arrayList = w.f19739g) == null || !arrayList.contains(str3)) {
                    return false;
                }
            }
        }
        ArrayList arrayList3 = c1063l.f19779d;
        if (arrayList3 == null) {
            return true;
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            if (!((InterfaceC1049d) it.next()).a(w)) {
                return false;
            }
        }
        return true;
    }

    public final void b(P0 p3, C1047c c1047c) throws CSSParseException {
        int iIntValue;
        char cCharAt;
        int iZ;
        String strB = c1047c.B();
        c1047c.y();
        if (strB == null) {
            throw new CSSParseException("Invalid '@' rule");
        }
        int i3 = 0;
        if (!this.c && strB.equals("media")) {
            ArrayList arrayListC = c(c1047c);
            if (!c1047c.j('{')) {
                throw new CSSParseException("Invalid @media rule: missing rule set");
            }
            c1047c.y();
            CSSParser$MediaType cSSParser$MediaType = this.f19784a;
            Iterator it = arrayListC.iterator();
            while (true) {
                if (!it.hasNext()) {
                    e(c1047c);
                    break;
                }
                CSSParser$MediaType cSSParser$MediaType2 = (CSSParser$MediaType) it.next();
                if (cSSParser$MediaType2 == CSSParser$MediaType.all || cSSParser$MediaType2 == cSSParser$MediaType) {
                    this.c = true;
                    p3.b(e(c1047c));
                    this.c = false;
                    break;
                }
            }
            if (!c1047c.m() && !c1047c.j('}')) {
                throw new CSSParseException("Invalid @media rule: expected '}' at end of rule set");
            }
        } else if (this.c || !strB.equals("import")) {
            Log.w("CSSParser", "Ignoring @" + strB + " rule");
            while (!c1047c.m() && ((iIntValue = c1047c.p().intValue()) != 59 || i3 != 0)) {
                if (iIntValue != 123) {
                    if (iIntValue == 125 && i3 > 0 && (i3 = i3 - 1) == 0) {
                        break;
                    }
                } else {
                    i3++;
                }
            }
        } else {
            String strA = null;
            if (!c1047c.m()) {
                int i10 = c1047c.f19657a;
                if (c1047c.k("url(")) {
                    c1047c.y();
                    String strA2 = c1047c.A();
                    if (strA2 == null) {
                        String str = (String) c1047c.c;
                        StringBuilder sb2 = new StringBuilder();
                        while (!c1047c.m() && (cCharAt = str.charAt(c1047c.f19657a)) != '\'' && cCharAt != '\"' && cCharAt != '(' && cCharAt != ')' && !G0.o(cCharAt) && !Character.isISOControl((int) cCharAt)) {
                            c1047c.f19657a++;
                            if (cCharAt == '\\') {
                                if (!c1047c.m()) {
                                    int i11 = c1047c.f19657a;
                                    c1047c.f19657a = i11 + 1;
                                    cCharAt = str.charAt(i11);
                                    if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\f') {
                                        int iZ2 = C1047c.z(cCharAt);
                                        if (iZ2 != -1) {
                                            for (int i12 = 1; i12 <= 5 && !c1047c.m() && (iZ = C1047c.z(str.charAt(c1047c.f19657a))) != -1; i12++) {
                                                c1047c.f19657a++;
                                                iZ2 = (iZ2 * 16) + iZ;
                                            }
                                            sb2.append((char) iZ2);
                                        }
                                    }
                                }
                            }
                            sb2.append(cCharAt);
                        }
                        strA2 = sb2.length() == 0 ? null : sb2.toString();
                    }
                    if (strA2 == null) {
                        c1047c.f19657a = i10;
                    } else {
                        c1047c.y();
                        if (c1047c.m() || c1047c.k(")")) {
                            strA = strA2;
                        } else {
                            c1047c.f19657a = i10;
                        }
                    }
                }
            }
            if (strA == null) {
                strA = c1047c.A();
            }
            if (strA == null) {
                throw new CSSParseException("Invalid @import rule: expected string or url()");
            }
            c1047c.y();
            c(c1047c);
            if (!c1047c.m() && !c1047c.j(';')) {
                throw new CSSParseException("Invalid @media rule: expected '}' at end of rule set");
            }
        }
        c1047c.y();
    }

    public final boolean d(P0 p3, C1047c c1047c) throws CSSParseException {
        ArrayList<C1062k> arrayListC = c1047c.C();
        if (arrayListC == null || arrayListC.isEmpty()) {
            return false;
        }
        if (!c1047c.j('{')) {
            throw new CSSParseException("Malformed rule block: expected '{'");
        }
        c1047c.y();
        P p10 = new P();
        do {
            String strB = c1047c.B();
            c1047c.y();
            if (!c1047c.j(':')) {
                throw new CSSParseException("Expected ':'");
            }
            c1047c.y();
            String str = (String) c1047c.c;
            String strSubstring = null;
            if (!c1047c.m()) {
                int i3 = c1047c.f19657a;
                int iCharAt = str.charAt(i3);
                int i10 = i3;
                while (iCharAt != -1 && iCharAt != 59 && iCharAt != 125 && iCharAt != 33 && iCharAt != 10 && iCharAt != 13) {
                    if (!G0.o(iCharAt)) {
                        i10 = c1047c.f19657a + 1;
                    }
                    iCharAt = c1047c.g();
                }
                if (c1047c.f19657a > i3) {
                    strSubstring = str.substring(i3, i10);
                } else {
                    c1047c.f19657a = i3;
                }
            }
            if (strSubstring == null) {
                throw new CSSParseException("Expected property value");
            }
            c1047c.y();
            if (c1047c.j('!')) {
                c1047c.y();
                if (!c1047c.k("important")) {
                    throw new CSSParseException("Malformed rule set: found unexpected '!'");
                }
                c1047c.y();
            }
            c1047c.j(';');
            I0.D(p10, strB, strSubstring);
            c1047c.y();
            if (c1047c.m()) {
                break;
            }
        } while (!c1047c.j('}'));
        c1047c.y();
        for (C1062k c1062k : arrayListC) {
            CSSParser$Source cSSParser$Source = this.f19785b;
            C1061j c1061j = new C1061j();
            c1061j.f19770a = c1062k;
            c1061j.f19771b = p10;
            c1061j.c = cSSParser$Source;
            p3.a(c1061j);
        }
        return true;
    }

    public final P0 e(C1047c c1047c) {
        P0 p3 = new P0(1);
        while (!c1047c.m()) {
            try {
                if (!c1047c.k("<!--") && !c1047c.k("-->")) {
                    if (!c1047c.j('@')) {
                        if (!d(p3, c1047c)) {
                            break;
                        }
                    } else {
                        b(p3, c1047c);
                    }
                }
            } catch (CSSParseException e10) {
                Log.e("CSSParser", "CSS parser terminated early due to error: " + e10.getMessage());
                return p3;
            }
        }
        return p3;
    }
}
