package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dl5 {

    /* JADX INFO: renamed from: a */
    public final int f6335a;

    /* JADX INFO: renamed from: b */
    public final long f6336b;

    /* JADX INFO: renamed from: c */
    public final long f6337c;

    /* JADX INFO: renamed from: d */
    public final bl5 f6338d;

    /* JADX INFO: renamed from: e */
    public final ha4 f6339e;

    /* JADX INFO: renamed from: f */
    public final v02 f6340f;

    public dl5(int i, long j, long j2, bl5 bl5Var, ha4 ha4Var, v02 v02Var) {
        this.f6335a = i;
        this.f6336b = j;
        this.f6337c = j2;
        this.f6338d = bl5Var;
        this.f6339e = ha4Var;
        this.f6340f = v02Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dl5)) {
            return false;
        }
        dl5 dl5Var = (dl5) obj;
        return this.f6335a == dl5Var.f6335a && this.f6336b == dl5Var.f6336b && this.f6337c == dl5Var.f6337c && z14.m12812k(this.f6338d, dl5Var.f6338d) && z14.m12812k(this.f6339e, dl5Var.f6339e) && z14.m12812k(this.f6340f, dl5Var.f6340f);
    }

    public final int hashCode() {
        int iM10162e = tc5.m10162e(this.f6338d.f2916a, tc5.m10161d(tc5.m10161d(this.f6335a * 31, 31, this.f6336b), 31, this.f6337c), 31);
        ha4 ha4Var = this.f6339e;
        int iHashCode = (iM10162e + (ha4Var == null ? 0 : ha4Var.f12445i.hashCode())) * 31;
        v02 v02Var = this.f6340f;
        return iHashCode + (v02Var != null ? v02Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetworkResponse(code=");
        sb.append(this.f6335a);
        sb.append(", requestMillis=");
        sb.append(this.f6336b);
        tc5.m10182y(sb, ", responseMillis=", this.f6337c, ", headers=");
        sb.append(this.f6338d);
        sb.append(", body=");
        sb.append(this.f6339e);
        sb.append(", delegate=");
        sb.append(this.f6340f);
        sb.append(")");
        return sb.toString();
    }
}
