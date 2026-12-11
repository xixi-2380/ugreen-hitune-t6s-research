package p191p1;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.d1;
import java.util.Map;
import kotlin.collections.E;
import kotlin.jvm.internal.h;
import p134k4.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable {

    @Deprecated
    public static final Parcelable.Creator<b> CREATOR = new f(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f36957b;

    public b(String str, Map map) {
        this.f36956a = str;
        this.f36957b = map;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return h.b(this.f36956a, bVar.f36956a) && h.b(this.f36957b, bVar.f36957b);
    }

    public final int hashCode() {
        return this.f36957b.hashCode() + (this.f36956a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Key(key=");
        sb2.append(this.f36956a);
        sb2.append(", extras=");
        return d1.t(sb2, this.f36957b, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f36956a);
        Map map = this.f36957b;
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(str2);
        }
    }

    public /* synthetic */ b(String str) {
        this(str, E.J());
    }
}
