package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rb2 extends nb5 implements m89, sb2, zd4 {

    /* JADX INFO: renamed from: w */
    public final y73 f30263w;

    /* JADX INFO: renamed from: x */
    public rb2 f30264x;

    /* JADX INFO: renamed from: y */
    public sb2 f30265y;

    /* JADX INFO: renamed from: z */
    public long f30266z;

    public rb2(C0483n c0483n, int i) {
        this.f30263w = (i & 2) != 0 ? null : c0483n;
        this.f30266z = 0L;
    }

    @Override // p000.sb2
    /* JADX INFO: renamed from: C0 */
    public final void mo8937C0(lb2 lb2Var) {
        sb2 sb2Var = this.f30265y;
        if (sb2Var != null) {
            sb2Var.mo8937C0(lb2Var);
            return;
        }
        rb2 rb2Var = this.f30264x;
        if (rb2Var != null) {
            rb2Var.mo8937C0(lb2Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0064  */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    @Override // p000.sb2
    /* JADX INFO: renamed from: D0 */
    public final void mo8938D0(lb2 lb2Var) {
        m89 m89Var;
        rb2 rb2Var;
        sb2 sb2Var;
        rb2 rb2Var2 = this.f30264x;
        if (rb2Var2 == null || !ld0.m6763p(rb2Var2, ni0.m7520G(lb2Var))) {
            if (this.f23501i.f23514v) {
                ck7 ck7Var = new ck7();
                vz4.m11180S(this, new xw0(ck7Var, this, lb2Var, (byte) 1));
                m89Var = (m89) ck7Var.f4584i;
            } else {
                m89Var = null;
            }
            rb2Var = (rb2) m89Var;
        } else {
            rb2Var = rb2Var2;
        }
        if (rb2Var != null) {
            if (rb2Var2 == null) {
                rb2Var.mo8942y(lb2Var);
                rb2Var.mo8938D0(lb2Var);
                sb2 sb2Var2 = this.f30265y;
                if (sb2Var2 != null) {
                    sb2Var2.mo8941t0(lb2Var);
                }
            } else if (!z14.m12812k(rb2Var, rb2Var2)) {
                if (rb2Var != null) {
                    rb2Var.mo8942y(lb2Var);
                    rb2Var.mo8938D0(lb2Var);
                }
                if (rb2Var2 != null) {
                    rb2Var2.mo8941t0(lb2Var);
                }
            } else if (rb2Var != null) {
                rb2Var.mo8938D0(lb2Var);
            } else {
                sb2Var = this.f30265y;
                if (sb2Var != null) {
                    sb2Var.mo8938D0(lb2Var);
                }
            }
        } else if (rb2Var2 != null) {
            sb2 sb2Var3 = this.f30265y;
            if (sb2Var3 != null) {
                sb2Var3.mo8942y(lb2Var);
                sb2Var3.mo8938D0(lb2Var);
            }
            rb2Var2.mo8941t0(lb2Var);
        } else if (!z14.m12812k(rb2Var, rb2Var2)) {
            if (rb2Var != null) {
                rb2Var.mo8942y(lb2Var);
                rb2Var.mo8938D0(lb2Var);
            }
            if (rb2Var2 != null) {
                rb2Var2.mo8941t0(lb2Var);
            }
        } else if (rb2Var != null) {
            rb2Var.mo8938D0(lb2Var);
        } else {
            sb2Var = this.f30265y;
            if (sb2Var != null) {
                sb2Var.mo8938D0(lb2Var);
            }
        }
        this.f30264x = rb2Var;
    }

    @Override // p000.sb2
    /* JADX INFO: renamed from: L */
    public final void mo8939L(lb2 lb2Var) {
        s11 s11Var = new s11(lb2Var, (byte) 15);
        if (s11Var.mo37c(this) != l89.f19405i) {
            return;
        }
        vz4.m11180S(this, s11Var);
    }

    @Override // p000.sb2
    /* JADX INFO: renamed from: W0 */
    public final boolean mo8940W0(lb2 lb2Var) {
        rb2 rb2Var = this.f30264x;
        if (rb2Var != null) {
            return rb2Var.mo8940W0(lb2Var);
        }
        sb2 sb2Var = this.f30265y;
        if (sb2Var != null) {
            return sb2Var.mo8940W0(lb2Var);
        }
        return false;
    }

    @Override // p000.zd4, p000.x15
    /* JADX INFO: renamed from: a */
    public final void mo3649a(long j) {
        this.f30266z = j;
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        this.f30265y = null;
        this.f30264x = null;
    }

    @Override // p000.m89
    /* JADX INFO: renamed from: s */
    public final Object mo3226s() {
        return fv7.f10080K;
    }

    @Override // p000.sb2
    /* JADX INFO: renamed from: t0 */
    public final void mo8941t0(lb2 lb2Var) {
        sb2 sb2Var = this.f30265y;
        if (sb2Var != null) {
            sb2Var.mo8941t0(lb2Var);
        }
        rb2 rb2Var = this.f30264x;
        if (rb2Var != null) {
            rb2Var.mo8941t0(lb2Var);
        }
        this.f30264x = null;
    }

    @Override // p000.sb2
    /* JADX INFO: renamed from: y */
    public final void mo8942y(lb2 lb2Var) {
        sb2 sb2Var = this.f30265y;
        if (sb2Var != null) {
            sb2Var.mo8942y(lb2Var);
            return;
        }
        rb2 rb2Var = this.f30264x;
        if (rb2Var != null) {
            rb2Var.mo8942y(lb2Var);
        }
    }
}
