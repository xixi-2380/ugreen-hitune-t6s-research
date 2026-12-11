package Je;

import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends Handler {
    @Override // android.os.Handler
    public final void handleMessage(Message message) throws Throwable {
        if (message.what != 11) {
            Log.e("VMS_SDK_Client", "message type valid");
            return;
        }
        int i3 = message.getData().getInt("type");
        try {
            String strA = c.k.a(i3, message.getData().getString("appid"));
            if (i3 == 0) {
                c.f3005g = strA;
                c.f(8, strA);
            } else if (i3 == 1) {
                if (strA != null) {
                    c.f3006h = strA;
                } else {
                    Log.e("VMS_SDK_Client", "get vaid failed");
                }
                c.f(9, c.f3006h);
            } else if (i3 == 2) {
                if (strA != null) {
                    c.f3007i = strA;
                } else {
                    Log.e("VMS_SDK_Client", "get aaid failed");
                }
                c.f(10, c.f3007i);
            } else if (i3 != 3) {
                if (i3 != 4 && i3 == 5 && strA == null) {
                    Log.e("VMS_SDK_Client", "get guid failed");
                }
            } else if (strA == null) {
                Log.e("VMS_SDK_Client", "get udid failed");
            }
        } catch (Exception e10) {
            Log.e("VMS_SDK_Client", "readException:" + e10.toString());
        }
        Object obj = c.f3000a;
        synchronized (obj) {
            obj.notify();
        }
    }
}
