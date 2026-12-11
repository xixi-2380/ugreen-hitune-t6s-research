package androidx.compose.foundation.text;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0698q0;
import androidx.compose.ui.graphics.C0737u;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class o {
    public static /* synthetic */ void A(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void B(StringBuilder sb2, String str, String str2, String str3) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
    }

    public static String C(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static void D(int i3, String str, String str2, String str3, StringBuilder sb2) {
        sb2.append(i3);
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        C0663c.U(sb2.toString());
        throw null;
    }

    public static float a(float f10, float f11, float f12, float f13) {
        return (f12 - (f10 * f11)) / f13;
    }

    public static int b(float f10, float f11, float f12) {
        return p078fc.b.X((f10 + f11) * f12);
    }

    public static int c(int i3, int i10, int i11) {
        return (Integer.hashCode(i3) + i10) * i11;
    }

    public static int d(int i3, int i10, String str) {
        return (str.hashCode() + i3) * i10;
    }

    public static int e(List list, int i3, int i10) {
        return (list.hashCode() + i3) * i10;
    }

    public static C0698q0 f(long j, androidx.compose.runtime.H h10) {
        return h10.b(new C0737u(j));
    }

    public static String g(char c, String str, String str2) {
        return str + c + str2;
    }

    public static String h(int i3, int i10, String str, StringBuilder sb2) {
        sb2.append(i3);
        sb2.append(str);
        sb2.append(i10);
        return sb2.toString();
    }

    public static String i(long j, String str) {
        return str + j;
    }

    public static String j(long j, String str, String str2) {
        return str + j + str2;
    }

    public static String k(Class cls, String str) {
        return str + cls;
    }

    public static String l(String str, androidx.fragment.app.H h10, String str2) {
        return str + h10 + str2;
    }

    public static String m(String str, String str2) {
        return str + str2;
    }

    public static String n(String str, String str2, Class cls) {
        return str + cls + str2;
    }

    public static String o(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String p(StringBuilder sb2, int i3, String str) {
        sb2.append(i3);
        sb2.append(str);
        return sb2.toString();
    }

    public static String q(StringBuilder sb2, int i3, String str, int i10, String str2) {
        sb2.append(i3);
        sb2.append(str);
        sb2.append(i10);
        sb2.append(str2);
        return sb2.toString();
    }

    public static String r(StringBuilder sb2, Object obj, char c) {
        sb2.append(obj);
        sb2.append(c);
        return sb2.toString();
    }

    public static String s(StringBuilder sb2, Object obj, String str) {
        sb2.append(obj);
        sb2.append(str);
        return sb2.toString();
    }

    public static String t(StringBuilder sb2, String str, char c) {
        sb2.append(str);
        sb2.append(c);
        return sb2.toString();
    }

    public static String u(StringBuilder sb2, String str, String str2, String str3) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2.toString();
    }

    public static StringBuilder v(long j, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(j);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder w(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        return sb2;
    }

    public static StringBuilder x(String str, String str2) {
        kotlin.jvm.internal.h.f(str, str2);
        return new StringBuilder();
    }

    public static kotlin.reflect.l y(Class cls, String str, String str2, int i3, kotlin.jvm.internal.l lVar) {
        return lVar.e(new MutablePropertyReference1Impl(cls, str, str2, i3));
    }

    public static void z(int i3, String str, String str2, String str3, StringBuilder sb2) {
        sb2.append(i3);
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
    }
}
