package androidx.compose.ui.text;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements CharSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f12238b;
    public final List c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f12239d;

    public f(String str, List list, List list2, List list3) {
        List listY0;
        this.f12237a = str;
        this.f12238b = list;
        this.c = list2;
        this.f12239d = list3;
        if (list2 == null || (listY0 = kotlin.collections.s.Y0(list2, new P0.a(4))) == null) {
            return;
        }
        int size = listY0.size();
        int i3 = -1;
        int i10 = 0;
        while (i10 < size) {
            C0849e c0849e = (C0849e) listY0.get(i10);
            int i11 = c0849e.f12235b;
            int i12 = c0849e.c;
            if (i11 < i3) {
                throw new IllegalArgumentException("ParagraphStyle should not overlap");
            }
            if (i12 > this.f12237a.length()) {
                throw new IllegalArgumentException(androidx.compose.foundation.text.o.q(new StringBuilder("ParagraphStyle range ["), c0849e.f12235b, ", ", i12, ") is out of boundary").toString());
            }
            i10++;
            i3 = i12;
        }
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final f subSequence(int i3, int i10) {
        if (i3 > i10) {
            throw new IllegalArgumentException(("start (" + i3 + ") should be less or equal to end (" + i10 + ')').toString());
        }
        String str = this.f12237a;
        if (i3 == 0 && i10 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i3, i10);
        kotlin.jvm.internal.h.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return new f(strSubstring, g.a(this.f12238b, i3, i10), g.a(this.c, i3, i10), g.a(this.f12239d, i3, i10));
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i3) {
        return this.f12237a.charAt(i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.h.b(this.f12237a, fVar.f12237a) && kotlin.jvm.internal.h.b(this.f12238b, fVar.f12238b) && kotlin.jvm.internal.h.b(this.c, fVar.c) && kotlin.jvm.internal.h.b(this.f12239d, fVar.f12239d);
    }

    public final int hashCode() {
        int iHashCode = this.f12237a.hashCode() * 31;
        List list = this.f12238b;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.c;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.f12239d;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f12237a.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f12237a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f(int i3, String str, ArrayList arrayList) {
        List list = (i3 & 2) != 0 ? EmptyList.INSTANCE : arrayList;
        EmptyList emptyList = EmptyList.INSTANCE;
        this(str, list.isEmpty() ? null : list, emptyList.isEmpty() ? null : emptyList, null);
    }
}
