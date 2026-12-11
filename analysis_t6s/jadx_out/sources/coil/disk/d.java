package coil.disk;

import java.io.Closeable;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f14261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14262b;
    public final /* synthetic */ f c;

    public d(f fVar, c cVar) {
        this.c = fVar;
        this.f14261a = cVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f14262b) {
            return;
        }
        this.f14262b = true;
        f fVar = this.c;
        synchronized (fVar) {
            c cVar = this.f14261a;
            int i3 = cVar.f14259h - 1;
            cVar.f14259h = i3;
            if (i3 == 0 && cVar.f14257f) {
                Regex regex = f.f14263q;
                fVar.w(cVar);
            }
        }
    }
}
