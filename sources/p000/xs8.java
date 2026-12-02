package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xs8 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final boolean f40842i;

    /* JADX INFO: renamed from: j */
    public final boolean f40843j;

    /* JADX INFO: renamed from: k */
    public final boolean f40844k;

    /* JADX INFO: renamed from: l */
    public final uw8 f40845l;

    /* JADX INFO: renamed from: m */
    public final p79 f40846m;

    /* JADX INFO: renamed from: n */
    public final pv8 f40847n;

    /* JADX INFO: renamed from: o */
    public final te8 f40848o;

    /* JADX INFO: renamed from: p */
    public final boolean f40849p;

    /* JADX INFO: renamed from: q */
    public final jy7 f40850q;

    /* JADX INFO: renamed from: r */
    public final bv5 f40851r;

    /* JADX INFO: renamed from: s */
    public final f09 f40852s;

    /* JADX INFO: renamed from: t */
    public final x46 f40853t;

    public xs8(boolean z, boolean z2, boolean z3, uw8 uw8Var, p79 p79Var, pv8 pv8Var, te8 te8Var, boolean z4, jy7 jy7Var, bv5 bv5Var, f09 f09Var, x46 x46Var) {
        this.f40842i = z;
        this.f40843j = z2;
        this.f40844k = z3;
        this.f40845l = uw8Var;
        this.f40846m = p79Var;
        this.f40847n = pv8Var;
        this.f40848o = te8Var;
        this.f40849p = z4;
        this.f40850q = jy7Var;
        this.f40851r = bv5Var;
        this.f40852s = f09Var;
        this.f40853t = x46Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new at8(this.f40842i, this.f40843j, this.f40844k, this.f40845l, this.f40846m, this.f40847n, this.f40848o, this.f40849p, this.f40850q, this.f40851r, this.f40852s, this.f40853t);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        p34 p34Var;
        at8 at8Var = (at8) nb5Var;
        boolean zM592q1 = at8Var.m592q1();
        boolean z = at8Var.f1663y;
        p79 p79Var = at8Var.f1647B;
        uw8 uw8Var = at8Var.f1646A;
        pv8 pv8Var = at8Var.f1648C;
        jy7 jy7Var = at8Var.f1651F;
        boolean z2 = this.f40842i;
        at8Var.f1663y = z2;
        pv8 pv8Var2 = this.f40847n;
        pv8Var2.f27972h = z2;
        boolean z3 = this.f40843j;
        at8Var.f1664z = z3;
        uw8 uw8Var2 = this.f40845l;
        at8Var.f1646A = uw8Var2;
        p79 p79Var2 = this.f40846m;
        at8Var.f1647B = p79Var2;
        at8Var.f1648C = pv8Var2;
        at8Var.f1649D = this.f40848o;
        at8Var.f1650E = this.f40849p;
        jy7 jy7Var2 = this.f40850q;
        at8Var.f1651F = jy7Var2;
        at8Var.f1652G = this.f40851r;
        f09 f09Var = this.f40852s;
        at8Var.f1653H = f09Var;
        at8Var.f1654I = this.f40853t;
        at8Var.f1661P.mo6399q1(p79Var2, pv8Var2, uw8Var2, z2 || z3 || this.f40844k);
        ls8 ls8Var = at8Var.f1662Q;
        ls8Var.f20344y.f8673a = null;
        ls8Var.f20344y = f09Var;
        f09Var.f8673a = ls8Var;
        f09Var.f8674b = ls8Var.f23514v ? e09.f6996k : e09.f6995j;
        if (!at8Var.m592q1()) {
            xf8 xf8Var = at8Var.f1656K;
            if (xf8Var != null) {
                xf8Var.mo895i(null);
            }
            at8Var.f1656K = null;
            hu1 hu1Var = at8Var.f1655J;
            if (hu1Var != null && (p34Var = (p34) hu1Var.f13323b.getAndSet(null)) != null) {
                p34Var.mo895i(null);
            }
        } else if (!z || !z14.m12812k(p79Var, p79Var2) || !zM592q1) {
            at8Var.m593r1();
        }
        if (z14.m12812k(p79Var, p79Var2) && z14.m12812k(uw8Var, uw8Var2) && z14.m12812k(pv8Var, pv8Var2) && z14.m12812k(jy7Var, jy7Var2)) {
            return;
        }
        yb4.m12594x(at8Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xs8) {
            xs8 xs8Var = (xs8) obj;
            if (this.f40842i == xs8Var.f40842i && this.f40843j == xs8Var.f40843j && this.f40844k == xs8Var.f40844k && z14.m12812k(this.f40845l, xs8Var.f40845l) && z14.m12812k(this.f40846m, xs8Var.f40846m) && this.f40847n == xs8Var.f40847n && z14.m12812k(this.f40848o, xs8Var.f40848o) && this.f40849p == xs8Var.f40849p && z14.m12812k(this.f40850q, xs8Var.f40850q) && this.f40851r == xs8Var.f40851r && z14.m12812k(this.f40852s, xs8Var.f40852s) && z14.m12812k(this.f40853t, xs8Var.f40853t)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f40852s.hashCode() + ((this.f40851r.hashCode() + ((this.f40850q.hashCode() + wv8.m11683b((this.f40848o.hashCode() + ((this.f40847n.hashCode() + ((this.f40846m.hashCode() + ((this.f40845l.hashCode() + wv8.m11683b(wv8.m11683b(Boolean.hashCode(this.f40842i) * 31, 31, this.f40843j), 31, this.f40844k)) * 31)) * 31)) * 31)) * 31, 31, this.f40849p)) * 31)) * 31)) * 31;
        x46 x46Var = this.f40853t;
        return iHashCode + (x46Var == null ? 0 : x46Var.hashCode());
    }

    public final String toString() {
        return "TextFieldCoreModifier(isFocused=" + this.f40842i + ", isDragHovered=" + this.f40843j + ", isTouchDragInProgress=" + this.f40844k + ", textLayoutState=" + this.f40845l + ", textFieldState=" + this.f40846m + ", textFieldSelectionState=" + this.f40847n + ", cursorBrush=" + this.f40848o + ", writeable=" + this.f40849p + ", scrollState=" + this.f40850q + ", orientation=" + this.f40851r + ", toolbarRequester=" + this.f40852s + ", platformSelectionBehaviors=" + this.f40853t + ")";
    }
}
