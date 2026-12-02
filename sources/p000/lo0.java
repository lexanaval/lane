package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class lo0 {
    public static final ko0 Companion = new ko0();

    /* JADX INFO: renamed from: a */
    public final String f20106a;

    /* JADX INFO: renamed from: b */
    public final long f20107b;

    /* JADX INFO: renamed from: c */
    public final String f20108c;

    /* JADX INFO: renamed from: d */
    public final ro0 f20109d;

    /* JADX INFO: renamed from: e */
    public final int f20110e;

    /* JADX INFO: renamed from: f */
    public final long f20111f;

    /* JADX INFO: renamed from: g */
    public final long f20112g;

    /* JADX INFO: renamed from: h */
    public final Long f20113h;

    /* JADX INFO: renamed from: i */
    public final Long f20114i;

    /* JADX INFO: renamed from: j */
    public final String f20115j;

    /* JADX INFO: renamed from: k */
    public final String f20116k;

    /* JADX INFO: renamed from: l */
    public final boolean f20117l;

    /* JADX INFO: renamed from: m */
    public final boolean f20118m;

    /* JADX INFO: renamed from: n */
    public final Long f20119n;

    /* JADX INFO: renamed from: o */
    public final String f20120o;

    public /* synthetic */ lo0(int i, String str, long j, String str2, ro0 ro0Var, int i2, long j2, long j3, Long l, Long l2, String str3, String str4, boolean z, boolean z2, Long l3, String str5) {
        if (127 != (i & 127)) {
            s85.m9651F(i, 127, jo0.f16505a.mo24e());
            throw null;
        }
        this.f20106a = str;
        this.f20107b = j;
        this.f20108c = str2;
        this.f20109d = ro0Var;
        this.f20110e = i2;
        this.f20111f = j2;
        this.f20112g = j3;
        if ((i & 128) == 0) {
            this.f20113h = null;
        } else {
            this.f20113h = l;
        }
        if ((i & 256) == 0) {
            this.f20114i = null;
        } else {
            this.f20114i = l2;
        }
        if ((i & 512) == 0) {
            this.f20115j = null;
        } else {
            this.f20115j = str3;
        }
        if ((i & 1024) == 0) {
            this.f20116k = null;
        } else {
            this.f20116k = str4;
        }
        if ((i & 2048) == 0) {
            this.f20117l = false;
        } else {
            this.f20117l = z;
        }
        if ((i & 4096) == 0) {
            this.f20118m = false;
        } else {
            this.f20118m = z2;
        }
        if ((i & 8192) == 0) {
            this.f20119n = null;
        } else {
            this.f20119n = l3;
        }
        if ((i & 16384) == 0) {
            this.f20120o = null;
        } else {
            this.f20120o = str5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lo0)) {
            return false;
        }
        lo0 lo0Var = (lo0) obj;
        return z14.m12812k(this.f20106a, lo0Var.f20106a) && this.f20107b == lo0Var.f20107b && z14.m12812k(this.f20108c, lo0Var.f20108c) && z14.m12812k(this.f20109d, lo0Var.f20109d) && this.f20110e == lo0Var.f20110e && this.f20111f == lo0Var.f20111f && this.f20112g == lo0Var.f20112g && z14.m12812k(this.f20113h, lo0Var.f20113h) && z14.m12812k(this.f20114i, lo0Var.f20114i) && z14.m12812k(this.f20115j, lo0Var.f20115j) && z14.m12812k(this.f20116k, lo0Var.f20116k) && this.f20117l == lo0Var.f20117l && this.f20118m == lo0Var.f20118m && z14.m12812k(this.f20119n, lo0Var.f20119n) && z14.m12812k(this.f20120o, lo0Var.f20120o);
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(tc5.m10161d(tc5.m10160c(this.f20110e, (this.f20109d.hashCode() + wv8.m11684c(tc5.m10161d(this.f20106a.hashCode() * 31, 31, this.f20107b), this.f20108c, 31)) * 31, 31), 31, this.f20111f), 31, this.f20112g);
        Long l = this.f20113h;
        int iHashCode = (iM10161d + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f20114i;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.f20115j;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f20116k;
        int iM11683b = wv8.m11683b(wv8.m11683b((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f20117l), 31, this.f20118m);
        Long l3 = this.f20119n;
        int iHashCode4 = (iM11683b + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str3 = this.f20120o;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f20107b, "BadgeDrop(id=", this.f20106a, ", revision=");
        sbM10177t.append(", status=");
        sbM10177t.append(this.f20108c);
        sbM10177t.append(", definition=");
        sbM10177t.append(this.f20109d);
        sbM10177t.append(", mintedCount=");
        sbM10177t.append(this.f20110e);
        sbM10177t.append(", createdAt=");
        sbM10177t.append(this.f20111f);
        tc5.m10182y(sbM10177t, ", updatedAt=", this.f20112g, ", publishedAt=");
        sbM10177t.append(this.f20113h);
        sbM10177t.append(", closedAt=");
        sbM10177t.append(this.f20114i);
        sbM10177t.append(", closeReason=");
        ml1.m7235w(sbM10177t, this.f20115j, ", ruleHash=", this.f20116k, ", issuanceEnabled=");
        tc5.m10157B(sbM10177t, this.f20117l, ", marketEnabled=", this.f20118m, ", deletedAt=");
        sbM10177t.append(this.f20119n);
        sbM10177t.append(", deleteReason=");
        sbM10177t.append(this.f20120o);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
