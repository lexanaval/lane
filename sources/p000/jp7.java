package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jp7 {

    /* JADX INFO: renamed from: a */
    public final int f16643a;

    /* JADX INFO: renamed from: b */
    public final int f16644b;

    /* JADX INFO: renamed from: c */
    public final int f16645c;

    /* JADX INFO: renamed from: d */
    public final uk5 f16646d;

    public jp7(int i, int i2, int i3, uk5 uk5Var, int i4) {
        i = (i4 & 1) != 0 ? 0 : i;
        i2 = (i4 & 2) != 0 ? 0 : i2;
        i3 = (i4 & 4) != 0 ? 0 : i3;
        uk5Var = (i4 & 8) != 0 ? null : uk5Var;
        this.f16643a = i;
        this.f16644b = i2;
        this.f16645c = i3;
        this.f16646d = uk5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jp7)) {
            return false;
        }
        jp7 jp7Var = (jp7) obj;
        return this.f16643a == jp7Var.f16643a && this.f16644b == jp7Var.f16644b && this.f16645c == jp7Var.f16645c && z14.m12812k(this.f16646d, jp7Var.f16646d);
    }

    public final int hashCode() {
        int iM10160c = tc5.m10160c(this.f16645c, tc5.m10160c(this.f16644b, Integer.hashCode(this.f16643a) * 31, 31), 31);
        uk5 uk5Var = this.f16646d;
        return iM10160c + (uk5Var == null ? 0 : uk5Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbM10178u = tc5.m10178u("ResourcePreloadResult(total=", this.f16643a, ", succeeded=", this.f16644b, ", failed=");
        sbM10178u.append(this.f16645c);
        sbM10178u.append(", error=");
        sbM10178u.append(this.f16646d);
        sbM10178u.append(")");
        return sbM10178u.toString();
    }
}
