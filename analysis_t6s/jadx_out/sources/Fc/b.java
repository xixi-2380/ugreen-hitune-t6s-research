package Fc;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.text.x;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f2071a = s.I0(t.b0('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f2072b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listB0 = t.b0("Boolean", "Z", "Char", "C", "Byte", "B", "Short", "S", "Int", "I", "Float", "F", "Long", "J", "Double", "D");
        int I10 = com.ugreen.unisdk.h6magic.custom.ota.a.I(0, listB0.size() - 1, 2);
        if (I10 >= 0) {
            int i3 = 0;
            while (true) {
                StringBuilder sb2 = new StringBuilder();
                String str = f2071a;
                sb2.append(str);
                sb2.append('/');
                sb2.append((String) listB0.get(i3));
                int i10 = i3 + 1;
                linkedHashMap.put(sb2.toString(), listB0.get(i10));
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append('/');
                linkedHashMap.put(d1.p((String) listB0.get(i3), "Array", sb3), "[" + ((String) listB0.get(i10)));
                if (i3 == I10) {
                    break;
                } else {
                    i3 += 2;
                }
            }
        }
        linkedHashMap.put(f2071a + "/Unit", "V");
        a(linkedHashMap, "Any", "java/lang/Object");
        a(linkedHashMap, "Nothing", "java/lang/Void");
        a(linkedHashMap, "Annotation", "java/lang/annotation/Annotation");
        for (String str2 : t.b0("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            a(linkedHashMap, str2, "java/lang/" + str2);
        }
        for (String str3 : t.b0("Iterator", "Collection", "List", "Set", "Map", "ListIterator")) {
            a(linkedHashMap, D0.c.k("collections/", str3), "java/util/" + str3);
            a(linkedHashMap, "collections/Mutable" + str3, "java/util/" + str3);
        }
        a(linkedHashMap, "collections/Iterable", "java/lang/Iterable");
        a(linkedHashMap, "collections/MutableIterable", "java/lang/Iterable");
        a(linkedHashMap, "collections/Map.Entry", "java/util/Map$Entry");
        a(linkedHashMap, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int i11 = 0; i11 < 23; i11++) {
            String strB = B.b(i11, "Function");
            StringBuilder sb4 = new StringBuilder();
            String str4 = f2071a;
            sb4.append(str4);
            sb4.append("/jvm/functions/Function");
            sb4.append(i11);
            a(linkedHashMap, strB, sb4.toString());
            a(linkedHashMap, "reflect/KFunction" + i11, str4 + "/reflect/KFunction");
        }
        for (String str5 : t.b0("Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum")) {
            a(linkedHashMap, o.m(str5, ".Companion"), androidx.media3.common.d.k(new StringBuilder(), f2071a, "/jvm/internal/", str5, "CompanionObject"));
        }
        f2072b = linkedHashMap;
    }

    public static final void a(LinkedHashMap linkedHashMap, String str, String str2) {
        linkedHashMap.put(f2071a + '/' + str, "L" + str2 + ';');
    }

    public static final String b(String classId) {
        kotlin.jvm.internal.h.g(classId, "classId");
        String str = (String) f2072b.get(classId);
        if (str != null) {
            return str;
        }
        return "L" + x.r0('.', classId, '$') + ';';
    }
}
