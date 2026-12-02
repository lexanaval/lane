package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class mi8 {
    public static final li8 Companion = new li8();

    /* JADX INFO: renamed from: a */
    public final String f22290a;

    /* JADX INFO: renamed from: b */
    public final long f22291b;

    /* JADX INFO: renamed from: c */
    public final String f22292c;

    /* JADX INFO: renamed from: d */
    public final q90 f22293d;

    /* JADX INFO: renamed from: e */
    public final Double f22294e;

    /* JADX INFO: renamed from: f */
    public final Double f22295f;

    /* JADX INFO: renamed from: g */
    public final boolean f22296g;

    public /* synthetic */ mi8(int i, String str, long j, String str2, q90 q90Var, Double d, Double d2, boolean z) {
        if (127 != (i & 127)) {
            s85.m9651F(i, 127, ki8.f17937a.mo24e());
            throw null;
        }
        this.f22290a = str;
        this.f22291b = j;
        this.f22292c = str2;
        this.f22293d = q90Var;
        this.f22294e = d;
        this.f22295f = d2;
        this.f22296g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mi8)) {
            return false;
        }
        mi8 mi8Var = (mi8) obj;
        return z14.m12812k(this.f22290a, mi8Var.f22290a) && this.f22291b == mi8Var.f22291b && z14.m12812k(this.f22292c, mi8Var.f22292c) && z14.m12812k(this.f22293d, mi8Var.f22293d) && z14.m12812k(this.f22294e, mi8Var.f22294e) && z14.m12812k(this.f22295f, mi8Var.f22295f) && this.f22296g == mi8Var.f22296g;
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(this.f22290a.hashCode() * 31, 31, this.f22291b);
        String str = this.f22292c;
        int iHashCode = (iM10161d + (str == null ? 0 : str.hashCode())) * 31;
        q90 q90Var = this.f22293d;
        int iHashCode2 = (iHashCode + (q90Var == null ? 0 : q90Var.hashCode())) * 31;
        Double d = this.f22294e;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.f22295f;
        return Boolean.hashCode(this.f22296g) + ((iHashCode3 + (d2 != null ? d2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f22291b, "StoredTrack(key=", this.f22290a, ", size=");
        sbM10177t.append(", version=");
        sbM10177t.append(this.f22292c);
        sbM10177t.append(", delivery=");
        sbM10177t.append(this.f22293d);
        sbM10177t.append(", integratedLufs=");
        sbM10177t.append(this.f22294e);
        sbM10177t.append(", truePeakDbtp=");
        sbM10177t.append(this.f22295f);
        sbM10177t.append(", lossless=");
        sbM10177t.append(this.f22296g);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }

    public mi8(String str, long j, String str2, q90 q90Var, Double d, Double d2, boolean z) {
        this.f22290a = str;
        this.f22291b = j;
        this.f22292c = str2;
        this.f22293d = q90Var;
        this.f22294e = d;
        this.f22295f = d2;
        this.f22296g = z;
    }
}
