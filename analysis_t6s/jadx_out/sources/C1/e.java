package C1;

import androidx.appcompat.widget.d1;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final e c = new e("COMPOSITION");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f547b;

    public e(String... strArr) {
        this.f546a = Arrays.asList(strArr);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x007e A[RETURN] */
    public final boolean a(int i3, String str) {
        List list = this.f546a;
        if (i3 < list.size()) {
            boolean z10 = i3 == list.size() - 1;
            String str2 = (String) list.get(i3);
            if (!str2.equals("**")) {
                boolean z11 = str2.equals(str) || str2.equals(WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD);
                if ((z10 || (i3 == list.size() - 2 && ((String) B.a(1, list)).equals("**"))) && z11) {
                    return true;
                }
            } else {
                if (z10 || !((String) list.get(i3 + 1)).equals(str)) {
                    if (!z10) {
                        int i10 = i3 + 1;
                        if (i10 >= list.size() - 1) {
                            return ((String) list.get(i10)).equals(str);
                        }
                    }
                    return true;
                }
                if (i3 == list.size() - 2 || (i3 == list.size() - 3 && ((String) B.a(1, list)).equals("**"))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int b(int i3, String str) {
        if ("__container".equals(str)) {
            return 0;
        }
        List list = this.f546a;
        if (((String) list.get(i3)).equals("**")) {
            return (i3 != list.size() - 1 && ((String) list.get(i3 + 1)).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public final boolean c(int i3, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.f546a;
        if (i3 >= list.size()) {
            return false;
        }
        return ((String) list.get(i3)).equals(str) || ((String) list.get(i3)).equals("**") || ((String) list.get(i3)).equals(WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD);
    }

    public final boolean d(int i3, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.f546a;
        return i3 < list.size() - 1 || ((String) list.get(i3)).equals("**");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (!this.f546a.equals(eVar.f546a)) {
                return false;
            }
            f fVar = this.f547b;
            f fVar2 = eVar.f547b;
            if (fVar != null) {
                return fVar.equals(fVar2);
            }
            if (fVar2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f546a.hashCode() * 31;
        f fVar = this.f547b;
        return iHashCode + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KeyPath{keys=");
        sb2.append(this.f546a);
        sb2.append(",resolved=");
        return d1.u(sb2, this.f547b != null, '}');
    }

    public e(e eVar) {
        this.f546a = new ArrayList(eVar.f546a);
        this.f547b = eVar.f547b;
    }
}
