package com.baidu.location.b;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<c> f16370a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LocationManager f16371b = null;
    private b c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f16372d = false;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static r f16373a = new r();
    }

    public interface c {
        void a(Location location);
    }

    public static r a() {
        return a.f16373a;
    }

    public void b() {
        try {
            if (this.f16371b == null) {
                this.f16371b = (LocationManager) com.baidu.location.f.getServiceContext().getSystemService("location");
            }
            if (this.c == null) {
                this.c = new b();
            }
            LocationManager locationManager = this.f16371b;
            if (locationManager == null || !locationManager.isProviderEnabled("network")) {
                return;
            }
            this.f16371b.requestLocationUpdates("network", 1000L, CropImageView.DEFAULT_ASPECT_RATIO, this.c);
        } catch (Exception unused) {
        }
    }

    public void c() {
        LocationManager locationManager;
        b bVar = this.c;
        if (bVar == null || (locationManager = this.f16371b) == null) {
            return;
        }
        locationManager.removeUpdates(bVar);
        this.c = null;
    }

    public void a(c cVar) {
        if (cVar == null) {
            return;
        }
        if (!this.f16370a.contains(cVar)) {
            this.f16370a.add(cVar);
        }
        if (this.f16370a.size() != 1 || this.f16372d) {
            return;
        }
        b();
        this.f16372d = true;
    }

    public void b(c cVar) {
        if (cVar == null) {
            return;
        }
        this.f16370a.remove(cVar);
        if (this.f16370a.size() == 0 && this.f16372d) {
            c();
            this.f16372d = false;
        }
    }

    public class b implements LocationListener {
        private b() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (location == null) {
                return;
            }
            Iterator<c> it = r.this.f16370a.iterator();
            while (it.hasNext()) {
                it.next().a(location);
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i3, Bundle bundle) {
        }
    }
}
