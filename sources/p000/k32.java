package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k32 extends nb5 {

    /* JADX INFO: renamed from: w */
    public final int f17224w = jm5.m5753e(this);

    /* JADX INFO: renamed from: x */
    public nb5 f17225x;

    @Override // p000.nb5
    /* JADX INFO: renamed from: d1 */
    public final void mo5986d1() {
        super.mo5986d1();
        for (nb5 nb5Var = this.f17225x; nb5Var != null; nb5Var = nb5Var.f23506n) {
            nb5Var.mo5992m1(this.f23508p);
            if (!nb5Var.f23514v) {
                nb5Var.mo5986d1();
            }
        }
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: e1 */
    public final void mo5987e1() {
        for (nb5 nb5Var = this.f17225x; nb5Var != null; nb5Var = nb5Var.f23506n) {
            nb5Var.mo5987e1();
        }
        super.mo5987e1();
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: i1 */
    public final void mo5988i1() {
        super.mo5988i1();
        for (nb5 nb5Var = this.f17225x; nb5Var != null; nb5Var = nb5Var.f23506n) {
            nb5Var.mo5988i1();
        }
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: j1 */
    public final void mo5989j1() {
        for (nb5 nb5Var = this.f17225x; nb5Var != null; nb5Var = nb5Var.f23506n) {
            nb5Var.mo5989j1();
        }
        super.mo5989j1();
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: k1 */
    public final void mo5990k1() {
        super.mo5990k1();
        for (nb5 nb5Var = this.f17225x; nb5Var != null; nb5Var = nb5Var.f23506n) {
            nb5Var.mo5990k1();
        }
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: l1 */
    public final void mo5991l1(nb5 nb5Var) {
        this.f23501i = nb5Var;
        for (nb5 nb5Var2 = this.f17225x; nb5Var2 != null; nb5Var2 = nb5Var2.f23506n) {
            nb5Var2.mo5991l1(nb5Var);
        }
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: m1 */
    public final void mo5992m1(im5 im5Var) {
        this.f23508p = im5Var;
        for (nb5 nb5Var = this.f17225x; nb5Var != null; nb5Var = nb5Var.f23506n) {
            nb5Var.mo5992m1(im5Var);
        }
    }

    /* JADX INFO: renamed from: n1 */
    public final j32 m5993n1(j32 j32Var) {
        nb5 nb5Var = ((nb5) j32Var).f23501i;
        if (nb5Var != j32Var) {
            nb5 nb5Var2 = j32Var instanceof nb5 ? (nb5) j32Var : null;
            nb5 nb5Var3 = nb5Var2 != null ? nb5Var2.f23505m : null;
            if (nb5Var != this.f23501i || !z14.m12812k(nb5Var3, this)) {
                fr2.m3619r("Cannot delegate to an already delegated node");
                return null;
            }
        } else {
            if (nb5Var.f23514v) {
                sy3.m9965b("Cannot delegate to an already attached node");
            }
            nb5Var.mo5991l1(this.f23501i);
            int i = this.f23503k;
            int iM5754f = jm5.m5754f(nb5Var);
            nb5Var.f23503k = iM5754f;
            int i2 = this.f23503k;
            int i3 = iM5754f & 2;
            if (i3 != 0 && (i2 & 2) != 0 && !(this instanceof ke4)) {
                sy3.m9965b("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + nb5Var);
            }
            nb5Var.f23506n = this.f17225x;
            this.f17225x = nb5Var;
            nb5Var.f23505m = this;
            m5995p1(this.f23503k | iM5754f, false);
            if (this.f23514v) {
                if (i3 == 0 || (i & 2) != 0) {
                    mo5992m1(this.f23508p);
                } else {
                    C0288hp c0288hp = C0823w5.m11355R(this).f33828N;
                    this.f23501i.mo5992m1(null);
                    c0288hp.m4650k();
                }
                nb5Var.mo5986d1();
                nb5Var.mo5989j1();
                if (!nb5Var.f23514v) {
                    sy3.m9965b("autoInvalidateInsertedNode called on unattached node");
                }
                jm5.m5749a(nb5Var, -1, 1);
            }
        }
        return j32Var;
    }

    /* JADX INFO: renamed from: o1 */
    public final void m5994o1(j32 j32Var) {
        nb5 nb5Var = null;
        for (nb5 nb5Var2 = this.f17225x; nb5Var2 != null; nb5Var2 = nb5Var2.f23506n) {
            if (nb5Var2 == j32Var) {
                boolean z = nb5Var2.f23514v;
                if (z) {
                    le5 le5Var = jm5.f16440a;
                    if (!z) {
                        sy3.m9965b("autoInvalidateRemovedNode called on unattached node");
                    }
                    jm5.m5749a(nb5Var2, -1, 2);
                    nb5Var2.mo5990k1();
                    nb5Var2.mo5987e1();
                }
                nb5Var2.mo5991l1(nb5Var2);
                nb5Var2.f23504l = 0;
                nb5 nb5Var3 = nb5Var2.f23506n;
                if (nb5Var == null) {
                    this.f17225x = nb5Var3;
                } else {
                    nb5Var.f23506n = nb5Var3;
                }
                nb5Var2.f23506n = null;
                nb5Var2.f23505m = null;
                int i = this.f23503k;
                int iM5754f = jm5.m5754f(this);
                m5995p1(iM5754f, true);
                if (this.f23514v && (i & 2) != 0 && (iM5754f & 2) == 0) {
                    C0288hp c0288hp = C0823w5.m11355R(this).f33828N;
                    this.f23501i.mo5992m1(null);
                    c0288hp.m4650k();
                    return;
                }
                return;
            }
            nb5Var = nb5Var2;
        }
        fr2.m3613l(j32Var, "Could not find delegate: ");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [nb5] */
    /* JADX WARN: Type inference failed for: r2v2, types: [nb5] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX INFO: renamed from: p1 */
    public final void m5995p1(int i, boolean z) {
        nb5 nb5Var;
        int i2 = this.f23503k;
        this.f23503k = i;
        if (i2 != i) {
            nb5 nb5Var2 = this.f23501i;
            if (nb5Var2 == this) {
                this.f23504l = i;
            }
            boolean z2 = this.f23514v;
            ?? r2 = this;
            if (z2) {
                while (r2 != 0) {
                    i |= r2.f23503k;
                    r2.f23503k = i;
                    if (r2 == nb5Var2) {
                        break;
                    } else {
                        r2 = r2.f23505m;
                    }
                }
                if (z && r2 == nb5Var2) {
                    i = jm5.m5754f(nb5Var2);
                    nb5Var2.f23503k = i;
                }
                int i3 = i | ((r2 == 0 || (nb5Var = r2.f23506n) == null) ? 0 : nb5Var.f23504l);
                for (?? r3 = r2; r3 != 0; r3 = r3.f23505m) {
                    i3 |= r3.f23503k;
                    r3.f23504l = i3;
                }
            }
        }
    }
}
