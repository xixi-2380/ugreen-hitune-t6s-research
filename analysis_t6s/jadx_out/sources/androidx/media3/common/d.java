package androidx.media3.common;

import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.parser.JSONLexerBase;
import com.alibaba.fastjson.parser.JSONScanner;
import com.aliyun.alink.h2.api.CompletableListener;
import com.aliyun.alink.h2.api.H2ClientException;
import com.aliyun.alink.linksdk.cmp.core.base.CmpError;
import com.aliyun.alink.linksdk.tools.ALog;
import com.baidu.platform.comjni.map.basemap.NABaseMap;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d {
    public static void A(String str, String str2, StringBuilder sb2) {
        sb2.append(str + str2);
    }

    public static void B(StringBuilder sb2, int i3, String str, int i10, String str2) {
        sb2.append(i3);
        sb2.append(str);
        sb2.append(i10);
        sb2.append(str2);
    }

    public static void C(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        ALog.d(str2, sb2.toString());
    }

    public static boolean D(String str, String str2, String str3, String str4) {
        ALog.d(str3, str + str2);
        return TextUtils.isEmpty(str4);
    }

    public static char a(int i3, int i10, int i11, JSONLexerBase jSONLexerBase) {
        return jSONLexerBase.charAt(i3 + i10 + i11);
    }

    public static char b(int i3, int i10, int i11, JSONScanner jSONScanner) {
        return jSONScanner.charAt(i3 + i10 + i11);
    }

    public static CmpError c(int i3, String str) {
        CmpError cmpError = new CmpError();
        cmpError.setCode(i3);
        cmpError.setMsg(str);
        return cmpError;
    }

    public static String d(int i3, String str, String str2, String str3) {
        return str + i3 + str2 + str3;
    }

    public static String e(RecyclerView recyclerView, StringBuilder sb2) {
        sb2.append(recyclerView.exceptionLabel());
        return sb2.toString();
    }

    public static String f(Object obj, String str) {
        return str + obj;
    }

    public static String g(String str, int i3, String str2, String str3, String str4) {
        return str + i3 + str2 + str3 + str4;
    }

    public static String h(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String i(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String j(String str, Type type) {
        return str + type;
    }

    public static String k(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        return sb2.toString();
    }

    public static StringBuilder l(int i3, int i10, String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i3);
        sb2.append(str2);
        sb2.append(i10);
        sb2.append(str3);
        return sb2;
    }

    public static StringBuilder m(Ne.b bVar, String str, String str2) {
        bVar.o(str);
        return new StringBuilder(str2);
    }

    public static StringBuilder n(String str, int i3, String str2, String str3, String str4) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i3);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        return sb2;
    }

    public static StringBuilder o(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        sb2.append(str5);
        return sb2;
    }

    public static StringBuilder p(String str, String str2, String str3, boolean z10, String str4) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(z10);
        sb2.append(str4);
        return sb2;
    }

    public static StringBuilder q(String str, String str2, String str3, boolean z10, boolean z11) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(z10);
        sb2.append(str2);
        sb2.append(z11);
        sb2.append(str3);
        return sb2;
    }

    public static HashMap r(String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        map.put(str, str2);
        map.put(str3, str4);
        return map;
    }

    public static LinkedHashMap s(String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(str, str2);
        return linkedHashMap;
    }

    public static void t(int i3, int i10, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(i3);
        sb2.append(str);
        sb2.append(i10);
        Log.w(str2, sb2.toString());
    }

    public static void u(int i3, SparseArray sparseArray, int i10, int i11, int i12) {
        sparseArray.append(i10, Integer.valueOf(i3));
        sparseArray.append(i12, Integer.valueOf(i11));
    }

    public static void v(NABaseMap nABaseMap) {
        nABaseMap.f19077d.readLock().unlock();
    }

    public static void w(Exception exc, StringBuilder sb2, String str) {
        sb2.append(exc.toString());
        ALog.e(str, sb2.toString());
    }

    public static void x(String str, CompletableListener completableListener) {
        completableListener.completeExceptionally(new H2ClientException(str));
    }

    public static void y(String str, String str2, String str3) {
        ALog.d(str3, str + str2);
    }

    public static void z(String str, String str2, String str3, String str4, String str5) {
        ALog.d(str5, str + str2 + str3 + str4);
    }
}
