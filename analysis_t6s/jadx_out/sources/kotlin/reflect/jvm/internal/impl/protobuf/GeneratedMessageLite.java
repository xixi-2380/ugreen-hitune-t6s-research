package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class GeneratedMessageLite extends AbstractC1995a implements Serializable {
    public GeneratedMessageLite() {
    }

    public static Method getMethodOrDie(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e10) {
            String name = cls.getName();
            String strValueOf = String.valueOf(str);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + name.length() + 45);
            D0.c.C(sb2, "Generated message class \"", name, "\" missing method \"", strValueOf);
            sb2.append("\".");
            throw new RuntimeException(sb2.toString(), e10);
        }
    }

    public static Object invokeOrDie(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static <ContainingType extends y, Type> p newRepeatedGeneratedExtension(ContainingType containingtype, y yVar, r rVar, int i3, WireFormat$FieldType wireFormat$FieldType, boolean z10, Class cls) {
        return new p(containingtype, Collections.EMPTY_LIST, yVar, new o(rVar, i3, wireFormat$FieldType, true, z10), cls);
    }

    public static <ContainingType extends y, Type> p newSingularGeneratedExtension(ContainingType containingtype, Type type, y yVar, r rVar, int i3, WireFormat$FieldType wireFormat$FieldType, Class cls) {
        return new p(containingtype, type, yVar, new o(rVar, i3, wireFormat$FieldType, false, false), cls);
    }

    public abstract /* synthetic */ y getDefaultInstanceForType();

    public A getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.y
    public abstract /* synthetic */ int getSerializedSize();

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.z
    public abstract /* synthetic */ boolean isInitialized();

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.y
    public abstract /* synthetic */ x newBuilderForType();

    public boolean parseUnknownField(C1999e c1999e, C2000f c2000f, C2002h c2002h, int i3) throws IOException {
        return c1999e.p(i3, c2000f);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.y
    public abstract /* synthetic */ x toBuilder();

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.y
    public abstract /* synthetic */ void writeTo(C2000f c2000f) throws IOException;

    public GeneratedMessageLite(AbstractC2006l abstractC2006l) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:4:0x0016  */
    public static <MessageType extends y> boolean parseUnknownField(C2004j c2004j, MessageType messagetype, C1999e c1999e, C2000f c2000f, C2002h c2002h, int i3) throws IOException {
        boolean z10;
        Object objBuild;
        y yVar;
        int i10 = i3 & 7;
        p pVar = (p) c2002h.f34526a.get(new C2001g(messagetype, i3 >>> 3));
        boolean z11 = false;
        if (pVar == null) {
            z10 = false;
            z11 = true;
        } else {
            o oVar = pVar.f34542d;
            WireFormat$FieldType wireFormat$FieldType = oVar.c;
            C2004j c2004j2 = C2004j.c;
            if (i10 == wireFormat$FieldType.getWireType()) {
                z10 = false;
            } else if (oVar.f34538d && oVar.c.isPackable() && i10 == 2) {
                z10 = true;
            } else {
                z10 = false;
                z11 = true;
            }
        }
        if (z11) {
            return c1999e.p(i3, c2000f);
        }
        if (z10) {
            int iC = c1999e.c(c1999e.j());
            o oVar2 = pVar.f34542d;
            if (oVar2.c == WireFormat$FieldType.ENUM) {
                while (c1999e.a() > 0) {
                    q qVarFindValueByNumber = oVar2.f34536a.findValueByNumber(c1999e.j());
                    if (qVarFindValueByNumber == null) {
                        return true;
                    }
                    c2004j.a(oVar2, pVar.b(qVarFindValueByNumber));
                }
            } else {
                while (c1999e.a() > 0) {
                    c2004j.a(oVar2, C2004j.h(c1999e, oVar2.c));
                }
            }
            c1999e.b(iC);
            return true;
        }
        int[] iArr = AbstractC2005k.f34531a;
        o oVar3 = pVar.f34542d;
        int i11 = iArr[oVar3.c.getJavaType().ordinal()];
        if (i11 == 1) {
            x builder = (oVar3.f34538d || (yVar = (y) c2004j.f34529a.get(oVar3)) == null) ? null : yVar.toBuilder();
            if (builder == null) {
                builder = pVar.c.newBuilderForType();
            }
            if (oVar3.c == WireFormat$FieldType.GROUP) {
                int i12 = oVar3.f34537b;
                int i13 = c1999e.f34519i;
                if (i13 >= 64) {
                    throw InvalidProtocolBufferException.recursionLimitExceeded();
                }
                c1999e.f34519i = i13 + 1;
                builder.a(c1999e, c2002h);
                if (c1999e.f34516f != ((i12 << 3) | 4)) {
                    throw InvalidProtocolBufferException.invalidEndTag();
                }
                c1999e.f34519i--;
            } else {
                int iJ = c1999e.j();
                if (c1999e.f34519i >= 64) {
                    throw InvalidProtocolBufferException.recursionLimitExceeded();
                }
                int iC2 = c1999e.c(iJ);
                c1999e.f34519i++;
                builder.a(c1999e, c2002h);
                if (c1999e.f34516f != 0) {
                    throw InvalidProtocolBufferException.invalidEndTag();
                }
                c1999e.f34519i--;
                c1999e.b(iC2);
            }
            objBuild = builder.build();
        } else if (i11 != 2) {
            objBuild = C2004j.h(c1999e, oVar3.c);
        } else {
            int iJ2 = c1999e.j();
            q qVarFindValueByNumber2 = oVar3.f34536a.findValueByNumber(iJ2);
            if (qVarFindValueByNumber2 == null) {
                c2000f.t(i3);
                c2000f.t(iJ2);
                return true;
            }
            objBuild = qVarFindValueByNumber2;
        }
        if (oVar3.f34538d) {
            c2004j.a(oVar3, pVar.b(objBuild));
            return true;
        }
        c2004j.i(oVar3, pVar.b(objBuild));
        return true;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static abstract class ExtendableMessage<MessageType extends ExtendableMessage<MessageType>> extends GeneratedMessageLite implements z {
        private final C2004j extensions;

        public ExtendableMessage() {
            this.extensions = new C2004j();
        }

        private void verifyExtensionContainingType(p pVar) {
            if (pVar.f34540a != getDefaultInstanceForType()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        public boolean extensionsAreInitialized() {
            E e10 = this.extensions.f34529a;
            for (int i3 = 0; i3 < e10.f34493b.size(); i3++) {
                if (!C2004j.e((Map.Entry) e10.f34493b.get(i3))) {
                    return false;
                }
            }
            Iterator it = e10.c().iterator();
            while (it.hasNext()) {
                if (!C2004j.e((Map.Entry) it.next())) {
                    return false;
                }
            }
            return true;
        }

        public int extensionsSerializedSize() {
            E e10 = this.extensions.f34529a;
            int iD = 0;
            for (int i3 = 0; i3 < e10.f34493b.size(); i3++) {
                Map.Entry entry = (Map.Entry) e10.f34493b.get(i3);
                iD += C2004j.d((o) entry.getKey(), entry.getValue());
            }
            for (Map.Entry entry2 : e10.c()) {
                iD += C2004j.d((o) entry2.getKey(), entry2.getValue());
            }
            return iD;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public abstract /* synthetic */ y getDefaultInstanceForType();

        /* JADX WARN: Type inference failed for: r1v4, types: [Type, java.util.ArrayList] */
        public final <Type> Type getExtension(p pVar) {
            verifyExtensionContainingType(pVar);
            C2004j c2004j = this.extensions;
            Type type = (Type) c2004j.f34529a.get(pVar.f34542d);
            if (type == null) {
                return (Type) pVar.f34541b;
            }
            o oVar = pVar.f34542d;
            if (!oVar.f34538d) {
                return (Type) pVar.a(type);
            }
            if (oVar.c.getJavaType() != WireFormat$JavaType.ENUM) {
                return type;
            }
            ?? r3 = (Type) new ArrayList();
            Iterator it = ((List) type).iterator();
            while (it.hasNext()) {
                r3.add(pVar.a(it.next()));
            }
            return r3;
        }

        public final <Type> int getExtensionCount(p pVar) {
            verifyExtensionContainingType(pVar);
            C2004j c2004j = this.extensions;
            o oVar = pVar.f34542d;
            c2004j.getClass();
            if (!oVar.f34538d) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            Object obj = c2004j.f34529a.get(oVar);
            if (obj == null) {
                return 0;
            }
            return ((List) obj).size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
        public abstract /* synthetic */ int getSerializedSize();

        public final <Type> boolean hasExtension(p pVar) {
            verifyExtensionContainingType(pVar);
            C2004j c2004j = this.extensions;
            o oVar = pVar.f34542d;
            c2004j.getClass();
            if (oVar.f34538d) {
                throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
            }
            return c2004j.f34529a.get(oVar) != null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.z
        public abstract /* synthetic */ boolean isInitialized();

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public void makeExtensionsImmutable() {
            this.extensions.f();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
        public abstract /* synthetic */ x newBuilderForType();

        public C2008n newExtensionWriter() {
            return new C2008n(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public boolean parseUnknownField(C1999e c1999e, C2000f c2000f, C2002h c2002h, int i3) throws IOException {
            return GeneratedMessageLite.parseUnknownField(this.extensions, getDefaultInstanceForType(), c1999e, c2000f, c2002h, i3);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
        public abstract /* synthetic */ x toBuilder();

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
        public abstract /* synthetic */ void writeTo(C2000f c2000f) throws IOException;

        public ExtendableMessage(AbstractC2007m abstractC2007m) {
            abstractC2007m.f34533b.f();
            abstractC2007m.c = false;
            this.extensions = abstractC2007m.f34533b;
        }

        public final <Type> Type getExtension(p pVar, int i3) {
            verifyExtensionContainingType(pVar);
            C2004j c2004j = this.extensions;
            o oVar = pVar.f34542d;
            c2004j.getClass();
            if (oVar.f34538d) {
                Object obj = c2004j.f34529a.get(oVar);
                if (obj != null) {
                    return (Type) pVar.a(((List) obj).get(i3));
                }
                throw new IndexOutOfBoundsException();
            }
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
    }

    public void makeExtensionsImmutable() {
    }
}
