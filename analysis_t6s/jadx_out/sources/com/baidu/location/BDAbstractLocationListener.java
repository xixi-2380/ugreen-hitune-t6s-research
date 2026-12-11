package com.baidu.location;

/* JADX INFO: loaded from: classes.dex */
public abstract class BDAbstractLocationListener {
    public abstract void onReceiveLocation(BDLocation bDLocation);

    public void onReceiveLocString(String str) {
    }

    public void onReceiveVdrLocation(BDLocation bDLocation) {
    }

    public void onConnectHotSpotMessage(String str, int i3) {
    }

    public void onLocDiagnosticMessage(int i3, int i10, String str) {
    }
}
