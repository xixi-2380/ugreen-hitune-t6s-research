package He;

import I5.i;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.ArrayList;
import kotlin.jvm.internal.h;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2550a;

    public /* synthetic */ c(int i3) {
        this.f2550a = i3;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b2  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        a aVar;
        Object obj;
        switch (this.f2550a) {
            case 0:
                if (context != null && intent != null) {
                    boolean zContains = false;
                    int intExtra = intent.getIntExtra("openIdNotifyFlag", 0);
                    "shouldUpdateId, notifyFlag : ".concat(String.valueOf(intExtra));
                    if (intExtra == 1) {
                        if (TextUtils.equals(intent.getStringExtra("openIdPackage"), context.getPackageName())) {
                            zContains = true;
                        }
                    } else if (intExtra == 2) {
                        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("openIdPackageList");
                        if (stringArrayListExtra != null) {
                            zContains = stringArrayListExtra.contains(context.getPackageName());
                        }
                    } else if (intExtra == 0) {
                        zContains = true;
                    }
                    if (zContains) {
                        String stringExtra = intent.getStringExtra("openIdType");
                        d dVarH = d.h();
                        if ("oaid".equals(stringExtra)) {
                            obj = dVarH.f2553b;
                        } else if ("vaid".equals(stringExtra)) {
                            obj = dVarH.f2554d;
                        } else if (!"aaid".equals(stringExtra)) {
                            if ("udid".equals(stringExtra)) {
                                obj = dVarH.f2552a;
                            } else {
                                aVar = null;
                            }
                            if (aVar == null) {
                                aVar.f2545a = 0L;
                                break;
                            }
                        } else {
                            obj = dVarH.c;
                        }
                        aVar = (a) obj;
                        if (aVar == null) {
                            aVar.f2545a = 0L;
                            break;
                        }
                    }
                }
                break;
            default:
                if (h.b(intent != null ? intent.getAction() : null, "android.bluetooth.adapter.action.STATE_CHANGED")) {
                    int intExtra2 = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
                    com.facebook.react.defaults.a aVar2 = i.j;
                    if (aVar2 != null) {
                        aVar2.invoke(Boolean.valueOf(intExtra2 == 12));
                    }
                    break;
                }
                break;
        }
    }
}
