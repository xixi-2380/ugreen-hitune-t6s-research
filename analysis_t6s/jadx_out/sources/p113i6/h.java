package p113i6;

import android.content.Context;
import android.os.Process;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f31087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f31088b = new HashSet();

    public h(Context context) {
        this.f31087a = context;
    }

    public final boolean a(String[] strArr) {
        boolean z10;
        for (String str : strArr) {
            if (str == null) {
                throw new IllegalArgumentException("permission is null");
            }
            HashSet hashSet = this.f31088b;
            if (hashSet.contains(str)) {
                z10 = true;
            } else {
                z10 = this.f31087a.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
                if (z10) {
                    hashSet.add(str);
                }
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }
}
