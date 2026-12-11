package p045d6;

import Nb.o;
import Ob.h;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import com.polidea.rxandroidble3.exceptions.BleCannotSetCharacteristicNotificationException;
import io.reactivex.rxjava3.internal.operators.completable.a;
import io.reactivex.rxjava3.internal.operators.completable.c;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;
import io.reactivex.rxjava3.internal.operators.observable.J;
import io.reactivex.rxjava3.internal.operators.observable.N;
import io.reactivex.rxjava3.internal.operators.single.b;
import io.reactivex.rxjava3.subjects.f;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30072b;

    public /* synthetic */ q(Object obj, int i3) {
        this.f30071a = i3;
        this.f30072b = obj;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        int i3 = this.f30071a;
        int i10 = 2;
        int i11 = 3;
        Object obj2 = this.f30072b;
        switch (i3) {
            case 0:
                return new c(new BleCannotSetCharacteristicNotificationException((BluetoothGattCharacteristic) obj2, 3, (Throwable) obj), i10);
            case 1:
                o oVar = (o) obj;
                a aVar = new a((J) obj2, io.reactivex.rxjava3.internal.functions.c.f32735f, i11);
                oVar.getClass();
                return new N(oVar, aVar);
            case 2:
                f fVar = (f) obj2;
                List listAsList = Arrays.asList(fVar.k(new h(13)), ((o) obj).r(fVar));
                Objects.requireNonNull(listAsList, "sources is null");
                return new C1869c(listAsList, 0);
            default:
                return new b(new com.facebook.imagepipeline.cache.c((BluetoothGatt) obj2, i11), 4);
        }
    }
}
