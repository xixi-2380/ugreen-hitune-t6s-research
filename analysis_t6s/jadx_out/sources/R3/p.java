package R3;

import C4.G;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class p {
    public static final Pattern c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4481a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4482b = -1;

    public final boolean a(String str) {
        Matcher matcher = c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            int i3 = G.f575a;
            int i10 = Integer.parseInt(strGroup, 16);
            int i11 = Integer.parseInt(matcher.group(2), 16);
            if (i10 <= 0 && i11 <= 0) {
                return false;
            }
            this.f4481a = i10;
            this.f4482b = i11;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final void b(p044d4.c cVar) {
        int i3 = 0;
        while (true) {
            p044d4.b[] bVarArr = cVar.f30001a;
            if (i3 >= bVarArr.length) {
                return;
            }
            p044d4.b bVar = bVarArr[i3];
            if (bVar instanceof p111i4.e) {
                p111i4.e eVar = (p111i4.e) bVar;
                if ("iTunSMPB".equals(eVar.c) && a(eVar.f31062d)) {
                    return;
                }
            } else if (bVar instanceof p111i4.j) {
                p111i4.j jVar = (p111i4.j) bVar;
                if ("com.apple.iTunes".equals(jVar.f31068b) && "iTunSMPB".equals(jVar.c) && a(jVar.f31069d)) {
                    return;
                }
            } else {
                continue;
            }
            i3++;
        }
    }
}
