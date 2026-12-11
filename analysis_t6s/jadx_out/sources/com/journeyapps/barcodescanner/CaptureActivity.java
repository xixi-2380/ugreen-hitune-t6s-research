package com.journeyapps.barcodescanner;

import C4.u;
import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.KeyEvent;
import com.google.android.exoplayer2.C1140i;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.ugreen.iot.R;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class CaptureActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f23609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DecoratedBarcodeView f23610b;

    /* JADX WARN: Code duplicated, block: B:16:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3  */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z10;
        Set setNoneOf;
        int intExtra;
        int i3;
        super.onCreate(bundle);
        setContentView(R.layout.zxing_capture);
        this.f23610b = (DecoratedBarcodeView) findViewById(R.id.zxing_barcode_scanner);
        DecoratedBarcodeView decoratedBarcodeView = this.f23610b;
        k kVar = new k(this, decoratedBarcodeView);
        this.f23609a = kVar;
        Intent intent = getIntent();
        getWindow().addFlags(128);
        if (bundle != null) {
            kVar.c = bundle.getInt("SAVED_ORIENTATION_LOCK", -1);
        }
        if (intent != null) {
            if (intent.getBooleanExtra("SCAN_ORIENTATION_LOCKED", true)) {
                if (kVar.c == -1) {
                    int rotation = getWindowManager().getDefaultDisplay().getRotation();
                    int i10 = getResources().getConfiguration().orientation;
                    if (i10 == 2) {
                        if (rotation == 0 || rotation == 1) {
                            i3 = 0;
                        } else {
                            i3 = 8;
                        }
                    } else if (i10 == 1) {
                        i3 = (rotation == 0 || rotation == 3) ? 1 : 9;
                    } else {
                        i3 = 0;
                    }
                    kVar.c = i3;
                }
                setRequestedOrientation(kVar.c);
            }
            if ("com.google.zxing.client.android.SCAN".equals(intent.getAction())) {
                Pattern pattern = p158m5.d.f35864a;
                String stringExtra = intent.getStringExtra("SCAN_FORMATS");
                EnumMap enumMap = null;
                List listAsList = stringExtra != null ? Arrays.asList(p158m5.d.f35864a.split(stringExtra)) : null;
                String stringExtra2 = intent.getStringExtra("SCAN_MODE");
                if (listAsList != null) {
                    setNoneOf = EnumSet.noneOf(BarcodeFormat.class);
                    try {
                        Iterator it = listAsList.iterator();
                        while (it.hasNext()) {
                            setNoneOf.add(BarcodeFormat.valueOf((String) it.next()));
                        }
                    } catch (IllegalArgumentException unused) {
                        if (stringExtra2 != null) {
                            setNoneOf = (Set) p158m5.d.f35865b.get(stringExtra2);
                        } else {
                            setNoneOf = null;
                        }
                    }
                } else if (stringExtra2 != null) {
                    setNoneOf = (Set) p158m5.d.f35865b.get(stringExtra2);
                } else {
                    setNoneOf = null;
                }
                int i11 = p158m5.e.f35866a;
                Bundle extras = intent.getExtras();
                if (extras != null && !extras.isEmpty()) {
                    enumMap = new EnumMap(DecodeHintType.class);
                    for (DecodeHintType decodeHintType : DecodeHintType.values()) {
                        if (decodeHintType != DecodeHintType.CHARACTER_SET && decodeHintType != DecodeHintType.NEED_RESULT_POINT_CALLBACK && decodeHintType != DecodeHintType.POSSIBLE_FORMATS) {
                            String strName = decodeHintType.name();
                            if (extras.containsKey(strName)) {
                                if (decodeHintType.getValueType().equals(Void.class)) {
                                    enumMap.put(decodeHintType, Boolean.TRUE);
                                } else {
                                    Object obj = extras.get(strName);
                                    if (decodeHintType.getValueType().isInstance(obj)) {
                                        enumMap.put(decodeHintType, obj);
                                    } else {
                                        Log.w("e", "Ignoring hint " + decodeHintType + " because it is not assignable from " + obj);
                                    }
                                }
                            }
                        }
                    }
                    Log.i("e", "Hints from the Intent: " + enumMap);
                }
                P5.i iVar = new P5.i();
                if (intent.hasExtra("SCAN_CAMERA_ID") && (intExtra = intent.getIntExtra("SCAN_CAMERA_ID", -1)) >= 0) {
                    iVar.f4065a = intExtra;
                }
                if (intent.hasExtra("TORCH_ENABLED") && intent.getBooleanExtra("TORCH_ENABLED", false)) {
                    decoratedBarcodeView.f23611a.setTorch(true);
                }
                String stringExtra3 = intent.getStringExtra("PROMPT_MESSAGE");
                if (stringExtra3 != null) {
                    decoratedBarcodeView.setStatusText(stringExtra3);
                }
                int intExtra2 = intent.getIntExtra("SCAN_TYPE", 0);
                String stringExtra4 = intent.getStringExtra("CHARACTER_SET");
                new com.google.zxing.c().c(enumMap);
                decoratedBarcodeView.f23611a.setCameraSettings(iVar);
                BarcodeView barcodeView = decoratedBarcodeView.f23611a;
                u uVar = new u(6, false);
                uVar.f638b = setNoneOf;
                uVar.f640e = enumMap;
                uVar.f639d = stringExtra4;
                uVar.c = intExtra2;
                barcodeView.setDecoderFactory(uVar);
            }
            if (!intent.getBooleanExtra("BEEP_ENABLED", true)) {
                kVar.f23664i.f600b = false;
            }
            if (intent.hasExtra("SHOW_MISSING_CAMERA_PERMISSION_DIALOG")) {
                boolean booleanExtra = intent.getBooleanExtra("SHOW_MISSING_CAMERA_PERMISSION_DIALOG", true);
                String stringExtra5 = intent.getStringExtra("MISSING_CAMERA_PERMISSION_DIALOG_MESSAGE");
                kVar.f23660e = booleanExtra;
                if (stringExtra5 == null) {
                    stringExtra5 = "";
                }
                kVar.f23661f = stringExtra5;
            }
            if (intent.hasExtra("TIMEOUT")) {
                z10 = true;
                kVar.j.postDelayed(new h(kVar, 1), intent.getLongExtra("TIMEOUT", 0L));
            } else {
                z10 = true;
            }
            if (intent.getBooleanExtra("BARCODE_IMAGE_ENABLED", false)) {
                kVar.f23659d = z10;
            }
        }
        k kVar2 = this.f23609a;
        kVar2.f23658b.a(kVar2.f23665l);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        k kVar = this.f23609a;
        kVar.f23662g = true;
        kVar.f23663h.a();
        kVar.j.removeCallbacksAndMessages(null);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i3, KeyEvent keyEvent) {
        return this.f23610b.onKeyDown(i3, keyEvent) || super.onKeyDown(i3, keyEvent);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        k kVar = this.f23609a;
        kVar.f23663h.a();
        BarcodeView barcodeView = kVar.f23658b.f23611a;
        P5.f cameraInstance = barcodeView.getCameraInstance();
        barcodeView.g();
        long jNanoTime = System.nanoTime();
        while (cameraInstance != null && !cameraInstance.f4049g && System.nanoTime() - jNanoTime <= 2000000000) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i3, String[] strArr, int[] iArr) {
        k kVar = this.f23609a;
        kVar.getClass();
        if (i3 == 250) {
            if (iArr.length > 0 && iArr[0] == 0) {
                kVar.f23658b.f23611a.c();
                return;
            }
            Intent intent = new Intent("com.google.zxing.client.android.SCAN");
            intent.putExtra("MISSING_CAMERA_PERMISSION", true);
            kVar.f23657a.setResult(0, intent);
            if (kVar.f23660e) {
                kVar.b(kVar.f23661f);
            } else {
                kVar.a();
            }
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        k kVar = this.f23609a;
        CaptureActivity captureActivity = kVar.f23657a;
        if (T4.c.a(captureActivity, "android.permission.CAMERA") == 0) {
            kVar.f23658b.f23611a.c();
        } else if (!kVar.f23666m) {
            p055e0.b.n(captureActivity, new String[]{"android.permission.CAMERA"}, 250);
            kVar.f23666m = true;
        }
        C1140i c1140i = kVar.f23663h;
        if (!c1140i.f20824a) {
            ((CaptureActivity) c1140i.c).registerReceiver((B6.a) c1140i.f20826d, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            c1140i.f20824a = true;
        }
        Handler handler = (Handler) c1140i.f20827e;
        handler.removeCallbacksAndMessages(null);
        if (c1140i.f20825b) {
            handler.postDelayed((h) c1140i.f20828f, 300000L);
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("SAVED_ORIENTATION_LOCK", this.f23609a.c);
    }
}
