package p139ka;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.jieli.lib.gif.GifError;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f33799a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, Looper looper) {
        super(looper);
        this.f33799a = eVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        h.g(msg, "msg");
        super.handleMessage(msg);
        int i3 = msg.what;
        e eVar = this.f33799a;
        switch (i3) {
            case 100:
                Log.d("OtaManager", "CODE_RESUME timeout");
                e.a(eVar);
                break;
            case 101:
                Log.d("OtaManager", "CODE_CONFIG timeout");
                e.a(eVar);
                break;
            case 102:
                Log.d("OtaManager", "CODE_DATA timeout");
                e.a(eVar);
                break;
            case 103:
                Log.d("OtaManager", "CODE_VERIFY timeout");
                e.a(eVar);
                break;
            case 104:
                Log.d("OtaManager", "CODE_RESULT timeout");
                e.a(eVar);
                break;
            case GifError.ERR_NO_IMAG_DSCR /* 105 */:
                Log.d("OtaManager", "CODE_APPLY timeout");
                e.a(eVar);
                break;
        }
    }
}
