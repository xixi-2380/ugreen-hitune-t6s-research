package p113i6;

import android.content.ContentResolver;
import android.location.LocationManager;
import android.os.Build;
import android.provider.Settings;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContentResolver f31085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LocationManager f31086b;

    public g(ContentResolver contentResolver, LocationManager locationManager) {
        this.f31085a = contentResolver;
        this.f31086b = locationManager;
    }

    public final boolean a() {
        int i3 = Build.VERSION.SDK_INT;
        LocationManager locationManager = this.f31086b;
        if (i3 >= 28) {
            return locationManager.isLocationEnabled();
        }
        try {
            return Settings.Secure.getInt(this.f31085a, "location_mode") != 0;
        } catch (Settings.SettingNotFoundException e10) {
            p019b6.g.e(5, e10, "Could not use LOCATION_MODE check. Falling back to a legacy/heuristic function.", new Object[0]);
            return locationManager.isProviderEnabled("network") || locationManager.isProviderEnabled("gps");
        }
    }
}
