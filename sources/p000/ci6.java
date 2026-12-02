package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ci6 {

    /* JADX INFO: renamed from: a */
    public final String f4364a;

    /* JADX INFO: renamed from: b */
    public final String f4365b;

    /* JADX INFO: renamed from: c */
    public final Set f4366c;

    /* JADX INFO: renamed from: d */
    public final boolean f4367d;

    public ci6(String str, String str2, Set set, boolean z) {
        str.getClass();
        str2.getClass();
        this.f4364a = str;
        this.f4365b = str2;
        this.f4366c = set;
        this.f4367d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ci6)) {
            return false;
        }
        ci6 ci6Var = (ci6) obj;
        return z14.m12812k(this.f4364a, ci6Var.f4364a) && z14.m12812k(this.f4365b, ci6Var.f4365b) && this.f4366c.equals(ci6Var.f4366c) && this.f4367d == ci6Var.f4367d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4367d) + ov6.m8175c(this.f4366c, wv8.m11684c(this.f4364a.hashCode() * 31, this.f4365b, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("Group(id=", this.f4364a, ", creatorId=", this.f4365b, ", ids=");
        sbM7228p.append(this.f4366c);
        sbM7228p.append(", supported=");
        sbM7228p.append(this.f4367d);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
