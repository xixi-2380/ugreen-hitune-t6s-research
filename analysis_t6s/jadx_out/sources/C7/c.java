package C7;

import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.h;
import com.squareup.moshi.k;
import com.squareup.moshi.n;
import com.squareup.moshi.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import kotlin.KotlinNullPointerException;
import kotlin.reflect.InterfaceC1947g;
import kotlin.reflect.jvm.internal.U;
import kotlin.reflect.jvm.internal.o0;
import kotlin.reflect.l;
import kotlin.reflect.p;
import kotlin.reflect.v;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f680a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.airbnb.lottie.parser.moshi.a f681b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f683e;

    public c(Class cls) {
        this.c = cls;
        try {
            Enum[] enumArr = (Enum[]) cls.getEnumConstants();
            this.f683e = enumArr;
            this.f682d = new String[enumArr.length];
            int i3 = 0;
            while (true) {
                Enum[] enumArr2 = (Enum[]) this.f683e;
                if (i3 >= enumArr2.length) {
                    this.f681b = com.airbnb.lottie.parser.moshi.a.b((String[]) this.f682d);
                    return;
                }
                Enum r3 = enumArr2[i3];
                h hVar = (h) cls.getField(r3.name()).getAnnotation(h.class);
                ((String[]) this.f682d)[i3] = hVar != null ? hVar.name() : r3.name();
                i3++;
            }
        } catch (NoSuchFieldException e10) {
            throw new AssertionError("Missing field in ".concat(cls.getName()), e10);
        }
    }

    @Override // com.squareup.moshi.k
    public final Object a(n reader) {
        String string;
        String string2;
        int i3 = this.f680a;
        Object obj = this.f682d;
        Object obj2 = this.f683e;
        com.airbnb.lottie.parser.moshi.a aVar = this.f681b;
        switch (i3) {
            case 0:
                kotlin.jvm.internal.h.h(reader, "reader");
                InterfaceC1947g interfaceC1947g = (InterfaceC1947g) this.c;
                int size = interfaceC1947g.getParameters().size();
                ArrayList arrayList = (ArrayList) obj;
                int size2 = arrayList.size();
                Object[] objArr = new Object[size2];
                int i10 = 0;
                while (true) {
                    Object obj3 = e.f685a;
                    if (i10 >= size2) {
                        reader.c();
                        while (reader.m()) {
                            int iF = reader.F(aVar);
                            if (iF == -1) {
                                reader.b0();
                                reader.c0();
                            } else {
                                a aVar2 = (a) ((ArrayList) obj2).get(iF);
                                int i11 = aVar2.f678f;
                                v vVar = aVar2.f676d;
                                if (objArr[i11] != obj3) {
                                    throw new JsonDataException("Multiple values for '" + vVar.getName() + "' at " + reader.getPath());
                                }
                                Object objA = aVar2.c.a(reader);
                                objArr[i11] = objA;
                                if (objA == null && !((o0) vVar.getReturnType()).f34930a.t()) {
                                    String name = vVar.getName();
                                    String str = aVar2.f675b;
                                    Set set = B7.e.f345a;
                                    String path = reader.getPath();
                                    if (str.equals(name)) {
                                        string2 = androidx.media3.common.d.h("Non-null value '", name, "' was null at ", path);
                                    } else {
                                        StringBuilder sbO = androidx.media3.common.d.o("Non-null value '", name, "' (JSON name '", str, "') was null at ");
                                        sbO.append(path);
                                        string2 = sbO.toString();
                                    }
                                    throw new JsonDataException(string2);
                                }
                            }
                        }
                        reader.l();
                        for (int i12 = 0; i12 < size; i12++) {
                            if (objArr[i12] == obj3 && !((U) ((p) interfaceC1947g.getParameters().get(i12))).c()) {
                                if (!((U) ((p) interfaceC1947g.getParameters().get(i12))).b().f34930a.t()) {
                                    String name2 = ((U) ((p) interfaceC1947g.getParameters().get(i12))).getName();
                                    a aVar3 = (a) arrayList.get(i12);
                                    String str2 = aVar3 != null ? aVar3.f675b : null;
                                    Set set2 = B7.e.f345a;
                                    String path2 = reader.getPath();
                                    if (str2.equals(name2)) {
                                        string = androidx.media3.common.d.h("Required value '", name2, "' missing at ", path2);
                                    } else {
                                        StringBuilder sbO2 = androidx.media3.common.d.o("Required value '", name2, "' (JSON name '", str2, "') missing at ");
                                        sbO2.append(path2);
                                        string = sbO2.toString();
                                    }
                                    throw new JsonDataException(string);
                                }
                                objArr[i12] = null;
                            }
                        }
                        Object objCallBy = interfaceC1947g.callBy(new b(interfaceC1947g.getParameters(), objArr));
                        int size3 = arrayList.size();
                        while (size < size3) {
                            Object obj4 = arrayList.get(size);
                            if (obj4 == null) {
                                KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException();
                                kotlin.jvm.internal.h.l(kotlinNullPointerException, kotlin.jvm.internal.h.class.getName());
                                throw kotlinNullPointerException;
                            }
                            a aVar4 = (a) obj4;
                            Object obj5 = objArr[size];
                            if (obj5 != obj3) {
                                ((l) aVar4.f676d).set(objCallBy, obj5);
                            }
                            size++;
                        }
                        return objCallBy;
                    }
                    objArr[i10] = obj3;
                    i10++;
                }
                break;
            default:
                int iJ = reader.J(aVar);
                if (iJ != -1) {
                    return ((Enum[]) obj2)[iJ];
                }
                String path3 = reader.getPath();
                throw new JsonDataException("Expected one of " + Arrays.asList((String[]) obj) + " but was " + reader.w() + " at path " + path3);
        }
    }

    @Override // com.squareup.moshi.k
    public final void f(r writer, Object obj) {
        switch (this.f680a) {
            case 0:
                kotlin.jvm.internal.h.h(writer, "writer");
                if (obj == null) {
                    throw new NullPointerException("value == null");
                }
                writer.c();
                for (a aVar : (ArrayList) this.f682d) {
                    if (aVar != null) {
                        writer.l(aVar.f674a);
                        aVar.c.f(writer, aVar.f676d.get(obj));
                    }
                }
                writer.d();
                return;
            default:
                writer.v(((String[]) this.f682d)[((Enum) obj).ordinal()]);
                return;
        }
    }

    public final String toString() {
        switch (this.f680a) {
            case 0:
                return "KotlinJsonAdapter(" + ((InterfaceC1947g) this.c).getReturnType() + ')';
            default:
                return "JsonAdapter(" + ((Class) this.c).getName() + ")";
        }
    }

    public c(InterfaceC1947g interfaceC1947g, ArrayList arrayList, ArrayList arrayList2, com.airbnb.lottie.parser.moshi.a aVar) {
        this.c = interfaceC1947g;
        this.f682d = arrayList;
        this.f683e = arrayList2;
        this.f681b = aVar;
    }
}
