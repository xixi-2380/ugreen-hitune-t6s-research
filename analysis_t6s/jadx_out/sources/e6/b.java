package e6;

import Z1.p;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.jieli.jl_rcsp.util.CHexConver;
import io.netty.util.internal.StringUtil;
import java.util.UUID;
import okhttp3.internal.CommonHttpUrl;
import p019b6.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f30248a = CHexConver.f23459b.toCharArray();

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return TmpConstant.GROUP_ROLE_UNKNOWN;
        }
        if (!g.c.f30245d) {
            return "[...]";
        }
        int length = bArr.length;
        if (length == 0) {
            return CommonHttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        int i3 = length - 1;
        int i10 = (i3 * 2) + (length * 2);
        char[] cArr = new char[i10 + 2];
        for (int i11 = 0; i11 < length; i11++) {
            byte b10 = bArr[i11];
            int i12 = i11 * 2;
            int i13 = i12 + 1 + i12;
            char[] cArr2 = f30248a;
            cArr[i13] = cArr2[(b10 & 255) >>> 4];
            cArr[i13 + 1] = cArr2[b10 & 15];
        }
        for (int i14 = 0; i14 < i3; i14++) {
            int i15 = i14 * 2;
            int i16 = i15 + 1 + i15;
            cArr[i16 + 2] = StringUtil.COMMA;
            cArr[i16 + 3] = ' ';
        }
        cArr[0] = '[';
        cArr[i10 + 1] = ']';
        return new String(cArr);
    }

    public static String b(BluetoothGatt bluetoothGatt) {
        return bluetoothGatt == null ? "MAC=null" : c(bluetoothGatt.getDevice().getAddress());
    }

    public static String c(String str) {
        if (str == null) {
            return "MAC=null";
        }
        int i3 = g.c.f30244b;
        if (i3 == 3) {
            str = str.substring(0, 15) + "XX";
        } else if (i3 == Integer.MAX_VALUE) {
            str = "XX:XX:XX:XX:XX:XX";
        }
        return o.C("MAC='", str, "'");
    }

    public static String d(UUID uuid) {
        return g.c.c == 2 ? uuid.toString() : "...";
    }

    public static void e(String str, BluetoothGatt bluetoothGatt, int i3, int i10) {
        if (g.d(4)) {
            g.c(b(bluetoothGatt).concat(" %24s(), status=%d, value=%s"), str, Integer.valueOf(i3), Integer.valueOf(i10));
        }
    }

    public static void f(String str, BluetoothGatt bluetoothGatt, int i3, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z10) {
        if (g.d(4)) {
            g.c(b(bluetoothGatt).concat(" %24s(), status=%d, value=%s"), str, Integer.valueOf(i3), new p(bluetoothGattCharacteristic.getUuid(), bluetoothGattCharacteristic.getValue(), z10));
        }
    }

    public static void g(String str, BluetoothGatt bluetoothGatt, int i3, BluetoothGattDescriptor bluetoothGattDescriptor, boolean z10) {
        if (g.d(4)) {
            g.c(b(bluetoothGatt).concat(" %24s(), status=%d, value=%s"), str, Integer.valueOf(i3), new p(bluetoothGattDescriptor.getUuid(), bluetoothGattDescriptor.getValue(), z10));
        }
    }

    public static void h(p019b6.c cVar, long j, long j2) {
        if (g.d(3)) {
            g.a("FINISHED %s(%d) in %d ms", cVar.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(cVar)), Long.valueOf(j2 - j));
        }
    }
}
