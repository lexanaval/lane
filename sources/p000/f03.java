package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f03 extends k32 implements f38, sb3, jj1, ip5, m89 {

    /* JADX INFO: renamed from: E */
    public static final C0769up f8654E = new C0769up((byte) 15);

    /* JADX INFO: renamed from: A */
    public fz2 f8655A;

    /* JADX INFO: renamed from: B */
    public th4 f8656B;

    /* JADX INFO: renamed from: C */
    public im5 f8657C;

    /* JADX INFO: renamed from: D */
    public final zz2 f8658D;

    /* JADX INFO: renamed from: y */
    public ee5 f8659y;

    /* JADX INFO: renamed from: z */
    public final y73 f8660z;

    public f03(ee5 ee5Var, int i, y73 y73Var) {
        this.f8659y = ee5Var;
        this.f8660z = y73Var;
        zz2 zz2Var = new zz2(i, new C0308i8(2, this, f03.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, (byte) 19), 10);
        m5993n1(zz2Var);
        this.f8658D = zz2Var;
    }

    @Override // p000.ip5
    /* JADX INFO: renamed from: B0 */
    public final void mo3222B0() {
        ck7 ck7Var = new ck7();
        bz4.m1402p(this, new ee1(ck7Var, this, (byte) 15));
        th4 th4Var = (th4) ck7Var.f4584i;
        if (this.f8658D.m13184s1().m10836b()) {
            th4 th4Var2 = this.f8656B;
            if (th4Var2 != null) {
                th4Var2.m10306b();
            }
            if (th4Var != null) {
                th4Var.m10305a();
            } else {
                th4Var = null;
            }
            this.f8656B = th4Var;
        }
    }

    @Override // p000.f38
    /* JADX INFO: renamed from: T0 */
    public final void mo519T0(o38 o38Var) {
        boolean zM10836b = this.f8658D.m13184s1().m10836b();
        z64[] z64VarArr = m38.f20786a;
        n38 n38Var = l38.f19082l;
        z64 z64Var = m38.f20786a[4];
        Boolean boolValueOf = Boolean.valueOf(zM10836b);
        n38Var.getClass();
        o38Var.mo1515a(n38Var, boolValueOf);
        o38Var.mo1515a(b38.f2037w, new C0191f2(null, new e03(0, this, f03.class, "requestFocus", "requestFocus()Z", 0, (byte) 0)));
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: c1 */
    public final boolean mo558c1() {
        return false;
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: h1 */
    public final void mo3223h1() {
        th4 th4Var = this.f8656B;
        if (th4Var != null) {
            th4Var.m10306b();
        }
        this.f8656B = null;
    }

    @Override // p000.sb3
    /* JADX INFO: renamed from: p0 */
    public final void mo581p0(im5 im5Var) {
        this.f8657C = im5Var;
        if (this.f8658D.m13184s1().m10836b()) {
            boolean z = im5Var.mo5175j1().f23514v;
            C0958zt c0958zt = g03.f10300w;
            if (!z) {
                if (this.f23514v) {
                    vz4.m11200n(this, c0958zt);
                }
            } else {
                im5 im5Var2 = this.f8657C;
                if (im5Var2 != null && im5Var2.mo5175j1().f23514v && this.f23514v) {
                    vz4.m11200n(this, c0958zt);
                }
            }
        }
    }

    /* JADX INFO: renamed from: q1 */
    public final void m3224q1(ee5 ee5Var, a14 a14Var) {
        if (!this.f23514v) {
            ee5Var.m2886b(a14Var);
        } else {
            p34 p34Var = (p34) ((q41) m7465b1()).f28327j.mo89O(ko3.f18367w);
            e65.m2776G(m7465b1(), null, null, new x42(ee5Var, a14Var, p34Var != null ? p34Var.mo878S(new C0483n(ee5Var, a14Var, (byte) 26)) : null, (nn1) null, (byte) 5), 3);
        }
    }

    /* JADX INFO: renamed from: r1 */
    public final void m3225r1(ee5 ee5Var) {
        fz2 fz2Var;
        if (z14.m12812k(this.f8659y, ee5Var)) {
            return;
        }
        ee5 ee5Var2 = this.f8659y;
        if (ee5Var2 != null && (fz2Var = this.f8655A) != null) {
            ee5Var2.m2886b(new gz2(fz2Var));
        }
        this.f8655A = null;
        this.f8659y = ee5Var;
    }

    @Override // p000.m89
    /* JADX INFO: renamed from: s */
    public final Object mo3226s() {
        return f8654E;
    }

    public f03(ee5 ee5Var, gt8 gt8Var, int i) {
        this(ee5Var, 1, (i & 4) != 0 ? null : gt8Var);
    }
}
