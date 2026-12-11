package p235s8;

import B8.b;
import E8.k;
import Ne.d;
import Ob.h;
import Q8.l;
import android.content.SharedPreferences;
import com.th3rdwave.safeareacontext.g;
import com.ugreen.unisdk.h6magic.utlis.c;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.util.Arrays;
import kotlin.m;
import p149l8.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f37664b;

    public /* synthetic */ j(k kVar, int i3) {
        this.f37663a = i3;
        this.f37664b = kVar;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0124  */
    @Override // Ob.h
    public final Object apply(Object obj) {
        int i3 = this.f37663a;
        k kVar = this.f37664b;
        switch (i3) {
            case 0:
                ((Number) obj).byteValue();
                return kVar.f37667d;
            default:
                a it = (a) obj;
                kotlin.jvm.internal.h.g(it, "it");
                if (it.f35644a != 2 || it.f35645b != 33) {
                    throw new IllegalArgumentException();
                }
                byte[] bArr = it.c;
                if (bArr != null) {
                    SharedPreferences.Editor editor = kVar.f37666b.edit();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    kotlin.jvm.internal.h.f(editor, "editor");
                    com.google.zxing.datamatrix.decoder.a aVar = new com.google.zxing.datamatrix.decoder.a(bArr);
                    boolean z10 = false;
                    try {
                        c cVarB = aVar.b();
                        if (cVarB == null || cVarB.f29940a != 17) {
                            cVarB = null;
                        }
                        if (cVarB == null) {
                            throw new IllegalStateException();
                        }
                        byte[] bArr2 = (byte[]) cVarB.f29941b;
                        if (!Arrays.equals(kVar.f37667d.f39367b, bArr2)) {
                            kVar.f37667d = new p292y8.a(bArr2);
                            kVar.f37671h.onNext(Byte.valueOf(cVarB.f29940a));
                            Object obj2 = k.k;
                            String key = g.a((byte) 17);
                            kotlin.jvm.internal.h.g(key, "key");
                            editor.putString(key, l.g(bArr2));
                            z10 = true;
                        }
                        k kVar2 = kVar.f37669f;
                        p292y8.a aVar2 = kVar.f37667d;
                        kVar2.getClass();
                        kotlin.jvm.internal.h.g(aVar2, "<set-?>");
                        kVar2.f1343b = aVar2;
                        b.j = !kVar.f37667d.c(553);
                        Ne.b bVar = d.f3853a;
                        bVar.o("Fc#ConfigFeature");
                        bVar.e("_deviceInfo:%s", kVar.f37667d.toString());
                        boolean zH = kVar.h(aVar, (byte) 20, editor) | z10 | kVar.h(aVar, BinaryMemcacheOpcodes.QUITQ, editor) | kVar.h(aVar, BinaryMemcacheOpcodes.PREPENDQ, editor) | kVar.h(aVar, BinaryMemcacheOpcodes.GATKQ, editor) | kVar.h(aVar, (byte) 39, editor) | kVar.h(aVar, (byte) 42, editor) | kVar.h(aVar, (byte) 48, editor);
                        boolean zH2 = kVar.h(aVar, (byte) 45, editor);
                        while (true) {
                            zH |= zH2;
                            try {
                                c cVarB2 = aVar.b();
                                if (cVarB2 != null) {
                                    cVarB = cVarB2;
                                } else {
                                    cVarB2 = null;
                                }
                                if (cVarB2 != null) {
                                    try {
                                        zH2 = kVar.g(cVarB.f29940a, (byte[]) cVarB.f29941b, editor);
                                    } catch (IllegalStateException e10) {
                                        e = e10;
                                    }
                                } else {
                                    kVar.f37670g.i((byte[]) kVar.f37668e.get((byte) -55));
                                    if (zH) {
                                        editor.apply();
                                    }
                                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                    Ne.b bVar2 = d.f3853a;
                                    bVar2.o("Fc#ConfigFeature");
                                    bVar2.e("updateAll %d,%b", Long.valueOf(jCurrentTimeMillis2), Boolean.valueOf(zH));
                                }
                            } catch (IllegalStateException e11) {
                                e = e11;
                            }
                            z10 = zH;
                            Ne.b bVar3 = d.f3853a;
                            bVar3.o("Fc#ConfigFeature");
                            bVar3.m(e);
                            zH = z10;
                            if (zH) {
                                editor.apply();
                            }
                            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                            Ne.b bVar4 = d.f3853a;
                            bVar4.o("Fc#ConfigFeature");
                            bVar4.e("updateAll %d,%b", Long.valueOf(jCurrentTimeMillis3), Boolean.valueOf(zH));
                        }
                    } catch (IllegalStateException e12) {
                        e = e12;
                    }
                }
                return m.f33901a;
        }
    }
}
