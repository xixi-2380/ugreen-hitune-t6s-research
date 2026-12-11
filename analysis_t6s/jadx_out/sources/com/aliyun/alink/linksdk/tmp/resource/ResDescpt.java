package com.aliyun.alink.linksdk.tmp.resource;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ResDescpt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f15704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected List<a> f15705b = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum ResElementType {
        PROPERTY,
        SERVICE,
        EVENT,
        DISCOVERY,
        ALCS
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected String f15706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected ResElementType f15707b;

        public a(String str, ResElementType resElementType) {
            this.f15706a = str;
            this.f15707b = resElementType;
        }
    }

    public ResDescpt(String str) {
        this.f15704a = str;
    }

    public void a(a aVar) {
        this.f15705b.add(aVar);
    }

    public List<a> a() {
        return this.f15705b;
    }
}
