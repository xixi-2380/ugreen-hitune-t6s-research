package com.journeyapps.barcodescanner;

import android.os.Handler;
import android.os.Message;
import com.bumptech.glide.load.resource.bitmap.y;
import com.ugreen.iot.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BarcodeView f23624a;

    public c(BarcodeView barcodeView) {
        this.f23624a = barcodeView;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        y yVar;
        int i3 = message.what;
        BarcodeView barcodeView = this.f23624a;
        if (i3 == R.id.zxing_decode_succeeded) {
            b bVar = (b) message.obj;
            if (bVar != null && (yVar = barcodeView.f23605B) != null) {
                BarcodeView.DecodeMode decodeMode = barcodeView.f23604A;
                BarcodeView.DecodeMode decodeMode2 = BarcodeView.DecodeMode.NONE;
                if (decodeMode != decodeMode2) {
                    yVar.j(bVar);
                    if (barcodeView.f23604A == BarcodeView.DecodeMode.SINGLE) {
                        barcodeView.f23604A = decodeMode2;
                        barcodeView.f23605B = null;
                        barcodeView.i();
                        return true;
                    }
                }
            }
        } else if (i3 != R.id.zxing_decode_failed) {
            if (i3 != R.id.zxing_possible_result_points) {
                return false;
            }
            List list = (List) message.obj;
            y yVar2 = barcodeView.f23605B;
            if (yVar2 != null && barcodeView.f23604A != BarcodeView.DecodeMode.NONE) {
                yVar2.e(list);
            }
        }
        return true;
    }
}
