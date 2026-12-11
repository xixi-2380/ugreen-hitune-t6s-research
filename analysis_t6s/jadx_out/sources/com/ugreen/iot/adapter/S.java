package com.ugreen.iot.adapter;

import com.ugreen.care.domain.model.SelectorItemType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f28268a;

    static {
        int[] iArr = new int[SelectorItemType.values().length];
        try {
            iArr[SelectorItemType.Single.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SelectorItemType.Multi.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f28268a = iArr;
    }
}
