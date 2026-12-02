package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class lq1 {
    public static final kq1 Companion = new kq1();

    /* JADX INFO: renamed from: f */
    public static final kf4[] f20223f = {null, null, null, o99.m7840K(hj4.f12910j, new mj1((byte) 25)), null};

    /* JADX INFO: renamed from: a */
    public final String f20224a;

    /* JADX INFO: renamed from: b */
    public final String f20225b;

    /* JADX INFO: renamed from: c */
    public final String f20226c;

    /* JADX INFO: renamed from: d */
    public final ti7 f20227d;

    /* JADX INFO: renamed from: e */
    public final zi7 f20228e;

    public /* synthetic */ lq1(int i, String str, String str2, String str3, ti7 ti7Var, zi7 zi7Var) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, jq1.f16669a.mo24e());
            throw null;
        }
        this.f20224a = str;
        if ((i & 2) == 0) {
            this.f20225b = null;
        } else {
            this.f20225b = str2;
        }
        if ((i & 4) == 0) {
            this.f20226c = null;
        } else {
            this.f20226c = str3;
        }
        if ((i & 8) == 0) {
            this.f20227d = ti7.f34004k;
        } else {
            this.f20227d = ti7Var;
        }
        if ((i & 16) == 0) {
            this.f20228e = null;
        } else {
            this.f20228e = zi7Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lq1)) {
            return false;
        }
        lq1 lq1Var = (lq1) obj;
        return z14.m12812k(this.f20224a, lq1Var.f20224a) && z14.m12812k(this.f20225b, lq1Var.f20225b) && z14.m12812k(this.f20226c, lq1Var.f20226c) && this.f20227d == lq1Var.f20227d && z14.m12812k(this.f20228e, lq1Var.f20228e);
    }

    public final int hashCode() {
        int iHashCode = this.f20224a.hashCode() * 31;
        String str = this.f20225b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f20226c;
        int iHashCode3 = (this.f20227d.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        zi7 zi7Var = this.f20228e;
        return iHashCode3 + (zi7Var != null ? zi7Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("CreateRecommendationWaveRequest(requestId=", this.f20224a, ", trackId=", this.f20225b, ", platform=");
        sbM7228p.append(this.f20226c);
        sbM7228p.append(", mode=");
        sbM7228p.append(this.f20227d);
        sbM7228p.append(", source=");
        sbM7228p.append(this.f20228e);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public lq1(String str, ti7 ti7Var, zi7 zi7Var) {
        str.getClass();
        ti7Var.getClass();
        this.f20224a = str;
        this.f20225b = null;
        this.f20226c = null;
        this.f20227d = ti7Var;
        this.f20228e = zi7Var;
    }
}
