package com.baidu.bbalbscesium.b;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f15775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, com.baidu.bbalbscesium.b.a> f15776b = new HashMap();

    public interface a {
        List<com.baidu.bbalbscesium.b.a> a();
    }

    public c(a aVar) {
        this.f15775a = aVar;
        for (com.baidu.bbalbscesium.b.a aVar2 : aVar.a()) {
            this.f15776b.put(aVar2.a(), aVar2);
        }
    }

    public List<com.baidu.bbalbscesium.b.a> a() {
        return new ArrayList(this.f15776b.values());
    }
}
