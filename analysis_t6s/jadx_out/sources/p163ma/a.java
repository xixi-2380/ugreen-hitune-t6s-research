package p163ma;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.jieli.lib.gif.GifError;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f35926a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Looper looper) {
        super(looper);
        this.f35926a = bVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        h.g(msg, "msg");
        super.handleMessage(msg);
        int i3 = msg.what;
        b bVar = this.f35926a;
        switch (i3) {
            case 100:
                boolean z10 = l.f27667a;
                Log.i("MaxLiteOtaImpl", "CODE_RESUME timeout");
                b.a(bVar);
                break;
            case 101:
                boolean z11 = l.f27667a;
                Log.i("MaxLiteOtaImpl", "CODE_CONFIG timeout");
                b.a(bVar);
                break;
            case 102:
                boolean z12 = l.f27667a;
                Log.i("MaxLiteOtaImpl", "CODE_DATA");
                b.a(bVar);
                break;
            case 103:
                boolean z13 = l.f27667a;
                Log.i("MaxLiteOtaImpl", "CODE_VERIFY timeout");
                b.a(bVar);
                break;
            case 104:
                boolean z14 = l.f27667a;
                Log.i("MaxLiteOtaImpl", "CODE_RESULT timeout");
                b.a(bVar);
                break;
            case GifError.ERR_NO_IMAG_DSCR /* 105 */:
                boolean z15 = l.f27667a;
                Log.i("MaxLiteOtaImpl", "CODE_APPLY timeout");
                b.a(bVar);
                break;
            case GifError.ERR_D_NO_COLOR_MAP /* 106 */:
                boolean z16 = l.f27667a;
                Log.i("MaxLiteOtaImpl", "CODE_START timeout");
                b.a(bVar);
                break;
            case GifError.ERR_WRONG_RECORD /* 107 */:
                boolean z17 = l.f27667a;
                Log.i("MaxLiteOtaImpl", "CODE_USER timeout");
                b.a(bVar);
                break;
            case GifError.ERR_D_DATA_TOO_BIG /* 108 */:
                boolean z18 = l.f27667a;
                Log.i("MaxLiteOtaImpl", "CODE_SIDE timeout");
                b.a(bVar);
                break;
            case GifError.ERR_D_NOT_ENOUGH_MEM /* 109 */:
                boolean z19 = l.f27667a;
                Log.i("MaxLiteOtaImpl", "CODE_VERSION timeout");
                b.a(bVar);
                break;
        }
    }
}
