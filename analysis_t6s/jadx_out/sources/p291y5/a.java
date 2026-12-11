package p291y5;

import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.Objects;
import p279x5.b;
import p279x5.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f39352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f39353b;
    public final c c;

    public a(b bVar, b bVar2, c cVar) {
        this.f39352a = bVar;
        this.f39353b = bVar2;
        this.c = cVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Objects.equals(this.f39352a, aVar.f39352a) && Objects.equals(this.f39353b, aVar.f39353b) && Objects.equals(this.c, aVar.c);
    }

    public final int hashCode() {
        return (Objects.hashCode(this.f39352a) ^ Objects.hashCode(this.f39353b)) ^ Objects.hashCode(this.c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[ ");
        sb2.append(this.f39352a);
        sb2.append(" , ");
        sb2.append(this.f39353b);
        sb2.append(" : ");
        c cVar = this.c;
        return o.s(sb2, cVar == null ? TmpConstant.GROUP_ROLE_UNKNOWN : Integer.valueOf(cVar.f38408a), " ]");
    }
}
