package p192p2;

import Ob.g;
import Ob.i;
import Z1.e;
import android.bluetooth.BluetoothGattDescriptor;
import android.util.Log;
import androidx.appcompat.widget.d1;
import androidx.customview.widget.c;
import bleshadow.dagger.internal.b;
import com.bumptech.glide.load.engine.z;
import com.doubaosdk.doubaoagentsdk.AiAgentSdk;
import com.doubaosdk.doubaoagentsdk.callback.IFgsStateCheckCallback;
import com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback;
import com.google.common.base.p;
import com.polidea.rxandroidble3.RxBleConnection$RxBleConnectionState;
import com.polidea.rxandroidble3.exceptions.BleGattException;
import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$MemberKind;
import kotlin.reflect.jvm.internal.impl.protobuf.q;
import kotlin.reflect.jvm.internal.impl.protobuf.r;
import p083g2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements r, ISend2BtCallback, e, b, c, androidx.profileinstaller.c, a, p, i, IFgsStateCheckCallback, g, org.bouncycastle.jcajce.provider.asymmetric.x509.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static d f36971b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36972a;

    public /* synthetic */ d(int i3) {
        this.f36972a = i3;
    }

    public static int a(int i3) {
        if (i3 < 8191) {
            return 13;
        }
        if (i3 < 32767) {
            return 15;
        }
        if (i3 < 65535) {
            return 16;
        }
        if (i3 < 262143) {
            return 18;
        }
        throw new IllegalArgumentException(d1.m(i3, "Can't represent a size of ", " in Constraints"));
    }

    public static long b(int i3, int i10, int i11, int i12) {
        long j;
        int i13 = i12 == Integer.MAX_VALUE ? i11 : i12;
        int iA = a(i13);
        int i14 = i10 == Integer.MAX_VALUE ? i3 : i10;
        int iA2 = a(i14);
        if (iA + iA2 > 31) {
            throw new IllegalArgumentException(d1.l(i14, i13, "Can't represent a width of ", " and height of ", " in Constraints"));
        }
        if (iA2 == 13) {
            j = 3;
        } else if (iA2 == 18) {
            j = 1;
        } else if (iA2 == 15) {
            j = 2;
        } else {
            if (iA2 != 16) {
                throw new IllegalStateException("Should only have the provided constants.");
            }
            j = 0;
        }
        int i15 = i10 == Integer.MAX_VALUE ? 0 : i10 + 1;
        int i16 = i12 != Integer.MAX_VALUE ? i12 + 1 : 0;
        int i17 = T.a.f4776b[(int) j];
        return (((long) i15) << 33) | j | (((long) i3) << 2) | (((long) i11) << i17) | (((long) i16) << (i17 + 31));
    }

    public static long c(int i3, int i10) {
        if (i3 < 0 || i10 < 0) {
            throw new IllegalArgumentException(d1.l(i3, i10, "width(", ") and height(", ") must be >= 0").toString());
        }
        return b(i3, i3, i10, i10);
    }

    public static long e(int i3) {
        if (i3 >= 0) {
            return b(0, Integer.MAX_VALUE, i3, i3);
        }
        throw new IllegalArgumentException(d1.m(i3, "height(", ") must be >= 0").toString());
    }

    public static long f(int i3) {
        if (i3 >= 0) {
            return b(i3, i3, 0, Integer.MAX_VALUE);
        }
        throw new IllegalArgumentException(d1.m(i3, "width(", ") must be >= 0").toString());
    }

    @Override // Ob.g
    public void accept(Object obj) {
        com.ugreen.unisdk.h6magic.custom.ota.a.V(new OnErrorNotImplementedException((Throwable) obj));
    }

    @Override // com.google.common.base.p
    public Object apply(Object obj) {
        return Long.valueOf(((AtomicLong) obj).get());
    }

    @Override // p083g2.a
    public Object create() {
        return new z();
    }

    @Override // androidx.profileinstaller.c
    public void d() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.r
    public q findValueByNumber(int i3) {
        return ProtoBuf$MemberKind.valueOf(i3);
    }

    @Override // p123j1.a
    public Object get() {
        byte[] bArr = BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE;
        p289y3.a.n(bArr);
        return bArr;
    }

    @Override // androidx.profileinstaller.c
    public void h(int i3, Object obj) {
        String str;
        switch (i3) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i3 == 6 || i3 == 7 || i3 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IFgsStateCheckCallback
    public void onFgsCheckSuccess() {
        AiAgentSdk.getInstance().getAgent().connectLp();
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback
    public void onSendFailed(String str, int i3) {
        p169n2.a.b("StbAgentImpl", "onIotConnected onSendFailed..." + str + " errorCode ==> " + i3);
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback
    public void onSendSuccess() {
        p169n2.a.b("StbAgentImpl", "onIotConnected onSendSuccess...");
    }

    @Override // Ob.i
    public boolean test(Object obj) {
        switch (this.f36972a) {
            case 18:
                Throwable th = (Throwable) obj;
                return (th instanceof BleGattException) && ((BleGattException) th).getBleGattOperationType() == p005a6.a.j;
            default:
                return ((RxBleConnection$RxBleConnectionState) obj) == RxBleConnection$RxBleConnectionState.CONNECTED;
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IFgsStateCheckCallback
    public void onFgsCheckError(String str, int i3) {
    }
}
