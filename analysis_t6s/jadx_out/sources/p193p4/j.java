package p193p4;

import C4.AbstractC0166a;
import java.util.Collections;
import java.util.List;
import p182o4.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f37049b;

    public /* synthetic */ j(List list, int i3) {
        this.f37048a = i3;
        this.f37049b = list;
    }

    @Override // p182o4.e
    public final int e(long j) {
        switch (this.f37048a) {
            case 0:
                return j < 0 ? 0 : -1;
            default:
                return -1;
        }
    }

    @Override // p182o4.e
    public final List h(long j) {
        switch (this.f37048a) {
            case 0:
                return j >= 0 ? this.f37049b : Collections.EMPTY_LIST;
            default:
                return this.f37049b;
        }
    }

    @Override // p182o4.e
    public final long m(int i3) {
        switch (this.f37048a) {
            case 0:
                AbstractC0166a.e(i3 == 0);
                break;
        }
        return 0L;
    }

    @Override // p182o4.e
    public final int p() {
        switch (this.f37048a) {
        }
        return 1;
    }
}
