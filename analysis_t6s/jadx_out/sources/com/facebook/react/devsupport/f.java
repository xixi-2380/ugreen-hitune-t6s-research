package com.facebook.react.devsupport;

import C4.C0168c;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.AbstractC0872f0;
import com.facebook.react.bridge.Callback;
import com.facebook.react.modules.camera.ImageStoreManager;
import com.jieli.bluetooth_connect.impl.BluetoothBle;
import com.jieli.bmp_convert.BmpConvert;
import com.jieli.bmp_convert.ConvertResult;
import com.jieli.bmp_convert.OnConvertListener;
import com.jieli.component.utils.FileUtil;
import com.jieli.jl_rcsp.util.CryptoUtil;
import com.jieli.lib.gif.GifConverter;
import com.jieli.lib.gif.model.GifConvertResult;
import com.luck.picture.lib.config.PictureMimeType;
import java.io.File;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20269b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f20270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f20271e;

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, Object obj4, int i3) {
        this.f20268a = i3;
        this.c = obj;
        this.f20270d = obj2;
        this.f20271e = obj3;
        this.f20269b = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f20268a;
        Object obj = this.f20271e;
        Object obj2 = this.f20270d;
        Object obj3 = this.f20269b;
        Object obj4 = this.c;
        switch (i3) {
            case 0:
                DefaultDevLoadingViewImplementation.updateProgress$lambda$1((Integer) obj4, (Integer) obj2, (DefaultDevLoadingViewImplementation) obj, (String) obj3);
                break;
            case 1:
                DevSupportManagerBase.fetchSplitBundleAndCreateBundleLoader$lambda$27((DevSupportManagerBase) obj4, (String) obj3, (File) obj2, (DevSupportManagerBase.CallbackWithBundleLoader) obj);
                break;
            case 2:
                ((BluetoothBle) obj4).lambda$onBleNotificationStatus$1((BluetoothDevice) obj2, (UUID) obj, (UUID) obj3);
                break;
            case 3:
                ((BmpConvert) obj4).a((ConvertResult) obj2, (OnConvertListener) obj, (String) obj3);
                break;
            case 4:
                C0168c c0168c = (C0168c) obj4;
                View view = (View) obj2;
                Context context = (Context) obj;
                String str = (String) obj3;
                if (!c0168c.f591a) {
                    c0168c.f591a = true;
                    AbstractC0872f0.q(view, null);
                    com.ugreen.common.utils.q.a(context, str);
                }
                break;
            case 5:
                String str2 = (String) obj3;
                com.ugreen.unisdk.h6magic.jl.operate.c cVar = (com.ugreen.unisdk.h6magic.jl.operate.c) obj4;
                String str3 = (String) obj2;
                com.ugreen.unisdk.h6magic.jl.operate.c cVar2 = (com.ugreen.unisdk.h6magic.jl.operate.c) obj;
                int i10 = p246ta.a.f37747a;
                if (!TextUtils.isEmpty(str2)) {
                    if (str2.endsWith(PictureMimeType.GIF) || str2.endsWith(".GIF")) {
                        GifConvertResult gifConvertResultGif2Bin = ((GifConverter) cVar.f29911d).gif2Bin(str2, 0);
                        kotlin.jvm.internal.h.f(gifConvertResultGif2Bin, "gif2Bin(...)");
                        com.ugreen.unisdk.h6magic.jl.operate.c.x("gif2Bin : " + gifConvertResultGif2Bin + ", inputPath = " + str2);
                        if (!gifConvertResultGif2Bin.isSuccess()) {
                            com.ugreen.unisdk.h6magic.jl.operate.c.x("gif转换失败");
                            cVar2.n(false);
                        } else {
                            byte[] data = gifConvertResultGif2Bin.getGifBin().getData();
                            if (!FileUtil.bytesToFile(data, str3)) {
                                com.ugreen.unisdk.h6magic.jl.operate.c.x("gif转换失败");
                                cVar2.n(false);
                            } else {
                                com.ugreen.unisdk.h6magic.jl.operate.c.x("crc  = " + ((int) CryptoUtil.CRC16(data, (short) 0)) + ", outputPath = " + str3);
                                File file = new File(str3);
                                com.ugreen.unisdk.h6magic.jl.operate.c.x(file + " 文件大小为: " + file.length() + " 字节");
                                cVar2.n(true);
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                ImageStoreManager.getBase64ForTag$lambda$0((ImageStoreManager) obj4, (String) obj3, (Callback) obj2, (Callback) obj);
                break;
        }
    }

    public /* synthetic */ f(Object obj, String str, Object obj2, Object obj3, int i3) {
        this.f20268a = i3;
        this.c = obj;
        this.f20269b = str;
        this.f20270d = obj2;
        this.f20271e = obj3;
    }

    public /* synthetic */ f(String str, com.ugreen.unisdk.h6magic.jl.operate.c cVar, String str2, com.ugreen.unisdk.h6magic.jl.operate.c cVar2) {
        this.f20268a = 5;
        this.f20269b = str;
        this.c = cVar;
        this.f20270d = str2;
        this.f20271e = cVar2;
    }
}
