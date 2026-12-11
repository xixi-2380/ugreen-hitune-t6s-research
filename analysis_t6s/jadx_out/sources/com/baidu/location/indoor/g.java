package com.baidu.location.indoor;

import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class g extends ScanCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f16999a;

    public g(f fVar) {
        this.f16999a = fVar;
    }

    @Override // android.bluetooth.le.ScanCallback
    public void onScanResult(int i3, ScanResult scanResult) {
        long jElapsedRealtimeNanos;
        boolean z10;
        if (this.f16999a.f16976e == null || scanResult.getDevice() == null || TextUtils.isEmpty(scanResult.getDevice().getAddress())) {
            return;
        }
        this.f16999a.f16975b = System.currentTimeMillis();
        this.f16999a.f16976e.put(scanResult.getDevice().getAddress(), scanResult);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f16999a.f16988s;
        if (jCurrentTimeMillis > 800 || jCurrentTimeMillis < -100) {
            this.f16999a.f16976e.values().size();
            this.f16999a.f16988s = System.currentTimeMillis();
            long timestampNanos = scanResult.getTimestampNanos() / 1000000;
            try {
                jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000000;
            } catch (Error unused) {
                jElapsedRealtimeNanos = 0;
            }
            Iterator it = this.f16999a.f16976e.entrySet().iterator();
            while (it.hasNext()) {
                ScanResult scanResult2 = (ScanResult) ((Map.Entry) it.next()).getValue();
                if (timestampNanos - (scanResult2.getTimestampNanos() / 1000000) > 2500) {
                    it.remove();
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (jElapsedRealtimeNanos != 0 && !z10 && jElapsedRealtimeNanos - (scanResult2.getTimestampNanos() / 1000000) > 2500) {
                    it.remove();
                }
            }
            this.f16999a.f16976e.values().size();
            this.f16999a.j();
        }
    }
}
