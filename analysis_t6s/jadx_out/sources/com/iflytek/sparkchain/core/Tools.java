package com.iflytek.sparkchain.core;

import com.google.android.exoplayer2.AbstractC1141j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class Tools {
    private ArrayList<Fa.a> pluginList;

    public Tools() {
        this.pluginList = new ArrayList<>();
    }

    public Tools append(Fa.a aVar) {
        this.pluginList.add(aVar);
        return this;
    }

    public ArrayList<Fa.a> getAllPlugin() {
        return this.pluginList;
    }

    public Fa.a getPlugin(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Iterator<Fa.a> it = this.pluginList.iterator();
        if (it.hasNext()) {
            throw AbstractC1141j.j(it);
        }
        return null;
    }

    public String toString() {
        JSONArray jSONArray = new JSONArray();
        Iterator<Fa.a> it = this.pluginList.iterator();
        if (!it.hasNext()) {
            return jSONArray.toString();
        }
        if (it.next() != null) {
            throw new ClassCastException();
        }
        new JSONObject();
        throw null;
    }

    public Tools(Fa.a[] aVarArr) {
        ArrayList<Fa.a> arrayList = new ArrayList<>();
        this.pluginList = arrayList;
        arrayList.addAll(Arrays.asList(aVarArr));
    }

    public Tools append(Tools tools) {
        this.pluginList.addAll(tools.getAllPlugin());
        return this;
    }

    public Tools append(Fa.a[] aVarArr) {
        this.pluginList.addAll(Arrays.asList(aVarArr));
        return this;
    }
}
