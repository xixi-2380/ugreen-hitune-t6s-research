package p301z4;

import C4.G;
import com.google.android.exoplayer2.Y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y[] f39584b;
    public final b[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f39585d;

    public o(Y[] yArr, b[] bVarArr, l lVar) {
        this.f39584b = yArr;
        this.c = (b[]) bVarArr.clone();
        this.f39585d = lVar;
        this.f39583a = yArr.length;
    }

    public final boolean a(o oVar, int i3) {
        return oVar != null && G.a(this.f39584b[i3], oVar.f39584b[i3]) && G.a(this.c[i3], oVar.c[i3]);
    }

    public final boolean b(int i3) {
        return this.f39584b[i3] != null;
    }
}
