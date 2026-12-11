package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class h implements T0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteProgram f13683a;

    public h(SQLiteProgram delegate) {
        kotlin.jvm.internal.h.g(delegate, "delegate");
        this.f13683a = delegate;
    }

    @Override // T0.c
    public final void H(int i3, String value) {
        kotlin.jvm.internal.h.g(value, "value");
        this.f13683a.bindString(i3, value);
    }

    @Override // T0.c
    public final void L(int i3, long j) {
        this.f13683a.bindLong(i3, j);
    }

    @Override // T0.c
    public final void O(int i3, byte[] bArr) {
        this.f13683a.bindBlob(i3, bArr);
    }

    @Override // T0.c
    public final void V(double d10, int i3) {
        this.f13683a.bindDouble(i3, d10);
    }

    @Override // T0.c
    public final void W(int i3) {
        this.f13683a.bindNull(i3);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f13683a.close();
    }
}
