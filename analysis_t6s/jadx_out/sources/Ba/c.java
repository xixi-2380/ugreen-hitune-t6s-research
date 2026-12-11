package Ba;

import Ee.n;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.proguard.ag;
import com.tencent.bugly.proguard.al;
import com.tencent.bugly.proguard.ap;
import com.tencent.bugly.proguard.as;
import com.tencent.bugly.proguard.at;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p013b.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f378b;

    public /* synthetic */ c(Object obj, int i3) {
        this.f377a = i3;
        this.f378b = obj;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        List<CrashDetailBean> list;
        switch (this.f377a) {
            case 0:
                Looper.prepare();
                e eVar = (e) this.f378b;
                eVar.f384e = new b(this, 0);
                eVar.f385f = ((Context) eVar.c).getSharedPreferences("deviceAuthInfo", 0).getString("HttpJsPath", null);
                p169n2.a.b("HttpClientManage", "HttpJsPath==> " + ((String) eVar.f385f));
                Looper.loop();
                return;
            case 1:
                Looper.prepare();
                ((Ee.a) this.f378b).f1431d = new b(this, 1);
                Looper.loop();
                return;
            case 2:
                Looper.prepare();
                ((Ee.h) this.f378b).f1463d = new b(this, 2);
                Looper.loop();
                return;
            case 3:
                Looper.prepare();
                ((Ee.i) this.f378b).f1477d = new b(this, 3);
                Looper.loop();
                return;
            case 4:
                Looper.prepare();
                ((Ee.m) this.f378b).c = new b(this, 4);
                Looper.loop();
                return;
            case 5:
                Looper.prepare();
                ((n) this.f378b).c = new b(this, 5);
                Looper.loop();
                return;
            case 6:
                Looper.prepare();
                ((Me.b) this.f378b).f3490d = new b(this, Looper.myLooper(), 6);
                ((Me.b) this.f378b).f3495i = true;
                if (!((Me.b) this.f378b).f3491e.isEmpty() && !((Me.b) this.f378b).c) {
                    ((Me.b) this.f378b).c = true;
                    ((Me.b) this.f378b).b();
                    ((Me.b) this.f378b).f3490d.sendEmptyMessage(101);
                }
                Looper.loop();
                return;
            case 7:
                do {
                    try {
                    } catch (InterruptedException e10) {
                        throw new IllegalStateException(e10);
                    }
                    break;
                } while (((p182o4.c) this.f378b).g());
                return;
            case 8:
                super.run();
                setName("AdapterXGBase-DeviceInfoThread");
                ((Y6.c) this.f378b).k();
                return;
            case 9:
                Looper.prepare();
                ((p013b.f) this.f378b).f13741b = new p013b.e(this);
                Looper.loop();
                return;
            case 10:
                Looper.prepare();
                ((o) this.f378b).f13780b = new b(this, 7);
                Looper.loop();
                return;
            case 11:
                at atVar = (at) this.f378b;
                if (!ap.a(atVar.c, "local_crash_lock")) {
                    al.c("Failed to lock file for uploading local crash.", new Object[0]);
                    return;
                }
                ag agVar = ag.a.f26429a;
                List<ag.b> listA = ag.a();
                if (listA == null || listA.isEmpty()) {
                    al.c("sla local data is null", new Object[0]);
                } else {
                    al.c("sla load local data list size:%s", Integer.valueOf(listA.size()));
                    Iterator<ag.b> it = listA.iterator();
                    ArrayList arrayList = new ArrayList();
                    while (it.hasNext()) {
                        ag.b next = it.next();
                        if (next.f26431b < ap.b() - 604800000) {
                            al.c("sla local data is expired:%s", next.c);
                            arrayList.add(next);
                            it.remove();
                        }
                    }
                    ag.d(arrayList);
                    agVar.b(listA);
                }
                List<CrashDetailBean> listA2 = as.a();
                if (listA2 == null || listA2.size() <= 0) {
                    al.c("no crash need to be uploaded at this start", new Object[0]);
                } else {
                    al.c("Size of crash list: %s", Integer.valueOf(listA2.size()));
                    int size = listA2.size();
                    if (size > 20) {
                        ArrayList arrayList2 = new ArrayList();
                        Collections.sort(listA2);
                        for (int i3 = 0; i3 < 20; i3++) {
                            arrayList2.add(listA2.get((size - 1) - i3));
                        }
                        list = arrayList2;
                    } else {
                        list = listA2;
                    }
                    atVar.f26524s.a(list, 0L, false, false, false);
                }
                ap.b(atVar.c, "local_crash_lock");
                return;
            case 12:
                Looper.prepare();
                ((p082g1.b) this.f378b).f30461g = new b(this, 8);
                Looper.loop();
                return;
            case 13:
                Looper.prepare();
                ((B9.b) this.f378b).f364f = new b(this, Looper.myLooper(), 9);
                Looper.loop();
                return;
            case 14:
                Looper.prepare();
                ((p094h1.a) this.f378b).f30744l = new b(this, 10);
                Looper.loop();
                return;
            case 15:
                Looper.prepare();
                p094h1.c cVar = (p094h1.c) this.f378b;
                cVar.f30759i = new p094h1.b(this, 0);
                cVar.f30753b = new p094h1.b(this, 1);
                if (e.k == null) {
                    e.k = new e();
                }
                e eVar2 = e.k;
                eVar2.f385f = cVar.f30753b;
                p169n2.a.b("MsgPackageManage", "mDistributeHandler---" + ((Handler) eVar2.f385f));
                if (((p094h1.e) eVar2.f388i) == null) {
                    p094h1.e eVar3 = new p094h1.e(eVar2);
                    eVar2.f388i = eVar3;
                    eVar3.start();
                }
                Looper.loop();
                return;
            default:
                Looper.prepare();
                ((p094h1.f) this.f378b).k = new b(this, 11);
                Looper.loop();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(p182o4.c cVar) {
        super("ExoPlayer:SimpleDecoder");
        this.f377a = 7;
        this.f378b = cVar;
    }
}
