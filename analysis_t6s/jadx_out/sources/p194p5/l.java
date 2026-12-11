package p194p5;

import Ac.c;
import com.google.zxing.client.result.ParsedResultType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends c {
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37092d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, int i3) {
        super(ParsedResultType.ISBN, 15);
        this.c = i3;
        switch (i3) {
            case 1:
                super(ParsedResultType.PRODUCT, 15);
                this.f37092d = str;
                break;
            case 2:
                super(ParsedResultType.TEL, 15);
                this.f37092d = str;
                break;
            case 3:
                super(ParsedResultType.TEXT, 15);
                this.f37092d = str;
                break;
            default:
                this.f37092d = str;
                break;
        }
    }

    @Override // Ac.c
    public final String j1() {
        switch (this.c) {
            case 0:
                return this.f37092d;
            case 1:
                return this.f37092d;
            case 2:
                StringBuilder sb2 = new StringBuilder(20);
                c.t1(sb2, this.f37092d);
                return sb2.toString();
            default:
                return this.f37092d;
        }
    }
}
