package p034c8;

import L8.b;
import L8.c;
import Nb.AbstractC0241a;
import Q8.f;
import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import kotlin.jvm.internal.h;
import p235s8.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BluetoothAdapter f14149b;
    public final k c;

    public a(Application context, BluetoothAdapter bluetoothAdapter, k kVar) {
        h.g(context, "context");
        this.f14148a = context;
        this.f14149b = bluetoothAdapter;
        this.c = kVar;
    }

    @Override // L8.b
    public final AbstractC0241a a(c cVar, p115i8.b connection) {
        h.g(connection, "connection");
        return new io.reactivex.rxjava3.internal.operators.completable.c(new f(3, this, cVar), 1);
    }
}
