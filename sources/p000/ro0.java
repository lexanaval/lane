package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ro0 {
    public static final qo0 Companion = new qo0();

    /* JADX INFO: renamed from: r */
    public static final kf4[] f30846r = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, o99.m7840K(hj4.f12910j, new u50((byte) 28))};

    /* JADX INFO: renamed from: a */
    public final String f30847a;

    /* JADX INFO: renamed from: b */
    public final eq0 f30848b;

    /* JADX INFO: renamed from: c */
    public final ju0 f30849c;

    /* JADX INFO: renamed from: d */
    public final String f30850d;

    /* JADX INFO: renamed from: e */
    public final mu0 f30851e;

    /* JADX INFO: renamed from: f */
    public final mu0 f30852f;

    /* JADX INFO: renamed from: g */
    public final int f30853g;

    /* JADX INFO: renamed from: h */
    public final String f30854h;

    /* JADX INFO: renamed from: i */
    public final String f30855i;

    /* JADX INFO: renamed from: j */
    public final int f30856j;

    /* JADX INFO: renamed from: k */
    public final String f30857k;

    /* JADX INFO: renamed from: l */
    public final ui0 f30858l;

    /* JADX INFO: renamed from: m */
    public final String f30859m;

    /* JADX INFO: renamed from: n */
    public final ij0 f30860n;

    /* JADX INFO: renamed from: o */
    public final u54 f30861o;

    /* JADX INFO: renamed from: p */
    public final String f30862p;

    /* JADX INFO: renamed from: q */
    public final fu0 f30863q;

    public /* synthetic */ ro0(int i, String str, eq0 eq0Var, ju0 ju0Var, String str2, mu0 mu0Var, mu0 mu0Var2, int i2, String str3, String str4, int i3, String str5, ui0 ui0Var, String str6, ij0 ij0Var, u54 u54Var, String str7, fu0 fu0Var) {
        if (4095 != (i & 4095)) {
            s85.m9651F(i, 4095, po0.f27565a.mo24e());
            throw null;
        }
        this.f30847a = str;
        this.f30848b = eq0Var;
        this.f30849c = ju0Var;
        this.f30850d = str2;
        this.f30851e = mu0Var;
        this.f30852f = mu0Var2;
        this.f30853g = i2;
        this.f30854h = str3;
        this.f30855i = str4;
        this.f30856j = i3;
        this.f30857k = str5;
        this.f30858l = ui0Var;
        if ((i & 4096) == 0) {
            this.f30859m = null;
        } else {
            this.f30859m = str6;
        }
        if ((i & 8192) == 0) {
            this.f30860n = null;
        } else {
            this.f30860n = ij0Var;
        }
        if ((i & 16384) == 0) {
            this.f30861o = null;
        } else {
            this.f30861o = u54Var;
        }
        if ((32768 & i) == 0) {
            this.f30862p = null;
        } else {
            this.f30862p = str7;
        }
        this.f30863q = (i & 65536) == 0 ? fu0.f9998j : fu0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ro0)) {
            return false;
        }
        ro0 ro0Var = (ro0) obj;
        return z14.m12812k(this.f30847a, ro0Var.f30847a) && z14.m12812k(this.f30848b, ro0Var.f30848b) && z14.m12812k(this.f30849c, ro0Var.f30849c) && z14.m12812k(this.f30850d, ro0Var.f30850d) && z14.m12812k(this.f30851e, ro0Var.f30851e) && z14.m12812k(this.f30852f, ro0Var.f30852f) && this.f30853g == ro0Var.f30853g && z14.m12812k(this.f30854h, ro0Var.f30854h) && z14.m12812k(this.f30855i, ro0Var.f30855i) && this.f30856j == ro0Var.f30856j && z14.m12812k(this.f30857k, ro0Var.f30857k) && z14.m12812k(this.f30858l, ro0Var.f30858l) && z14.m12812k(this.f30859m, ro0Var.f30859m) && z14.m12812k(this.f30860n, ro0Var.f30860n) && z14.m12812k(this.f30861o, ro0Var.f30861o) && z14.m12812k(this.f30862p, ro0Var.f30862p) && this.f30863q == ro0Var.f30863q;
    }

    public final int hashCode() {
        int iHashCode = (this.f30858l.hashCode() + wv8.m11684c(tc5.m10160c(this.f30856j, wv8.m11684c(wv8.m11684c(tc5.m10160c(this.f30853g, (this.f30852f.hashCode() + ((this.f30851e.hashCode() + wv8.m11684c((this.f30849c.hashCode() + ((this.f30848b.hashCode() + (this.f30847a.hashCode() * 31)) * 31)) * 31, this.f30850d, 31)) * 31)) * 31, 31), this.f30854h, 31), this.f30855i, 31), 31), this.f30857k, 31)) * 31;
        String str = this.f30859m;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ij0 ij0Var = this.f30860n;
        int iHashCode3 = (iHashCode2 + (ij0Var == null ? 0 : ij0Var.hashCode())) * 31;
        u54 u54Var = this.f30861o;
        int iHashCode4 = (iHashCode3 + (u54Var == null ? 0 : u54Var.f35127i.hashCode())) * 31;
        String str2 = this.f30862p;
        return this.f30863q.hashCode() + ((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "BadgeDropDefinition(editionKey=" + this.f30847a + ", issuer=" + this.f30848b + ", subject=" + this.f30849c + ", dropKind=" + this.f30850d + ", title=" + this.f30851e + ", description=" + this.f30852f + ", supply=" + this.f30853g + ", participationMode=" + this.f30854h + ", issuanceMode=" + this.f30855i + ", maxEarnedPerUser=" + this.f30856j + ", transferPolicy=" + this.f30857k + ", access=" + this.f30858l + ", issuanceEndsAt=" + this.f30859m + ", asset=" + this.f30860n + ", rules=" + this.f30861o + ", collectionId=" + this.f30862p + ", signal=" + this.f30863q + ")";
    }
}
