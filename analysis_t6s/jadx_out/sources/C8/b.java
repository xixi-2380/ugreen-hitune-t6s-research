package C8;

import androidx.compose.foundation.text.o;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f692b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f698i;

    public b(int i3, int i10, int i11, e eVar, String toolVersion, ArrayList arrayList, int i12, int i13, int i14) {
        h.g(toolVersion, "toolVersion");
        this.f691a = i3;
        this.f692b = i10;
        this.c = i11;
        this.f693d = eVar;
        this.f694e = toolVersion;
        this.f695f = arrayList;
        this.f696g = i12;
        this.f697h = i13;
        this.f698i = i14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f691a == bVar.f691a && this.f692b == bVar.f692b && this.c == bVar.c && h.b(this.f693d, bVar.f693d) && h.b(this.f694e, bVar.f694e) && h.b(this.f695f, bVar.f695f) && this.f696g == bVar.f696g && this.f697h == bVar.f697h && this.f698i == bVar.f698i;
    }

    public final int hashCode() {
        int iA = G2.a.a(this.c, G2.a.a(this.f692b, Integer.hashCode(this.f691a) * 31));
        e eVar = this.f693d;
        int iD = o.d((iA + (eVar == null ? 0 : eVar.hashCode())) * 31, 31, this.f694e);
        List list = this.f695f;
        return Integer.hashCode(this.f698i) + G2.a.a(this.f697h, G2.a.a(this.f696g, (iD + (list != null ? list.hashCode() : 0)) * 31));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FcDialPushInfo(uiNum=");
        sb2.append(this.f691a);
        sb2.append(", uiSerial=");
        sb2.append(this.f692b);
        sb2.append(", lcd=");
        sb2.append(this.c);
        sb2.append(", shape=");
        sb2.append(this.f693d);
        sb2.append(", toolVersion=");
        sb2.append(this.f694e);
        sb2.append(", dialSpaces=");
        sb2.append(this.f695f);
        sb2.append(", currentDialNum=");
        sb2.append(this.f696g);
        sb2.append(", currentBinVersion=");
        sb2.append(this.f697h);
        sb2.append(", currentPosition=");
        return D0.c.m(sb2, this.f698i, ')');
    }
}
