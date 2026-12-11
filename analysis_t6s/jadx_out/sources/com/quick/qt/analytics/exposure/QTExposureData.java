package com.quick.qt.analytics.exposure;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class QTExposureData {
    private String event;
    private QTExposureConfig exposureConfig;
    private Map<String, Object> properties;

    public QTExposureData(String str) {
        this(str, null, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            QTExposureData qTExposureData = (QTExposureData) obj;
            if (this.exposureConfig.equals(qTExposureData.exposureConfig) && this.properties.toString().equals(qTExposureData.properties.toString()) && this.event.equals(qTExposureData.event)) {
                return true;
            }
        }
        return false;
    }

    public String getEvent() {
        return this.event;
    }

    public QTExposureConfig getExposureConfig() {
        return this.exposureConfig;
    }

    public Map<String, Object> getProperties() {
        return this.properties;
    }

    public String getViewMultipleId() {
        if (getProperties() == null || getProperties().get(com.quick.qt.analytics.autotrack.b.f23763r) == null) {
            return null;
        }
        return (String) getProperties().get(com.quick.qt.analytics.autotrack.b.f23763r);
    }

    public void setEvent(String str) {
        this.event = str;
    }

    public void setExposureConfig(QTExposureConfig qTExposureConfig) {
        this.exposureConfig = qTExposureConfig;
    }

    public void setProperties(Map<String, Object> map) {
        this.properties = map;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("QTExposureData{exposureConfig=");
        sb2.append(this.exposureConfig);
        sb2.append(", properties=");
        sb2.append(this.properties);
        sb2.append(", event='");
        return d1.p(this.event, "'}", sb2);
    }

    public QTExposureData(String str, Map<String, Object> map) {
        this(str, map, null);
    }

    public QTExposureData(String str, Map<String, Object> map, QTExposureConfig qTExposureConfig) {
        this.event = str;
        this.properties = map;
        this.exposureConfig = qTExposureConfig;
    }
}
