package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yk4 {

    /* JADX INFO: renamed from: a */
    public final String f41989a;

    /* JADX INFO: renamed from: b */
    public final long f41990b;

    /* JADX INFO: renamed from: c */
    public final zl4 f41991c;

    /* JADX INFO: renamed from: d */
    public final boolean f41992d;

    public yk4(String str, long j, zl4 zl4Var, boolean z) {
        str.getClass();
        zl4Var.getClass();
        this.f41989a = str;
        this.f41990b = j;
        this.f41991c = zl4Var;
        this.f41992d = z;
    }

    /* JADX INFO: renamed from: a */
    public static yk4 m12662a(yk4 yk4Var, zl4 zl4Var, boolean z, int i) {
        String str = yk4Var.f41989a;
        long j = yk4Var.f41990b;
        if ((i & 4) != 0) {
            zl4Var = yk4Var.f41991c;
        }
        zl4 zl4Var2 = zl4Var;
        if ((i & 8) != 0) {
            z = yk4Var.f41992d;
        }
        str.getClass();
        zl4Var2.getClass();
        return new yk4(str, j, zl4Var2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yk4)) {
            return false;
        }
        yk4 yk4Var = (yk4) obj;
        return z14.m12812k(this.f41989a, yk4Var.f41989a) && this.f41990b == yk4Var.f41990b && z14.m12812k(this.f41991c, yk4Var.f41991c) && this.f41992d == yk4Var.f41992d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f41992d) + ((this.f41991c.hashCode() + tc5.m10161d(this.f41989a.hashCode() * 31, 31, this.f41990b)) * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f41990b, "Entry(sessionKey=", this.f41989a, ", sessionRevision=");
        sbM10177t.append(", overview=");
        sbM10177t.append(this.f41991c);
        sbM10177t.append(", offline=");
        sbM10177t.append(this.f41992d);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
