package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1996b implements A {
    static {
        int i3 = C2002h.f34525b;
    }

    public static void b(y yVar) {
        if (yVar == null || yVar.isInitialized()) {
        } else {
            throw (yVar instanceof AbstractC1995a ? ((AbstractC1995a) yVar).newUninitializedMessageException() : new UninitializedMessageException(yVar)).asInvalidProtocolBufferException().setUnfinishedMessage(yVar);
        }
    }

    public final y c(InputStream inputStream, C2002h c2002h) throws InvalidProtocolBufferException {
        y yVar;
        try {
            int i3 = inputStream.read();
            if (i3 == -1) {
                yVar = null;
            } else {
                if ((i3 & 128) != 0) {
                    i3 &= 127;
                    int i10 = 7;
                    while (true) {
                        if (i10 < 32) {
                            int i11 = inputStream.read();
                            if (i11 == -1) {
                                throw InvalidProtocolBufferException.truncatedMessage();
                            }
                            i3 |= (i11 & 127) << i10;
                            if ((i11 & 128) == 0) {
                                break;
                            }
                            i10 += 7;
                        } else {
                            while (true) {
                                if (i10 >= 64) {
                                    throw InvalidProtocolBufferException.malformedVarint();
                                }
                                int i12 = inputStream.read();
                                if (i12 == -1) {
                                    throw InvalidProtocolBufferException.truncatedMessage();
                                }
                                if ((i12 & 128) == 0) {
                                    break;
                                }
                                i10 += 7;
                            }
                        }
                    }
                }
                C1999e c1999e = new C1999e(new p071f2.k(inputStream, i3));
                y yVar2 = (y) a(c1999e, c2002h);
                try {
                    if (c1999e.f34516f != 0) {
                        throw InvalidProtocolBufferException.invalidEndTag();
                    }
                    yVar = yVar2;
                } catch (InvalidProtocolBufferException e10) {
                    throw e10.setUnfinishedMessage(yVar2);
                }
            }
            b(yVar);
            return yVar;
        } catch (IOException e11) {
            throw new InvalidProtocolBufferException(e11.getMessage());
        }
    }
}
