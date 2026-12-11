package androidx.appcompat.widget;

import android.net.Uri;
import androidx.compose.runtime.C0691n;
import androidx.compose.ui.graphics.C0737u;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d1 {
    public static void A(C0691n c0691n, boolean z10, boolean z11, boolean z12, boolean z13) {
        c0691n.q(z10);
        c0691n.q(z11);
        c0691n.q(z12);
        c0691n.q(z13);
    }

    public static void B(StringBuilder sb2, String str, long j) {
        sb2.append((Object) C0737u.i(j));
        sb2.append(str);
    }

    public static void C(StringBuilder sb2, String str, long j, String str2) {
        sb2.append(str);
        sb2.append(j);
        sb2.append(str2);
    }

    public static void D(Function2 function2, C0691n c0691n, Integer num, boolean z10, boolean z11) {
        function2.invoke(c0691n, num);
        c0691n.q(z10);
        c0691n.q(z11);
    }

    public static float a(float f10, float f11, float f12, float f13) {
        return ((f10 - f11) * f12) + f13;
    }

    public static int b(int i3, float f10, int i10) {
        return (Float.hashCode(f10) + i3) * i10;
    }

    public static int c(int i3, int i10, int i11, int i12) {
        return ((i3 + i10) - i11) - i12;
    }

    public static int d(int i3, int i10, long j) {
        return (Long.hashCode(j) + i3) * i10;
    }

    public static int e(int i3, int i10, boolean z10) {
        return (Boolean.hashCode(z10) + i3) * i10;
    }

    public static int f(androidx.compose.ui.layout.G g3, long j, ArrayList arrayList, int i3, int i10) {
        arrayList.add(g3.C(j));
        return i3 + i10;
    }

    public static androidx.compose.foundation.interaction.n g(C0691n c0691n) {
        androidx.compose.foundation.interaction.n nVar = new androidx.compose.foundation.interaction.n();
        c0691n.d0(nVar);
        return nVar;
    }

    public static ClassCastException h(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    public static Object i(int i3, C0691n c0691n, boolean z10) {
        c0691n.q(z10);
        c0691n.U(i3);
        return c0691n.J();
    }

    public static Object j(C0691n c0691n, int i3, int i10) {
        c0691n.U(i3);
        c0691n.U(i10);
        return c0691n.J();
    }

    public static String k(int i3, int i10, String str, String str2) {
        return str + i3 + str2 + i10;
    }

    public static String l(int i3, int i10, String str, String str2, String str3) {
        return str + i3 + str2 + i10 + str3;
    }

    public static String m(int i3, String str, String str2) {
        return str + i3 + str2;
    }

    public static String n(Uri uri, String str) {
        return str + uri;
    }

    public static String o(String str, int i3, char c) {
        return str + i3 + c;
    }

    public static String p(String str, String str2, StringBuilder sb2) {
        sb2.append(str);
        sb2.append(str2);
        return sb2.toString();
    }

    public static String q(StringBuilder sb2, float f10, char c) {
        sb2.append(f10);
        sb2.append(c);
        return sb2.toString();
    }

    public static String r(StringBuilder sb2, int i3, String str) {
        sb2.append(str);
        sb2.append(i3);
        return sb2.toString();
    }

    public static String s(StringBuilder sb2, long j, char c) {
        sb2.append(j);
        sb2.append(c);
        return sb2.toString();
    }

    public static String t(StringBuilder sb2, Map map, char c) {
        sb2.append(map);
        sb2.append(c);
        return sb2.toString();
    }

    public static String u(StringBuilder sb2, boolean z10, char c) {
        sb2.append(z10);
        sb2.append(c);
        return sb2.toString();
    }

    public static void v(int i3, C0691n c0691n, int i10, Function2 function2) {
        c0691n.d0(Integer.valueOf(i3));
        c0691n.b(Integer.valueOf(i10), function2);
    }

    public static void w(int i3, androidx.compose.runtime.internal.a aVar, androidx.compose.runtime.x0 x0Var, C0691n c0691n, int i10) {
        aVar.invoke(x0Var, c0691n, Integer.valueOf(i3));
        c0691n.U(i10);
    }

    public static void x(int i3, Function2 function2, C0691n c0691n, boolean z10, boolean z11) {
        function2.invoke(c0691n, Integer.valueOf(i3));
        c0691n.q(z10);
        c0691n.q(z11);
    }

    public static void y(C0691n c0691n, androidx.compose.runtime.internal.a aVar, C0691n c0691n2, Integer num, int i3) {
        aVar.invoke(new androidx.compose.runtime.x0(c0691n), c0691n2, num);
        c0691n.U(i3);
    }

    public static void z(C0691n c0691n, boolean z10, boolean z11, boolean z12) {
        c0691n.q(z10);
        c0691n.q(z11);
        c0691n.q(z12);
    }
}
