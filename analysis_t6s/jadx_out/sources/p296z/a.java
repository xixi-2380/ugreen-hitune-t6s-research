package p296z;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b;
import java.util.List;
import kotlin.collections.AbstractC1936f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends AbstractC1936f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f39426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39427b;
    public final int c;

    public a(b bVar, int i3, int i10) {
        this.f39426a = bVar;
        this.f39427b = i3;
        ve.a.s(i3, i10, bVar.size());
        this.c = i10 - i3;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        ve.a.q(i3, this.c);
        return this.f39426a.get(this.f39427b + i3);
    }

    @Override // kotlin.collections.AbstractC1931a
    public final int getSize() {
        return this.c;
    }

    @Override // kotlin.collections.AbstractC1936f, java.util.List
    public final List subList(int i3, int i10) {
        ve.a.s(i3, i10, this.c);
        int i11 = this.f39427b;
        return new a(this.f39426a, i3 + i11, i11 + i10);
    }
}
