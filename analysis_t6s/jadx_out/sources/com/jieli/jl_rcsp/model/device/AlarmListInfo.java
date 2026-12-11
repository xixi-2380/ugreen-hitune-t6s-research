package com.jieli.jl_rcsp.model.device;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class AlarmListInfo {
    private List<AlarmBean> alarmBeans;
    private int version;

    public AlarmListInfo(List<AlarmBean> list) {
        setAlarmBeans(list);
    }

    public List<AlarmBean> getAlarmBeans() {
        return this.alarmBeans;
    }

    public int getVersion() {
        return this.version;
    }

    public void setAlarmBeans(List<AlarmBean> list) {
        this.alarmBeans = list;
    }

    public void setVersion(int i3) {
        this.version = i3;
    }

    public AlarmListInfo(int i3, List<AlarmBean> list) {
        this.version = i3;
        this.alarmBeans = list;
    }
}
