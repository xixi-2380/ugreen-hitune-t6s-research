package Ac;

import java.security.AccessControlException;
import java.util.HashMap;
import kotlin.reflect.jvm.internal.impl.load.java.v;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader$Kind;
import kotlin.reflect.jvm.internal.impl.load.kotlin.q;
import kotlin.reflect.jvm.internal.impl.load.kotlin.s;
import p056e1.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements s {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f163i;
    public static final HashMap j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f165b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String[] f166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String[] f167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String[] f168f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public KotlinClassHeader$Kind f169g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f170h;

    static {
        try {
            f163i = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            f163i = false;
        }
        HashMap map = new HashMap();
        j = map;
        map.put(kotlin.reflect.jvm.internal.impl.name.g.j(new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal.KotlinClass")), KotlinClassHeader$Kind.CLASS);
        map.put(kotlin.reflect.jvm.internal.impl.name.g.j(new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal.KotlinFileFacade")), KotlinClassHeader$Kind.FILE_FACADE);
        map.put(kotlin.reflect.jvm.internal.impl.name.g.j(new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal.KotlinMultifileClass")), KotlinClassHeader$Kind.MULTIFILE_CLASS);
        map.put(kotlin.reflect.jvm.internal.impl.name.g.j(new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal.KotlinMultifileClassPart")), KotlinClassHeader$Kind.MULTIFILE_CLASS_PART);
        map.put(kotlin.reflect.jvm.internal.impl.name.g.j(new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal.KotlinSyntheticClass")), KotlinClassHeader$Kind.SYNTHETIC_CLASS);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.s
    public final q c(kotlin.reflect.jvm.internal.impl.name.b bVar, p224rc.a aVar) {
        KotlinClassHeader$Kind kotlinClassHeader$Kind;
        kotlin.reflect.jvm.internal.impl.name.c cVarA = bVar.a();
        if (cVarA.equals(v.f34299a)) {
            return new e(this, 0);
        }
        if (cVarA.equals(v.f34310o)) {
            return new h(this, 1);
        }
        if (f163i || this.f169g != null || (kotlinClassHeader$Kind = (KotlinClassHeader$Kind) j.get(bVar)) == null) {
            return null;
        }
        this.f169g = kotlinClassHeader$Kind;
        return new org.bouncycastle.jcajce.util.a(this, 1);
    }
}
