package p264v9;

import D0.c;
import androidx.compose.foundation.text.o;
import com.ugreen.db.room.base.db.AppDatabase;
import java.util.UUID;
import kotlin.jvm.internal.h;
import p281x9.C2185a;
import p281x9.b;
import p281x9.d;
import p281x9.e;
import p281x9.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f37953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37954b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f37956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f37957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f37958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f37959h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j f37960i;
    public final b j;

    public a(long j, String uuid, String userId, String name, String str, String str2, String str3, e status, j type, b bVar) {
        h.g(uuid, "uuid");
        h.g(userId, "userId");
        h.g(name, "name");
        h.g(status, "status");
        h.g(type, "type");
        this.f37953a = j;
        this.f37954b = uuid;
        this.c = userId;
        this.f37955d = name;
        this.f37956e = str;
        this.f37957f = str2;
        this.f37958g = str3;
        this.f37959h = status;
        this.f37960i = type;
        this.j = bVar;
    }

    public static a a(a aVar, long j, String str, String str2, String str3, String str4, j jVar, int i3) {
        long j2 = (i3 & 1) != 0 ? aVar.f37953a : j;
        String uuid = aVar.f37954b;
        String userId = (i3 & 4) != 0 ? aVar.c : str;
        String name = (i3 & 8) != 0 ? aVar.f37955d : str2;
        String str5 = aVar.f37956e;
        String str6 = (i3 & 32) != 0 ? aVar.f37957f : str3;
        String str7 = (i3 & 64) != 0 ? aVar.f37958g : str4;
        e status = aVar.f37959h;
        j type = (i3 & 256) != 0 ? aVar.f37960i : jVar;
        b bVar = aVar.j;
        aVar.getClass();
        h.g(uuid, "uuid");
        h.g(userId, "userId");
        h.g(name, "name");
        h.g(status, "status");
        h.g(type, "type");
        return new a(j2, uuid, userId, name, str5, str6, str7, status, type, bVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f37953a == aVar.f37953a && h.b(this.f37954b, aVar.f37954b) && h.b(this.c, aVar.c) && h.b(this.f37955d, aVar.f37955d) && h.b(this.f37956e, aVar.f37956e) && h.b(this.f37957f, aVar.f37957f) && h.b(this.f37958g, aVar.f37958g) && h.b(this.f37959h, aVar.f37959h) && h.b(this.f37960i, aVar.f37960i) && h.b(this.j, aVar.j);
    }

    public final int hashCode() {
        int iD = o.d(o.d(o.d(Long.hashCode(this.f37953a) * 31, 31, this.f37954b), 31, this.c), 31, this.f37955d);
        String str = this.f37956e;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f37957f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f37958g;
        int iHashCode3 = (this.f37960i.hashCode() + ((this.f37959h.hashCode() + ((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31)) * 31;
        b bVar = this.j;
        return iHashCode3 + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DevicesEntity(id=");
        sb2.append(this.f37953a);
        sb2.append(", uuid=");
        sb2.append(this.f37954b);
        c.C(sb2, ", userId=", this.c, ", name=", this.f37955d);
        c.C(sb2, ", mac=", this.f37956e, ", productSerialNo=", this.f37957f);
        sb2.append(", deviceUniqueCode=");
        sb2.append(this.f37958g);
        sb2.append(", status=");
        sb2.append(this.f37959h);
        sb2.append(", type=");
        sb2.append(this.f37960i);
        sb2.append(", extra=");
        sb2.append(this.j);
        sb2.append(")");
        return sb2.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(String str, String str2, String str3, String str4, String str5, j jVar, b bVar, int i3) {
        String string = UUID.randomUUID().toString();
        if ((i3 & 4) != 0) {
            AppDatabase.Companion.getClass();
            str = AppDatabase.userId;
        }
        this(0L, string, str, str2, str3, (i3 & 32) != 0 ? "" : str4, (i3 & 64) != 0 ? "" : str5, d.f38434b, jVar, (i3 & 512) != 0 ? C2185a.c : bVar);
    }
}
