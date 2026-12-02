package p000;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ci7 {

    /* JADX INFO: renamed from: a */
    public final boolean f4368a;

    /* JADX INFO: renamed from: b */
    public final Set f4369b;

    /* JADX INFO: renamed from: c */
    public final String f4370c;

    /* JADX INFO: renamed from: d */
    public final String f4371d;

    /* JADX INFO: renamed from: e */
    public final xf7 f4372e;

    public ci7(boolean z, Set set, String str, String str2, xf7 xf7Var) {
        xf7Var.getClass();
        this.f4368a = z;
        this.f4369b = set;
        this.f4370c = str;
        this.f4371d = str2;
        this.f4372e = xf7Var;
    }

    /* JADX INFO: renamed from: b */
    public static ci7 m1746b(ci7 ci7Var, boolean z, LinkedHashSet linkedHashSet, String str, String str2, xf7 xf7Var, int i) {
        if ((i & 1) != 0) {
            z = ci7Var.f4368a;
        }
        boolean z2 = z;
        Set set = linkedHashSet;
        if ((i & 2) != 0) {
            set = ci7Var.f4369b;
        }
        Set set2 = set;
        if ((i & 4) != 0) {
            str = ci7Var.f4370c;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            str2 = ci7Var.f4371d;
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            xf7Var = ci7Var.f4372e;
        }
        xf7 xf7Var2 = xf7Var;
        xf7Var2.getClass();
        return new ci7(z2, set2, str3, str4, xf7Var2);
    }

    /* JADX INFO: renamed from: a */
    public final nd9 m1747a(ai7 ai7Var) {
        ai7Var.getClass();
        boolean z = this.f4368a;
        Boolean boolValueOf = z != ai7Var.f865a ? Boolean.valueOf(z) : null;
        Set set = this.f4369b;
        List listM12040T0 = !set.equals(xb1.m12046Y0(ai7Var.f866b)) ? xb1.m12040T0(set) : null;
        List listM2407a = di7.m2407a(this.f4370c);
        List list = !xb1.m12046Y0(listM2407a).equals(xb1.m12046Y0(ai7Var.f867c)) ? listM2407a : null;
        List listM2407a2 = di7.m2407a(this.f4371d);
        List list2 = !xb1.m12046Y0(listM2407a2).equals(xb1.m12046Y0(ai7Var.f868d)) ? listM2407a2 : null;
        xf7 xf7Var = ai7Var.f869e;
        xf7 xf7Var2 = this.f4372e;
        return new nd9(boolValueOf, listM12040T0, list, list2, xf7Var2 != xf7Var ? xf7Var2 : null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ci7)) {
            return false;
        }
        ci7 ci7Var = (ci7) obj;
        return this.f4368a == ci7Var.f4368a && this.f4369b.equals(ci7Var.f4369b) && this.f4370c.equals(ci7Var.f4370c) && this.f4371d.equals(ci7Var.f4371d) && this.f4372e == ci7Var.f4372e;
    }

    public final int hashCode() {
        return this.f4372e.hashCode() + wv8.m11684c(wv8.m11684c(ov6.m8175c(this.f4369b, Boolean.hashCode(this.f4368a) * 31, 31), this.f4370c, 31), this.f4371d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecommendationSettingsDraft(useListeningHistory=");
        sb.append(this.f4368a);
        sb.append(", ignoredPlaylistIds=");
        sb.append(this.f4369b);
        sb.append(", languagesText=");
        ml1.m7235w(sb, this.f4370c, ", genresText=", this.f4371d, ", discoveryLevel=");
        sb.append(this.f4372e);
        sb.append(")");
        return sb.toString();
    }
}
