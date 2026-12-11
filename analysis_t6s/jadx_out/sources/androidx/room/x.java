package androidx.room;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.C2122k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.coroutines.h f13648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2122k f13649b;
    public final /* synthetic */ RoomDatabase c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function2 f13650d;

    public x(kotlin.coroutines.h hVar, C2122k c2122k, RoomDatabase roomDatabase, Function2 function2) {
        this.f13648a = hVar;
        this.f13649b = c2122k;
        this.c = roomDatabase;
        this.f13650d = function2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2122k c2122k = this.f13649b;
        try {
            kotlinx.coroutines.D.F(this.f13648a.minusKey(kotlin.coroutines.c.f33864a), new RoomDatabaseKt$startTransactionCoroutine$2$1$1(this.c, c2122k, this.f13650d, null));
        } catch (Throwable th) {
            c2122k.h(th);
        }
    }
}
