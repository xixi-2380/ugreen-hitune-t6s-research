package Fc;

import androidx.compose.foundation.text.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.A;
import kotlin.collections.B;
import kotlin.collections.E;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.collections.u;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class i implements Dc.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List f2082d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f2083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f2084b;
    public final ArrayList c;

    static {
        String strI0 = s.I0(t.b0('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);
        List listB0 = t.b0(o.m(strI0, "/Any"), o.m(strI0, "/Nothing"), o.m(strI0, "/Unit"), o.m(strI0, "/Throwable"), o.m(strI0, "/Number"), o.m(strI0, "/Byte"), o.m(strI0, "/Double"), o.m(strI0, "/Float"), o.m(strI0, "/Int"), o.m(strI0, "/Long"), o.m(strI0, "/Short"), o.m(strI0, "/Boolean"), o.m(strI0, "/Char"), o.m(strI0, "/CharSequence"), o.m(strI0, "/String"), o.m(strI0, "/Comparable"), o.m(strI0, "/Enum"), o.m(strI0, "/Array"), o.m(strI0, "/ByteArray"), o.m(strI0, "/DoubleArray"), o.m(strI0, "/FloatArray"), o.m(strI0, "/IntArray"), o.m(strI0, "/LongArray"), o.m(strI0, "/ShortArray"), o.m(strI0, "/BooleanArray"), o.m(strI0, "/CharArray"), o.m(strI0, "/Cloneable"), o.m(strI0, "/Annotation"), o.m(strI0, "/collections/Iterable"), o.m(strI0, "/collections/MutableIterable"), o.m(strI0, "/collections/Collection"), o.m(strI0, "/collections/MutableCollection"), o.m(strI0, "/collections/List"), o.m(strI0, "/collections/MutableList"), o.m(strI0, "/collections/Set"), o.m(strI0, "/collections/MutableSet"), o.m(strI0, "/collections/Map"), o.m(strI0, "/collections/MutableMap"), o.m(strI0, "/collections/Map.Entry"), o.m(strI0, "/collections/MutableMap.MutableEntry"), o.m(strI0, "/collections/Iterator"), o.m(strI0, "/collections/MutableIterator"), o.m(strI0, "/collections/ListIterator"), o.m(strI0, "/collections/MutableListIterator"));
        f2082d = listB0;
        r rVarK1 = s.k1(listB0);
        int iM = E.M(u.h0(rVarK1));
        if (iM < 16) {
            iM = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM);
        Iterator it = rVarK1.iterator();
        while (true) {
            B b10 = (B) it;
            if (!b10.f33829b.hasNext()) {
                return;
            }
            A a2 = (A) b10.next();
            linkedHashMap.put((String) a2.f33827b, Integer.valueOf(a2.f33826a));
        }
    }

    public i(String[] strings, Set localNameIndices, ArrayList arrayList) {
        kotlin.jvm.internal.h.g(strings, "strings");
        kotlin.jvm.internal.h.g(localNameIndices, "localNameIndices");
        this.f2083a = strings;
        this.f2084b = localNameIndices;
        this.c = arrayList;
    }

    @Override // Dc.f
    public final boolean a(int i3) {
        return this.f2084b.contains(Integer.valueOf(i3));
    }

    @Override // Dc.f
    public final String b(int i3) {
        return getString(i3);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    @Override // Dc.f
    public final String getString(int i3) {
        String strR0;
        JvmProtoBuf$StringTableTypes.Record record = (JvmProtoBuf$StringTableTypes.Record) this.c.get(i3);
        if (record.hasString()) {
            strR0 = record.getString();
        } else if (record.hasPredefinedIndex()) {
            List list = f2082d;
            int size = list.size();
            int predefinedIndex = record.getPredefinedIndex();
            if (predefinedIndex < 0 || predefinedIndex >= size) {
                strR0 = this.f2083a[i3];
            } else {
                strR0 = (String) list.get(record.getPredefinedIndex());
            }
        } else {
            strR0 = this.f2083a[i3];
        }
        if (record.getSubstringIndexCount() >= 2) {
            List<Integer> substringIndexList = record.getSubstringIndexList();
            kotlin.jvm.internal.h.d(substringIndexList);
            Integer num = substringIndexList.get(0);
            Integer num2 = substringIndexList.get(1);
            if (num.intValue() >= 0 && num.intValue() <= num2.intValue() && num2.intValue() <= strR0.length()) {
                strR0 = strR0.substring(num.intValue(), num2.intValue());
                kotlin.jvm.internal.h.f(strR0, "substring(...)");
            }
        }
        if (record.getReplaceCharCount() >= 2) {
            List<Integer> replaceCharList = record.getReplaceCharList();
            kotlin.jvm.internal.h.d(replaceCharList);
            Integer num3 = replaceCharList.get(0);
            Integer num4 = replaceCharList.get(1);
            kotlin.jvm.internal.h.d(strR0);
            strR0 = x.r0((char) num3.intValue(), strR0, (char) num4.intValue());
        }
        JvmProtoBuf$StringTableTypes.Record.Operation operation = record.getOperation();
        if (operation == null) {
            operation = JvmProtoBuf$StringTableTypes.Record.Operation.NONE;
        }
        int i10 = h.f2081a[operation.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                kotlin.jvm.internal.h.d(strR0);
                strR0 = x.r0('$', strR0, '.');
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (strR0.length() >= 2) {
                    strR0 = strR0.substring(1, strR0.length() - 1);
                    kotlin.jvm.internal.h.f(strR0, "substring(...)");
                }
                strR0 = x.r0('$', strR0, '.');
            }
        }
        kotlin.jvm.internal.h.d(strR0);
        return strR0;
    }
}
