package kotlin.reflect.jvm.internal.impl.name;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.u;
import kotlin.text.q;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g {
    public static final b a(String str) {
        c cVar = k.f34462a;
        return new b(k.f34462a, h.e(str));
    }

    public static final b b(String str) {
        c cVar = k.f34462a;
        return new b(k.c, h.e(str));
    }

    public static final LinkedHashMap c(LinkedHashMap linkedHashMap) {
        Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
        int iM = E.M(u.h0(setEntrySet));
        if (iM < 16) {
            iM = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iM);
        for (Map.Entry entry : setEntrySet) {
            Pair pair = new Pair(entry.getValue(), entry.getKey());
            linkedHashMap2.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap2;
    }

    public static final b d(h hVar) {
        c cVar = k.f34462a;
        b bVar = k.f34471m;
        return new b(bVar.f34441a, h.e(hVar.c().concat(bVar.f().c())));
    }

    public static final b e(String str) {
        c cVar = k.f34462a;
        return new b(k.f34463b, h.e(str));
    }

    public static final b f(b bVar) {
        c cVar = k.f34462a;
        return new b(k.f34462a, h.e("U".concat(bVar.f().c())));
    }

    public static b g(String string, boolean z10) {
        String strS0;
        kotlin.jvm.internal.h.g(string, "string");
        int iK0 = q.K0(string, '`', 0, 6);
        if (iK0 == -1) {
            iK0 = string.length();
        }
        int iQ0 = q.Q0(string, "/", iK0, 4);
        String str = "";
        if (iQ0 == -1) {
            strS0 = x.s0(string, "`", "");
        } else {
            String strSubstring = string.substring(0, iQ0);
            kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
            String strR0 = x.r0('/', strSubstring, '.');
            String strSubstring2 = string.substring(iQ0 + 1);
            kotlin.jvm.internal.h.f(strSubstring2, "substring(...)");
            strS0 = x.s0(strSubstring2, "`", "");
            str = strR0;
        }
        return new b(new c(str), new c(strS0), z10);
    }

    public static final boolean h(String str) {
        if (str == null) {
            return false;
        }
        State state = State.BEGINNING;
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            int i10 = f.f34451a[state.ordinal()];
            if (i10 == 1 || i10 == 2) {
                if (!Character.isJavaIdentifierStart(cCharAt)) {
                    return false;
                }
                state = State.MIDDLE;
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (cCharAt == '.') {
                    state = State.AFTER_DOT;
                } else if (!Character.isJavaIdentifierPart(cCharAt)) {
                    return false;
                }
            }
        }
        return state != State.AFTER_DOT;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    public static final c i(c cVar, c prefix) {
        kotlin.jvm.internal.h.g(cVar, "<this>");
        kotlin.jvm.internal.h.g(prefix, "prefix");
        if (!cVar.equals(prefix) && !prefix.d()) {
            String strB = cVar.b();
            String strB2 = prefix.b();
            if (x.v0(strB, strB2, false) && strB.charAt(strB2.length()) == '.') {
                if (!prefix.d()) {
                    if (cVar.equals(prefix)) {
                        c ROOT = c.c;
                        kotlin.jvm.internal.h.f(ROOT, "ROOT");
                        return ROOT;
                    }
                    String strSubstring = cVar.b().substring(prefix.b().length() + 1);
                    kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
                    return new c(strSubstring);
                }
            }
        } else if (!prefix.d()) {
            if (cVar.equals(prefix)) {
                c ROOT2 = c.c;
                kotlin.jvm.internal.h.f(ROOT2, "ROOT");
                return ROOT2;
            }
            String strSubstring2 = cVar.b().substring(prefix.b().length() + 1);
            kotlin.jvm.internal.h.f(strSubstring2, "substring(...)");
            return new c(strSubstring2);
        }
        return cVar;
    }

    public static b j(c topLevelFqName) {
        kotlin.jvm.internal.h.g(topLevelFqName, "topLevelFqName");
        c cVarE = topLevelFqName.e();
        h hVarF = topLevelFqName.f();
        kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
        return new b(cVarE, hVarF);
    }
}
