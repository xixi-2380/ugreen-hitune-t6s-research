package Y5;

import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import androidx.fragment.app.C0903a;
import androidx.fragment.app.H;
import com.bumptech.glide.load.resource.bitmap.y;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f6242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f6243b;
    public final c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final X1.b f6244d;

    public a(l lVar) {
        this.f6242a = lVar;
        this.c = new c(lVar, this);
        this.f6244d = new X1.b(1, lVar, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        l lVar = this.f6242a;
        LinkedHashSet linkedHashSet = lVar.f6273e;
        LinkedHashSet linkedHashSet2 = lVar.f6277i;
        a aVar = this.f6243b;
        if (aVar != null) {
            aVar.request();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(lVar.j);
        arrayList.addAll(lVar.k);
        arrayList.addAll(lVar.f6276h);
        if (linkedHashSet.contains("android.permission.ACCESS_BACKGROUND_LOCATION")) {
            if (T4.c.a(lVar.a(), "android.permission.ACCESS_BACKGROUND_LOCATION") == 0) {
                linkedHashSet2.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            } else {
                arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            }
        }
        if (linkedHashSet.contains("android.permission.SYSTEM_ALERT_WINDOW") && lVar.d() >= 23) {
            if (Settings.canDrawOverlays(lVar.a())) {
                linkedHashSet2.add("android.permission.SYSTEM_ALERT_WINDOW");
            } else {
                arrayList.add("android.permission.SYSTEM_ALERT_WINDOW");
            }
        }
        if (linkedHashSet.contains("android.permission.WRITE_SETTINGS") && lVar.d() >= 23) {
            if (Settings.System.canWrite(lVar.a())) {
                linkedHashSet2.add("android.permission.WRITE_SETTINGS");
            } else {
                arrayList.add("android.permission.WRITE_SETTINGS");
            }
        }
        if (linkedHashSet.contains("android.permission.MANAGE_EXTERNAL_STORAGE")) {
            if (Build.VERSION.SDK_INT < 30 || !Environment.isExternalStorageManager()) {
                arrayList.add("android.permission.MANAGE_EXTERNAL_STORAGE");
            } else {
                linkedHashSet2.add("android.permission.MANAGE_EXTERNAL_STORAGE");
            }
        }
        if (linkedHashSet.contains("android.permission.REQUEST_INSTALL_PACKAGES")) {
            if (Build.VERSION.SDK_INT < 26 || lVar.d() < 26 || !lVar.a().getPackageManager().canRequestPackageInstalls()) {
                arrayList.add("android.permission.REQUEST_INSTALL_PACKAGES");
            } else {
                linkedHashSet2.add("android.permission.REQUEST_INSTALL_PACKAGES");
            }
        }
        if (linkedHashSet.contains("android.permission.POST_NOTIFICATIONS")) {
            if (new p055e0.l(lVar.a()).f30172a.areNotificationsEnabled()) {
                linkedHashSet2.add("android.permission.POST_NOTIFICATIONS");
            } else {
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
        }
        if (linkedHashSet.contains("android.permission.BODY_SENSORS_BACKGROUND")) {
            if (T4.c.a(lVar.a(), "android.permission.BODY_SENSORS_BACKGROUND") == 0) {
                linkedHashSet2.add("android.permission.BODY_SENSORS_BACKGROUND");
            } else {
                arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
            }
        }
        y yVar = lVar.f6281o;
        if (yVar != null) {
            boolean zIsEmpty = arrayList.isEmpty();
            ArrayList arrayList2 = new ArrayList(linkedHashSet2);
            Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) yVar.c;
            Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) yVar.f19568b;
            com.ugreen.commonui.dialog.permission.g gVar = (com.ugreen.commonui.dialog.permission.g) ref$ObjectRef2.element;
            if (gVar != null) {
                gVar.dismiss();
            }
            ref$ObjectRef2.element = null;
            Continuation continuation = (Continuation) ref$ObjectRef.element;
            if (continuation != null) {
                continuation.resumeWith(Result.m708constructorimpl(zIsEmpty ? new com.ugreen.commonui.utils.i(arrayList2, arrayList) : new com.ugreen.commonui.utils.h(arrayList2, arrayList)));
            }
            ref$ObjectRef.element = null;
        }
        H hE = lVar.b().E((String) lVar.f6284r.getValue());
        if (hE != null) {
            C0903a c0903a = new C0903a(lVar.b());
            c0903a.o(hE);
            c0903a.k();
        }
        if (Build.VERSION.SDK_INT != 26) {
            lVar.a().setRequestedOrientation(lVar.c);
        }
    }
}
