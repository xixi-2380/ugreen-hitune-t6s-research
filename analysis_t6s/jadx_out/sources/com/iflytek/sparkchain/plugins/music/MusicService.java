package com.iflytek.sparkchain.plugins.music;

import F0.a;
import android.accessibilityservice.AccessibilityService;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class MusicService extends AccessibilityService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22607a = "SparkChain";

    public static boolean a(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return false;
        }
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.performAction(16);
            return true;
        }
        AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent();
        if (parent == null) {
            return false;
        }
        boolean zA = a(parent);
        parent.recycle();
        return zA;
    }

    public void b(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence text = accessibilityNodeInfo.getText();
        if (text == null) {
            text = "";
        }
        Bundle bundle = new Bundle();
        bundle.putInt("ACTION_ARGUMENT_SELECTION_START_INT", 0);
        bundle.putInt("ACTION_ARGUMENT_SELECTION_END_INT", text.length());
        accessibilityNodeInfo.performAction(1);
        accessibilityNodeInfo.performAction(131072, bundle);
        accessibilityNodeInfo.performAction(32768);
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        CharSequence packageName = accessibilityEvent.getPackageName();
        if (32 == accessibilityEvent.getEventType() && !TextUtils.isEmpty(packageName)) {
            Log.d("SparkChain", ((Object) packageName) + " ");
            if ("com.netease.cloudmusic".equals(packageName.toString())) {
                Log.d("SparkChain", accessibilityEvent.toString());
                AccessibilityNodeInfo accessibilityNodeInfoB = a.b(this, "com.netease.cloudmusic:id/searchBar");
                if (accessibilityNodeInfoB != null) {
                    a(accessibilityNodeInfoB);
                    accessibilityNodeInfoB.recycle();
                } else {
                    Log.d("SparkChain", "searchBar not found");
                }
                AccessibilityNodeInfo accessibilityNodeInfoB2 = a.b(this, "com.netease.cloudmusic:id/search_src_text");
                if (accessibilityNodeInfoB2 == null) {
                    Log.d("SparkChain", "searchSrcText not found");
                    return;
                }
                b(accessibilityNodeInfoB2);
                AccessibilityNodeInfo accessibilityNodeInfoB3 = a.b(this, "com.netease.cloudmusic:id/toSearch");
                if (accessibilityNodeInfoB3 != null) {
                    if (a(accessibilityNodeInfoB3)) {
                        try {
                            Thread.sleep(3000L);
                            AccessibilityNodeInfo accessibilityNodeInfoB4 = a.b(this, "com.netease.cloudmusic:id/actionView");
                            if (accessibilityNodeInfoB4 != null) {
                                a(accessibilityNodeInfoB4);
                                accessibilityNodeInfoB4.recycle();
                            } else {
                                Log.d("SparkChain", "playAll not found");
                            }
                        } catch (InterruptedException e10) {
                            throw new RuntimeException(e10);
                        }
                    }
                    accessibilityNodeInfoB3.recycle();
                } else {
                    Log.d("SparkChain", "toSearch not found");
                }
                accessibilityNodeInfoB2.recycle();
            }
        }
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
        Log.e("SparkChain", "MusicService Interrupted");
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onServiceConnected() {
        super.onServiceConnected();
        Log.e("SparkChain", "MusicService Connected");
    }
}
