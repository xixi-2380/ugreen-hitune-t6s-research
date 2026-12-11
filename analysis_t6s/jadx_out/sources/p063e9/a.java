package p063e9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new p059e4.a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30263b;
    public final String c;

    public a(String languageCode, String name, String remark) {
        h.g(languageCode, "languageCode");
        h.g(name, "name");
        h.g(remark, "remark");
        this.f30262a = languageCode;
        this.f30263b = name;
        this.c = remark;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return h.b(this.f30262a, aVar.f30262a) && h.b(this.f30263b, aVar.f30263b) && h.b(this.c, aVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + o.d(this.f30262a.hashCode() * 31, 31, this.f30263b);
    }

    public final String toString() {
        return d1.p(this.c, ")", d.o("LanguageText(languageCode=", this.f30262a, ", name=", this.f30263b, ", remark="));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i3) {
        h.g(dest, "dest");
        dest.writeString(this.f30262a);
        dest.writeString(this.f30263b);
        dest.writeString(this.c);
    }
}
