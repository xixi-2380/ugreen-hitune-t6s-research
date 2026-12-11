package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public enum c implements Const {
    TEXT(0),
    AUDIO(1),
    IMAGE(2),
    VIDEO(3),
    PER(4),
    OTHER(-1);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22572a;

    c(int i3) {
        this.f22572a = i3;
    }

    public static c a(int i3) {
        c cVar = TEXT;
        if (i3 == cVar.f22572a) {
            return cVar;
        }
        c cVar2 = AUDIO;
        if (i3 == cVar2.f22572a) {
            return cVar2;
        }
        c cVar3 = IMAGE;
        if (i3 == cVar3.f22572a) {
            return cVar3;
        }
        c cVar4 = VIDEO;
        if (i3 == cVar4.f22572a) {
            return cVar4;
        }
        c cVar5 = PER;
        if (i3 == cVar5.f22572a) {
            return cVar5;
        }
        c cVar6 = OTHER;
        if (i3 == cVar6.f22572a) {
            return cVar6;
        }
        throw new IllegalArgumentException("type not supported");
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.f22572a;
    }
}
