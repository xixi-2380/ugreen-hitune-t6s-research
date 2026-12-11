package p143l0;

import android.util.Base64;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35426b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f35427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35428e;

    public c(String str, String str2, String str3, List list) {
        str.getClass();
        this.f35425a = str;
        str2.getClass();
        this.f35426b = str2;
        this.c = str3;
        list.getClass();
        this.f35427d = list;
        this.f35428e = str + "-" + str2 + "-" + str3;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f35425a + ", mProviderPackage: " + this.f35426b + ", mQuery: " + this.c + ", mCertificates:");
        int i3 = 0;
        while (true) {
            List list = this.f35427d;
            if (i3 >= list.size()) {
                sb2.append("}mCertificatesArray: 0");
                return sb2.toString();
            }
            sb2.append(" [");
            List list2 = (List) list.get(i3);
            for (int i10 = 0; i10 < list2.size(); i10++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString((byte[]) list2.get(i10), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
            i3++;
        }
    }
}
