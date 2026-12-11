package androidx.activity.compose;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.D;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.l;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.channels.c f7453b = l.a(-2, 4, BufferOverflow.SUSPEND);
    public final x0 c;

    public h(kotlinx.coroutines.internal.e eVar, boolean z10, Function2 function2, i iVar) {
        this.f7452a = z10;
        this.c = D.A(eVar, null, null, new OnBackInstance$job$1(iVar, function2, this, null), 3);
    }

    public final void a() {
        this.f7453b.m(new CancellationException("onBack cancelled"), true);
        this.c.a(null);
    }
}
