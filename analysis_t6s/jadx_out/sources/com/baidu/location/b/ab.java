package com.baidu.location.b;

import android.location.GnssNavigationMessage;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.baidu.location.developerextra.Battery;

/* JADX INFO: loaded from: classes.dex */
class ab extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ aa f16160a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab(aa aaVar, Looper looper) {
        super(looper);
        this.f16160a = aaVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        switch (message.what) {
            case 1:
                Bundle data = message.getData();
                try {
                    Location location = (Location) data.getParcelable("loc");
                    data.getInt("satnum");
                    if (location != null) {
                        h.a().a(location);
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return;
                }
                break;
            case 2:
                z.a(v.c(), com.baidu.location.d.m.a().p(), v.d(), v.a(), v.e());
                break;
            case 3:
                z.a(v.c(), (com.baidu.location.d.l) null, v.d(), b.a().d(), v.e());
                break;
            case 4:
                boolean zK = com.baidu.location.d.m.a().k();
                boolean z10 = false;
                if (com.baidu.location.e.o.b()) {
                    zK = false;
                }
                if (!zK) {
                    z10 = zK;
                } else if (l.a().d() != 1) {
                    z10 = true;
                }
                if (z10) {
                    if (Battery.a().e()) {
                        com.baidu.location.c.h.a().m();
                        com.baidu.location.c.h.a().i();
                    }
                    com.baidu.location.developerextra.g.a().c();
                    if (Battery.a().e()) {
                        z.a().c();
                    }
                }
                try {
                    if (this.f16160a.f16158d != null) {
                        this.f16160a.f16158d.sendEmptyMessageDelayed(4, com.baidu.location.e.o.f16879Q);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                y.a().b();
                break;
            case 5:
                com.baidu.location.developerextra.g.a().b();
                break;
            case 7:
                z.a().c();
                com.baidu.location.developerextra.g.a().c();
                break;
            case 8:
                message.getData();
                break;
            case 9:
                message.getData();
                break;
            case 11:
                Bundle data2 = message.getData();
                try {
                    y.a().a((GnssNavigationMessage) data2.getParcelable("gnss_navigation_message"), data2.getLong("gps_time"));
                } catch (Exception unused) {
                    return;
                }
                break;
        }
    }
}
