package com.google.zxing.pdf417.decoder;

import com.google.zxing.NotFoundException;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p208q5.b f22211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.zxing.g f22212b;
    public final com.google.zxing.g c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.zxing.g f22213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.zxing.g f22214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f22215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f22216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f22217h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f22218i;

    public b(p208q5.b bVar, com.google.zxing.g gVar, com.google.zxing.g gVar2, com.google.zxing.g gVar3, com.google.zxing.g gVar4) throws NotFoundException {
        boolean z10 = gVar == null || gVar2 == null;
        boolean z11 = gVar3 == null || gVar4 == null;
        if (z10 && z11) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (z10) {
            gVar = new com.google.zxing.g(CropImageView.DEFAULT_ASPECT_RATIO, gVar3.f22157b);
            gVar2 = new com.google.zxing.g(CropImageView.DEFAULT_ASPECT_RATIO, gVar4.f22157b);
        } else if (z11) {
            int i3 = bVar.f37401a;
            gVar3 = new com.google.zxing.g(i3 - 1, gVar.f22157b);
            gVar4 = new com.google.zxing.g(i3 - 1, gVar2.f22157b);
        }
        this.f22211a = bVar;
        this.f22212b = gVar;
        this.c = gVar2;
        this.f22213d = gVar3;
        this.f22214e = gVar4;
        this.f22215f = (int) Math.min(gVar.f22156a, gVar2.f22156a);
        this.f22216g = (int) Math.max(gVar3.f22156a, gVar4.f22156a);
        this.f22217h = (int) Math.min(gVar.f22157b, gVar3.f22157b);
        this.f22218i = (int) Math.max(gVar2.f22157b, gVar4.f22157b);
    }

    public b(b bVar) {
        this.f22211a = bVar.f22211a;
        this.f22212b = bVar.f22212b;
        this.c = bVar.c;
        this.f22213d = bVar.f22213d;
        this.f22214e = bVar.f22214e;
        this.f22215f = bVar.f22215f;
        this.f22216g = bVar.f22216g;
        this.f22217h = bVar.f22217h;
        this.f22218i = bVar.f22218i;
    }
}
