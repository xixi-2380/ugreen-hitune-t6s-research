package com.quick.qt.analytics.filter;

import android.text.TextUtils;
import com.quick.qt.analytics.AnalyticsConfig;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class b extends EventList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f23905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f23906b;

    public b(String str, String str2) {
        super(str, str2);
        this.f23906b = new Object();
    }

    @Override // com.quick.qt.analytics.filter.EventList
    public void eventListChange() {
        if (TextUtils.isEmpty(this.mEventList)) {
            return;
        }
        synchronized (this.f23906b) {
            this.f23905a = null;
            this.f23905a = new d(true, this.mEventList);
        }
    }

    @Override // com.quick.qt.analytics.filter.EventList
    public boolean matchHit(String str) {
        boolean zA;
        if (TextUtils.isEmpty(this.mEventList)) {
            return true;
        }
        synchronized (this.f23906b) {
            try {
                if (this.f23905a == null) {
                    this.f23905a = new d(true, this.mEventList);
                }
                zA = this.f23905a.a(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zA;
    }

    @Override // com.quick.qt.analytics.filter.EventList
    public void setMD5ClearFlag(boolean z10) {
        AnalyticsConfig.CLEAR_EKV_WL = z10;
    }
}
