package I5;

import com.facebook.react.modules.appearance.AppearanceModule;
import com.realsil.sdk.bbpro.core.peripheral.BluetoothPeripheral;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import p051dc.o;
import p128ja.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2675b;

    public /* synthetic */ g(String str, int i3) {
        this.f2674a = i3;
        this.f2675b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedList linkedList;
        LinkedHashMap linkedHashMap;
        int i3 = this.f2674a;
        String str = this.f2675b;
        switch (i3) {
            case 0:
                i.a(5, str);
                break;
            case 1:
                BluetoothPeripheral.b(str);
                break;
            case 2:
                String str2 = k.f33531a;
                ArrayList arrayList = k.c;
                if (arrayList.contains(str)) {
                    p128ja.a aVar = k.f33532b;
                    if (aVar == null || (linkedHashMap = aVar.f33504d) == null || !linkedHashMap.containsKey(str)) {
                        k.p("connect failed after profiles done: ".concat(str));
                        p128ja.a aVar2 = k.f33532b;
                        if (aVar2 != null && (linkedList = aVar2.c) != null) {
                            Iterator it = linkedList.iterator();
                            while (it.hasNext()) {
                                ((o) it.next()).invoke(str, 0, Boolean.FALSE);
                            }
                        }
                        arrayList.remove(str);
                    } else {
                        arrayList.remove(str);
                    }
                    break;
                }
                break;
            default:
                AppearanceModule.setColorScheme$lambda$0(str);
                break;
        }
    }
}
