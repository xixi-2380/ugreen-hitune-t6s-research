package p278x4;

import C4.AbstractC0166a;
import java.util.Collections;
import java.util.List;
import p182o4.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f38399b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f38400a;

    public b(p182o4.b bVar) {
        this.f38400a = Collections.singletonList(bVar);
    }

    @Override // p182o4.e
    public final int e(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // p182o4.e
    public final List h(long j) {
        return j >= 0 ? this.f38400a : Collections.EMPTY_LIST;
    }

    @Override // p182o4.e
    public final long m(int i3) {
        AbstractC0166a.e(i3 == 0);
        return 0L;
    }

    @Override // p182o4.e
    public final int p() {
        return 1;
    }

    public b() {
        this.f38400a = Collections.EMPTY_LIST;
    }
}
