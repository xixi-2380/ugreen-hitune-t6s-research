package com.jieli.jl_rcsp.model.device;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DefaultAlarmBell {
    private int index;
    private String name;
    private boolean selected;

    public DefaultAlarmBell() {
    }

    public int getIndex() {
        return this.index;
    }

    public String getName() {
        return this.name;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public void setIndex(int i3) {
        this.index = i3;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSelected(boolean z10) {
        this.selected = z10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DefaultAlarmBell{name='");
        sb2.append(this.name);
        sb2.append("', index=");
        sb2.append(this.index);
        sb2.append(", selected=");
        return d1.u(sb2, this.selected, '}');
    }

    public DefaultAlarmBell(int i3, String str, boolean z10) {
        this.name = str;
        this.index = i3;
        this.selected = z10;
    }
}
