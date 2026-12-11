package com.alibaba.fastjson.support.geo;

import com.alibaba.fastjson.annotation.JSONType;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@JSONType(orders = {"type", "id", "bbox", "coordinates", TmpConstant.DEVICE_MODEL_PROPERTIES}, typeName = "Feature")
public class Feature extends Geometry {
    private Geometry geometry;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f14776id;
    private Map<String, String> properties;

    public Feature() {
        super("Feature");
        this.properties = new LinkedHashMap();
    }

    public Geometry getGeometry() {
        return this.geometry;
    }

    public String getId() {
        return this.f14776id;
    }

    public Map<String, String> getProperties() {
        return this.properties;
    }

    public void setGeometry(Geometry geometry) {
        this.geometry = geometry;
    }

    public void setId(String str) {
        this.f14776id = str;
    }

    public void setProperties(Map<String, String> map) {
        this.properties = map;
    }
}
