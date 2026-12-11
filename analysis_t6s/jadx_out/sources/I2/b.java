package I2;

import B4.z;
import C4.G;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaCodec;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import androidx.appcompat.widget.y1;
import androidx.fragment.app.AbstractC0924k0;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.i0;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import com.google.common.reflect.x;
import com.jmesh.blebase.bluetooth.d;
import com.jmesh.blebase.exception.OtherException;
import com.quick.qt.analytics.pro.az;
import com.ugreen.commonui.utils.g;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.s;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.h;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.jvm.internal.impl.load.kotlin.q;
import kotlin.reflect.jvm.internal.impl.load.kotlin.r;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C2009a;
import p182o4.e;
import p269w4.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Lazy, q, e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static b f2612f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2614b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2616e;

    public b(int i3) {
        switch (i3) {
            case 2:
                MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
                this.f2615d = cryptoInfo;
                this.f2616e = G.f575a >= 24 ? new A3.a(cryptoInfo) : null;
                break;
            case 3:
                this.f2613a = new int[10];
                this.f2614b = new int[10];
                this.c = new int[10];
                this.f2615d = new int[10];
                this.f2616e = new int[10];
                break;
            default:
                this.f2613a = new Object();
                this.f2616e = new z(this, 4);
                this.c = new ArrayList();
                this.f2615d = new ArrayList();
                this.f2614b = new Handler(Looper.getMainLooper());
                break;
        }
    }

    public void a(a aVar) {
        synchronized (this.f2613a) {
            ((ArrayList) this.c).remove(aVar);
        }
    }

    public void b() {
        ((d) this.f2616e).removeMessages(17);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, androidx.fragment.app.H, com.ugreen.common.dialog.BaseDialogFragment, com.ugreen.commonui.dialog.permission.g] */
    public void c(Y5.c scope, List list, boolean z10) throws IllegalAccessException, NoSuchFieldException {
        h.g(scope, "scope");
        Field declaredField = Y5.c.class.getDeclaredField(az.av);
        declaredField.setAccessible(true);
        Object obj = declaredField.get(scope);
        h.e(obj, "null cannot be cast to non-null type com.permissionx.guolindev.request.ChainTask");
        Y5.b bVar = (Y5.b) obj;
        g gVar = (g) this.f2614b;
        Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.c;
        Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) this.f2615d;
        Object obj2 = this.f2613a;
        Ref$ObjectRef ref$ObjectRef3 = (Ref$ObjectRef) this.f2616e;
        if (!z10) {
            ((Y5.a) bVar).b();
            return;
        }
        com.ugreen.commonui.dialog.permission.g gVar2 = (com.ugreen.commonui.dialog.permission.g) ref$ObjectRef.element;
        if (gVar2 != null) {
            gVar2.dismiss();
        }
        ref$ObjectRef.element = null;
        String string = ((Context) ref$ObjectRef2.element).getString(gVar.f27750b);
        h.f(string, "getString(...)");
        String string2 = ((Context) ref$ObjectRef2.element).getString(gVar.c);
        h.f(string2, "getString(...)");
        ?? gVar3 = new com.ugreen.commonui.dialog.permission.g();
        gVar3.setArguments(com.bumptech.glide.c.d(new Pair("title", string), new Pair("des", string2)));
        ref$ObjectRef.element = gVar3;
        h.e(obj2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        gVar3.s(A.h((C) obj2), (AbstractC0924k0) ref$ObjectRef3.element);
        bVar.a(gVar.f27749a);
    }

    public boolean d(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z10, I5.c cVar) {
        if (bluetoothGatt == null || bluetoothGattCharacteristic == null) {
            b();
            if (cVar != null) {
                cVar.c(new OtherException("gatt or characteristic equal null"));
            }
        } else if (bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, z10)) {
            BluetoothGattDescriptor descriptor = bluetoothGattCharacteristic.getDescriptor(UUID.fromString("00002902-0000-1000-8000-00805f9b34fb"));
            if (descriptor != null) {
                descriptor.setValue(z10 ? BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE : BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE);
                boolean zWriteDescriptor = bluetoothGatt.writeDescriptor(descriptor);
                if (!zWriteDescriptor) {
                    b();
                    if (cVar != null) {
                        cVar.c(new OtherException("gatt writeDescriptor fail"));
                    }
                }
                return zWriteDescriptor;
            }
            b();
            if (cVar != null) {
                cVar.c(new OtherException("descriptor equals null"));
                return false;
            }
        } else {
            b();
            if (cVar != null) {
                cVar.c(new OtherException("gatt setCharacteristicNotification fail"));
                return false;
            }
        }
        return false;
    }

    @Override // p182o4.e
    public int e(long j) {
        long[] jArr = (long[]) this.f2614b;
        int iB = G.b(jArr, j, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public q f(kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.h hVar) {
        return ((y1) this.f2613a).f(bVar, hVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void g(kotlin.reflect.jvm.internal.impl.name.h hVar, kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.h hVar2) {
        ((y1) this.f2613a).g(hVar, bVar, hVar2);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [dc.a, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r2v1, types: [dc.a, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.Lazy
    public Object getValue() {
        i0 i0Var = (i0) this.f2616e;
        if (i0Var != null) {
            return i0Var;
        }
        n0 store = (n0) ((Lambda) this.f2614b).invoke();
        k0 factory = (k0) ((p051dc.a) this.c).invoke();
        C0.c extras = (C0.c) ((Lambda) this.f2615d).invoke();
        h.g(store, "store");
        h.g(factory, "factory");
        h.g(extras, "extras");
        x xVar = new x(store, factory, extras);
        InterfaceC1944d modelClass = (InterfaceC1944d) this.f2613a;
        h.g(modelClass, "modelClass");
        String strV = modelClass.v();
        if (strV == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        i0 i0VarT = xVar.t(modelClass, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strV));
        this.f2616e = i0VarT;
        return i0VarT;
    }

    @Override // p182o4.e
    public List h(long j) {
        p269w4.e eVar = (p269w4.e) this.f2613a;
        Map map = (Map) this.c;
        HashMap map2 = (HashMap) this.f2615d;
        HashMap map3 = (HashMap) this.f2616e;
        ArrayList<android.util.Pair> arrayList = new ArrayList();
        eVar.g(j, eVar.f38107h, arrayList);
        TreeMap treeMap = new TreeMap();
        eVar.i(j, false, eVar.f38107h, treeMap);
        eVar.h(j, map, map2, eVar.f38107h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (android.util.Pair pair : arrayList) {
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                f fVar = (f) map2.get(pair.first);
                fVar.getClass();
                arrayList2.add(new p182o4.b(null, null, null, bitmapDecodeByteArray, fVar.c, 0, fVar.f38114e, fVar.f38112b, 0, Integer.MIN_VALUE, -3.4028235E38f, fVar.f38115f, fVar.f38116g, false, -16777216, fVar.j, CropImageView.DEFAULT_ASPECT_RATIO));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            f fVar2 = (f) map2.get(entry.getKey());
            fVar2.getClass();
            p182o4.a aVar = (p182o4.a) entry.getValue();
            CharSequence charSequence = aVar.f36234a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (p269w4.a aVar2 : (p269w4.a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), p269w4.a.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(aVar2), spannableStringBuilder.getSpanEnd(aVar2), (CharSequence) "");
            }
            for (int i3 = 0; i3 < spannableStringBuilder.length(); i3++) {
                if (spannableStringBuilder.charAt(i3) == ' ') {
                    int i10 = i3 + 1;
                    int i11 = i10;
                    while (i11 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i11) == ' ') {
                        i11++;
                    }
                    int i12 = i11 - i10;
                    if (i12 > 0) {
                        spannableStringBuilder.delete(i3, i12 + i3);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i13 = 0; i13 < spannableStringBuilder.length() - 1; i13++) {
                if (spannableStringBuilder.charAt(i13) == '\n') {
                    int i14 = i13 + 1;
                    if (spannableStringBuilder.charAt(i14) == ' ') {
                        spannableStringBuilder.delete(i14, i13 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i15 = 0; i15 < spannableStringBuilder.length() - 1; i15++) {
                if (spannableStringBuilder.charAt(i15) == ' ') {
                    int i16 = i15 + 1;
                    if (spannableStringBuilder.charAt(i16) == '\n') {
                        spannableStringBuilder.delete(i15, i16);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            float f10 = fVar2.c;
            int i17 = fVar2.f38113d;
            aVar.f36237e = f10;
            aVar.f36238f = i17;
            aVar.f36239g = fVar2.f38114e;
            aVar.f36240h = fVar2.f38112b;
            aVar.f36242l = fVar2.f38115f;
            float f11 = fVar2.f38118i;
            int i18 = fVar2.f38117h;
            aVar.k = f11;
            aVar.j = i18;
            aVar.f36246p = fVar2.j;
            arrayList2.add(aVar.a());
        }
        return arrayList2;
    }

    public void i(String str, String str2) {
        BluetoothGatt bluetoothGatt;
        UUID uuidFromString = str == null ? null : UUID.fromString(str);
        UUID uuidFromString2 = str2 != null ? UUID.fromString(str2) : null;
        if (uuidFromString != null && (bluetoothGatt = (BluetoothGatt) this.f2613a) != null) {
            this.f2614b = bluetoothGatt.getService(uuidFromString);
        }
        BluetoothGattService bluetoothGattService = (BluetoothGattService) this.f2614b;
        if (bluetoothGattService == null || uuidFromString2 == null) {
            return;
        }
        this.c = bluetoothGattService.getCharacteristic(uuidFromString2);
    }

    @Override // kotlin.Lazy
    public boolean isInitialized() {
        throw null;
    }

    public void j(byte[] bArr, I5.e eVar, String str) {
        if (bArr == null || bArr.length <= 0) {
            eVar.c(new OtherException("the data to be written is empty"));
            return;
        }
        BluetoothGattCharacteristic bluetoothGattCharacteristic = (BluetoothGattCharacteristic) this.c;
        if (bluetoothGattCharacteristic == null || (bluetoothGattCharacteristic.getProperties() & 12) == 0) {
            eVar.c(new OtherException("this characteristic not support write!"));
            return;
        }
        if (!((BluetoothGattCharacteristic) this.c).setValue(bArr)) {
            eVar.c(new OtherException("Updates the locally stored value of this characteristic fail"));
            return;
        }
        ((d) this.f2616e).removeMessages(49);
        eVar.f3200b = str;
        eVar.f3201d = (d) this.f2616e;
        com.jmesh.blebase.bluetooth.c cVar = (com.jmesh.blebase.bluetooth.c) this.f2615d;
        synchronized (cVar) {
            cVar.f23595e.put(str, eVar);
        }
        d dVar = (d) this.f2616e;
        Message messageObtainMessage = dVar.obtainMessage(49, eVar);
        J5.d.f2913a.getClass();
        dVar.sendMessageDelayed(messageObtainMessage, 5000);
        if (((BluetoothGatt) this.f2613a).writeCharacteristic((BluetoothGattCharacteristic) this.c)) {
            return;
        }
        ((d) this.f2616e).removeMessages(49);
        eVar.c(new OtherException("gatt writeCharacteristic fail"));
    }

    @Override // p182o4.e
    public long m(int i3) {
        return ((long[]) this.f2614b)[i3];
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void o(kotlin.reflect.jvm.internal.impl.name.h hVar, kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar) {
        ((y1) this.f2613a).o(hVar, fVar);
    }

    @Override // p182o4.e
    public int p() {
        return ((long[]) this.f2614b).length;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void q(kotlin.reflect.jvm.internal.impl.name.h hVar, Object obj) {
        ((y1) this.f2613a).q(hVar, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void visitEnd() {
        ((y1) this.f2614b).visitEnd();
        y1 y1Var = (y1) this.f2615d;
        ((HashMap) y1Var.f8008b).put((kotlin.reflect.jvm.internal.impl.name.h) this.f2616e, new C2009a((p177nc.b) s.T0((ArrayList) this.c)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public r z(kotlin.reflect.jvm.internal.impl.name.h hVar) {
        return ((y1) this.f2613a).z(hVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(InterfaceC1944d viewModelClass, p051dc.a aVar, p051dc.a aVar2, p051dc.a aVar3) {
        h.g(viewModelClass, "viewModelClass");
        this.f2613a = viewModelClass;
        this.f2614b = (Lambda) aVar;
        this.c = aVar2;
        this.f2615d = (Lambda) aVar3;
    }

    public b(p269w4.e eVar, HashMap map, HashMap map2, HashMap map3) {
        this.f2613a = eVar;
        this.f2615d = map2;
        this.f2616e = map3;
        this.c = Collections.unmodifiableMap(map);
        TreeSet treeSet = new TreeSet();
        int i3 = 0;
        eVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i3] = ((Long) it.next()).longValue();
            i3++;
        }
        this.f2614b = jArr;
    }
}
