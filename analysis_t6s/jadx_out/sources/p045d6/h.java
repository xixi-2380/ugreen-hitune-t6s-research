package p045d6;

import Nb.o;
import Z5.l;
import Z5.p;
import Z5.s;
import com.polidea.rxandroidble3.RxBleClient$State;
import com.polidea.rxandroidble3.exceptions.BleException;
import com.polidea.rxandroidble3.exceptions.BleGattException;
import com.polidea.rxandroidble3.scan.ScanCallbackType;
import io.reactivex.rxjava3.internal.operators.observable.C1875i;
import java.util.List;
import kotlin.Pair;
import p113i6.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements Ob.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30050a;

    public /* synthetic */ h(int i3) {
        this.f30050a = i3;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        switch (this.f30050a) {
            case 0:
                return o.f((BleException) obj);
            case 1:
                return Boolean.valueOf(((l) obj).f6621a);
            case 2:
                return o.f(((p) obj).f6645b);
            case 3:
                return o.f((BleGattException) obj);
            case 4:
                return new s((List) obj);
            case 5:
                o oVar = (o) obj;
                oVar.getClass();
                return new C1875i(oVar, 5);
            case 6:
                return ((g6.h) obj).f30598a.getAddress();
            case 7:
                g6.h hVar = (g6.h) obj;
                return new g6.h(hVar.f30598a, hVar.f30599b, hVar.c, hVar.f30600d, ScanCallbackType.CALLBACK_TYPE_FIRST_MATCH, hVar.f30602f);
            case 8:
                g6.h hVar2 = (g6.h) obj;
                return new g6.h(hVar2.f30598a, hVar2.f30599b, hVar2.c, hVar2.f30600d, ScanCallbackType.CALLBACK_TYPE_MATCH_LOST, hVar2.f30602f);
            case 9:
                return ((c) obj).f31081b;
            case 10:
                return Boolean.valueOf(((Long) obj).longValue() == 0);
            case 11:
                return ((Boolean) obj).booleanValue() ? RxBleClient$State.READY : RxBleClient$State.LOCATION_SERVICES_NOT_ENABLED;
            case 12:
                Object[] objArr = (Object[]) obj;
                if (objArr.length != 2) {
                    throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
                }
                Throwable error = (Throwable) objArr[0];
                int iIntValue = ((Number) objArr[1]).intValue();
                kotlin.jvm.internal.h.g(error, "error");
                return new Pair(error, Integer.valueOf(iIntValue));
            case 13:
                return byte[].class.cast(obj);
            default:
                return obj;
        }
    }

    public String toString() {
        switch (this.f30050a) {
            case 14:
                return "IdentityFunction";
            default:
                return super.toString();
        }
    }
}
