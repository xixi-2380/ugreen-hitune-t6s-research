package com.ugreen.iot.viewModel;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.d1;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ugreen.iot.viewModel.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1641z implements Parcelable {
    public static final Parcelable.Creator<C1641z> CREATOR = new C1633q(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29292b;
    public final List c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f29294e;

    public C1641z(int i3, String content, String id2, List typeList, boolean z10) {
        kotlin.jvm.internal.h.g(content, "content");
        kotlin.jvm.internal.h.g(typeList, "typeList");
        kotlin.jvm.internal.h.g(id2, "id");
        this.f29291a = content;
        this.f29292b = i3;
        this.c = typeList;
        this.f29293d = z10;
        this.f29294e = id2;
    }

    public static C1641z a(C1641z c1641z, boolean z10, int i3) {
        String content = c1641z.f29291a;
        int i10 = c1641z.f29292b;
        List typeList = c1641z.c;
        if ((i3 & 8) != 0) {
            z10 = c1641z.f29293d;
        }
        String id2 = c1641z.f29294e;
        c1641z.getClass();
        kotlin.jvm.internal.h.g(content, "content");
        kotlin.jvm.internal.h.g(typeList, "typeList");
        kotlin.jvm.internal.h.g(id2, "id");
        return new C1641z(i10, content, id2, typeList, z10);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1641z)) {
            return false;
        }
        C1641z c1641z = (C1641z) obj;
        return kotlin.jvm.internal.h.b(this.f29291a, c1641z.f29291a) && this.f29292b == c1641z.f29292b && kotlin.jvm.internal.h.b(this.c, c1641z.c) && this.f29293d == c1641z.f29293d && kotlin.jvm.internal.h.b(this.f29294e, c1641z.f29294e);
    }

    public final int hashCode() {
        return this.f29294e.hashCode() + d1.e(androidx.compose.foundation.text.o.e(this.c, androidx.compose.foundation.text.o.c(this.f29292b, this.f29291a.hashCode() * 31, 31), 31), 31, this.f29293d);
    }

    public final String toString() {
        StringBuilder sbQ = D0.c.q("FileTypeItem(content=", this.f29292b, this.f29291a, ", contentId=", ", typeList=");
        sbQ.append(this.c);
        sbQ.append(", checked=");
        sbQ.append(this.f29293d);
        sbQ.append(", id=");
        return d1.p(this.f29294e, ")", sbQ);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i3) {
        kotlin.jvm.internal.h.g(dest, "dest");
        dest.writeString(this.f29291a);
        dest.writeInt(this.f29292b);
        List list = this.c;
        dest.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable((Parcelable) it.next(), i3);
        }
        dest.writeInt(this.f29293d ? 1 : 0);
        dest.writeString(this.f29294e);
    }
}
