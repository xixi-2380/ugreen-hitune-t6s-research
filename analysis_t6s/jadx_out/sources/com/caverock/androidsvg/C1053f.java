package com.caverock.androidsvg;

/* JADX INFO: renamed from: com.caverock.androidsvg.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1053f implements InterfaceC1049d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19761a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.caverock.androidsvg.InterfaceC1049d
    public final boolean a(W w) {
        switch (this.f19761a) {
            case 0:
                return !(w instanceof U) || ((U) w).getChildren().size() == 0;
            case 1:
                return w.f19745b == null;
            default:
                return false;
        }
    }

    public final String toString() {
        switch (this.f19761a) {
            case 0:
                return "empty";
            case 1:
                return "root";
            default:
                return "target";
        }
    }
}
