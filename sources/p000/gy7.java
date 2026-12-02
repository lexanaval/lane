package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gy7 extends nb5 implements ke4, f38 {

    /* JADX INFO: renamed from: w */
    public jy7 f11943w;

    /* JADX INFO: renamed from: x */
    public boolean f11944x;

    @Override // p000.ke4
    /* JADX INFO: renamed from: I0 */
    public final int mo4326I0(xu4 xu4Var, o15 o15Var, int i) {
        if (this.f11944x) {
            i = Integer.MAX_VALUE;
        }
        return o15Var.mo28l(i);
    }

    @Override // p000.f38
    /* JADX INFO: renamed from: T0 */
    public final void mo519T0(o38 o38Var) {
        m38.m7102t(o38Var);
        final byte b = 0;
        final byte b2 = 1;
        ux7 ux7Var = new ux7(new w73(this) { // from class: fy7

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ gy7 f10238j;

            {
                this.f10238j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                int iM4727h;
                byte b3 = b;
                gy7 gy7Var = this.f10238j;
                switch (b3) {
                    case 0:
                        iM4727h = gy7Var.f11943w.f17010a.m4727h();
                        break;
                    default:
                        iM4727h = gy7Var.f11943w.f17015f.m4727h();
                        break;
                }
                return Float.valueOf(iM4727h);
            }
        }, new w73(this) { // from class: fy7

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ gy7 f10238j;

            {
                this.f10238j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                int iM4727h;
                byte b3 = b2;
                gy7 gy7Var = this.f10238j;
                switch (b3) {
                    case 0:
                        iM4727h = gy7Var.f11943w.f17010a.m4727h();
                        break;
                    default:
                        iM4727h = gy7Var.f11943w.f17015f.m4727h();
                        break;
                }
                return Float.valueOf(iM4727h);
            }
        });
        if (this.f11944x) {
            n38 n38Var = l38.f19093w;
            z64 z64Var = m38.f20786a[13];
            n38Var.getClass();
            o38Var.mo1515a(n38Var, ux7Var);
            return;
        }
        n38 n38Var2 = l38.f19092v;
        z64 z64Var2 = m38.f20786a[12];
        n38Var2.getClass();
        o38Var.mo1515a(n38Var2, ux7Var);
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        x11.m11792n(j, this.f11944x ? bv5.f3294i : bv5.f3295j);
        l36 l36VarMo30s = o15Var.mo30s(nl1.m7596a(j, 0, this.f11944x ? nl1.m7603h(j) : Integer.MAX_VALUE, 0, this.f11944x ? Integer.MAX_VALUE : nl1.m7602g(j), 5));
        int i = l36VarMo30s.f19043i;
        int iM7603h = nl1.m7603h(j);
        if (i > iM7603h) {
            i = iM7603h;
        }
        int i2 = l36VarMo30s.f19044j;
        int iM7602g = nl1.m7602g(j);
        if (i2 > iM7602g) {
            i2 = iM7602g;
        }
        int i3 = l36VarMo30s.f19044j - i2;
        int i4 = l36VarMo30s.f19043i - i;
        if (!this.f11944x) {
            i3 = i4;
        }
        this.f11943w.m5900f(i3);
        this.f11943w.f17011b.m4728i(this.f11944x ? i2 : i);
        this.f11943w.f17012c.m4728i(this.f11944x ? l36VarMo30s.f19044j : l36VarMo30s.f19043i);
        this.f11943w.f17013d.setValue(Boolean.FALSE);
        return u15Var.mo7507T(i, i2, xn2.f40641i, new cx6((Object) this, i3, (Object) l36VarMo30s, (byte) 3));
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: j */
    public final int mo4327j(xu4 xu4Var, o15 o15Var, int i) {
        if (this.f11944x) {
            i = Integer.MAX_VALUE;
        }
        return o15Var.mo29q(i);
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: m0 */
    public final int mo4328m0(xu4 xu4Var, o15 o15Var, int i) {
        if (!this.f11944x) {
            i = Integer.MAX_VALUE;
        }
        return o15Var.mo27a(i);
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: x0 */
    public final int mo4329x0(xu4 xu4Var, o15 o15Var, int i) {
        if (!this.f11944x) {
            i = Integer.MAX_VALUE;
        }
        return o15Var.mo26S(i);
    }
}
