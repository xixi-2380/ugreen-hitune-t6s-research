package p055e0;

import android.app.Notification;
import android.app.Service;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.collection.g;
import com.google.android.exoplayer2.AbstractC1141j;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Service f30160a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f30163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f30164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f30165g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Bundle f30167i;
    public final String j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Notification f30168l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f30169m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f30161b = new ArrayList();
    public final ArrayList c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f30162d = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f30166h = true;

    public j(Service service, String str) {
        Notification notification = new Notification();
        this.f30168l = notification;
        this.f30160a = service;
        this.j = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f30165g = 0;
        this.f30169m = new ArrayList();
        this.k = true;
    }

    public static CharSequence b(String str) {
        return (str != null && str.length() > 5120) ? str.subSequence(0, 5120) : str;
    }

    public final Notification a() {
        ArrayList arrayList;
        new ArrayList();
        Bundle bundle = new Bundle();
        int i3 = Build.VERSION.SDK_INT;
        Service service = this.f30160a;
        String str = this.j;
        Notification.Builder builderA = i3 >= 26 ? k.a(service, str) : new Notification.Builder(service);
        Notification notification = this.f30168l;
        builderA.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(this.f30163e).setContentText(this.f30164f).setContentInfo(null).setContentIntent(null).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(0).setProgress(0, 0, false);
        builderA.setLargeIcon((Icon) null);
        builderA.setSubText(null).setUsesChronometer(false).setPriority(this.f30165g);
        Iterator it = this.f30161b.iterator();
        if (it.hasNext()) {
            throw AbstractC1141j.j(it);
        }
        Bundle bundle2 = this.f30167i;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        builderA.setShowWhen(this.f30166h);
        builderA.setLocalOnly(false);
        builderA.setGroup(null);
        builderA.setSortKey(null);
        builderA.setGroupSummary(false);
        builderA.setCategory(null);
        builderA.setColor(0);
        builderA.setVisibility(0);
        builderA.setPublicVersion(null);
        builderA.setSound(notification.sound, notification.audioAttributes);
        ArrayList arrayList2 = this.f30169m;
        ArrayList arrayList3 = this.c;
        if (i3 < 28) {
            if (arrayList3 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList3.size());
                Iterator it2 = arrayList3.iterator();
                if (it2.hasNext()) {
                    throw AbstractC1141j.j(it2);
                }
            }
            if (arrayList != null) {
                if (arrayList2 == null) {
                    arrayList2 = arrayList;
                } else {
                    g gVar = new g(arrayList2.size() + arrayList.size());
                    gVar.addAll(arrayList);
                    gVar.addAll(arrayList2);
                    arrayList2 = new ArrayList(gVar);
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                builderA.addPerson((String) it3.next());
            }
        }
        ArrayList arrayList4 = this.f30162d;
        if (arrayList4.size() > 0) {
            if (this.f30167i == null) {
                this.f30167i = new Bundle();
            }
            Bundle bundle3 = this.f30167i.getBundle("android.car.EXTENSIONS");
            if (bundle3 == null) {
                bundle3 = new Bundle();
            }
            Bundle bundle4 = new Bundle(bundle3);
            Bundle bundle5 = new Bundle();
            if (arrayList4.size() > 0) {
                Integer.toString(0);
                if (arrayList4.get(0) != null) {
                    throw new ClassCastException();
                }
                new Bundle();
                throw null;
            }
            bundle3.putBundle("invisible_actions", bundle5);
            bundle4.putBundle("invisible_actions", bundle5);
            if (this.f30167i == null) {
                this.f30167i = new Bundle();
            }
            this.f30167i.putBundle("android.car.EXTENSIONS", bundle3);
            bundle.putBundle("android.car.EXTENSIONS", bundle4);
        }
        int i10 = Build.VERSION.SDK_INT;
        builderA.setExtras(this.f30167i);
        builderA.setRemoteInputHistory(null);
        if (i10 >= 26) {
            k.b(builderA);
            k.d(builderA);
            k.e(builderA);
            k.f(builderA);
            k.c(builderA);
            if (!TextUtils.isEmpty(str)) {
                builderA.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i10 >= 28) {
            Iterator it4 = arrayList3.iterator();
            if (it4.hasNext()) {
                throw AbstractC1141j.j(it4);
            }
        }
        if (i10 >= 29) {
            f.b(builderA, this.k);
            f.c(builderA);
        }
        return i10 >= 26 ? builderA.build() : builderA.build();
    }

    public final void c() {
        this.f30168l.flags |= 2;
    }
}
