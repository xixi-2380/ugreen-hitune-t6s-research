package coil;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f14200a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static i f14201b;

    public static final g a(Context context) {
        i iVar = f14201b;
        if (iVar != null) {
            return iVar;
        }
        synchronized (f14200a) {
            i iVar2 = f14201b;
            if (iVar2 != null) {
                return iVar2;
            }
            context.getApplicationContext();
            i iVarA = new f(context).a();
            f14201b = iVarA;
            return iVarA;
        }
    }
}
