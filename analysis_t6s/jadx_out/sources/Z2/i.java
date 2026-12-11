package Z2;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6496b;
    public final Map c;

    public i(int i3, int i10, Map map) {
        this.f6495a = i3;
        this.f6496b = i10;
        this.c = map;
    }

    @Override // Z2.h
    public final int e() {
        return this.f6495a;
    }

    @Override // Z2.h
    public final Map getExtras() {
        return this.c;
    }

    @Override // Z2.h
    public final int getHeight() {
        return this.f6496b;
    }
}
