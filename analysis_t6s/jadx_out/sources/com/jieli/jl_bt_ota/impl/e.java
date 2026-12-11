package com.jieli.jl_bt_ota.impl;

import C4.w;
import android.app.Activity;
import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.YuvImage;
import android.util.Log;
import com.facebook.react.bridge.queue.MessageQueueThreadImpl;
import com.facebook.react.common.futures.SimpleSettableFuture;
import com.facebook.react.modules.devloading.DevLoadingModule;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.f;
import com.jieli.jl_rcsp.model.DataInfo;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.task.TransferTask;
import com.jieli.jl_rcsp.tool.datahandles.DataHandlerOld;
import com.journeyapps.barcodescanner.CaptureActivity;
import com.journeyapps.barcodescanner.k;
import com.journeyapps.barcodescanner.s;
import com.luck.picture.lib.config.PictureMimeType;
import com.reactnativecommunity.webview.g;
import com.realsil.sdk.bbpro.core.gatt.GattTransportConnParams;
import com.realsil.sdk.bbpro.core.peripheral.BluetoothGattPeripheral;
import com.realsil.sdk.bbpro.core.peripheral.BluetoothPeripheral;
import com.topstep.fitcloud.sdk.v2.features.builtin.ai.SpeechAigcFeature;
import com.ugreen.iot.ui.map.MapLocationActivity;
import io.mimi.sdk.testflow.activity.TestFlowActivity;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import p056e1.h;
import p107i.n;
import p146l4.A;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22804b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e(int i3, Object obj, Object obj2) {
        this.f22803a = i3;
        this.f22804b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String absolutePath;
        int i3 = this.f22803a;
        int i10 = 0;
        z = false;
        boolean z10 = false;
        Object obj = this.c;
        Object obj2 = this.f22804b;
        switch (i3) {
            case 0:
                ((RcspAuth) obj2).lambda$onAuthSuccess$2((BluetoothDevice) obj);
                return;
            case 1:
                ((TransferTask) obj2).a((Exception) obj);
                return;
            case 2:
                ((TransferTask) obj2).a((IOException) obj);
                return;
            case 3:
                DataHandlerOld.b((DataInfo) obj2, (CommandBase) obj);
                return;
            case 4:
                com.journeyapps.barcodescanner.b bVar = (com.journeyapps.barcodescanner.b) obj;
                f fVar = bVar.f23622a;
                k kVar = (k) ((h) obj2).f30184b;
                CaptureActivity captureActivity = kVar.f23657a;
                if (kVar.f23659d) {
                    s sVar = bVar.f23623b;
                    w wVar = sVar.f23672a;
                    int i11 = sVar.c;
                    Rect rect = new Rect(0, 0, wVar.c, wVar.f647d);
                    YuvImage yuvImage = new YuvImage(wVar.f646b, sVar.f23673b, wVar.c, wVar.f647d, null);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    yuvImage.compressToJpeg(rect, 90, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = 2;
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
                    if (i11 != 0) {
                        Matrix matrix = new Matrix();
                        matrix.postRotate(i11);
                        bitmapDecodeByteArray = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
                    }
                    try {
                        File fileCreateTempFile = File.createTempFile("barcodeimage", PictureMimeType.JPG, captureActivity.getCacheDir());
                        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                        bitmapDecodeByteArray.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        fileOutputStream.close();
                        absolutePath = fileCreateTempFile.getAbsolutePath();
                    } catch (IOException e10) {
                        Log.w("k", "Unable to create temporary file and store bitmap! " + e10);
                        absolutePath = null;
                    }
                    break;
                } else {
                    absolutePath = null;
                }
                Intent intent = new Intent("com.google.zxing.client.android.SCAN");
                intent.addFlags(524288);
                intent.putExtra("SCAN_RESULT", fVar.f22152a);
                intent.putExtra("SCAN_RESULT_FORMAT", fVar.f22154d.toString());
                byte[] bArr = fVar.f22153b;
                if (bArr != null && bArr.length > 0) {
                    intent.putExtra("SCAN_RESULT_BYTES", bArr);
                }
                Map map = fVar.f22155e;
                if (map != null) {
                    ResultMetadataType resultMetadataType = ResultMetadataType.UPC_EAN_EXTENSION;
                    if (map.containsKey(resultMetadataType)) {
                        intent.putExtra("SCAN_RESULT_UPC_EAN_EXTENSION", map.get(resultMetadataType).toString());
                    }
                    Number number = (Number) map.get(ResultMetadataType.ORIENTATION);
                    if (number != null) {
                        intent.putExtra("SCAN_RESULT_ORIENTATION", number.intValue());
                    }
                    String str = (String) map.get(ResultMetadataType.ERROR_CORRECTION_LEVEL);
                    if (str != null) {
                        intent.putExtra("SCAN_RESULT_ERROR_CORRECTION_LEVEL", str);
                    }
                    Iterable iterable = (Iterable) map.get(ResultMetadataType.BYTE_SEGMENTS);
                    if (iterable != null) {
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            intent.putExtra("SCAN_RESULT_BYTE_SEGMENTS_" + i10, (byte[]) it.next());
                            i10++;
                        }
                    }
                }
                if (absolutePath != null) {
                    intent.putExtra("SCAN_RESULT_IMAGE_PATH", absolutePath);
                }
                captureActivity.setResult(-1, intent);
                kVar.a();
                return;
            case 5:
                g gVar = ((com.reactnativecommunity.webview.f) obj2).f25166a;
                gVar.c((String) obj, gVar.getUrl());
                return;
            case 6:
                ((BluetoothGattPeripheral) obj2).b((GattTransportConnParams) obj);
                return;
            case 7:
                ((BluetoothPeripheral) obj2).c((BluetoothDevice) obj);
                return;
            case 8:
                l9.e eVar = (l9.e) obj;
                int i12 = MapLocationActivity.f28792s;
                ((MapLocationActivity) obj2).I(eVar.f35660a, eVar.f35661b);
                return;
            case 9:
                ((com.ugreen.mimi.presentation.e) obj2).a((TestFlowActivity) ((Activity) obj));
                return;
            case 10:
                ((p081g0.b) obj2).h((Typeface) obj);
                return;
            case 11:
                n nVar = (n) obj2;
                Runnable runnable = (Runnable) obj;
                nVar.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    nVar.a();
                }
            case 12:
                MessageQueueThreadImpl.callOnQueue$lambda$0((SimpleSettableFuture) obj2, (Callable) obj);
                return;
            case 13:
                A a2 = (A) obj2;
                R3.s sVar2 = (R3.s) obj;
                a2.x = a2.f35497q == null ? sVar2 : new R3.n(-9223372036854775807L);
                a2.f35503y = sVar2.i();
                if (a2.f35477E == -1 && sVar2.i() == -9223372036854775807L) {
                    z10 = true;
                }
                a2.f35504z = z10;
                a2.f35473A = z10 ? 7 : 1;
                a2.f35489g.p(a2.f35503y, sVar2.e(), a2.f35504z);
                if (a2.f35501u) {
                    return;
                }
                a2.u();
                return;
            case 14:
                ((EventDispatcher) obj2).dispatchEvent((De.a) obj);
                return;
            case 15:
                DevLoadingModule.showMessage$lambda$0((DevLoadingModule) obj2, (String) obj);
                return;
            default:
                SpeechAigcFeature.startConsumeQueue$lambda$1((SpeechAigcFeature) obj2, (LinkedBlockingQueue) obj);
                return;
        }
    }
}
