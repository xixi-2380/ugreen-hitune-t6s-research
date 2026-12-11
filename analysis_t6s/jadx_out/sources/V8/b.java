package V8;

import He.d;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import kotlin.Lazy;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f5356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f5357b;
    public final Map c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public W8.a f5358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function1 f5359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f5360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f5361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Future f5362h;

    public b(ExecutorService executorService, d dVar, Map map) {
        h.g(executorService, "executorService");
        this.f5356a = executorService;
        this.f5357b = dVar;
        this.c = map;
    }

    public static void f(String str) {
        boolean z10 = l.f27667a;
        Log.i("BluetoothConnection", str);
    }

    public final void a() {
        try {
            b();
        } catch (Exception e10) {
            f("close error swallowed: " + e10.getMessage());
        }
    }

    public final void b() {
        synchronized (this) {
            if (this.f5361g) {
                return;
            }
            this.f5361g = true;
            this.f5360f = false;
            d dVar = this.f5357b;
            this.f5357b = null;
            try {
                Future future = this.f5362h;
                if (future != null) {
                    future.cancel(true);
                }
            } catch (Exception e10) {
                f("cancel readFuture error: " + e10.getMessage());
            }
            if (dVar != null) {
                try {
                    ((BluetoothSocket) dVar.c).close();
                } catch (Exception e11) {
                    f("socket close error: " + e11.getMessage());
                }
                try {
                    ConcurrentHashMap concurrentHashMap = a.f5354a;
                    String address = ((BluetoothDevice) dVar.f2552a).getAddress();
                    h.f(address, "getAddress(...)");
                    a.b(address, (String) dVar.f2553b);
                } catch (Exception e12) {
                    f("BTConnectManager disconnect error: " + e12.getMessage());
                }
            }
            e(0);
            f("close finish");
            this.f5359e = null;
        }
    }

    public final void c(Function1 function1, Function1 function2) {
        d dVar;
        InputStream inputStream;
        synchronized (this) {
            if (this.f5361g) {
                return;
            }
            d dVar2 = this.f5357b;
            if (dVar2 == null) {
                f("socket null, abort connect");
                e(3);
                return;
            }
            try {
                if (!((BluetoothSocket) dVar2.c).isConnected()) {
                    e(2);
                    ((BluetoothSocket) dVar2.c).connect();
                }
                f("spp connected");
                e(1);
                function1.invoke(this);
                this.f5360f = true;
                byte[] bArr = new byte[1024];
                while (this.f5360f && !this.f5361g) {
                    try {
                        synchronized (this) {
                            dVar = this.f5357b;
                        }
                        if (dVar == null || (inputStream = (InputStream) ((Lazy) dVar.f2555e).getValue()) == null) {
                            break;
                            break;
                        }
                        int i3 = inputStream.read(bArr);
                        if (i3 <= 0) {
                            this.f5360f = false;
                            break;
                        }
                        byte[] bArrCopyOf = Arrays.copyOf(bArr, i3);
                        h.f(bArrCopyOf, "copyOf(...)");
                        try {
                            W8.a aVar = this.f5358d;
                            if (aVar != null) {
                                aVar.e(bArrCopyOf);
                            }
                            ArrayList arrayList = new ArrayList(bArrCopyOf.length);
                            for (byte b10 : bArrCopyOf) {
                                arrayList.add(Integer.valueOf(b10 & 255));
                            }
                            int[] iArrD1 = s.d1(arrayList);
                            Function1 function3 = this.f5359e;
                            if (function3 != null) {
                                function3.invoke(iArrD1);
                            }
                        } catch (Exception e10) {
                            f("parse/data callback error swallowed: " + e10.getMessage());
                        }
                    } catch (IOException e11) {
                        f("read loop IOException swallowed: " + e11.getMessage());
                        this.f5360f = false;
                    } catch (Exception e12) {
                        f("read loop unexpected error swallowed: " + e12.getMessage());
                        this.f5360f = false;
                    }
                }
                f("read loop exit");
                a();
            } catch (Exception e13) {
                f("connect fail: " + e13.getMessage());
                function2.invoke(e13);
                e(3);
            }
        }
    }

    public final boolean d() {
        try {
            d dVar = this.f5357b;
            return dVar != null && ((BluetoothSocket) dVar.c).isConnected();
        } catch (Exception unused) {
        }
    }

    public final void e(int i3) {
        Map map;
        try {
            d dVar = this.f5357b;
            if (dVar == null || (map = this.c) == null) {
                return;
            }
            Function1 function1 = (Function1) map.get(((BluetoothDevice) dVar.f2552a).getAddress() + "-" + ((String) dVar.f2553b));
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i3));
            }
        } catch (Exception e10) {
            f("notifyConnectState error swallowed: " + e10.getMessage());
        }
    }

    public final boolean g(byte[] bArr) {
        OutputStream outputStream;
        try {
            d dVar = this.f5357b;
            if (dVar != null && (outputStream = (OutputStream) ((Lazy) dVar.f2554d).getValue()) != null) {
                outputStream.write(bArr);
            }
            boolean z10 = l.f27667a;
            int length = bArr.length;
            String string = Arrays.toString(bArr);
            h.f(string, "toString(...)");
            Log.i("BluetoothConnection", "write " + length + " bytes: " + string);
            return d();
        } catch (Exception e10) {
            f("write error swallowed: " + e10.getMessage());
            return false;
        }
    }
}
