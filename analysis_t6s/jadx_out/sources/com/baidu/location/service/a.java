package com.baidu.location.service;

import android.util.Log;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ WeakReference f17251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ LocationService f17252b;

    public a(LocationService locationService, WeakReference weakReference) {
        this.f17252b = locationService;
        this.f17251a = weakReference;
    }

    @Override // java.lang.Runnable
    public void run() {
        LocationService locationService = (LocationService) this.f17251a.get();
        if (locationService == null || locationService.f17248h != 3) {
            return;
        }
        Log.d("baidu_location_service", "baidu location service force stopped ...");
        locationService.f17249i = false;
        locationService.d();
    }
}
