package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ct8 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final p79 f5084i;

    /* JADX INFO: renamed from: j */
    public final uw8 f5085j;

    /* JADX INFO: renamed from: k */
    public final pv8 f5086k;

    /* JADX INFO: renamed from: l */
    public final xu2 f5087l;

    /* JADX INFO: renamed from: m */
    public final boolean f5088m;

    /* JADX INFO: renamed from: n */
    public final boolean f5089n;

    /* JADX INFO: renamed from: o */
    public final u74 f5090o;

    /* JADX INFO: renamed from: p */
    public final p74 f5091p;

    /* JADX INFO: renamed from: q */
    public final boolean f5092q;

    /* JADX INFO: renamed from: r */
    public final ee5 f5093r;

    /* JADX INFO: renamed from: s */
    public final bf5 f5094s;

    public ct8(p79 p79Var, uw8 uw8Var, pv8 pv8Var, xu2 xu2Var, boolean z, boolean z2, u74 u74Var, p74 p74Var, boolean z3, ee5 ee5Var, bf5 bf5Var) {
        this.f5084i = p79Var;
        this.f5085j = uw8Var;
        this.f5086k = pv8Var;
        this.f5087l = xu2Var;
        this.f5088m = z;
        this.f5089n = z2;
        this.f5090o = u74Var;
        this.f5091p = p74Var;
        this.f5092q = z3;
        this.f5093r = ee5Var;
        this.f5094s = bf5Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new ot8(this.f5084i, this.f5085j, this.f5086k, this.f5087l, this.f5088m, this.f5089n, this.f5090o, this.f5091p, this.f5092q, this.f5093r, this.f5094s);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        xf8 xf8Var;
        ot8 ot8Var = (ot8) nb5Var;
        fp8 fp8Var = ot8Var.f26229K;
        f03 f03Var = ot8Var.f26228J;
        boolean z = ot8Var.f26221C;
        boolean z2 = z && !ot8Var.f26222D;
        p79 p79Var = ot8Var.f26240y;
        u74 u74Var = ot8Var.f26223E;
        pv8 pv8Var = ot8Var.f26219A;
        ee5 ee5Var = ot8Var.f26226H;
        bf5 bf5Var = ot8Var.f26227I;
        boolean z3 = this.f5088m;
        boolean z4 = this.f5089n;
        boolean z5 = z3 && !z4;
        p79 p79Var2 = this.f5084i;
        ot8Var.f26240y = p79Var2;
        ot8Var.f26241z = this.f5085j;
        pv8 pv8Var2 = this.f5086k;
        ot8Var.f26219A = pv8Var2;
        ot8Var.f26220B = this.f5087l;
        ot8Var.f26221C = z3;
        ot8Var.f26222D = z4;
        u74 u74Var2 = this.f5090o;
        ot8Var.f26223E = u74Var2;
        ot8Var.f26224F = this.f5091p;
        ot8Var.f26225G = this.f5092q;
        ee5 ee5Var2 = this.f5093r;
        ot8Var.f26226H = ee5Var2;
        bf5 bf5Var2 = this.f5094s;
        ot8Var.f26227I = bf5Var2;
        if (z5 != z2 || !z14.m12812k(p79Var2, p79Var) || !u74Var2.equals(u74Var) || !z14.m12812k(bf5Var2, bf5Var)) {
            if (!z5) {
                ot8Var.m8139r1();
            } else if (ot8Var.m8141t1() || ot8Var.f26237S != null) {
                ot8Var.m8144w1(false);
            }
        }
        if (z3 != z || z5 != z2 || u74Var2.m10648a() != u74Var.m10648a()) {
            tt4.m10367B(ot8Var);
        }
        if (pv8Var2 != pv8Var) {
            fp8Var.m3604p1();
            if (ot8Var.f23514v) {
                pv8Var2.f27978n = ot8Var.f26238T;
                if (ot8Var.m8141t1() && (xf8Var = ot8Var.f26233O) != null) {
                    xf8Var.mo895i(null);
                    ot8Var.f26233O = e65.m2776G(ot8Var.m7465b1(), null, null, new nt8(pv8Var2, null, (byte) 0), 3);
                }
            }
            pv8Var2.f27977m = new ft8(ot8Var, (byte) 2);
        }
        if (!z14.m12812k(ee5Var2, ee5Var)) {
            fp8Var.m3604p1();
            if (f03Var.f23514v) {
                f03Var.m3225r1(ee5Var2);
            }
        }
        if (z3 != z) {
            if (!z3) {
                ot8Var.m5994o1(f03Var);
            } else {
                ot8Var.m5993n1(f03Var);
                f03Var.m3225r1(ee5Var2);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ct8) {
            ct8 ct8Var = (ct8) obj;
            if (z14.m12812k(this.f5084i, ct8Var.f5084i) && z14.m12812k(this.f5085j, ct8Var.f5085j) && this.f5086k == ct8Var.f5086k && z14.m12812k(this.f5087l, ct8Var.f5087l) && this.f5088m == ct8Var.f5088m && this.f5089n == ct8Var.f5089n && this.f5090o.equals(ct8Var.f5090o) && z14.m12812k(this.f5091p, ct8Var.f5091p) && this.f5092q == ct8Var.f5092q && z14.m12812k(this.f5093r, ct8Var.f5093r) && z14.m12812k(this.f5094s, ct8Var.f5094s)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f5086k.hashCode() + ((this.f5085j.hashCode() + (this.f5084i.hashCode() * 31)) * 31)) * 31;
        xu2 xu2Var = this.f5087l;
        int iHashCode2 = (this.f5090o.hashCode() + wv8.m11683b(wv8.m11683b((iHashCode + (xu2Var == null ? 0 : xu2Var.hashCode())) * 31, 31, this.f5088m), 31, this.f5089n)) * 31;
        p74 p74Var = this.f5091p;
        int iHashCode3 = (((this.f5093r.hashCode() + wv8.m11683b((iHashCode2 + (p74Var == null ? 0 : p74Var.hashCode())) * 31, 31, this.f5092q)) * 31) + 1237) * 31;
        bf5 bf5Var = this.f5094s;
        return iHashCode3 + (bf5Var != null ? bf5Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextFieldDecoratorModifier(textFieldState=");
        sb.append(this.f5084i);
        sb.append(", textLayoutState=");
        sb.append(this.f5085j);
        sb.append(", textFieldSelectionState=");
        sb.append(this.f5086k);
        sb.append(", filter=");
        sb.append(this.f5087l);
        sb.append(", enabled=");
        tc5.m10157B(sb, this.f5088m, ", readOnly=", this.f5089n, ", keyboardOptions=");
        sb.append(this.f5090o);
        sb.append(", keyboardActionHandler=");
        sb.append(this.f5091p);
        sb.append(", singleLine=");
        sb.append(this.f5092q);
        sb.append(", interactionSource=");
        sb.append(this.f5093r);
        sb.append(", isPassword=false, stylusHandwritingTrigger=");
        sb.append(this.f5094s);
        sb.append(")");
        return sb.toString();
    }
}
