package kotlin.text;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h {
    public static final h c = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f35015a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f35016b = true;

    public h() {
        if (G2.a.c("  ") || G2.a.c("") || G2.a.c("")) {
            return;
        }
        G2.a.c("");
    }

    public final void a(StringBuilder sb2, String str) {
        D0.c.v(Integer.MAX_VALUE, str, "bytesPerLine = ", ",", sb2);
        sb2.append('\n');
        sb2.append(str);
        sb2.append("bytesPerGroup = ");
        sb2.append(Integer.MAX_VALUE);
        sb2.append(",");
        sb2.append('\n');
        sb2.append(str);
        sb2.append("groupSeparator = \"");
        sb2.append("  ");
        sb2.append("\",");
        sb2.append('\n');
        sb2.append(str);
        sb2.append("byteSeparator = \"");
        sb2.append("");
        sb2.append("\",");
        sb2.append('\n');
        D0.c.C(sb2, str, "bytePrefix = \"", "", "\",");
        sb2.append('\n');
        sb2.append(str);
        sb2.append("byteSuffix = \"");
        sb2.append("");
        sb2.append("\"");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("BytesHexFormat(\n");
        a(sb2, "    ");
        sb2.append('\n');
        sb2.append(")");
        return sb2.toString();
    }
}
