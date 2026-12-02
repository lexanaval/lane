package p000;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l47 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f19122f = 0;

    /* JADX INFO: renamed from: a */
    public final boolean f19123a;

    /* JADX INFO: renamed from: b */
    public final af9 f19124b;

    /* JADX INFO: renamed from: c */
    public final Set f19125c;

    /* JADX INFO: renamed from: d */
    public final String f19126d;

    /* JADX INFO: renamed from: e */
    public final String f19127e;

    static {
        ze9 ze9Var = af9.Companion;
    }

    public /* synthetic */ l47(af9 af9Var, String str, int i) {
        this((i & 1) != 0, (i & 2) != 0 ? null : af9Var, co2.f4694i, (i & 8) != 0 ? null : str, null);
    }

    /* JADX INFO: renamed from: a */
    public static l47 m6533a(l47 l47Var, af9 af9Var, LinkedHashSet linkedHashSet, String str, int i) {
        boolean z = l47Var.f19123a;
        if ((i & 2) != 0) {
            af9Var = l47Var.f19124b;
        }
        af9 af9Var2 = af9Var;
        String str2 = l47Var.f19126d;
        if ((i & 16) != 0) {
            str = l47Var.f19127e;
        }
        return new l47(z, af9Var2, linkedHashSet, str2, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l47)) {
            return false;
        }
        l47 l47Var = (l47) obj;
        return this.f19123a == l47Var.f19123a && z14.m12812k(this.f19124b, l47Var.f19124b) && z14.m12812k(this.f19125c, l47Var.f19125c) && z14.m12812k(this.f19126d, l47Var.f19126d) && z14.m12812k(this.f19127e, l47Var.f19127e);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f19123a) * 31;
        af9 af9Var = this.f19124b;
        int iM8175c = ov6.m8175c(this.f19125c, (iHashCode + (af9Var == null ? 0 : af9Var.hashCode())) * 31, 31);
        String str = this.f19126d;
        int iHashCode2 = (iM8175c + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f19127e;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrivacySettingsUiState(isLoading=");
        sb.append(this.f19123a);
        sb.append(", settings=");
        sb.append(this.f19124b);
        sb.append(", updating=");
        sb.append(this.f19125c);
        sb.append(", loadError=");
        sb.append(this.f19126d);
        sb.append(", saveError=");
        return ov6.m8187o(sb, this.f19127e, ")");
    }

    public l47(boolean z, af9 af9Var, Set set, String str, String str2) {
        this.f19123a = z;
        this.f19124b = af9Var;
        this.f19125c = set;
        this.f19126d = str;
        this.f19127e = str2;
    }
}
