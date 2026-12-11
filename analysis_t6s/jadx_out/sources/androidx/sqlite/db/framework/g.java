package androidx.sqlite.db.framework;

import android.content.Context;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements T0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13680b;
    public final Y6.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f13681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13682e;

    public g(Context context, String str, Y6.a callback) {
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(callback, "callback");
        this.f13679a = context;
        this.f13680b = str;
        this.c = callback;
        this.f13681d = kotlin.d.b(new p051dc.a() { // from class: androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$lazyDelegate$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final f invoke() {
                String str2 = this.this$0.f13680b;
                g gVar = this.this$0;
                Context context2 = gVar.f13679a;
                String str3 = gVar.f13680b;
                c cVar = new c();
                cVar.f13669a = null;
                f fVar = new f(context2, str3, cVar, gVar.c);
                fVar.setWriteAheadLoggingEnabled(this.this$0.f13682e);
                return fVar;
            }
        });
    }

    @Override // T0.b
    public final T0.a Q() {
        return ((f) this.f13681d.getValue()).a(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Lazy lazy = this.f13681d;
        if (lazy.isInitialized()) {
            ((f) lazy.getValue()).close();
        }
    }

    @Override // T0.b
    public final void setWriteAheadLoggingEnabled(boolean z10) {
        Lazy lazy = this.f13681d;
        if (lazy.isInitialized()) {
            f sQLiteOpenHelper = (f) lazy.getValue();
            kotlin.jvm.internal.h.g(sQLiteOpenHelper, "sQLiteOpenHelper");
            sQLiteOpenHelper.setWriteAheadLoggingEnabled(z10);
        }
        this.f13682e = z10;
    }
}
