package org.bouncycastle.crypto.util;

import Dd.e;
import Dd.f;
import Dd.g;
import Dd.h;
import Dd.i;
import Dd.j;
import Dd.k;
import Dd.l;
import b3.s;
import com.facebook.imagepipeline.cache.m;
import java.util.HashMap;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f36536a = 0;

    static {
        HashMap map = new HashMap();
        e eVar = new e();
        eVar.f1131h = new int[16];
        eVar.reset();
        map.put(MessageDigestAlgorithms.MD5, new p192p2.c());
        f fVar = new f();
        fVar.f1138i = new int[80];
        fVar.reset();
        map.put(MessageDigestAlgorithms.SHA_1, new p192p2.d(24));
        g gVar = new g();
        gVar.f1146l = new int[64];
        gVar.reset();
        map.put(MessageDigestAlgorithms.SHA_224, new p206q2.a(24));
        new h();
        map.put(MessageDigestAlgorithms.SHA_256, new w2.c(24));
        new i();
        map.put(MessageDigestAlgorithms.SHA_384, new s(25));
        new k();
        map.put(MessageDigestAlgorithms.SHA_512, new p031c5.e());
        map.put(new j(224).b(), new com.facebook.imagepipeline.cache.g(25));
        map.put(new j(256).b(), new m(25));
        map.put(new j(384).b(), new p183o6.a(25));
        map.put(new j(512).b(), new com.facebook.imagepipeline.cache.g(24));
        map.put(new l(128).b(), new m(24));
        map.put(new l().b(), new p183o6.a(24));
    }
}
