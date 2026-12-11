package X8;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f5752a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Looper looper) {
        super(looper);
        this.f5752a = cVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        h.g(msg, "msg");
        super.handleMessage(msg);
        int i3 = msg.what;
        switch (i3) {
            case 100:
            case 101:
            case 102:
                boolean z10 = l.f27667a;
                Log.d("T6MagicOtaManager", "CODE_" + i3 + " timeout");
                Log.d("T6MagicOtaManager", "ota upgradeTimeout");
                c cVar = this.f5752a;
                cVar.f5754b.k(new a(cVar, 0));
                break;
        }
    }
}
