package com.joygem.ai.cmd.down;

import D0.c;
import androidx.compose.foundation.text.o;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\u0003\u0004\u0005\u0006\u0007\b\t\n\u000bB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\t\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/joygem/ai/cmd/down/AckResponse;", "", "()V", "AckAITranslationControl", "AckAITranslationOpus", "AckCustomEQ", "AckEQMode", "AckFindHeadSet", "AckNoiseMode", "AckVadSwitch", "DeviceInfo", "ParseError", "Lcom/joygem/ai/cmd/down/AckResponse$AckAITranslationControl;", "Lcom/joygem/ai/cmd/down/AckResponse$AckAITranslationOpus;", "Lcom/joygem/ai/cmd/down/AckResponse$AckCustomEQ;", "Lcom/joygem/ai/cmd/down/AckResponse$AckEQMode;", "Lcom/joygem/ai/cmd/down/AckResponse$AckFindHeadSet;", "Lcom/joygem/ai/cmd/down/AckResponse$AckNoiseMode;", "Lcom/joygem/ai/cmd/down/AckResponse$AckVadSwitch;", "Lcom/joygem/ai/cmd/down/AckResponse$DeviceInfo;", "Lcom/joygem/ai/cmd/down/AckResponse$ParseError;", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class AckResponse {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/joygem/ai/cmd/down/AckResponse$AckAITranslationControl;", "Lcom/joygem/ai/cmd/down/AckResponse;", "result", "", "(I)V", "getResult", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class AckAITranslationControl extends AckResponse {
        private final int result;

        public AckAITranslationControl(int i3) {
            super(null);
            this.result = i3;
        }

        public static /* synthetic */ AckAITranslationControl copy$default(AckAITranslationControl ackAITranslationControl, int i3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i3 = ackAITranslationControl.result;
            }
            return ackAITranslationControl.copy(i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getResult() {
            return this.result;
        }

        public final AckAITranslationControl copy(int result) {
            return new AckAITranslationControl(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AckAITranslationControl) && this.result == ((AckAITranslationControl) other).result;
        }

        public final int getResult() {
            return this.result;
        }

        public int hashCode() {
            return Integer.hashCode(this.result);
        }

        public String toString() {
            return c.m(new StringBuilder("AckAITranslationControl(result="), this.result, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/joygem/ai/cmd/down/AckResponse$AckAITranslationOpus;", "Lcom/joygem/ai/cmd/down/AckResponse;", "result", "", "(I)V", "getResult", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class AckAITranslationOpus extends AckResponse {
        private final int result;

        public AckAITranslationOpus(int i3) {
            super(null);
            this.result = i3;
        }

        public static /* synthetic */ AckAITranslationOpus copy$default(AckAITranslationOpus ackAITranslationOpus, int i3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i3 = ackAITranslationOpus.result;
            }
            return ackAITranslationOpus.copy(i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getResult() {
            return this.result;
        }

        public final AckAITranslationOpus copy(int result) {
            return new AckAITranslationOpus(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AckAITranslationOpus) && this.result == ((AckAITranslationOpus) other).result;
        }

        public final int getResult() {
            return this.result;
        }

        public int hashCode() {
            return Integer.hashCode(this.result);
        }

        public String toString() {
            return c.m(new StringBuilder("AckAITranslationOpus(result="), this.result, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/joygem/ai/cmd/down/AckResponse$AckCustomEQ;", "Lcom/joygem/ai/cmd/down/AckResponse;", "result", "", "(B)V", "getResult", "()B", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class AckCustomEQ extends AckResponse {
        private final byte result;

        public AckCustomEQ(byte b10) {
            super(null);
            this.result = b10;
        }

        public static /* synthetic */ AckCustomEQ copy$default(AckCustomEQ ackCustomEQ, byte b10, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                b10 = ackCustomEQ.result;
            }
            return ackCustomEQ.copy(b10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte getResult() {
            return this.result;
        }

        public final AckCustomEQ copy(byte result) {
            return new AckCustomEQ(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AckCustomEQ) && this.result == ((AckCustomEQ) other).result;
        }

        public final byte getResult() {
            return this.result;
        }

        public int hashCode() {
            return Byte.hashCode(this.result);
        }

        public String toString() {
            return c.m(new StringBuilder("AckCustomEQ(result="), this.result, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/joygem/ai/cmd/down/AckResponse$AckEQMode;", "Lcom/joygem/ai/cmd/down/AckResponse;", "result", "", "(B)V", "getResult", "()B", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class AckEQMode extends AckResponse {
        private final byte result;

        public AckEQMode(byte b10) {
            super(null);
            this.result = b10;
        }

        public static /* synthetic */ AckEQMode copy$default(AckEQMode ackEQMode, byte b10, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                b10 = ackEQMode.result;
            }
            return ackEQMode.copy(b10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte getResult() {
            return this.result;
        }

        public final AckEQMode copy(byte result) {
            return new AckEQMode(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AckEQMode) && this.result == ((AckEQMode) other).result;
        }

        public final byte getResult() {
            return this.result;
        }

        public int hashCode() {
            return Byte.hashCode(this.result);
        }

        public String toString() {
            return c.m(new StringBuilder("AckEQMode(result="), this.result, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/joygem/ai/cmd/down/AckResponse$AckFindHeadSet;", "Lcom/joygem/ai/cmd/down/AckResponse;", "result", "", "(B)V", "getResult", "()B", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class AckFindHeadSet extends AckResponse {
        private final byte result;

        public AckFindHeadSet(byte b10) {
            super(null);
            this.result = b10;
        }

        public static /* synthetic */ AckFindHeadSet copy$default(AckFindHeadSet ackFindHeadSet, byte b10, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                b10 = ackFindHeadSet.result;
            }
            return ackFindHeadSet.copy(b10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte getResult() {
            return this.result;
        }

        public final AckFindHeadSet copy(byte result) {
            return new AckFindHeadSet(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AckFindHeadSet) && this.result == ((AckFindHeadSet) other).result;
        }

        public final byte getResult() {
            return this.result;
        }

        public int hashCode() {
            return Byte.hashCode(this.result);
        }

        public String toString() {
            return c.m(new StringBuilder("AckFindHeadSet(result="), this.result, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/joygem/ai/cmd/down/AckResponse$AckNoiseMode;", "Lcom/joygem/ai/cmd/down/AckResponse;", "result", "", "(B)V", "getResult", "()B", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class AckNoiseMode extends AckResponse {
        private final byte result;

        public AckNoiseMode(byte b10) {
            super(null);
            this.result = b10;
        }

        public static /* synthetic */ AckNoiseMode copy$default(AckNoiseMode ackNoiseMode, byte b10, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                b10 = ackNoiseMode.result;
            }
            return ackNoiseMode.copy(b10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte getResult() {
            return this.result;
        }

        public final AckNoiseMode copy(byte result) {
            return new AckNoiseMode(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AckNoiseMode) && this.result == ((AckNoiseMode) other).result;
        }

        public final byte getResult() {
            return this.result;
        }

        public int hashCode() {
            return Byte.hashCode(this.result);
        }

        public String toString() {
            return c.m(new StringBuilder("AckNoiseMode(result="), this.result, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/joygem/ai/cmd/down/AckResponse$AckVadSwitch;", "Lcom/joygem/ai/cmd/down/AckResponse;", "result", "", "(B)V", "getResult", "()B", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class AckVadSwitch extends AckResponse {
        private final byte result;

        public AckVadSwitch(byte b10) {
            super(null);
            this.result = b10;
        }

        public static /* synthetic */ AckVadSwitch copy$default(AckVadSwitch ackVadSwitch, byte b10, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                b10 = ackVadSwitch.result;
            }
            return ackVadSwitch.copy(b10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte getResult() {
            return this.result;
        }

        public final AckVadSwitch copy(byte result) {
            return new AckVadSwitch(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AckVadSwitch) && this.result == ((AckVadSwitch) other).result;
        }

        public final byte getResult() {
            return this.result;
        }

        public int hashCode() {
            return Byte.hashCode(this.result);
        }

        public String toString() {
            return c.m(new StringBuilder("AckVadSwitch(result="), this.result, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/joygem/ai/cmd/down/AckResponse$DeviceInfo;", "Lcom/joygem/ai/cmd/down/AckResponse;", "infoType", "Lcom/joygem/ai/cmd/down/DownstreamCommand$DeviceInfoType;", "info", "", "(Lcom/joygem/ai/cmd/down/DownstreamCommand$DeviceInfoType;Ljava/lang/String;)V", "getInfo", "()Ljava/lang/String;", "getInfoType", "()Lcom/joygem/ai/cmd/down/DownstreamCommand$DeviceInfoType;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class DeviceInfo extends AckResponse {
        private final String info;
        private final DownstreamCommand.DeviceInfoType infoType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeviceInfo(DownstreamCommand.DeviceInfoType infoType, String info) {
            super(null);
            h.g(infoType, "infoType");
            h.g(info, "info");
            this.infoType = infoType;
            this.info = info;
        }

        public static /* synthetic */ DeviceInfo copy$default(DeviceInfo deviceInfo, DownstreamCommand.DeviceInfoType deviceInfoType, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                deviceInfoType = deviceInfo.infoType;
            }
            if ((i3 & 2) != 0) {
                str = deviceInfo.info;
            }
            return deviceInfo.copy(deviceInfoType, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DownstreamCommand.DeviceInfoType getInfoType() {
            return this.infoType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getInfo() {
            return this.info;
        }

        public final DeviceInfo copy(DownstreamCommand.DeviceInfoType infoType, String info) {
            h.g(infoType, "infoType");
            h.g(info, "info");
            return new DeviceInfo(infoType, info);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeviceInfo)) {
                return false;
            }
            DeviceInfo deviceInfo = (DeviceInfo) other;
            return this.infoType == deviceInfo.infoType && h.b(this.info, deviceInfo.info);
        }

        public final String getInfo() {
            return this.info;
        }

        public final DownstreamCommand.DeviceInfoType getInfoType() {
            return this.infoType;
        }

        public int hashCode() {
            return this.info.hashCode() + (this.infoType.hashCode() * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("DeviceInfo(infoType=");
            sb2.append(this.infoType);
            sb2.append(", info=");
            return o.t(sb2, this.info, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/joygem/ai/cmd/down/AckResponse$ParseError;", "Lcom/joygem/ai/cmd/down/AckResponse;", "commandCode", "", "message", "", "(ILjava/lang/String;)V", "getCommandCode", "()I", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ParseError extends AckResponse {
        private final int commandCode;
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ParseError(int i3, String message) {
            super(null);
            h.g(message, "message");
            this.commandCode = i3;
            this.message = message;
        }

        public static /* synthetic */ ParseError copy$default(ParseError parseError, int i3, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i3 = parseError.commandCode;
            }
            if ((i10 & 2) != 0) {
                str = parseError.message;
            }
            return parseError.copy(i3, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCommandCode() {
            return this.commandCode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final ParseError copy(int commandCode, String message) {
            h.g(message, "message");
            return new ParseError(commandCode, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParseError)) {
                return false;
            }
            ParseError parseError = (ParseError) other;
            return this.commandCode == parseError.commandCode && h.b(this.message, parseError.message);
        }

        public final int getCommandCode() {
            return this.commandCode;
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode() + (Integer.hashCode(this.commandCode) * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("ParseError(commandCode=");
            sb2.append(this.commandCode);
            sb2.append(", message=");
            return o.t(sb2, this.message, ')');
        }
    }

    public /* synthetic */ AckResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AckResponse() {
    }
}
