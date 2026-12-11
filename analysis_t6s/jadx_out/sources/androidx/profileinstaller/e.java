package androidx.profileinstaller;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import com.facebook.hermes.intl.Constants;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p107i.AbstractC1759l;
import p107i.AbstractC1760m;
import p107i.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f13253b;

    public /* synthetic */ e(Context context, int i3) {
        this.f13252a = i3;
        this.f13253b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13252a) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new e(this.f13253b, 1));
                break;
            case 1:
                d.t(this.f13253b, new b(0), d.f13244a, false);
                break;
            case 2:
                if (Build.VERSION.SDK_INT >= 33) {
                    Context context = this.f13253b;
                    ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (o.b().f12677a.f12678a.isEmpty()) {
                            String strE = p055e0.e.e(context);
                            Object systemService = context.getSystemService(Constants.LOCALE);
                            if (systemService != null) {
                                AbstractC1760m.b(systemService, AbstractC1759l.a(strE));
                            }
                        }
                        context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                o.f30970f = true;
                break;
            default:
                o.t(this.f13253b);
                break;
        }
    }
}
