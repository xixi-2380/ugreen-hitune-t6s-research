package kotlin.text;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f35018d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f35019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f35020b;
    public final i c;

    static {
        h hVar = h.c;
        i iVar = i.f35017a;
        f35018d = new j(false, hVar, iVar);
        new j(true, hVar, iVar);
    }

    public j(boolean z10, h bytes, i number) {
        kotlin.jvm.internal.h.g(bytes, "bytes");
        kotlin.jvm.internal.h.g(number, "number");
        this.f35019a = z10;
        this.f35020b = bytes;
        this.c = number;
    }

    public final String toString() {
        StringBuilder sbW = androidx.compose.foundation.text.o.w("HexFormat(\n    upperCase = ");
        sbW.append(this.f35019a);
        sbW.append(",\n    bytes = BytesHexFormat(\n");
        this.f35020b.a(sbW, "        ");
        sbW.append('\n');
        sbW.append("    ),");
        sbW.append('\n');
        sbW.append("    number = NumberHexFormat(");
        sbW.append('\n');
        this.c.a(sbW, "        ");
        sbW.append('\n');
        sbW.append("    )");
        sbW.append('\n');
        sbW.append(")");
        return sbW.toString();
    }
}
