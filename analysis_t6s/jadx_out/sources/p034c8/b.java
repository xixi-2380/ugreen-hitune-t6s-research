package p034c8;

import L8.c;
import Nb.AbstractC0241a;
import androidx.compose.ui.graphics.C0740x;
import io.reactivex.rxjava3.internal.operators.observable.J;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements L8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p100h8.b f14150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f14151b;

    public b(p100h8.b operation, c cVar) {
        h.g(operation, "operation");
        this.f14150a = operation;
        this.f14151b = cVar;
    }

    @Override // L8.b
    public final AbstractC0241a a(c cVar, p115i8.b connection) {
        h.g(connection, "connection");
        J j = new J(connection.a(this.f14150a));
        return this.f14151b == null ? j : j.e(new O8.b(3000L, new C0740x(17), 0));
    }
}
