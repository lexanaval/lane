package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class vp0 {
    public static final up0 Companion = new up0();

    /* JADX INFO: renamed from: a */
    public final String f37393a;

    /* JADX INFO: renamed from: b */
    public final String f37394b;

    /* JADX INFO: renamed from: c */
    public final int f37395c;

    /* JADX INFO: renamed from: d */
    public final int f37396d;

    /* JADX INFO: renamed from: e */
    public final String f37397e;

    /* JADX INFO: renamed from: f */
    public final long f37398f;

    /* JADX INFO: renamed from: g */
    public final String f37399g;

    /* JADX INFO: renamed from: h */
    public final long f37400h;

    /* JADX INFO: renamed from: i */
    public final String f37401i;

    /* JADX INFO: renamed from: j */
    public final ij0 f37402j;

    /* JADX INFO: renamed from: k */
    public final long f37403k;

    /* JADX INFO: renamed from: l */
    public final String f37404l;

    public /* synthetic */ vp0(int i, String str, String str2, int i2, int i3, String str3, long j, String str4, long j2, String str5, ij0 ij0Var, long j3, String str6) {
        if (4095 != (i & 4095)) {
            s85.m9651F(i, 4095, tp0.f34474a.mo24e());
            throw null;
        }
        this.f37393a = str;
        this.f37394b = str2;
        this.f37395c = i2;
        this.f37396d = i3;
        this.f37397e = str3;
        this.f37398f = j;
        this.f37399g = str4;
        this.f37400h = j2;
        this.f37401i = str5;
        this.f37402j = ij0Var;
        this.f37403k = j3;
        this.f37404l = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vp0)) {
            return false;
        }
        vp0 vp0Var = (vp0) obj;
        return z14.m12812k(this.f37393a, vp0Var.f37393a) && z14.m12812k(this.f37394b, vp0Var.f37394b) && this.f37395c == vp0Var.f37395c && this.f37396d == vp0Var.f37396d && z14.m12812k(this.f37397e, vp0Var.f37397e) && this.f37398f == vp0Var.f37398f && z14.m12812k(this.f37399g, vp0Var.f37399g) && this.f37400h == vp0Var.f37400h && z14.m12812k(this.f37401i, vp0Var.f37401i) && z14.m12812k(this.f37402j, vp0Var.f37402j) && this.f37403k == vp0Var.f37403k && z14.m12812k(this.f37404l, vp0Var.f37404l);
    }

    public final int hashCode() {
        return this.f37404l.hashCode() + tc5.m10161d((this.f37402j.hashCode() + wv8.m11684c(tc5.m10161d(wv8.m11684c(tc5.m10161d(wv8.m11684c(tc5.m10160c(this.f37396d, tc5.m10160c(this.f37395c, wv8.m11684c(this.f37393a.hashCode() * 31, this.f37394b, 31), 31), 31), this.f37397e, 31), 31, this.f37398f), this.f37399g, 31), 31, this.f37400h), this.f37401i, 31)) * 31, 31, this.f37403k);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("BadgeInstance(instanceId=", this.f37393a, ", dropId=", this.f37394b, ", serial=");
        sbM7228p.append(this.f37395c);
        sbM7228p.append(", supplyAtPublish=");
        sbM7228p.append(this.f37396d);
        sbM7228p.append(", earnedByLaneId=");
        sbM7228p.append(this.f37397e);
        sbM7228p.append(", mintedAt=");
        sbM7228p.append(this.f37398f);
        sbM7228p.append(", ownerLaneId=");
        sbM7228p.append(this.f37399g);
        sbM7228p.append(", ownerAcquiredAt=");
        tc5.m10181x(sbM7228p, this.f37400h, ", awardReceiptId=", this.f37401i);
        sbM7228p.append(", asset=");
        sbM7228p.append(this.f37402j);
        sbM7228p.append(", ownershipRevision=");
        tc5.m10181x(sbM7228p, this.f37403k, ", state=", this.f37404l);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
