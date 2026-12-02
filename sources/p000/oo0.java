package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class oo0 {
    public static final no0 Companion = new no0();

    /* JADX INFO: renamed from: o */
    public static final kf4[] f25972o = {null, null, null, null, null, null, null, null, null, null, null, o99.m7840K(hj4.f12910j, new u50((byte) 27)), null, null};

    /* JADX INFO: renamed from: a */
    public final String f25973a;

    /* JADX INFO: renamed from: b */
    public final mu0 f25974b;

    /* JADX INFO: renamed from: c */
    public final mu0 f25975c;

    /* JADX INFO: renamed from: d */
    public final String f25976d;

    /* JADX INFO: renamed from: e */
    public final ju0 f25977e;

    /* JADX INFO: renamed from: f */
    public final String f25978f;

    /* JADX INFO: renamed from: g */
    public final int f25979g;

    /* JADX INFO: renamed from: h */
    public final int f25980h;

    /* JADX INFO: renamed from: i */
    public final String f25981i;

    /* JADX INFO: renamed from: j */
    public final ij0 f25982j;

    /* JADX INFO: renamed from: k */
    public final cj0 f25983k;

    /* JADX INFO: renamed from: l */
    public final fu0 f25984l;

    /* JADX INFO: renamed from: m */
    public final String f25985m;

    /* JADX INFO: renamed from: n */
    public final cj0 f25986n;

    public /* synthetic */ oo0(int i, String str, mu0 mu0Var, mu0 mu0Var2, String str2, ju0 ju0Var, String str3, int i2, int i3, String str4, ij0 ij0Var, cj0 cj0Var, fu0 fu0Var, String str5, cj0 cj0Var2) {
        if (2047 != (i & 2047)) {
            s85.m9651F(i, 2047, mo0.f22540a.mo24e());
            throw null;
        }
        this.f25973a = str;
        this.f25974b = mu0Var;
        this.f25975c = mu0Var2;
        this.f25976d = str2;
        this.f25977e = ju0Var;
        this.f25978f = str3;
        this.f25979g = i2;
        this.f25980h = i3;
        this.f25981i = str4;
        this.f25982j = ij0Var;
        this.f25983k = cj0Var;
        this.f25984l = (i & 2048) == 0 ? fu0.f9998j : fu0Var;
        if ((i & 4096) == 0) {
            this.f25985m = null;
        } else {
            this.f25985m = str5;
        }
        if ((i & 8192) == 0) {
            this.f25986n = null;
        } else {
            this.f25986n = cj0Var2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oo0)) {
            return false;
        }
        oo0 oo0Var = (oo0) obj;
        return z14.m12812k(this.f25973a, oo0Var.f25973a) && z14.m12812k(this.f25974b, oo0Var.f25974b) && z14.m12812k(this.f25975c, oo0Var.f25975c) && z14.m12812k(this.f25976d, oo0Var.f25976d) && z14.m12812k(this.f25977e, oo0Var.f25977e) && z14.m12812k(this.f25978f, oo0Var.f25978f) && this.f25979g == oo0Var.f25979g && this.f25980h == oo0Var.f25980h && z14.m12812k(this.f25981i, oo0Var.f25981i) && z14.m12812k(this.f25982j, oo0Var.f25982j) && z14.m12812k(this.f25983k, oo0Var.f25983k) && this.f25984l == oo0Var.f25984l && z14.m12812k(this.f25985m, oo0Var.f25985m) && z14.m12812k(this.f25986n, oo0Var.f25986n);
    }

    public final int hashCode() {
        int iHashCode = (this.f25984l.hashCode() + ((this.f25983k.hashCode() + ((this.f25982j.hashCode() + wv8.m11684c(tc5.m10160c(this.f25980h, tc5.m10160c(this.f25979g, wv8.m11684c((this.f25977e.hashCode() + wv8.m11684c((this.f25975c.hashCode() + ((this.f25974b.hashCode() + (this.f25973a.hashCode() * 31)) * 31)) * 31, this.f25976d, 31)) * 31, this.f25978f, 31), 31), 31), this.f25981i, 31)) * 31)) * 31)) * 31;
        String str = this.f25985m;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        cj0 cj0Var = this.f25986n;
        return iHashCode2 + (cj0Var != null ? cj0Var.hashCode() : 0);
    }

    public final String toString() {
        return "BadgeDropCard(id=" + this.f25973a + ", title=" + this.f25974b + ", description=" + this.f25975c + ", dropKind=" + this.f25976d + ", subject=" + this.f25977e + ", status=" + this.f25978f + ", supply=" + this.f25979g + ", mintedCount=" + this.f25980h + ", transferPolicy=" + this.f25981i + ", asset=" + this.f25982j + ", poster=" + this.f25983k + ", signal=" + this.f25984l + ", collectionId=" + this.f25985m + ", framePreviewImage=" + this.f25986n + ")";
    }
}
