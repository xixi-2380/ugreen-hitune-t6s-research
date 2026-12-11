package p128ja;

import V8.a;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import androidx.appcompat.widget.d1;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$IntRef f33546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f33547b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f33548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f33549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f33550f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f33551g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f33552h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function1 f33553i;
    public final /* synthetic */ Function1 j;

    public /* synthetic */ m(int i3, BluetoothDevice bluetoothDevice, Context context, String str, String str2, String str3, String str4, Function1 function1, Function1 function2, Ref$IntRef ref$IntRef) {
        this.f33546a = ref$IntRef;
        this.f33547b = bluetoothDevice;
        this.c = str;
        this.f33548d = context;
        this.f33549e = i3;
        this.f33550f = str2;
        this.f33551g = str3;
        this.f33552h = str4;
        this.f33553i = function1;
        this.j = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Exception e10 = (Exception) obj;
        Lazy lazy = p.f33566a;
        h.g(e10, "e");
        e10.printStackTrace();
        final Ref$IntRef ref$IntRef = this.f33546a;
        int i3 = ref$IntRef.element;
        if (i3 < 3) {
            int i10 = i3 + 1;
            ref$IntRef.element = i10;
            String strM = d1.m(i10, "OTA connect failed, retry ", "/3 after 2000ms");
            boolean z10 = l.f27667a;
            Log.i("OtaUtil", strM);
            ConcurrentHashMap concurrentHashMap = a.f5354a;
            final BluetoothDevice bluetoothDevice = this.f33547b;
            String address = bluetoothDevice.getAddress();
            h.f(address, "getAddress(...)");
            final String str = this.c;
            a.b(address, str);
            Handler handler = (Handler) p.f33566a.getValue();
            final int i11 = this.f33549e;
            final Context context = this.f33548d;
            final String str2 = this.f33550f;
            final String str3 = this.f33551g;
            final String str4 = this.f33552h;
            final Function1 function1 = this.f33553i;
            final Function1 function2 = this.j;
            handler.postDelayed(new Runnable() { // from class: ja.n
                @Override // java.lang.Runnable
                public final void run() {
                    BluetoothDevice bluetoothDevice2 = bluetoothDevice;
                    int i12 = i11;
                    Context context2 = context;
                    String str5 = str2;
                    String str6 = str3;
                    String str7 = str4;
                    Function1 function3 = function1;
                    Function1 function4 = function2;
                    l lVar = new l(bluetoothDevice2, i12, context2, str5, str6, str7, function3, function4);
                    String str8 = str;
                    a.a(context2, bluetoothDevice2, str8, true, lVar, new m(i12, bluetoothDevice2, context2, str8, str5, str6, str7, function3, function4, ref$IntRef));
                }
            }, 2000L);
        } else {
            boolean z11 = l.f27667a;
            Log.i("OtaUtil", "OTA connect failed after 3 retries");
        }
        return kotlin.m.f33901a;
    }
}
