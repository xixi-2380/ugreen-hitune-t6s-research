package p056e1;

import A6.a;
import android.content.pm.PackageInfo;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p042d1.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Pattern f30185d;

    public j() {
        super("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
        this.f30185d = Pattern.compile("\\A\\d+");
    }

    @Override // p056e1.c
    public final boolean a() {
        return Build.VERSION.SDK_INT >= 33;
    }

    @Override // p056e1.c
    public final boolean b() {
        int i3;
        PackageInfo packageInfoA;
        boolean zB = super.b();
        if (!zB || (i3 = Build.VERSION.SDK_INT) >= 29) {
            return zB;
        }
        boolean z10 = b.f29996a;
        if (i3 >= 26) {
            packageInfoA = a.f();
        } else {
            try {
                packageInfoA = b.a();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                packageInfoA = null;
            }
        }
        if (packageInfoA == null) {
            return false;
        }
        Matcher matcher = this.f30185d.matcher(packageInfoA.versionName);
        return matcher.find() && Integer.parseInt(packageInfoA.versionName.substring(matcher.start(), matcher.end())) >= 105;
    }
}
