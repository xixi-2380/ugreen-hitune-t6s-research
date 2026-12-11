package com.ugreen.iot.ui.dev;

import F9.C0211n;
import F9.C0212o;
import F9.C0214q;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.ugreen.commonui.view.ShapeTextView;
import com.ugreen.iot.R;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.ugreen.iot.ui.dev.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1565d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.iot.base.f f28537b;

    public /* synthetic */ C1565d(com.ugreen.iot.base.f fVar, int i3) {
        this.f28536a = i3;
        this.f28537b = fVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        CharSequence charSequence4;
        int i3 = this.f28536a;
        kotlin.m mVar = kotlin.m.f33901a;
        com.ugreen.iot.base.f fVar = this.f28537b;
        switch (i3) {
            case 0:
                ManualScanDeviceActivity manualScanDeviceActivity = (ManualScanDeviceActivity) fVar;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Map map = (Map) obj2;
                int i10 = ManualScanDeviceActivity.f28486q;
                kotlin.jvm.internal.h.g(map, "map");
                if (!zBooleanValue || (((charSequence = (CharSequence) map.get("BluetoothNotFindDeviceImage")) == null || charSequence.length() == 0) && ((charSequence2 = (CharSequence) map.get("BluetoothNotFindDeviceContent")) == null || charSequence2.length() == 0))) {
                    manualScanDeviceActivity.A(true);
                } else {
                    manualScanDeviceActivity.A(false);
                    C0211n c0211n = manualScanDeviceActivity.f28487i;
                    if (c0211n == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    ImageView imageView = c0211n.f1966f;
                    String str = (String) map.get("BluetoothNotFindDeviceImage");
                    if (str == null) {
                        str = "";
                    }
                    coil.g gVarA = coil.a.a(imageView.getContext());
                    coil.request.h hVar = new coil.request.h(imageView.getContext());
                    hVar.c = str;
                    hVar.b(imageView);
                    ((coil.i) gVarA).b(hVar.a());
                    C0211n c0211n2 = manualScanDeviceActivity.f28487i;
                    if (c0211n2 == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    c0211n2.f1970l.setText(manualScanDeviceActivity.getString(R.string.scan_manual_not_found_device));
                    C0211n c0211n3 = manualScanDeviceActivity.f28487i;
                    if (c0211n3 == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    TextView textView = c0211n3.k;
                    String str2 = (String) map.get("BluetoothNotFindDeviceContent");
                    textView.setText(str2 != null ? str2 : "");
                }
                C0211n c0211n4 = manualScanDeviceActivity.f28487i;
                if (c0211n4 != null) {
                    c0211n4.j.setVisibility(8);
                    return mVar;
                }
                kotlin.jvm.internal.h.n("binding");
                throw null;
            case 1:
                ManualScanDeviceOldActivity manualScanDeviceOldActivity = (ManualScanDeviceOldActivity) fVar;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                Map map2 = (Map) obj2;
                int i11 = ManualScanDeviceOldActivity.f28493A;
                kotlin.jvm.internal.h.g(map2, "map");
                if (zBooleanValue2 && (charSequence3 = (CharSequence) map2.get("BluetoothNotFindDeviceImage")) != null && charSequence3.length() != 0 && (charSequence4 = (CharSequence) map2.get("BluetoothNotFindDeviceContent")) != null && charSequence4.length() != 0) {
                    manualScanDeviceOldActivity.J().f29238b.d(Boolean.TRUE, "key_is_apply_config");
                    ImageView imageView2 = ((C0212o) manualScanDeviceOldActivity.B()).f1979d;
                    String str3 = (String) map2.get("BluetoothNotFindDeviceImage");
                    if (str3 == null) {
                        str3 = "";
                    }
                    coil.g gVarA2 = coil.a.a(imageView2.getContext());
                    coil.request.h hVar2 = new coil.request.h(imageView2.getContext());
                    hVar2.c = str3;
                    hVar2.b(imageView2);
                    ((coil.i) gVarA2).b(hVar2.a());
                    ((C0212o) manualScanDeviceOldActivity.B()).f1988o.setText(manualScanDeviceOldActivity.getString(R.string.scan_manual_not_found_device));
                    TextView textView2 = ((C0212o) manualScanDeviceOldActivity.B()).f1987n;
                    String str4 = (String) map2.get("BluetoothNotFindDeviceContent");
                    textView2.setText(str4 != null ? str4 : "");
                }
                return mVar;
            default:
                ScanPairingModeActivity scanPairingModeActivity = (ScanPairingModeActivity) fVar;
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                Map map3 = (Map) obj2;
                int i12 = ScanPairingModeActivity.f28527m;
                kotlin.jvm.internal.h.g(map3, "map");
                if (zBooleanValue3) {
                    C0214q c0214q = scanPairingModeActivity.j;
                    if (c0214q == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    c0214q.f2003d.setVisibility(0);
                    C0214q c0214q2 = scanPairingModeActivity.j;
                    if (c0214q2 == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    c0214q2.f2002b.setVisibility(0);
                    C0214q c0214q3 = scanPairingModeActivity.j;
                    if (c0214q3 == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    ((ImageView) c0214q3.f2004e).setVisibility(0);
                    C0214q c0214q4 = scanPairingModeActivity.j;
                    if (c0214q4 == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    ((ShapeTextView) c0214q4.f2006g).setVisibility(0);
                    View view = scanPairingModeActivity.k;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    C0214q c0214q5 = scanPairingModeActivity.j;
                    if (c0214q5 == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    TextView textView3 = c0214q5.f2003d;
                    String str5 = (String) map3.get("PairingModeTitle");
                    if (str5 == null) {
                        str5 = "";
                    }
                    textView3.setText(str5);
                    C0214q c0214q6 = scanPairingModeActivity.j;
                    if (c0214q6 == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    TextView textView4 = c0214q6.f2002b;
                    String str6 = (String) map3.get("PairingModeContent");
                    if (str6 == null) {
                        str6 = "";
                    }
                    textView4.setText(str6);
                    C0214q c0214q7 = scanPairingModeActivity.j;
                    if (c0214q7 == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    ImageView imageView3 = (ImageView) c0214q7.f2004e;
                    String str7 = (String) map3.get("PairingModeImage");
                    String str8 = str7 != null ? str7 : "";
                    coil.g gVarA3 = coil.a.a(imageView3.getContext());
                    coil.request.h hVar3 = new coil.request.h(imageView3.getContext());
                    hVar3.c = str8;
                    hVar3.b(imageView3);
                    ((coil.i) gVarA3).b(hVar3.a());
                } else {
                    scanPairingModeActivity.x();
                }
                return mVar;
        }
    }
}
