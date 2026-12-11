package p047d8;

import A8.a;
import B8.c;
import Nb.o;
import Ob.h;
import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import com.topstep.fitcloud.sdk.exception.FcFormatException;
import io.reactivex.rxjava3.internal.operators.observable.O;
import io.reactivex.rxjava3.schedulers.e;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f30110b = new d(0);
    public static final d c = new d(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f30111d = new d(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f30112e = new d(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f30113f = new d(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f30114g = new d(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30115a;

    public /* synthetic */ d(int i3) {
        this.f30115a = i3;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        switch (this.f30115a) {
            case 0:
                a it = (a) obj;
                kotlin.jvm.internal.h.g(it, "it");
                Object obj2 = it.f136b;
                kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type com.topstep.fitcloud.sdk.v2.model.settings.FcBatteryStatus");
                return (c) obj2;
            case 1:
                Throwable throwable = (Throwable) obj;
                kotlin.jvm.internal.h.g(throwable, "throwable");
                return throwable instanceof BleDisconnectedException ? o.f(throwable) : o.s(7500L, TimeUnit.MILLISECONDS, e.f33111b);
            case 2:
                o it2 = (o) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                return it2.g(c, Integer.MAX_VALUE);
            case 3:
                p149l8.a it3 = (p149l8.a) obj;
                kotlin.jvm.internal.h.g(it3, "it");
                byte[] bArr = it3.c;
                if (bArr == null || bArr.length < 3) {
                    throw new FcFormatException(it3);
                }
                return new c(bArr[0] == 1, bArr[1], bArr[2]);
            case 4:
                Throwable throwable2 = (Throwable) obj;
                kotlin.jvm.internal.h.g(throwable2, "throwable");
                return throwable2 instanceof BleDisconnectedException ? O.f32875a : o.s(7500L, TimeUnit.MILLISECONDS, e.f33111b);
            default:
                o it4 = (o) obj;
                kotlin.jvm.internal.h.g(it4, "it");
                return it4.g(f30113f, Integer.MAX_VALUE);
        }
    }
}
