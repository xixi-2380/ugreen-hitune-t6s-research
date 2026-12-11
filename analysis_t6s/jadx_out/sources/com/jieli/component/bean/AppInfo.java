package com.jieli.component.bean;

import D0.c;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class AppInfo {
    private boolean isSystem;
    private Drawable logo;
    private String name;
    private String packageName;
    private int versionCode;
    private String versionName;

    public Drawable getLogo() {
        return this.logo;
    }

    public String getName() {
        return this.name;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int getVersionCode() {
        return this.versionCode;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public boolean isSystem() {
        return this.isSystem;
    }

    public AppInfo setLogo(Drawable drawable) {
        this.logo = drawable;
        return this;
    }

    public AppInfo setName(String str) {
        this.name = str;
        return this;
    }

    public AppInfo setPackageName(String str) {
        this.packageName = str;
        return this;
    }

    public AppInfo setSystem(boolean z10) {
        this.isSystem = z10;
        return this;
    }

    public AppInfo setVersionCode(int i3) {
        this.versionCode = i3;
        return this;
    }

    public AppInfo setVersionName(String str) {
        this.versionName = str;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AppInfo{name='");
        sb2.append(this.name);
        sb2.append("', packageName='");
        sb2.append(this.packageName);
        sb2.append("', isSystem=");
        sb2.append(this.isSystem);
        sb2.append(", logo=");
        sb2.append(this.logo);
        sb2.append(", versionName='");
        sb2.append(this.versionName);
        sb2.append("', versionCode=");
        return c.m(sb2, this.versionCode, '}');
    }
}
