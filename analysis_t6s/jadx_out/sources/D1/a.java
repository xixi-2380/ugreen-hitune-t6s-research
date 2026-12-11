package D1;

import java.util.List;
import p298z1.h;
import p298z1.l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends Ac.c {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(List list, int i3) {
        super(list, 1);
        this.c = i3;
    }

    @Override // D1.g
    public final p298z1.d L0() {
        switch (this.c) {
            case 0:
                return new p298z1.e((List) this.f158b, 0);
            case 1:
                return new h((List) this.f158b, 0);
            case 2:
                return new p298z1.e((List) this.f158b, 1);
            case 3:
                return new h((List) this.f158b, 1);
            case 4:
                return new h((List) this.f158b, 2);
            case 5:
                return new l((List) this.f158b);
            default:
                return new p298z1.e((List) this.f158b, 2);
        }
    }
}
