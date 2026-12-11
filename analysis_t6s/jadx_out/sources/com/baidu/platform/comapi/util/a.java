package com.baidu.platform.comapi.util;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f19040a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f19041b = "com.baidu.platform.comapi.util.a";
    private final Map<Class<?>, CopyOnWriteArraySet<C0111a>> c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, Object> f19042d = new HashMap();

    /* JADX INFO: renamed from: com.baidu.platform.comapi.util.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class C0111a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f19043a;

        @Override // com.baidu.platform.comapi.util.a.b
        public void a(Object obj) {
            this.f19043a.a(obj);
        }

        public boolean equals(Object obj) {
            return this.f19043a.equals(obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface b {
        void a(Object obj);
    }

    private a() {
    }

    public static a a() {
        return f19040a;
    }

    public void a(Object obj) {
        CopyOnWriteArraySet<C0111a> copyOnWriteArraySet;
        if (this.c.containsKey(obj.getClass())) {
            synchronized (this) {
                copyOnWriteArraySet = this.c.get(obj.getClass());
            }
            Iterator<C0111a> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                k.a(new com.baidu.platform.comapi.util.b(this, it.next(), obj), 0L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(b bVar, Object obj) {
        bVar.a(obj);
    }
}
