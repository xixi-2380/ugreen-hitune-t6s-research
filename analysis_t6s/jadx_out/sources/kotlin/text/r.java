package kotlin.text;

import androidx.appcompat.widget.d1;
import androidx.core.view.C0878i0;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class r extends J.c {
    public static String i0(String str) throws IOException {
        int length;
        Comparable comparable;
        String strSubstring;
        kotlin.jvm.internal.h.g(str, "<this>");
        List listD0 = kotlin.sequences.m.d0(new C0878i0(str, 6));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (!q.N0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(arrayList));
        Iterator it = arrayList.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!F0.a.L(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList2.add(Integer.valueOf(length));
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listD0.size();
        int iA0 = kotlin.collections.t.a0(listD0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listD0) {
            int i3 = length + 1;
            if (length < 0) {
                kotlin.collections.t.g0();
                throw null;
            }
            String str3 = (String) obj2;
            if ((length == 0 || length == iA0) && q.N0(str3)) {
                strSubstring = null;
            } else {
                kotlin.jvm.internal.h.g(str3, "<this>");
                if (iIntValue < 0) {
                    throw new IllegalArgumentException(d1.m(iIntValue, "Requested character count ", " is less than zero.").toString());
                }
                int length4 = str3.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                strSubstring = str3.substring(length4);
                kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
            }
            if (strSubstring != null) {
                arrayList3.add(strSubstring);
            }
            length = i3;
        }
        StringBuilder sb2 = new StringBuilder(length3);
        kotlin.collections.s.H0(arrayList3, sb2, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, null, null, null, 124);
        return sb2.toString();
    }

    public static String j0(String str) throws IOException {
        kotlin.jvm.internal.h.g(str, "<this>");
        if (q.N0("|")) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List listD0 = kotlin.sequences.m.d0(new C0878i0(str, 6));
        int length = str.length();
        listD0.size();
        int iA0 = kotlin.collections.t.a0(listD0);
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        for (Object obj : listD0) {
            int i10 = i3 + 1;
            String strSubstring = null;
            if (i3 < 0) {
                kotlin.collections.t.g0();
                throw null;
            }
            String str2 = (String) obj;
            if ((i3 != 0 && i3 != iA0) || !q.N0(str2)) {
                int length2 = str2.length();
                int i11 = 0;
                while (true) {
                    if (i11 >= length2) {
                        i11 = -1;
                        break;
                    }
                    if (!F0.a.L(str2.charAt(i11))) {
                        break;
                    }
                    i11++;
                }
                if (i11 != -1 && x.u0(i11, str2, "|", false)) {
                    strSubstring = str2.substring("|".length() + i11);
                    kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
                }
                if (strSubstring == null) {
                    strSubstring = str2;
                }
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
            i3 = i10;
        }
        StringBuilder sb2 = new StringBuilder(length);
        kotlin.collections.s.H0(arrayList, sb2, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, null, null, null, 124);
        return sb2.toString();
    }
}
