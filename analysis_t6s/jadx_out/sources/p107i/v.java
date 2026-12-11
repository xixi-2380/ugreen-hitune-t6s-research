package p107i;

import S1.c;
import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import com.google.common.base.B;
import java.util.Calendar;
import p289y3.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class v extends c {
    public final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f30983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f30984e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(y yVar, J j) {
        super(yVar);
        this.f30983d = yVar;
        this.f30984e = j;
    }

    @Override // S1.c
    public final IntentFilter e() {
        switch (this.c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // S1.c
    public final int g() {
        Location location;
        boolean z10;
        long j;
        Location lastKnownLocation;
        switch (this.c) {
            case 0:
                return r.a((PowerManager) this.f30984e) ? 2 : 1;
            default:
                J j2 = (J) this.f30984e;
                B b10 = (B) j2.f30881d;
                LocationManager locationManager = (LocationManager) j2.c;
                if (b10.c <= System.currentTimeMillis()) {
                    Context context = (Context) j2.f30880b;
                    Location lastKnownLocation2 = null;
                    if (a.p(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                            lastKnownLocation = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                        } catch (Exception e10) {
                            Log.d("TwilightManager", "Failed to get last known location", e10);
                        }
                        location = lastKnownLocation;
                    } else {
                        location = null;
                    }
                    if (a.p(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e11) {
                            Log.d("TwilightManager", "Failed to get last known location", e11);
                        }
                    }
                    if (lastKnownLocation2 == null || location == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > location.getTime()) {
                        location = lastKnownLocation2;
                    }
                    z10 = false;
                    if (location != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (I.f30875d == null) {
                            I.f30875d = new I();
                        }
                        I i3 = I.f30875d;
                        i3.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis - 86400000);
                        i3.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis);
                        z10 = i3.c == 1;
                        long j3 = i3.f30877b;
                        long j9 = i3.f30876a;
                        i3.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis + 86400000);
                        long j10 = i3.f30877b;
                        if (j3 == -1 || j9 == -1) {
                            j = jCurrentTimeMillis + 43200000;
                        } else {
                            if (jCurrentTimeMillis > j9) {
                                j3 = j10;
                            } else if (jCurrentTimeMillis > j3) {
                                j3 = j9;
                            }
                            j = j3 + 60000;
                        }
                        b10.f21504b = z10;
                        b10.c = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i10 = Calendar.getInstance().get(11);
                        if (i10 < 6 || i10 >= 22) {
                            z10 = true;
                        }
                    }
                    break;
                } else {
                    z10 = b10.f21504b;
                }
                return z10 ? 2 : 1;
        }
    }

    @Override // S1.c
    public final void p() throws IllegalAccessException {
        switch (this.c) {
            case 0:
                this.f30983d.u(true, true);
                break;
            default:
                this.f30983d.u(true, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(y yVar, Context context) {
        super(yVar);
        this.f30983d = yVar;
        this.f30984e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
