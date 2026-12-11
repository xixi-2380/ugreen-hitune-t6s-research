package androidx.compose.ui.text.input;

import androidx.appcompat.widget.d1;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final X1.b f12343d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.f f12344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f12345b;
    public final androidx.compose.ui.text.A c;

    static {
        TextFieldValue$Companion$Saver$1 textFieldValue$Companion$Saver$1 = new Function2() { // from class: androidx.compose.ui.text.input.TextFieldValue$Companion$Saver$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.runtime.saveable.l lVar, w wVar) {
                return kotlin.collections.t.X(androidx.compose.ui.text.u.a(wVar.f12344a, androidx.compose.ui.text.u.f12427a, lVar), androidx.compose.ui.text.u.a(new androidx.compose.ui.text.A(wVar.f12345b), androidx.compose.ui.text.u.f12436m, lVar));
            }
        };
        TextFieldValue$Companion$Saver$2 textFieldValue$Companion$Saver$2 = new Function1() { // from class: androidx.compose.ui.text.input.TextFieldValue$Companion$Saver$2
            @Override // kotlin.jvm.functions.Function1
            public final w invoke(Object obj) {
                kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                X1.b bVar = androidx.compose.ui.text.u.f12427a;
                Boolean bool = Boolean.FALSE;
                androidx.compose.ui.text.f fVar = (kotlin.jvm.internal.h.b(obj2, bool) || obj2 == null) ? null : (androidx.compose.ui.text.f) ((Function1) bVar.c).invoke(obj2);
                kotlin.jvm.internal.h.d(fVar);
                Object obj3 = list.get(1);
                int i3 = androidx.compose.ui.text.A.c;
                androidx.compose.ui.text.A a2 = (kotlin.jvm.internal.h.b(obj3, bool) || obj3 == null) ? null : (androidx.compose.ui.text.A) ((Function1) androidx.compose.ui.text.u.f12436m.c).invoke(obj3);
                kotlin.jvm.internal.h.d(a2);
                return new w(fVar, a2.f12168a, (androidx.compose.ui.text.A) null);
            }
        };
        X1.b bVar = androidx.compose.runtime.saveable.k.f10893a;
        f12343d = new X1.b(15, textFieldValue$Companion$Saver$1, textFieldValue$Companion$Saver$2);
    }

    public w(androidx.compose.ui.text.f fVar, long j, androidx.compose.ui.text.A a2) {
        androidx.compose.ui.text.A a10;
        this.f12344a = fVar;
        this.f12345b = androidx.compose.ui.text.x.d(fVar.f12237a.length(), j);
        if (a2 != null) {
            a10 = new androidx.compose.ui.text.A(androidx.compose.ui.text.x.d(fVar.f12237a.length(), a2.f12168a));
        } else {
            a10 = null;
        }
        this.c = a10;
    }

    public static w a(w wVar, androidx.compose.ui.text.f fVar, long j, int i3) {
        if ((i3 & 1) != 0) {
            fVar = wVar.f12344a;
        }
        if ((i3 & 2) != 0) {
            j = wVar.f12345b;
        }
        androidx.compose.ui.text.A a2 = (i3 & 4) != 0 ? wVar.c : null;
        wVar.getClass();
        return new w(fVar, j, a2);
    }

    public static w b(w wVar, String str) {
        long j = wVar.f12345b;
        androidx.compose.ui.text.A a2 = wVar.c;
        wVar.getClass();
        return new w(new androidx.compose.ui.text.f(6, str, null), j, a2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return androidx.compose.ui.text.A.b(this.f12345b, wVar.f12345b) && kotlin.jvm.internal.h.b(this.c, wVar.c) && kotlin.jvm.internal.h.b(this.f12344a, wVar.f12344a);
    }

    public final int hashCode() {
        int iHashCode = this.f12344a.hashCode() * 31;
        int i3 = androidx.compose.ui.text.A.c;
        int iD = d1.d(iHashCode, 31, this.f12345b);
        androidx.compose.ui.text.A a2 = this.c;
        return iD + (a2 != null ? Long.hashCode(a2.f12168a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.f12344a) + "', selection=" + ((Object) androidx.compose.ui.text.A.h(this.f12345b)) + ", composition=" + this.c + ')';
    }

    public w(String str, long j, int i3) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? androidx.compose.ui.text.A.f12167b : j, (androidx.compose.ui.text.A) null);
    }

    public w(String str, long j, androidx.compose.ui.text.A a2) {
        this(new androidx.compose.ui.text.f(6, str, null), j, a2);
    }
}
