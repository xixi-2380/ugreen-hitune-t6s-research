package p055e0;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static String c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NotificationManager f30172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f30170b = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static HashSet f30171d = new HashSet();

    public l(Context context) {
        this.f30172a = (NotificationManager) context.getSystemService("notification");
    }
}
