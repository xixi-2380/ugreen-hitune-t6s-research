package p235s8;

import C8.d;
import Ob.h;
import Q8.l;
import Z5.s;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import com.polidea.rxandroidble3.exceptions.BleCharacteristicNotFoundException;
import com.topstep.fitcloud.sdk.exception.FcFormatException;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Pair;
import p149l8.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f37646b = new e(0);
    public static final e c = new e(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f37647d = new e(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f37648e = new e(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f37649f = new e(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f37650g = new e(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37651a;

    public /* synthetic */ e(int i3) {
        this.f37651a = i3;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        switch (this.f37651a) {
            case 0:
                s it = (s) obj;
                kotlin.jvm.internal.h.g(it, "it");
                return it.a(g.f37654f);
            case 1:
                BluetoothGattService it2 = (BluetoothGattService) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                UUID uuid = g.f37655g;
                if (it2.getCharacteristic(uuid) == null) {
                    throw new BleCharacteristicNotFoundException(uuid);
                }
                UUID uuid2 = g.f37656h;
                BluetoothGattCharacteristic characteristic = it2.getCharacteristic(uuid2);
                if (characteristic != null) {
                    return characteristic;
                }
                throw new BleCharacteristicNotFoundException(uuid2);
            case 2:
                a it3 = (a) obj;
                kotlin.jvm.internal.h.g(it3, "it");
                byte[] bArr = it3.c;
                if (bArr == null || bArr.length < 2) {
                    throw new FcFormatException(it3);
                }
                return new Pair(Integer.valueOf(bArr[0] & 255), Integer.valueOf(bArr[1] & 255));
            case 3:
                a it4 = (a) obj;
                kotlin.jvm.internal.h.g(it4, "it");
                byte[] bArr2 = it4.c;
                if (bArr2 == null || bArr2.length < 2) {
                    throw new FcFormatException(it4);
                }
                return Integer.valueOf(bArr2[0] != 0 ? bArr2[1] : (byte) 0);
            case 4:
                a it5 = (a) obj;
                kotlin.jvm.internal.h.g(it5, "it");
                byte[] bArr3 = it5.c;
                if (bArr3 == null || bArr3.length < 7) {
                    throw new FcFormatException(it5);
                }
                int i3 = bArr3[0] & 255;
                int i10 = bArr3[1] & 255;
                int iD = l.d(bArr3, 2, 2, true);
                return new d(i3, i10 == 0 ? new C8.e(0, iD, l.d(bArr3, 4, 2, true), bArr3[6] & 255) : new C8.e(1, iD, iD, 0));
            default:
                a it6 = (a) obj;
                kotlin.jvm.internal.h.g(it6, "it");
                byte[] bArr4 = it6.c;
                if (bArr4 == null || bArr4.length == 0) {
                    throw new FcFormatException(it6);
                }
                ArrayList arrayList = new ArrayList();
                for (byte b10 : bArr4) {
                    arrayList.add(Integer.valueOf(b10 & 255));
                }
                return arrayList;
        }
    }
}
