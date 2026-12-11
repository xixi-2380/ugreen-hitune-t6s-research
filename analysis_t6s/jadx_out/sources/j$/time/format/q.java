package j$.time.format;

import j$.time.chrono.Chronology;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j$.time.temporal.q f33311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextStyle f33312b;
    public final z c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile i f33313d;

    public q(j$.time.temporal.q qVar, TextStyle textStyle, z zVar) {
        this.f33311a = qVar;
        this.f33312b = textStyle;
        this.c = zVar;
    }

    @Override // j$.time.format.e
    public final boolean r(w wVar, StringBuilder sb2) {
        String strD;
        Long lA = wVar.a(this.f33311a);
        DateTimeFormatter dateTimeFormatter = wVar.f33332b;
        if (lA == null) {
            return false;
        }
        Chronology chronology = (Chronology) wVar.f33331a.d(j$.time.temporal.r.f33387b);
        if (chronology == null || chronology == j$.time.chrono.q.f33224d) {
            strD = this.c.d(this.f33311a, lA.longValue(), this.f33312b, dateTimeFormatter.f33261b);
        } else {
            strD = this.c.c(chronology, this.f33311a, lA.longValue(), this.f33312b, dateTimeFormatter.f33261b);
        }
        if (strD != null) {
            sb2.append(strD);
            return true;
        }
        if (this.f33313d == null) {
            this.f33313d = new i(this.f33311a, 1, 19, C.NORMAL);
        }
        return this.f33313d.r(wVar, sb2);
    }

    @Override // j$.time.format.e
    public final int z(u uVar, CharSequence charSequence, int i3) {
        Iterator itF;
        z zVar = this.c;
        j$.time.temporal.q qVar = this.f33311a;
        int length = charSequence.length();
        if (i3 >= 0 && i3 <= length) {
            boolean z10 = uVar.c;
            DateTimeFormatter dateTimeFormatter = uVar.f33324a;
            TextStyle textStyle = z10 ? this.f33312b : null;
            Chronology chronology = uVar.c().c;
            if (chronology == null && (chronology = uVar.f33324a.f33263e) == null) {
                chronology = j$.time.chrono.q.f33224d;
            }
            Chronology chronology2 = chronology;
            if (chronology2 == null || chronology2 == j$.time.chrono.q.f33224d) {
                itF = zVar.f(qVar, textStyle, dateTimeFormatter.f33261b);
            } else {
                itF = zVar.e(chronology2, qVar, textStyle, dateTimeFormatter.f33261b);
            }
            Iterator it = itF;
            if (it != null) {
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String str = (String) entry.getKey();
                    if (uVar.g(str, 0, charSequence, i3, str.length())) {
                        return uVar.f(this.f33311a, ((Long) entry.getValue()).longValue(), i3, str.length() + i3);
                    }
                }
                if (qVar == j$.time.temporal.a.ERA && !uVar.c) {
                    for (j$.time.chrono.k kVar : chronology2.y()) {
                        String string = kVar.toString();
                        if (uVar.g(string, 0, charSequence, i3, string.length())) {
                            return uVar.f(this.f33311a, kVar.getValue(), i3, string.length() + i3);
                        }
                    }
                }
                if (uVar.c) {
                    return ~i3;
                }
            }
            if (this.f33313d == null) {
                this.f33313d = new i(this.f33311a, 1, 19, C.NORMAL);
            }
            return this.f33313d.z(uVar, charSequence, i3);
        }
        throw new IndexOutOfBoundsException();
    }

    public final String toString() {
        TextStyle textStyle = TextStyle.FULL;
        j$.time.temporal.q qVar = this.f33311a;
        TextStyle textStyle2 = this.f33312b;
        if (textStyle2 == textStyle) {
            return "Text(" + qVar + ")";
        }
        return "Text(" + qVar + "," + textStyle2 + ")";
    }
}
