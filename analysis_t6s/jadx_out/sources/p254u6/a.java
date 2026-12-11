package p254u6;

import F6.b;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.os.Build;
import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f37807a;

    static {
        HashMap map = new HashMap();
        f37807a = map;
        map.put(0, "UNKNOW");
        map.put(1, "READ");
        map.put(2, "READ_ENCRYPTED");
        map.put(4, "READ_ENCRYPTED_MITM");
        map.put(16, "WRITE");
        map.put(32, "WRITE_ENCRYPTED");
        map.put(64, "WRITE_ENCRYPTED_MITM");
        map.put(128, "WRITE_SIGNED");
        map.put(256, "WRITE_SIGNED_MITM");
        HashMap map2 = new HashMap();
        map2.put(1, "BROADCAST");
        map2.put(128, "EXTENDED_PROPS");
        map2.put(32, "INDICATE");
        map2.put(16, "NOTIFY");
        map2.put(2, "READ");
        map2.put(64, "SIGNED_WRITE");
        map2.put(8, "WRITE");
        map2.put(4, "WRITE_NO_RESPONSE");
        HashMap map3 = new HashMap();
        map3.put(0, "NA");
        map3.put(1, "READ");
        map3.put(2, "READ_ENCRYPTED");
        map3.put(4, "READ_ENCRYPTED_MITM");
        map3.put(16, "WRITE");
        map3.put(32, "WRITE_ENCRYPTED");
        map3.put(64, "WRITE_ENCRYPTED_MITM");
        map3.put(128, "WRITE_SIGNED");
        map3.put(256, "WRITE_SIGNED_MITM");
    }

    public static String a(int i3) {
        Integer numValueOf = Integer.valueOf(i3);
        HashMap map = f37807a;
        String str = (String) map.get(numValueOf);
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 32; i10++) {
            int i11 = 1 << i10;
            if ((i3 & i11) > 0) {
                arrayList.add(Integer.valueOf(i11));
            }
        }
        String strP = "";
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            strP = d1.p((String) map.get(arrayList.get(i12)), "|", o.w(strP));
        }
        return strP;
    }

    public static void b(BluetoothGatt bluetoothGatt) {
        try {
            ((Boolean) bluetoothGatt.getClass().getMethod("refresh", null).invoke(bluetoothGatt, null)).getClass();
        } catch (Exception e10) {
            b.k("refreshing device failed: " + e10.toString());
        }
    }

    public static boolean c(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        if (bluetoothGatt == null) {
            b.k("gatt cannot be null.");
            return false;
        }
        if (bluetoothGattCharacteristic == null) {
            b.k("characteristic cannot be null.");
            return false;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33) {
            int iWriteCharacteristic = bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic, bArr, bluetoothGattCharacteristic.getWriteType());
            if (iWriteCharacteristic == 0) {
                return true;
            }
            b.k(String.format(Locale.US, "writeCharacteristic failed, with code: 0x%02X", Integer.valueOf(iWriteCharacteristic)));
            return false;
        }
        bluetoothGattCharacteristic.setValue(bArr);
        boolean zWriteCharacteristic = bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic);
        if (!zWriteCharacteristic) {
            Locale locale = Locale.US;
            b.k("writeCharacteristic failed,SDK_INT=" + i3);
        }
        return zWriteCharacteristic;
    }

    public static boolean d(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, byte[] bArr) {
        if (Build.VERSION.SDK_INT < 33) {
            bluetoothGattDescriptor.setValue(bArr);
            return bluetoothGatt.writeDescriptor(bluetoothGattDescriptor);
        }
        int iWriteDescriptor = bluetoothGatt.writeDescriptor(bluetoothGattDescriptor, bArr);
        if (iWriteDescriptor == 0) {
            return true;
        }
        b.k(String.format(Locale.US, "writeDescriptor failed, with code: 0x%02X", Integer.valueOf(iWriteDescriptor)));
        return false;
    }
}
