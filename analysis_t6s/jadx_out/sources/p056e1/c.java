package p056e1;

import android.os.Build;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements d {
    public static final HashSet c = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30179b;

    public c(String str, String str2) {
        this.f30178a = str;
        this.f30179b = str2;
        c.add(this);
    }

    public abstract boolean a();

    public boolean b() {
        HashSet hashSet = a.f30176a;
        String str = this.f30179b;
        if (hashSet.contains(str)) {
            return true;
        }
        String str2 = Build.TYPE;
        if (!"eng".equals(str2) && !"userdebug".equals(str2)) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(":dev");
        return hashSet.contains(sb2.toString());
    }
}
