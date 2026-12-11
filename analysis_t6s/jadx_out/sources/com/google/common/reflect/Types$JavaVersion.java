package com.google.common.reflect;

import com.google.common.collect.C1196c1;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.google.common.reflect.Types$JavaVersion, still in use, count: 1, list:
  (r0v0 com.google.common.reflect.Types$JavaVersion) from 0x0063: SPUT (r0v0 com.google.common.reflect.Types$JavaVersion) (LINE:100) com.google.common.reflect.Types$JavaVersion.CURRENT com.google.common.reflect.Types$JavaVersion
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
abstract class Types$JavaVersion {
    JAVA6 { // from class: com.google.common.reflect.Types$JavaVersion.1
        @Override // com.google.common.reflect.Types$JavaVersion
        public Type usedInGenericType(Type type) {
            type.getClass();
            if (!(type instanceof Class)) {
                return type;
            }
            Class cls = (Class) type;
            return cls.isArray() ? new Types$GenericArrayTypeImpl(cls.getComponentType()) : type;
        }

        @Override // com.google.common.reflect.Types$JavaVersion
        public GenericArrayType newArrayType(Type type) {
            return new Types$GenericArrayTypeImpl(type);
        }
    },
    JAVA7 { // from class: com.google.common.reflect.Types$JavaVersion.2
        @Override // com.google.common.reflect.Types$JavaVersion
        public Type newArrayType(Type type) {
            if (!(type instanceof Class)) {
                return new Types$GenericArrayTypeImpl(type);
            }
            com.google.common.base.s sVar = z.f22069a;
            return Array.newInstance((Class<?>) type, 0).getClass();
        }

        @Override // com.google.common.reflect.Types$JavaVersion
        public Type usedInGenericType(Type type) {
            type.getClass();
            return type;
        }
    },
    JAVA8 { // from class: com.google.common.reflect.Types$JavaVersion.3
        @Override // com.google.common.reflect.Types$JavaVersion
        public Type newArrayType(Type type) {
            return Types$JavaVersion.JAVA7.newArrayType(type);
        }

        @Override // com.google.common.reflect.Types$JavaVersion
        public String typeName(Type type) {
            try {
                return (String) Type.class.getMethod("getTypeName", null).invoke(type, null);
            } catch (IllegalAccessException e10) {
                e = e10;
                throw new RuntimeException(e);
            } catch (NoSuchMethodException unused) {
                throw new AssertionError("Type.getTypeName should be available in Java 8");
            } catch (InvocationTargetException e11) {
                e = e11;
                throw new RuntimeException(e);
            }
        }

        @Override // com.google.common.reflect.Types$JavaVersion
        public Type usedInGenericType(Type type) {
            return Types$JavaVersion.JAVA7.usedInGenericType(type);
        }
    },
    JAVA9 { // from class: com.google.common.reflect.Types$JavaVersion.4
        @Override // com.google.common.reflect.Types$JavaVersion
        public boolean jdkTypeDuplicatesOwnerName() {
            return false;
        }

        @Override // com.google.common.reflect.Types$JavaVersion
        public Type newArrayType(Type type) {
            return Types$JavaVersion.JAVA8.newArrayType(type);
        }

        @Override // com.google.common.reflect.Types$JavaVersion
        public String typeName(Type type) {
            return Types$JavaVersion.JAVA8.typeName(type);
        }

        @Override // com.google.common.reflect.Types$JavaVersion
        public Type usedInGenericType(Type type) {
            return Types$JavaVersion.JAVA8.usedInGenericType(type);
        }
    };

    static final Types$JavaVersion CURRENT;

    static {
        if (AnnotatedElement.class.isAssignableFrom(TypeVariable.class)) {
            if (new u().capture().toString().contains("java.util.Map.java.util.Map")) {
                CURRENT = types$JavaVersion;
                return;
            } else {
                CURRENT = types$JavaVersion;
                return;
            }
        }
        if (new u().capture() instanceof Class) {
            CURRENT = types$JavaVersion;
        } else {
            CURRENT = types$JavaVersion;
        }
    }

    private Types$JavaVersion(String str, int i3) {
        super(str, i3);
    }

    public static Types$JavaVersion valueOf(String str) {
        return (Types$JavaVersion) Enum.valueOf(Types$JavaVersion.class, str);
    }

    public static Types$JavaVersion[] values() {
        return (Types$JavaVersion[]) $VALUES.clone();
    }

    public boolean jdkTypeDuplicatesOwnerName() {
        return true;
    }

    public abstract Type newArrayType(Type type);

    public String typeName(Type type) {
        com.google.common.base.s sVar = z.f22069a;
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public final ImmutableList<Type> usedInGenericType(Type[] typeArr) {
        C1196c1 c1196c1Builder = ImmutableList.builder();
        for (Type type : typeArr) {
            c1196c1Builder.d(usedInGenericType(type));
        }
        return c1196c1Builder.b();
    }

    public abstract Type usedInGenericType(Type type);

    public /* synthetic */ Types$JavaVersion(String str, int i3, s sVar) {
        this(str, i3);
    }
}
