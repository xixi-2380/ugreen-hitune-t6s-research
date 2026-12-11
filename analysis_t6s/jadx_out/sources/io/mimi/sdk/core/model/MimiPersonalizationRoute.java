package io.mimi.sdk.core.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u000b\f\rB\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\u0082\u0001\u0003\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lio/mimi/sdk/core/model/MimiPersonalizationRoute;", "", "()V", "age", "", "getAge", "()Ljava/lang/Integer;", "sex", "", "getSex", "()Ljava/lang/String;", "None", "Profile", "SocioDemographic", "Lio/mimi/sdk/core/model/MimiPersonalizationRoute$None;", "Lio/mimi/sdk/core/model/MimiPersonalizationRoute$Profile;", "Lio/mimi/sdk/core/model/MimiPersonalizationRoute$SocioDemographic;", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class MimiPersonalizationRoute {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lio/mimi/sdk/core/model/MimiPersonalizationRoute$None;", "Lio/mimi/sdk/core/model/MimiPersonalizationRoute;", "sex", "", "age", "", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getAge", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSex", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lio/mimi/sdk/core/model/MimiPersonalizationRoute$None;", "equals", "", "other", "", "hashCode", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class None extends MimiPersonalizationRoute {
        private final Integer age;
        private final String sex;

        /* JADX WARN: Multi-variable type inference failed */
        public None() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ None copy$default(None none, String str, Integer num, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = none.sex;
            }
            if ((i3 & 2) != 0) {
                num = none.age;
            }
            return none.copy(str, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSex() {
            return this.sex;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getAge() {
            return this.age;
        }

        public final None copy(String sex, Integer age) {
            return new None(sex, age);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof None)) {
                return false;
            }
            None none = (None) other;
            return h.b(this.sex, none.sex) && h.b(this.age, none.age);
        }

        @Override // io.mimi.sdk.core.model.MimiPersonalizationRoute
        public Integer getAge() {
            return this.age;
        }

        @Override // io.mimi.sdk.core.model.MimiPersonalizationRoute
        public String getSex() {
            return this.sex;
        }

        public int hashCode() {
            String str = this.sex;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.age;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "None(sex=" + this.sex + ", age=" + this.age + ')';
        }

        public None(String str, Integer num) {
            super(null);
            this.sex = str;
            this.age = num;
        }

        public /* synthetic */ None(String str, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : num);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lio/mimi/sdk/core/model/MimiPersonalizationRoute$Profile;", "Lio/mimi/sdk/core/model/MimiPersonalizationRoute;", "sex", "", "age", "", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getAge", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSex", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lio/mimi/sdk/core/model/MimiPersonalizationRoute$Profile;", "equals", "", "other", "", "hashCode", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Profile extends MimiPersonalizationRoute {
        private final Integer age;
        private final String sex;

        /* JADX WARN: Multi-variable type inference failed */
        public Profile() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Profile copy$default(Profile profile, String str, Integer num, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = profile.sex;
            }
            if ((i3 & 2) != 0) {
                num = profile.age;
            }
            return profile.copy(str, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSex() {
            return this.sex;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getAge() {
            return this.age;
        }

        public final Profile copy(String sex, Integer age) {
            return new Profile(sex, age);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Profile)) {
                return false;
            }
            Profile profile = (Profile) other;
            return h.b(this.sex, profile.sex) && h.b(this.age, profile.age);
        }

        @Override // io.mimi.sdk.core.model.MimiPersonalizationRoute
        public Integer getAge() {
            return this.age;
        }

        @Override // io.mimi.sdk.core.model.MimiPersonalizationRoute
        public String getSex() {
            return this.sex;
        }

        public int hashCode() {
            String str = this.sex;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.age;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "Profile(sex=" + this.sex + ", age=" + this.age + ')';
        }

        public Profile(String str, Integer num) {
            super(null);
            this.sex = str;
            this.age = num;
        }

        public /* synthetic */ Profile(String str, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : num);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lio/mimi/sdk/core/model/MimiPersonalizationRoute$SocioDemographic;", "Lio/mimi/sdk/core/model/MimiPersonalizationRoute;", "sex", "", "age", "", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getAge", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSex", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lio/mimi/sdk/core/model/MimiPersonalizationRoute$SocioDemographic;", "equals", "", "other", "", "hashCode", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class SocioDemographic extends MimiPersonalizationRoute {
        private final Integer age;
        private final String sex;

        /* JADX WARN: Multi-variable type inference failed */
        public SocioDemographic() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ SocioDemographic copy$default(SocioDemographic socioDemographic, String str, Integer num, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = socioDemographic.sex;
            }
            if ((i3 & 2) != 0) {
                num = socioDemographic.age;
            }
            return socioDemographic.copy(str, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSex() {
            return this.sex;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getAge() {
            return this.age;
        }

        public final SocioDemographic copy(String sex, Integer age) {
            return new SocioDemographic(sex, age);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SocioDemographic)) {
                return false;
            }
            SocioDemographic socioDemographic = (SocioDemographic) other;
            return h.b(this.sex, socioDemographic.sex) && h.b(this.age, socioDemographic.age);
        }

        @Override // io.mimi.sdk.core.model.MimiPersonalizationRoute
        public Integer getAge() {
            return this.age;
        }

        @Override // io.mimi.sdk.core.model.MimiPersonalizationRoute
        public String getSex() {
            return this.sex;
        }

        public int hashCode() {
            String str = this.sex;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.age;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "SocioDemographic(sex=" + this.sex + ", age=" + this.age + ')';
        }

        public SocioDemographic(String str, Integer num) {
            super(null);
            this.sex = str;
            this.age = num;
        }

        public /* synthetic */ SocioDemographic(String str, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : num);
        }
    }

    public /* synthetic */ MimiPersonalizationRoute(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract Integer getAge();

    public abstract String getSex();

    private MimiPersonalizationRoute() {
    }
}
