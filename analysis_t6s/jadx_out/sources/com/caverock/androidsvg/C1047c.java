package com.caverock.androidsvg;

import java.util.ArrayList;
import java.util.Iterator;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: renamed from: com.caverock.androidsvg.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1047c extends G0 {
    public C1047c(String str) {
        super(str.replaceAll("(?s)/\\*.*?\\*/", ""));
    }

    public static int z(int i3) {
        if (i3 >= 48 && i3 <= 57) {
            return i3 - 48;
        }
        if (i3 >= 65 && i3 <= 70) {
            return i3 - 55;
        }
        if (i3 < 97 || i3 > 102) {
            return -1;
        }
        return i3 - 87;
    }

    public final String A() {
        int iZ;
        if (m()) {
            return null;
        }
        char cCharAt = ((String) this.c).charAt(this.f19657a);
        if (cCharAt != '\'' && cCharAt != '\"') {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        this.f19657a++;
        int iIntValue = p().intValue();
        while (iIntValue != -1 && iIntValue != cCharAt) {
            if (iIntValue == 92) {
                iIntValue = p().intValue();
                if (iIntValue != -1) {
                    if (iIntValue == 10 || iIntValue == 13 || iIntValue == 12) {
                        iIntValue = p().intValue();
                    } else {
                        int iZ2 = z(iIntValue);
                        if (iZ2 != -1) {
                            for (int i3 = 1; i3 <= 5 && (iZ = z((iIntValue = p().intValue()))) != -1; i3++) {
                                iZ2 = (iZ2 * 16) + iZ;
                            }
                            sb2.append((char) iZ2);
                        }
                    }
                }
            }
            sb2.append((char) iIntValue);
            iIntValue = p().intValue();
        }
        return sb2.toString();
    }

    public final String B() {
        int i3;
        int i10;
        String str = (String) this.c;
        if (m()) {
            i10 = this.f19657a;
        } else {
            int i11 = this.f19657a;
            int iCharAt = str.charAt(i11);
            if (iCharAt == 45) {
                iCharAt = g();
            }
            if ((iCharAt < 65 || iCharAt > 90) && ((iCharAt < 97 || iCharAt > 122) && iCharAt != 95)) {
                i3 = i11;
            } else {
                int iG = g();
                while (true) {
                    if ((iG < 65 || iG > 90) && ((iG < 97 || iG > 122) && !((iG >= 48 && iG <= 57) || iG == 45 || iG == 95))) {
                        break;
                    }
                    iG = g();
                }
                i3 = this.f19657a;
            }
            this.f19657a = i11;
            i10 = i3;
        }
        int i12 = this.f19657a;
        if (i10 == i12) {
            return null;
        }
        String strSubstring = str.substring(i12, i10);
        this.f19657a = i10;
        return strSubstring;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    /* JADX WARN: Code duplicated, block: B:230:0x036a  */
    /* JADX WARN: Code duplicated, block: B:247:0x0426  */
    /* JADX WARN: Code duplicated, block: B:253:0x0444  */
    /* JADX WARN: Code duplicated, block: B:255:0x0448  */
    /* JADX WARN: Code duplicated, block: B:259:0x045d  */
    /* JADX WARN: Code duplicated, block: B:263:0x046c  */
    /* JADX WARN: Code duplicated, block: B:279:0x0466 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x045a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22, types: [C4.p] */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r11v12, types: [com.caverock.androidsvg.CSSParser$AttribOp] */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v42 */
    /* JADX WARN: Type inference failed for: r11v43 */
    /* JADX WARN: Type inference failed for: r11v47 */
    /* JADX WARN: Type inference failed for: r11v48 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r22v10 */
    /* JADX WARN: Type inference failed for: r22v11 */
    /* JADX WARN: Type inference failed for: r22v12 */
    /* JADX WARN: Type inference failed for: r22v13 */
    /* JADX WARN: Type inference failed for: r22v14 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v7 */
    /* JADX WARN: Type inference failed for: r22v8 */
    /* JADX WARN: Type inference failed for: r22v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.caverock.androidsvg.CSSParser$Combinator] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v10, types: [com.caverock.androidsvg.l] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [com.caverock.androidsvg.l] */
    /* JADX WARN: Type inference failed for: r8v13, types: [com.caverock.androidsvg.l] */
    /* JADX WARN: Type inference failed for: r8v14, types: [com.caverock.androidsvg.l] */
    /* JADX WARN: Type inference failed for: r8v15, types: [com.caverock.androidsvg.l] */
    /* JADX WARN: Type inference failed for: r8v16, types: [com.caverock.androidsvg.l] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v20, types: [com.caverock.androidsvg.l] */
    /* JADX WARN: Type inference failed for: r8v21, types: [com.caverock.androidsvg.l] */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v9, types: [com.caverock.androidsvg.l] */
    public final ArrayList C() throws CSSParseException {
        ArrayList arrayList;
        ?? r8;
        ?? c1063l;
        int i3;
        Object obj;
        CSSParser$AttribOp cSSParser$AttribOp;
        CSSParser$AttribOp cSSParser$AttribOp2;
        String strS;
        CSSParser$AttribOp cSSParser$AttribOp3;
        int i10;
        char c;
        Object obj2;
        Object obj3;
        Object obj4;
        ?? r10;
        int i11;
        B4.w wVarA;
        ?? r22;
        ?? r23;
        C4.p pVar;
        C4.p pVar2;
        ?? r24;
        ?? r11;
        ?? r25;
        ArrayList arrayListC;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Object obj5;
        String str = null;
        if (m()) {
            return null;
        }
        int i12 = 1;
        ArrayList arrayList4 = new ArrayList(1);
        C1062k c1062k = new C1062k();
        while (!m() && !m()) {
            int i13 = this.f19657a;
            ArrayList arrayList5 = c1062k.f19772a;
            char c10 = '+';
            if (arrayList5 == null || arrayList5.isEmpty()) {
                r8 = str;
            } else if (j('>')) {
                CSSParser$Combinator cSSParser$Combinator = CSSParser$Combinator.CHILD;
                y();
                r8 = cSSParser$Combinator;
            } else if (j('+')) {
                CSSParser$Combinator cSSParser$Combinator2 = CSSParser$Combinator.FOLLOWS;
                y();
                r8 = cSSParser$Combinator2;
            } else {
                r8 = str;
            }
            if (j('*')) {
                c1063l = new C1063l(r8, str);
            } else {
                String strB = B();
                if (strB != null) {
                    C1063l c1063l2 = new C1063l(r8, strB);
                    c1062k.f19773b += i12;
                    c1063l = c1063l2;
                } else {
                    c1063l = str;
                }
            }
            while (!m()) {
                if (j('.')) {
                    if (c1063l == 0) {
                        c1063l = new C1063l(r8, str);
                    }
                    String strB2 = B();
                    if (strB2 == null) {
                        throw new CSSParseException("Invalid \".class\" simpleSelectors");
                    }
                    c1063l.a("class", CSSParser$AttribOp.EQUALS, strB2);
                    c1062k.a();
                } else if (j('#')) {
                    if (c1063l == 0) {
                        c1063l = new C1063l(r8, str);
                    }
                    String strB3 = B();
                    if (strB3 == null) {
                        throw new CSSParseException("Invalid \"#id\" simpleSelectors");
                    }
                    c1063l.a("id", CSSParser$AttribOp.EQUALS, strB3);
                    c1062k.f19773b += 1000000;
                } else if (j('[')) {
                    if (c1063l == 0) {
                        c1063l = new C1063l(r8, str);
                    }
                    y();
                    String strB4 = B();
                    if (strB4 == null) {
                        throw new CSSParseException("Invalid attribute simpleSelectors");
                    }
                    y();
                    if (j('=')) {
                        cSSParser$AttribOp3 = CSSParser$AttribOp.EQUALS;
                    } else if (k("~=")) {
                        cSSParser$AttribOp2 = CSSParser$AttribOp.INCLUDES;
                    } else if (k("|=")) {
                        cSSParser$AttribOp = CSSParser$AttribOp.DASHMATCH;
                    } else {
                        obj = str;
                    }
                    if (obj != null) {
                        obj = cSSParser$AttribOp;
                        obj = cSSParser$AttribOp2;
                        y();
                        if (m()) {
                            strS = str;
                        } else {
                            strS = s();
                            if (strS == null) {
                                obj = cSSParser$AttribOp3;
                                strS = B();
                            }
                        }
                        if (strS == null) {
                            obj = cSSParser$AttribOp3;
                            throw new CSSParseException("Invalid attribute simpleSelectors");
                        }
                        obj = cSSParser$AttribOp3;
                        y();
                    } else {
                        obj = cSSParser$AttribOp;
                        obj = cSSParser$AttribOp2;
                        obj = cSSParser$AttribOp3;
                        strS = str;
                    }
                    ?? r12 = obj;
                    if (!j(']')) {
                        throw new CSSParseException("Invalid attribute simpleSelectors");
                    }
                    if (obj == null) {
                        r12 = CSSParser$AttribOp.EXISTS;
                    }
                    c1063l.a(strB4, r12, strS);
                    c1062k.a();
                } else {
                    ?? c1063l3 = c1063l;
                    if (j(':')) {
                        if (c1063l == 0) {
                            c1063l3 = new C1063l(r8, str);
                        }
                        String strB5 = B();
                        if (strB5 == null) {
                            throw new CSSParseException("Invalid pseudo class");
                        }
                        CSSParser$PseudoClassIdents cSSParser$PseudoClassIdentsFromString = CSSParser$PseudoClassIdents.fromString(strB5);
                        switch (AbstractC1043a.f19747b[cSSParser$PseudoClassIdentsFromString.ordinal()]) {
                            case 1:
                                char c11 = c10;
                                i10 = i12;
                                c = c11;
                                C1051e c1051e = new C1051e(null, 0, 1, true, false);
                                c1062k.a();
                                obj2 = c1051e;
                                c1063l = c1063l3;
                                if (c1063l.f19779d == null) {
                                    c1063l.f19779d = new ArrayList();
                                }
                                c1063l.f19779d.add(obj2);
                                int i14 = i10;
                                c10 = c;
                                i12 = i14;
                                break;
                            case 2:
                                char c12 = c10;
                                i10 = i12;
                                c = c12;
                                C1051e c1051e2 = new C1051e(null, 0, 1, false, false);
                                c1062k.a();
                                obj2 = c1051e2;
                                c1063l = c1063l3;
                                if (c1063l.f19779d == null) {
                                    c1063l.f19779d = new ArrayList();
                                }
                                c1063l.f19779d.add(obj2);
                                int i15 = i10;
                                c10 = c;
                                i12 = i15;
                                break;
                            case 3:
                                char c13 = c10;
                                i10 = i12;
                                c = c13;
                                str = null;
                                C1059i c1059i = new C1059i(false, null);
                                c1062k.a();
                                c1063l = c1063l3;
                                obj2 = c1059i;
                                if (c1063l.f19779d == null) {
                                    c1063l.f19779d = new ArrayList();
                                }
                                c1063l.f19779d.add(obj2);
                                int i16 = i10;
                                c10 = c;
                                i12 = i16;
                                break;
                            case 4:
                                char c14 = c10;
                                i10 = i12;
                                c = c14;
                                C1051e c1051e3 = new C1051e(c1063l3.f19778b, 0, 1, true, true);
                                c1062k.a();
                                obj3 = c1051e3;
                                str = null;
                                c1063l = c1063l3;
                                obj2 = obj3;
                                if (c1063l.f19779d == null) {
                                    c1063l.f19779d = new ArrayList();
                                }
                                c1063l.f19779d.add(obj2);
                                int i17 = i10;
                                c10 = c;
                                i12 = i17;
                                break;
                            case 5:
                                char c15 = c10;
                                i10 = i12;
                                c = c15;
                                C1051e c1051e4 = new C1051e(c1063l3.f19778b, 0, 1, false, true);
                                c1062k.a();
                                obj3 = c1051e4;
                                str = null;
                                c1063l = c1063l3;
                                obj2 = obj3;
                                if (c1063l.f19779d == null) {
                                    c1063l.f19779d = new ArrayList();
                                }
                                c1063l.f19779d.add(obj2);
                                int i18 = i10;
                                c10 = c;
                                i12 = i18;
                                break;
                            case 6:
                                c = c10;
                                i10 = 1;
                                C1059i c1059i2 = new C1059i(true, c1063l3.f19778b);
                                c1062k.a();
                                obj3 = c1059i2;
                                str = null;
                                c1063l = c1063l3;
                                obj2 = obj3;
                                if (c1063l.f19779d == null) {
                                    c1063l.f19779d = new ArrayList();
                                }
                                c1063l.f19779d.add(obj2);
                                int i19 = i10;
                                c10 = c;
                                i12 = i19;
                                break;
                            case 7:
                                c = c10;
                                C1053f c1053f = new C1053f(1);
                                c1062k.a();
                                r10 = c1063l3;
                                obj4 = c1053f;
                                str = null;
                                i10 = 1;
                                c1063l = r10;
                                obj2 = obj4;
                                if (c1063l.f19779d == null) {
                                    c1063l.f19779d = new ArrayList();
                                }
                                c1063l.f19779d.add(obj2);
                                int i110 = i10;
                                c10 = c;
                                i12 = i110;
                                break;
                            case 8:
                                c = c10;
                                C1053f c1053f2 = new C1053f(0);
                                c1062k.a();
                                r10 = c1063l3;
                                obj4 = c1053f2;
                                str = null;
                                i10 = 1;
                                c1063l = r10;
                                obj2 = obj4;
                                if (c1063l.f19779d == null) {
                                    c1063l.f19779d = new ArrayList();
                                }
                                c1063l.f19779d.add(obj2);
                                int i111 = i10;
                                c10 = c;
                                i12 = i111;
                                break;
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                                ?? r20 = (cSSParser$PseudoClassIdentsFromString == CSSParser$PseudoClassIdents.nth_child || cSSParser$PseudoClassIdentsFromString == CSSParser$PseudoClassIdents.nth_of_type) ? i12 : 0;
                                ?? r21 = (cSSParser$PseudoClassIdentsFromString == CSSParser$PseudoClassIdents.nth_of_type || cSSParser$PseudoClassIdentsFromString == CSSParser$PseudoClassIdents.nth_last_of_type) ? i12 : 0;
                                int i20 = this.f19658b;
                                String str2 = (String) this.c;
                                if (m()) {
                                    r11 = str;
                                    c = c10;
                                    r25 = c1063l3;
                                } else {
                                    int i21 = this.f19657a;
                                    if (j('(')) {
                                        y();
                                        if (k("odd")) {
                                            pVar2 = new C4.p(2, i12, 3);
                                        } else if (k("even")) {
                                            pVar2 = new C4.p(2, 0, 3);
                                        } else {
                                            int i22 = (!j(c10) && j(Soundex.SILENT_MARKER)) ? -1 : i12;
                                            B4.w wVarA2 = B4.w.a(this.f19657a, i20, str2);
                                            if (wVarA2 != null) {
                                                this.f19657a = wVarA2.f303a;
                                            }
                                            if (j('n') || j('N')) {
                                                if (wVarA2 == null) {
                                                    wVarA2 = new B4.w(1L, this.f19657a);
                                                }
                                                y();
                                                c = '+';
                                                boolean zJ = j('+');
                                                i11 = (zJ || !(zJ = j(Soundex.SILENT_MARKER))) ? 1 : -1;
                                                if (zJ) {
                                                    y();
                                                    wVarA = B4.w.a(this.f19657a, i20, str2);
                                                    if (wVarA != null) {
                                                        this.f19657a = wVarA.f303a;
                                                        r22 = c1063l3;
                                                    } else {
                                                        this.f19657a = i21;
                                                        r24 = c1063l3;
                                                    }
                                                } else {
                                                    wVarA = null;
                                                    r22 = c1063l3;
                                                }
                                            } else {
                                                c = c10;
                                                r22 = c1063l3;
                                                wVarA = wVarA2;
                                                i11 = i22;
                                                wVarA2 = null;
                                                i22 = 1;
                                            }
                                            pVar = new C4.p(wVarA2 == null ? 0 : i22 * ((int) wVarA2.f304b), wVarA == null ? 0 : i11 * ((int) wVarA.f304b), 3);
                                            r23 = r22;
                                            y();
                                            r11 = pVar;
                                            r25 = r23;
                                            if (!j(')')) {
                                                this.f19657a = i21;
                                                r24 = r23;
                                            }
                                        }
                                        c = c10;
                                        r23 = c1063l3;
                                        pVar = pVar2;
                                        y();
                                        r11 = pVar;
                                        r25 = r23;
                                        if (!j(')')) {
                                            this.f19657a = i21;
                                            r24 = r23;
                                        }
                                    } else {
                                        c = c10;
                                        r24 = c1063l3;
                                    }
                                    r11 = 0;
                                    r25 = r24;
                                }
                                if (r11 == 0) {
                                    throw new CSSParseException("Invalid or missing parameter section for pseudo class: ".concat(strB5));
                                }
                                ?? r13 = r25;
                                C1051e c1051e5 = new C1051e(r13.f19778b, r11.f619b, r11.c, r20, r21);
                                c1062k.a();
                                obj4 = c1051e5;
                                r10 = r13;
                                str = null;
                                i10 = 1;
                                c1063l = r10;
                                obj2 = obj4;
                                if (c1063l.f19779d == null) {
                                    c1063l.f19779d = new ArrayList();
                                }
                                c1063l.f19779d.add(obj2);
                                int i112 = i10;
                                c10 = c;
                                i12 = i112;
                                break;
                                break;
                            case 13:
                                if (m()) {
                                    arrayListC = str;
                                } else {
                                    int i23 = this.f19657a;
                                    if (j('(')) {
                                        y();
                                        arrayListC = C();
                                        if (arrayListC != null && j(')')) {
                                            Iterator it = arrayListC.iterator();
                                            while (it.hasNext() && (arrayList2 = ((C1062k) it.next()).f19772a) != null) {
                                                Iterator it2 = arrayList2.iterator();
                                                while (true) {
                                                    if (it2.hasNext() && (arrayList3 = ((C1063l) it2.next()).f19779d) != null) {
                                                        Iterator it3 = arrayList3.iterator();
                                                        while (true) {
                                                            if (it3.hasNext()) {
                                                                if (((InterfaceC1049d) it3.next()) instanceof C1055g) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            this.f19657a = i23;
                                        }
                                        arrayListC = str;
                                    } else {
                                        arrayListC = str;
                                    }
                                }
                                if (arrayListC == null) {
                                    throw new CSSParseException("Invalid or missing parameter section for pseudo class: ".concat(strB5));
                                }
                                C1055g c1055g = new C1055g();
                                c1055g.f19764a = arrayListC;
                                Iterator it4 = arrayListC.iterator();
                                int i24 = Integer.MIN_VALUE;
                                while (it4.hasNext()) {
                                    int i25 = ((C1062k) it4.next()).f19773b;
                                    if (i25 > i24) {
                                        i24 = i25;
                                    }
                                }
                                c1062k.f19773b = i24;
                                obj5 = c1055g;
                                char c16 = c10;
                                i10 = i12;
                                c = c16;
                                c1063l = c1063l3;
                                obj2 = obj5;
                                if (c1063l.f19779d == null) {
                                    c1063l.f19779d = new ArrayList();
                                }
                                c1063l.f19779d.add(obj2);
                                int i113 = i10;
                                c10 = c;
                                i12 = i113;
                                break;
                                break;
                            case 14:
                                C1053f c1053f3 = new C1053f(2);
                                c1062k.a();
                                obj5 = c1053f3;
                                char c17 = c10;
                                i10 = i12;
                                c = c17;
                                c1063l = c1063l3;
                                obj2 = obj5;
                                if (c1063l.f19779d == null) {
                                    c1063l.f19779d = new ArrayList();
                                }
                                c1063l.f19779d.add(obj2);
                                int i114 = i10;
                                c10 = c;
                                i12 = i114;
                                break;
                            case 15:
                                if (!m()) {
                                    int i26 = this.f19657a;
                                    if (j('(')) {
                                        y();
                                        ?? arrayList6 = str;
                                        while (true) {
                                            String strB6 = B();
                                            arrayList6 = arrayList6;
                                            if (strB6 == null) {
                                                this.f19657a = i26;
                                            } else {
                                                if (arrayList6 == 0) {
                                                    arrayList6 = new ArrayList();
                                                }
                                                arrayList6.add(strB6);
                                                y();
                                                if (!x()) {
                                                    if (!j(')')) {
                                                        this.f19657a = i26;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                C1057h c1057h = new C1057h(strB5);
                                c1062k.a();
                                obj5 = c1057h;
                                char c18 = c10;
                                i10 = i12;
                                c = c18;
                                c1063l = c1063l3;
                                obj2 = obj5;
                                if (c1063l.f19779d == null) {
                                    c1063l.f19779d = new ArrayList();
                                }
                                c1063l.f19779d.add(obj2);
                                int i115 = i10;
                                c10 = c;
                                i12 = i115;
                                break;
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                                C1057h c1057h2 = new C1057h(strB5);
                                c1062k.a();
                                obj5 = c1057h2;
                                char c19 = c10;
                                i10 = i12;
                                c = c19;
                                c1063l = c1063l3;
                                obj2 = obj5;
                                if (c1063l.f19779d == null) {
                                    c1063l.f19779d = new ArrayList();
                                }
                                c1063l.f19779d.add(obj2);
                                int i116 = i10;
                                c10 = c;
                                i12 = i116;
                                break;
                            default:
                                throw new CSSParseException("Unsupported pseudo class: ".concat(strB5));
                        }
                    } else {
                        i3 = i12;
                        if (c1063l != 0) {
                            this.f19657a = i13;
                            arrayList = c1062k.f19772a;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                arrayList4.add(c1062k);
                            }
                            return arrayList4;
                        }
                        if (c1062k.f19772a == null) {
                            c1062k.f19772a = new ArrayList();
                        }
                        c1062k.f19772a.add(c1063l);
                        if (!x()) {
                            arrayList4.add(c1062k);
                            c1062k = new C1062k();
                        }
                        i12 = i3;
                    }
                }
            }
            i3 = i12;
            if (c1063l != 0) {
                this.f19657a = i13;
                arrayList = c1062k.f19772a;
                if (arrayList != null) {
                    arrayList4.add(c1062k);
                }
                return arrayList4;
            }
            if (c1062k.f19772a == null) {
                c1062k.f19772a = new ArrayList();
            }
            c1062k.f19772a.add(c1063l);
            if (!x()) {
                arrayList4.add(c1062k);
                c1062k = new C1062k();
            }
            i12 = i3;
        }
        arrayList = c1062k.f19772a;
        if (arrayList != null) {
            arrayList4.add(c1062k);
        }
        return arrayList4;
    }
}
