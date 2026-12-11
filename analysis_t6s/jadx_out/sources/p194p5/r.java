package p194p5;

import Ac.c;
import androidx.compose.foundation.text.o;
import com.google.zxing.client.result.ParsedResultType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class r extends c {
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f37113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f37114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f37115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final char f37116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f37117i;

    public r(String str, String str2, String str3, String str4, int i3, char c, String str5) {
        super(ParsedResultType.VIN, 15);
        this.c = str;
        this.f37112d = str2;
        this.f37113e = str3;
        this.f37114f = str4;
        this.f37115g = i3;
        this.f37116h = c;
        this.f37117i = str5;
    }

    @Override // Ac.c
    public final String j1() {
        StringBuilder sb2 = new StringBuilder(50);
        sb2.append(this.c);
        sb2.append(' ');
        sb2.append(this.f37112d);
        sb2.append(' ');
        sb2.append(this.f37113e);
        sb2.append('\n');
        String str = this.f37114f;
        if (str != null) {
            sb2.append(str);
            sb2.append(' ');
        }
        sb2.append(this.f37115g);
        sb2.append(' ');
        sb2.append(this.f37116h);
        sb2.append(' ');
        return o.t(sb2, this.f37117i, '\n');
    }
}
