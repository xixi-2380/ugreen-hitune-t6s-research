package p045d6;

import Nb.o;
import Nb.x;
import android.bluetooth.BluetoothGatt;
import com.bumptech.glide.load.resource.bitmap.y;
import com.jakewharton.rxrelay3.c;
import com.jakewharton.rxrelay3.e;
import com.polidea.rxandroidble3.exceptions.BleGattException;
import java.util.Objects;
import p206q2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f30019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1745a f30020b;
    public final i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f30021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f30022e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final y f30023f = new y(24);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y f30024g = new y(24);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y f30025h = new y(24);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f30026i = new e(new c());
    public final y j = new y(24);
    public final y k = new y(24);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final y f30027l = new y(24);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final y f30028m = new y(24);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final y f30029n = new y(24);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final h f30030o = new h(3);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final z f30031p = new z(this);

    public A(x xVar, C1745a c1745a, i iVar, a aVar) {
        this.f30019a = xVar;
        this.f30020b = c1745a;
        this.c = iVar;
        this.f30021d = aVar;
    }

    public static boolean a(y yVar, BluetoothGatt bluetoothGatt, int i3, p005a6.a aVar) {
        if (i3 == 0) {
            return false;
        }
        ((c) yVar.c).accept(new BleGattException(bluetoothGatt, i3, aVar));
        return true;
    }

    public final o b(y yVar) {
        o oVar = this.c.c;
        c cVar = (c) yVar.f19568b;
        o oVarG = ((c) yVar.c).g(this.f30030o, Integer.MAX_VALUE);
        Objects.requireNonNull(oVar, "source1 is null");
        Objects.requireNonNull(cVar, "source2 is null");
        return o.h(oVar, cVar, oVarG).g(io.reactivex.rxjava3.internal.functions.c.f32731a, 3);
    }
}
