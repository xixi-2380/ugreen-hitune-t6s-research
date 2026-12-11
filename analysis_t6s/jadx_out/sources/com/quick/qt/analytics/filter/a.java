package com.quick.qt.analytics.filter;

import android.text.TextUtils;
import com.quick.qt.analytics.AnalyticsConfig;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class a extends EventList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f23903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f23904b;

    public a(String str, String str2) {
        super(str, str2);
        this.f23904b = new Object();
    }

    @Override // com.quick.qt.analytics.filter.EventList
    public void eventListChange() {
        if (TextUtils.isEmpty(this.mEventList)) {
            return;
        }
        synchronized (this.f23904b) {
            this.f23903a = null;
            this.f23903a = new d(false, this.mEventList);
        }
    }

    @Override // com.quick.qt.analytics.filter.EventList
    public boolean matchHit(String str) {
        boolean zA;
        if (TextUtils.isEmpty(this.mEventList)) {
            return false;
        }
        synchronized (this.f23904b) {
            try {
                if (this.f23903a == null) {
                    this.f23903a = new d(false, this.mEventList);
                }
                zA = this.f23903a.a(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zA;
    }

    @Override // com.quick.qt.analytics.filter.EventList
    public void setMD5ClearFlag(boolean z10) {
        AnalyticsConfig.CLEAR_EKV_BL = z10;
    }
}
