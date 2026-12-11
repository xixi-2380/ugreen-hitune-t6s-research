package D4;

import C4.C0172g;
import C4.G;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.net.Uri;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Display;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import androidx.appcompat.widget.X0;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.k1;
import androidx.compose.runtime.C0676f0;
import com.bumptech.glide.load.resource.bitmap.y;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.defaults.DefaultReactNativeHost;
import com.facebook.react.modules.core.PermissionListener;
import com.facebook.react.uimanager.NativeViewHierarchyManager;
import com.facebook.react.uimanager.UIBlock;
import com.facebook.react.uimanager.UIManagerModule;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.E;
import com.google.android.exoplayer2.S;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException;
import com.google.common.cache.C1181u;
import com.google.common.collect.B;
import com.google.common.collect.C1219h;
import com.google.common.collect.O3;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener;
import com.jieli.bluetooth_connect.tool.BaseCbManager;
import com.jieli.jl_fatfs.interfaces.OnFatFsOpResultListener;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback;
import com.jieli.jl_rcsp.watch.fatfs.FatFsWatch;
import com.swmansion.rnscreens.C1382a;
import com.swmansion.rnscreens.C1396o;
import com.swmansion.rnscreens.U;
import com.swmansion.rnscreens.Z;
import com.ugreen.iot.ui.WelcomeActivity;
import io.reactivex.rxjava3.internal.operators.observable.C1875i;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import okhttp3.Call;
import okhttp3.Request;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import okhttp3.sse.EventSources;
import p045d6.InterfaceC1747c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements Nb.s, C4.j, C4.k, X4.i, R3.c, p242t2.e, com.google.common.base.p, androidx.compose.foundation.text2.input.a, EventSource.Factory, p030c4.i, UIManagerProvider, ObjectConstructor, BaseCbManager.CallbackImpl, OnFatFsOpResultListener, PermissionListener, UIManagerModule.CustomEventNamesResolver, X0, UIBlock, androidx.activity.result.c, Ob.g, Ob.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f880b;

    public /* synthetic */ k(M3.b bVar, Ac.c cVar) {
        this.f879a = 3;
        this.f880b = bVar;
    }

    @Override // C4.k
    public void a(Object obj, C0172g c0172g) {
        SparseBooleanArray sparseBooleanArray = c0172g.f601a;
        M3.b bVar = (M3.b) this.f880b;
        if (obj != null) {
            throw new ClassCastException();
        }
        SparseArray sparseArray = bVar.f3348d;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i3 = 0; i3 < sparseBooleanArray.size(); i3++) {
            int iA = c0172g.a(i3);
            M3.c cVar = (M3.c) sparseArray.get(iA);
            cVar.getClass();
            sparseArray2.append(iA, cVar);
        }
        throw null;
    }

    @Override // Ob.g
    public void accept(Object obj) {
        switch (this.f879a) {
            case 27:
                Iterator it = ((Set) this.f880b).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1747c) it.next()).c();
                }
                break;
            default:
                p074f6.d dVar = (p074f6.d) this.f880b;
                Z5.s sVar = (Z5.s) obj;
                e6.c cVar = (e6.c) dVar.f30351f;
                BluetoothDevice device = ((BluetoothGatt) dVar.f30352g).getDevice();
                cVar.getClass();
                if (p019b6.g.d(2)) {
                    p019b6.g.f("Preparing services description", new Object[0]);
                    StringBuilder sb2 = new StringBuilder("--------------- ====== Printing peripheral content ====== ---------------\n");
                    sb2.append(e6.b.c(device.getAddress()));
                    sb2.append("\nPERIPHERAL NAME: ");
                    sb2.append(device.getName());
                    sb2.append("\n-------------------------------------------------------------------------");
                    for (BluetoothGattService bluetoothGattService : sVar.f6648a) {
                        sb2.append("\n\n");
                        sb2.append(bluetoothGattService.getType() == 0 ? "Primary Service" : "Secondary Service");
                        sb2.append(" - ");
                        String strA = p136k6.b.a(bluetoothGattService.getUuid());
                        String str = strA != null ? (String) p136k6.b.f33768a.get(strA) : null;
                        if (str == null) {
                            str = "Unknown service";
                        }
                        sb2.append(str);
                        sb2.append(" (");
                        sb2.append(e6.b.d(bluetoothGattService.getUuid()));
                        sb2.append(")\nInstance ID: ");
                        sb2.append(bluetoothGattService.getInstanceId());
                        sb2.append("\n-> Characteristics:");
                        for (BluetoothGattCharacteristic bluetoothGattCharacteristic : bluetoothGattService.getCharacteristics()) {
                            sb2.append("\n\t* ");
                            String strA2 = p136k6.b.a(bluetoothGattCharacteristic.getUuid());
                            String str2 = strA2 != null ? (String) p136k6.b.f33769b.get(strA2) : null;
                            if (str2 == null) {
                                str2 = "Unknown characteristic";
                            }
                            sb2.append(str2);
                            sb2.append(" (");
                            sb2.append(e6.b.d(bluetoothGattCharacteristic.getUuid()));
                            sb2.append(")\n\t  Properties: ");
                            sb2.append(cVar.f30249a.q(bluetoothGattCharacteristic.getProperties()));
                            if (!bluetoothGattCharacteristic.getDescriptors().isEmpty()) {
                                sb2.append("\n\t  -> Descriptors: ");
                                for (BluetoothGattDescriptor bluetoothGattDescriptor : bluetoothGattCharacteristic.getDescriptors()) {
                                    sb2.append("\n\t\t* ");
                                    String strA3 = p136k6.b.a(bluetoothGattDescriptor.getUuid());
                                    String str3 = strA3 != null ? (String) p136k6.b.c.get(strA3) : null;
                                    if (str3 == null) {
                                        str3 = "Unknown descriptor";
                                    }
                                    sb2.append(str3);
                                    sb2.append(" (");
                                    sb2.append(e6.b.d(bluetoothGattDescriptor.getUuid()));
                                    sb2.append(")");
                                }
                            }
                        }
                    }
                    sb2.append("\n--------------- ====== Finished peripheral content ====== ---------------");
                    p019b6.g.f(sb2.toString(), new Object[0]);
                }
                break;
        }
    }

    @Override // p242t2.e
    /* JADX INFO: renamed from: apply, reason: collision with other method in class */
    public boolean mo0apply(Object obj) {
        Uri uri = (Uri) this.f880b;
        p192p2.a key = (p192p2.a) obj;
        kotlin.jvm.internal.h.g(uri, "$uri");
        kotlin.jvm.internal.h.g(key, "key");
        return key.b(uri);
    }

    @Override // androidx.compose.foundation.text2.input.a
    public int b(int i3, int i10) {
        if (i3 == ((C0676f0) ((androidx.compose.foundation.text2.f) this.f880b).f9538a.c).k()) {
            return i10;
        }
        return 8226;
    }

    @Override // R3.c
    public long c(long j) {
        R3.o oVar = (R3.o) this.f880b;
        return G.h((j * ((long) oVar.f4475e)) / 1000000, 0L, oVar.j - 1);
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        switch (this.f879a) {
            case 16:
                return ConstructorConstructor.lambda$newDefaultConstructor$9((Constructor) this.f880b);
            default:
                return ConstructorConstructor.lambda$newUnsafeAllocator$19((Class) this.f880b);
        }
    }

    @Override // com.facebook.react.bridge.UIManagerProvider
    public UIManager createUIManager(ReactApplicationContext reactApplicationContext) {
        return DefaultReactNativeHost.getUIManagerProvider$lambda$0((DefaultReactNativeHost) this.f880b, reactApplicationContext);
    }

    @Override // p030c4.i
    public int d(Object obj) {
        try {
            return ((p030c4.c) obj).c((C1155y) this.f880b) ? 1 : 0;
        } catch (MediaCodecUtil$DecoderQueryException unused) {
            return -1;
        }
    }

    public void e(Display display) {
        o oVar = (o) this.f880b;
        oVar.getClass();
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            oVar.j = refreshRate;
            oVar.k = (refreshRate * 80) / 100;
        } else {
            Log.w("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            oVar.j = -9223372036854775807L;
            oVar.k = -9223372036854775807L;
        }
    }

    @Override // com.facebook.react.uimanager.UIBlock
    public void execute(NativeViewHierarchyManager nativeViewHierarchyManager) {
        U u3 = (U) this.f880b;
        if (nativeViewHierarchyManager == null) {
            return;
        }
        View viewResolveView = nativeViewHierarchyManager.resolveView(u3.getReactTag());
        if (viewResolveView instanceof C1396o) {
            ((C1396o) viewResolveView).g();
        }
    }

    @Override // C4.j
    public void invoke(Object obj) {
        switch (this.f879a) {
            case 2:
                throw d1.h(obj);
            default:
                ((S) obj).f((E) this.f880b);
                return;
        }
    }

    @Override // Nb.s
    public Nb.r l(Nb.o oVar) {
        return new C1875i(oVar.k(new E8.j()), 3);
    }

    @Override // okhttp3.sse.EventSource.Factory
    public EventSource newEventSource(Request request, EventSourceListener eventSourceListener) {
        return EventSources.createFactory$lambda$1((Call.Factory) this.f880b, request, eventSourceListener);
    }

    @Override // androidx.activity.result.c
    public void onActivityResult(Object obj) {
        int i3 = this.f879a;
        Object obj2 = this.f880b;
        switch (i3) {
            case 25:
                androidx.activity.result.b activityResult = (androidx.activity.result.b) obj;
                kotlin.jvm.internal.h.g(activityResult, "activityResult");
                ((ArrayList) ((y) obj2).c).removeIf(new N7.j(new K5.d(activityResult, 12), 3));
                break;
            default:
                WelcomeActivity welcomeActivity = (WelcomeActivity) obj2;
                androidx.activity.result.b result = (androidx.activity.result.b) obj;
                int i10 = WelcomeActivity.f28454o;
                kotlin.jvm.internal.h.g(result, "result");
                if (result.f7483a == -1 && ((Boolean) welcomeActivity.k.getValue()).booleanValue()) {
                    welcomeActivity.finish();
                    break;
                }
                break;
        }
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager.CallbackImpl
    public void onCallback(Object obj) {
        ((OnBtBleListener) obj).onServiceChanged((BluetoothGatt) this.f880b);
    }

    @Override // androidx.appcompat.widget.X0
    public boolean onClose() {
        switch (this.f879a) {
            case 22:
                C1382a c1382a = (C1382a) this.f880b;
                X0 x1 = c1382a.k0;
                boolean zOnClose = x1 != null ? x1.onClose() : false;
                k1 k1Var = c1382a.f26133m0;
                if (k1Var.f7885a) {
                    ((androidx.activity.G) k1Var.f7887d).remove();
                    k1Var.f7885a = false;
                }
                return zOnClose;
            default:
                Z.c((Z) this.f880b);
                return false;
        }
    }

    @Override // com.facebook.react.modules.core.PermissionListener
    public boolean onRequestPermissionsResult(int i3, String[] strArr, int[] iArr) {
        PermissionRequest permissionRequest;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        GeolocationPermissions.Callback callback;
        String str;
        com.reactnativecommunity.webview.c cVar = (com.reactnativecommunity.webview.c) this.f880b;
        ArrayList arrayList5 = cVar.f25158i;
        cVar.f25157h = false;
        boolean z10 = false;
        for (int i10 = 0; i10 < strArr.length; i10++) {
            String str2 = strArr[i10];
            boolean z11 = iArr[i10] == 0;
            if (str2.equals("android.permission.ACCESS_FINE_LOCATION") && (callback = cVar.f25155f) != null && (str = cVar.f25156g) != null) {
                if (z11) {
                    callback.invoke(str, true, false);
                } else {
                    callback.invoke(str, false, false);
                }
                cVar.f25155f = null;
                cVar.f25156g = null;
            }
            if (str2.equals("android.permission.RECORD_AUDIO")) {
                if (z11 && (arrayList4 = cVar.f25154e) != null) {
                    arrayList4.add("android.webkit.resource.AUDIO_CAPTURE");
                }
                z10 = true;
            }
            if (str2.equals("android.permission.CAMERA")) {
                if (z11 && (arrayList3 = cVar.f25154e) != null) {
                    arrayList3.add("android.webkit.resource.VIDEO_CAPTURE");
                }
                z10 = true;
            }
            if (str2.equals("android.webkit.resource.PROTECTED_MEDIA_ID")) {
                if (z11 && (arrayList2 = cVar.f25154e) != null) {
                    arrayList2.add("android.webkit.resource.PROTECTED_MEDIA_ID");
                }
                z10 = true;
            }
        }
        if (z10 && (permissionRequest = cVar.f25153d) != null && (arrayList = cVar.f25154e) != null) {
            permissionRequest.grant((String[]) arrayList.toArray(new String[0]));
            cVar.f25153d = null;
            cVar.f25154e = null;
        }
        if (arrayList5.isEmpty()) {
            return true;
        }
        cVar.a(arrayList5);
        return false;
    }

    @Override // com.jieli.jl_fatfs.interfaces.OnFatFsOpResultListener
    public void onResult(Object obj) {
        FatFsWatch.a((OnWatchOpCallback) this.f880b, (byte[]) obj);
    }

    @Override // com.facebook.react.uimanager.UIManagerModule.CustomEventNamesResolver
    public String resolveCustomEventName(String str) {
        return ((UIManager) this.f880b).resolveCustomDirectEventName(str);
    }

    @Override // Ob.i
    public boolean test(Object obj) {
        return ((p113i6.d) obj).equals((p113i6.e) this.f880b);
    }

    public /* synthetic */ k(M3.c cVar, Object obj, long j) {
        this.f879a = 2;
        this.f880b = obj;
    }

    public /* synthetic */ k(Object obj, int i3) {
        this.f879a = i3;
        this.f880b = obj;
    }

    @Override // com.google.common.base.p
    public Object apply(Object obj) {
        switch (this.f879a) {
            case 7:
                Y3.q qVar = (Y3.q) obj;
                ((Y3.j) this.f880b).getClass();
                return qVar;
            case 14:
                ((C1181u) this.f880b).f21620b.l(obj);
                return obj;
            default:
                return ((B) ((O3) ((C1219h) this.f880b).c).f21716e).get(obj);
        }
    }
}
