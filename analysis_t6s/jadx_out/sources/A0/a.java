package A0;

import B4.o;
import C4.AbstractC0166a;
import C4.G;
import C4.u;
import D4.v;
import E4.l;
import L3.i;
import Ne.d;
import U2.k;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.Surface;
import android.widget.Toast;
import androidx.compose.ui.platform.C;
import androidx.compose.ui.platform.E;
import androidx.fragment.app.strictmode.Violation;
import com.baidu.location.LocationClientOption;
import com.facebook.react.animated.NativeAnimatedNodesManager;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.internal.ChoreographerProvider;
import com.facebook.react.modules.blob.BlobCollector;
import com.facebook.react.modules.blob.BlobModule;
import com.facebook.react.modules.blob.BlobProvider;
import com.facebook.react.modules.core.ReactChoreographer;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.internal.bolts.Task;
import com.facebook.react.runtime.internal.bolts.TaskCompletionSource;
import com.facebook.react.uimanager.events.Event;
import com.github.douglasjunior.reactNativePdfRenderer.modules.PdfRendererViewManager;
import com.google.android.exoplayer2.C1145n;
import com.google.android.exoplayer2.C1146o;
import com.google.android.exoplayer2.C1149s;
import com.google.android.exoplayer2.N;
import com.google.android.exoplayer2.T;
import com.google.android.exoplayer2.X;
import com.google.android.exoplayer2.b0;
import com.google.android.exoplayer2.d0;
import com.google.android.exoplayer2.g0;
import com.google.android.exoplayer2.i0;
import com.jieli.bluetooth_connect.impl.BluetoothBle;
import com.jieli.jl_bt_ota.impl.BluetoothOTAManager;
import com.jieli.jl_bt_ota.interfaces.IActionCallback;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.thread.ReadFileThread;
import com.jieli.jl_fatfs.FatFileSystem;
import com.jieli.jl_fatfs.interfaces.OnFatFsOpResultListener;
import com.swmansion.rnscreens.Y;
import com.ugreen.rnmodule.ear.w;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.collections.p;
import kotlin.jvm.internal.h;
import p146l4.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f42b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(int i3, Object obj, Object obj2) {
        this.f41a = i3;
        this.f42b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i3;
        HttpURLConnection httpURLConnection;
        String strD0;
        boolean z10;
        HttpURLConnection httpURLConnection2 = null;
        boolean z11 = true;
        switch (this.f41a) {
            case 0:
                String str = (String) this.f42b;
                Violation violation = (Violation) this.c;
                h.g(violation, "$violation");
                Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, violation);
                throw violation;
            case 1:
                u uVar = (u) this.f42b;
                o oVar = (o) this.c;
                synchronized (uVar.f639d) {
                    i3 = uVar.c;
                    break;
                }
                oVar.a(i3);
                return;
            case 2:
                D4.u uVar2 = (D4.u) this.f42b;
                v vVar = (v) this.c;
                b0 b0Var = uVar2.f915b;
                int i10 = G.f575a;
                d0 d0Var = b0Var.f20738a;
                d0Var.k.z(vVar);
                Iterator it = d0Var.f20759f.iterator();
                while (it.hasNext()) {
                    ((T) it.next()).z(vVar);
                    int i11 = vVar.f916a;
                }
                return;
            case 3:
                b0 b0Var2 = ((D4.u) this.c).f915b;
                int i12 = G.f575a;
                M3.b bVar = b0Var2.f20738a.k;
                bVar.F(bVar.E(), 1024, new M3.a(16));
                return;
            case 4:
                b0 b0Var3 = ((D4.u) this.f42b).f915b;
                int i13 = G.f575a;
                M3.b bVar2 = b0Var3.f20738a.k;
                bVar2.F(bVar2.E(), 1038, new E.b(6));
                return;
            case 5:
                ((ReadFileThread) this.f42b).a((BaseError) this.c);
                return;
            case 6:
                ((ReadFileThread) this.f42b).a((byte[]) this.c);
                return;
            case 7:
                l lVar = (l) this.f42b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                SurfaceTexture surfaceTexture2 = lVar.f1292g;
                Surface surface = lVar.f1293h;
                Surface surface2 = new Surface(surfaceTexture);
                lVar.f1292g = surfaceTexture;
                lVar.f1293h = surface2;
                Iterator it2 = lVar.f1287a.iterator();
                while (it2.hasNext()) {
                    ((b0) it2.next()).f20738a.I1(surface2);
                }
                if (surfaceTexture2 != null) {
                    surfaceTexture2.release();
                }
                if (surface != null) {
                    surface.release();
                    return;
                }
                return;
            case 8:
                FatFileSystem.a((OnFatFsOpResultListener) this.f42b, (ArrayList) this.c);
                return;
            case 9:
                ((com.jieli.jl_fatfs.tool.ReadFileThread) this.f42b).a((byte[]) this.c);
                return;
            case 10:
                Y y6 = (Y) this.c;
                String str2 = (String) this.f42b;
                try {
                    try {
                        URLConnection uRLConnectionOpenConnection = new URL("https://saas-api.gomore.club/api/firmware/key/get").openConnection();
                        h.e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                        httpURLConnection.setRequestMethod("POST");
                        httpURLConnection.setConnectTimeout(LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);
                        httpURLConnection.setReadTimeout(LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);
                        httpURLConnection.setDoInput(true);
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.setUseCaches(false);
                        httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                        httpURLConnection.setRequestProperty("Accept", HttpHeaders.Values.APPLICATION_JSON);
                        try {
                            OutputStream outputStream = httpURLConnection.getOutputStream();
                            Charset charset = StandardCharsets.UTF_8;
                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, charset);
                            try {
                                outputStreamWriter.write(str2);
                                outputStreamWriter.flush();
                                outputStreamWriter.close();
                                int responseCode = httpURLConnection.getResponseCode();
                                InputStream errorStream = (200 > responseCode || responseCode >= 300) ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                                StringBuilder sb2 = new StringBuilder();
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, charset));
                                while (true) {
                                    try {
                                        String line = bufferedReader.readLine();
                                        if (line == null) {
                                            bufferedReader.close();
                                            String string = sb2.toString();
                                            h.f(string, "StringBuilder().apply(builderAction).toString()");
                                            if (200 > responseCode || responseCode >= 300) {
                                                Ne.b bVar3 = d.f3853a;
                                                bVar3.o("HttpClientUtil");
                                                bVar3.l("HTTP error code=" + responseCode + ", response=" + string, new Object[0]);
                                                y6.f("http error: " + responseCode + ", " + string);
                                            } else {
                                                y6.h(string);
                                            }
                                            httpURLConnection.disconnect();
                                            return;
                                        }
                                        sb2.append(line);
                                    } catch (Throwable th) {
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            R5.a.k(bufferedReader, th);
                                            throw th2;
                                        }
                                    }
                                    e = e;
                                    httpURLConnection2 = httpURLConnection;
                                    Ne.b bVar4 = d.f3853a;
                                    bVar4.o("HttpClientUtil");
                                    bVar4.l("post error=" + e, new Object[0]);
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = e.toString();
                                    }
                                    y6.f(message);
                                    if (httpURLConnection2 != null) {
                                        httpURLConnection2.disconnect();
                                        return;
                                    }
                                    return;
                                }
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    R5.a.k(outputStreamWriter, th3);
                                    throw th4;
                                }
                            }
                        } catch (Exception e10) {
                            e = e10;
                            httpURLConnection2 = httpURLConnection;
                        } catch (Throwable th5) {
                            th = th5;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            throw th;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        httpURLConnection = null;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
                break;
            case 11:
                Context context = (Context) this.f42b;
                CharSequence charSequence = (CharSequence) this.c;
                Toast toast = I9.a.f2763b;
                if (toast != null) {
                    toast.cancel();
                }
                I9.a.f2763b = null;
                Toast toastMakeText = Toast.makeText(context.getApplicationContext(), charSequence, 0);
                I9.a.f2763b = toastMakeText;
                if (toastMakeText != null) {
                    toastMakeText.show();
                    return;
                }
                return;
            case 12:
                ((PdfRendererViewManager) this.f42b).lambda$setParams$0((i) this.c);
                return;
            case 13:
                b0 b0Var4 = ((D4.u) this.c).f915b;
                int i14 = G.f575a;
                M3.b bVar5 = b0Var4.f20738a.k;
                bVar5.F(bVar5.E(), 1013, new E.b(14));
                return;
            case 14:
                ((N7.b) this.f42b).setIcon((Drawable) this.c);
                return;
            case 15:
                k this$0 = (k) this.f42b;
                Runnable runnable = (Runnable) this.c;
                h.g(this$0, "this$0");
                h.g(runnable, "$runnable");
                try {
                    Process.setThreadPriority(10);
                    break;
                } catch (Throwable unused) {
                }
                runnable.run();
                return;
            case 16:
                String str3 = "";
                V9.c cVar = (V9.c) this.f42b;
                V9.a aVar = (V9.a) this.c;
                w wVar = cVar.f5371d;
                if (wVar != null) {
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    writableMapCreateMap.putString("deviceUniqueCode", aVar.f5364a);
                    String str4 = aVar.f5365b;
                    if (str4 == null) {
                        str4 = "";
                    }
                    writableMapCreateMap.putString("deviceName", str4);
                    writableMapCreateMap.putInt("rssi", aVar.c);
                    byte[] bArr = aVar.f5366d;
                    if (bArr != null && (strD0 = p.D0(bArr, "", new F7.c(3))) != null) {
                        str3 = strD0;
                    }
                    writableMapCreateMap.putString("data", str3);
                    wVar.f29616a.getEventEmitter().emit("onBluetoothDeviceDiscovered", writableMapCreateMap);
                    return;
                }
                return;
            case 17:
                C.a((E) this.f42b, (LongSparseArray) this.c);
                return;
            case 18:
                N7.k this$1 = (N7.k) this.f42b;
                Runnable runnable2 = (Runnable) this.c;
                h.g(this$1, "this$0");
                h.g(runnable2, "$runnable");
                if (!((ArrayDeque) this$1.f3775d).offer(runnable2)) {
                    throw new IllegalStateException("cannot enqueue any more runnables");
                }
                this$1.a();
                return;
            case 19:
                Runnable command = (Runnable) this.f42b;
                androidx.room.E this$2 = (androidx.room.E) this.c;
                h.g(command, "$command");
                h.g(this$2, "this$0");
                try {
                    command.run();
                    return;
                } finally {
                    this$2.a();
                }
            case 20:
                ((NativeAnimatedNodesManager) this.f42b).handleEvent((Event) this.c);
                return;
            case 21:
                BlobCollector.install$lambda$0((ReactContext) this.f42b, (BlobModule) this.c);
                return;
            case 22:
                BlobProvider.openFile$lambda$2((ParcelFileDescriptor) this.f42b, (byte[]) this.c);
                return;
            case 23:
                ReactChoreographer._init_$lambda$2((ReactChoreographer) this.f42b, (ChoreographerProvider) this.c);
                return;
            case 24:
                ReactHostImpl.getOrCreateReactInstanceTask$lambda$42$lambda$40$lambda$39((ReactHostImpl) this.f42b, (Task) this.c);
                return;
            case 25:
                Task.Companion.call$lambda$2((Callable) this.f42b, (TaskCompletionSource) this.c);
                return;
            case 26:
                C1146o c1146o = (C1146o) this.f42b;
                C1149s c1149s = (C1149s) this.c;
                int i15 = c1146o.f20851r - c1149s.c;
                c1146o.f20851r = i15;
                if (c1149s.f20865d) {
                    c1146o.f20852s = c1149s.f20866e;
                    c1146o.f20853t = true;
                }
                if (c1149s.f20867f) {
                    c1146o.f20854u = c1149s.f20868g;
                }
                if (i15 == 0) {
                    i0 i0Var = c1149s.f20864b.f20673a;
                    if (!c1146o.f20856y.f20673a.o() && i0Var.o()) {
                        c1146o.f20857z = -1;
                        c1146o.f20838A = 0L;
                    }
                    if (!i0Var.o()) {
                        List listAsList = Arrays.asList(((X) i0Var).f20715h);
                        AbstractC0166a.i(listAsList.size() == c1146o.k.size());
                        for (int i16 = 0; i16 < listAsList.size(); i16++) {
                            ((C1145n) c1146o.k.get(i16)).f20837b = (i0) listAsList.get(i16);
                        }
                    }
                    long j = -9223372036854775807L;
                    if (c1146o.f20853t) {
                        if (c1149s.f20864b.f20674b.equals(c1146o.f20856y.f20674b) && c1149s.f20864b.f20675d == c1146o.f20856y.f20688s) {
                            z11 = false;
                        }
                        if (z11) {
                            if (i0Var.o() || c1149s.f20864b.f20674b.a()) {
                                j = c1149s.f20864b.f20675d;
                            } else {
                                N n6 = c1149s.f20864b;
                                q qVar = n6.f20674b;
                                long j2 = n6.f20675d;
                                Object obj = qVar.f35603a;
                                g0 g0Var = c1146o.j;
                                i0Var.g(obj, g0Var);
                                j = j2 + g0Var.f20799e;
                            }
                        }
                        z10 = z11;
                    } else {
                        z10 = false;
                    }
                    long j3 = j;
                    c1146o.f20853t = false;
                    c1146o.L1(c1149s.f20864b, 1, c1146o.f20854u, z10, c1146o.f20852s, j3);
                    return;
                }
                return;
            case 27:
                ((BluetoothBle) this.f42b).lambda$onBleServiceDiscovery$0((BluetoothDevice) this.c);
                return;
            case 28:
                BluetoothOTAManager.a((IActionCallback) this.f42b, (IOException) this.c);
                return;
            default:
                ((BluetoothOTAManager) this.f42b).j((BluetoothDevice) this.c);
                return;
        }
    }

    public /* synthetic */ a(Object obj, String str, int i3) {
        this.f41a = i3;
        this.c = obj;
        this.f42b = str;
    }
}
