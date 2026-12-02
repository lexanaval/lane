package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class io1 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final m79 f14925i;

    /* JADX INFO: renamed from: j */
    public final bw8 f14926j;

    /* JADX INFO: renamed from: k */
    public final sj4 f14927k;

    /* JADX INFO: renamed from: l */
    public final boolean f14928l;

    /* JADX INFO: renamed from: m */
    public final wq5 f14929m;

    /* JADX INFO: renamed from: n */
    public final yu8 f14930n;

    /* JADX INFO: renamed from: o */
    public final zr3 f14931o;

    /* JADX INFO: renamed from: p */
    public final qz2 f14932p;

    public io1(m79 m79Var, bw8 bw8Var, sj4 sj4Var, boolean z, wq5 wq5Var, yu8 yu8Var, zr3 zr3Var, qz2 qz2Var) {
        this.f14925i = m79Var;
        this.f14926j = bw8Var;
        this.f14927k = sj4Var;
        this.f14928l = z;
        this.f14929m = wq5Var;
        this.f14930n = yu8Var;
        this.f14931o = zr3Var;
        this.f14932p = qz2Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        lo1 lo1Var = new lo1();
        lo1Var.f20127y = this.f14925i;
        lo1Var.f20128z = this.f14926j;
        lo1Var.f20121A = this.f14927k;
        lo1Var.f20122B = this.f14928l;
        lo1Var.f20123C = this.f14929m;
        yu8 yu8Var = this.f14930n;
        lo1Var.f20124D = yu8Var;
        lo1Var.f20125E = this.f14931o;
        lo1Var.f20126F = this.f14932p;
        yu8Var.f42386f = new jo1(lo1Var, (byte) 4);
        return lo1Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        lo1 lo1Var = (lo1) nb5Var;
        boolean z = lo1Var.f20122B;
        zr3 zr3Var = lo1Var.f20125E;
        yu8 yu8Var = lo1Var.f20124D;
        lo1Var.f20127y = this.f14925i;
        bw8 bw8Var = this.f14926j;
        lo1Var.f20128z = bw8Var;
        lo1Var.f20121A = this.f14927k;
        boolean z2 = this.f14928l;
        lo1Var.f20122B = z2;
        lo1Var.f20123C = this.f14929m;
        yu8 yu8Var2 = this.f14930n;
        lo1Var.f20124D = yu8Var2;
        zr3 zr3Var2 = this.f14931o;
        lo1Var.f20125E = zr3Var2;
        lo1Var.f20126F = this.f14932p;
        if (z2 != z || z2 != z || !z14.m12812k(zr3Var2, zr3Var) || !dx8.m2611d(bw8Var.f3362b)) {
            tt4.m10367B(lo1Var);
        }
        if (yu8Var2 != yu8Var) {
            yu8Var2.f42386f = new jo1(lo1Var, (byte) 0);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof io1) {
            io1 io1Var = (io1) obj;
            if (this.f14925i.equals(io1Var.f14925i) && this.f14926j.equals(io1Var.f14926j) && this.f14927k == io1Var.f14927k && this.f14928l == io1Var.f14928l && this.f14929m.equals(io1Var.f14929m) && this.f14930n == io1Var.f14930n && z14.m12812k(this.f14931o, io1Var.f14931o) && z14.m12812k(this.f14932p, io1Var.f14932p)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f14932p.hashCode() + ((this.f14931o.hashCode() + ((this.f14930n.hashCode() + ((this.f14929m.hashCode() + ((((Boolean.hashCode(this.f14928l) + ((((this.f14927k.hashCode() + ((this.f14926j.hashCode() + (this.f14925i.hashCode() * 31)) * 31)) * 31) + 1237) * 31)) * 31) + 1237) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CoreTextFieldSemanticsModifier(transformedText=" + this.f14925i + ", value=" + this.f14926j + ", state=" + this.f14927k + ", readOnly=false, enabled=" + this.f14928l + ", isPassword=false, offsetMapping=" + this.f14929m + ", manager=" + this.f14930n + ", imeOptions=" + this.f14931o + ", focusRequester=" + this.f14932p + ")";
    }
}
