package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vi8 extends hz0 implements h54 {

    /* JADX INFO: renamed from: F */
    public final xa1 f37139F;

    /* JADX INFO: renamed from: G */
    public final e44 f37140G;

    /* JADX INFO: renamed from: H */
    public final nq9 f37141H;

    /* JADX INFO: renamed from: I */
    public final h54[] f37142I;

    /* JADX INFO: renamed from: J */
    public final de7 f37143J;

    /* JADX INFO: renamed from: K */
    public final m44 f37144K;

    /* JADX INFO: renamed from: L */
    public boolean f37145L;

    /* JADX INFO: renamed from: M */
    public String f37146M;

    /* JADX INFO: renamed from: N */
    public String f37147N;

    public vi8(xa1 xa1Var, e44 e44Var, nq9 nq9Var, h54[] h54VarArr) {
        this.f37139F = xa1Var;
        this.f37140G = e44Var;
        this.f37141H = nq9Var;
        this.f37142I = h54VarArr;
        this.f37143J = e44Var.f7102b;
        this.f37144K = e44Var.f7101a;
        int iOrdinal = nq9Var.ordinal();
        if (h54VarArr != null) {
            h54 h54Var = h54VarArr[iOrdinal];
            if (h54Var == null && h54Var == this) {
                return;
            }
            h54VarArr[iOrdinal] = this;
        }
    }

    @Override // p000.hz0, p000.eo2
    /* JADX INFO: renamed from: A */
    public final void mo133A(int i) {
        if (this.f37145L) {
            mo138F(String.valueOf(i));
        } else {
            this.f37139F.mo11529i(i);
        }
    }

    @Override // p000.hz0, p000.zi1
    /* JADX INFO: renamed from: B */
    public final void mo134B(g48 g48Var, int i, a74 a74Var, Object obj) {
        g48Var.getClass();
        a74Var.getClass();
        if (obj != null || this.f37144K.f20836e) {
            super.mo134B(g48Var, i, a74Var, obj);
        }
    }

    @Override // p000.hz0, p000.eo2
    /* JADX INFO: renamed from: C */
    public final void mo135C(long j) {
        if (this.f37145L) {
            mo138F(String.valueOf(j));
        } else {
            this.f37139F.mo11530j(j);
        }
    }

    @Override // p000.h54
    /* JADX INFO: renamed from: D */
    public final void mo136D(b54 b54Var) {
        if (this.f37146M == null || (b54Var instanceof u54)) {
            mo152g(f54.f8843a, b54Var);
        } else {
            rq4.m9406x(b54Var, this.f37147N);
            throw null;
        }
    }

    @Override // p000.hz0, p000.eo2
    /* JADX INFO: renamed from: F */
    public final void mo138F(String str) {
        str.getClass();
        this.f37139F.mo11033l(str);
    }

    @Override // p000.hz0, p000.zi1
    /* JADX INFO: renamed from: a */
    public final void mo146a(g48 g48Var) {
        g48Var.getClass();
        xa1 xa1Var = this.f37139F;
        xa1Var.f40003j = false;
        xa1Var.m11998h(this.f37141H.f24249j);
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: b */
    public final de7 mo147b() {
        return this.f37143J;
    }

    @Override // p000.hz0, p000.eo2
    /* JADX INFO: renamed from: c */
    public final zi1 mo148c(g48 g48Var) {
        h54 h54Var;
        g48Var.getClass();
        e44 e44Var = this.f37140G;
        nq9 nq9VarM12520R = y95.m12520R(e44Var, g48Var);
        char c = nq9VarM12520R.f24248i;
        xa1 xa1Var = this.f37139F;
        xa1Var.m11998h(c);
        xa1Var.f40003j = true;
        String str = this.f37146M;
        if (str != null) {
            String strMo3220a = this.f37147N;
            if (strMo3220a == null) {
                strMo3220a = g48Var.mo3220a();
            }
            xa1Var.m11997e();
            xa1Var.mo11033l(str);
            xa1Var.m11998h(':');
            mo138F(strMo3220a);
            this.f37146M = null;
            this.f37147N = null;
        }
        if (this.f37141H == nq9VarM12520R) {
            return this;
        }
        h54[] h54VarArr = this.f37142I;
        return (h54VarArr == null || (h54Var = h54VarArr[nq9VarM12520R.ordinal()]) == null) ? new vi8(xa1Var, e44Var, nq9VarM12520R, h54VarArr) : h54Var;
    }

    @Override // p000.h54
    /* JADX INFO: renamed from: d */
    public final e44 mo149d() {
        return this.f37140G;
    }

    @Override // p000.hz0, p000.eo2
    /* JADX INFO: renamed from: e */
    public final void mo150e() {
        ((tf1) this.f37139F.f40004k).m10295z("null");
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: f */
    public final boolean mo151f(g48 g48Var) {
        g48Var.getClass();
        return this.f37144K.f20832a;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    @Override // p000.eo2
    /* JADX INFO: renamed from: g */
    public final void mo152g(a74 a74Var, Object obj) {
        String strM9390h;
        a74 a74VarM2075k;
        a74Var.getClass();
        e44 e44Var = this.f37140G;
        boolean z = a74Var instanceof AbstractC0411l1;
        o91 o91Var = e44Var.f7101a.f20841j;
        if (!z) {
            int iOrdinal = o91Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    yy4 yy4VarMo536e = a74Var.mo24e().mo536e();
                    strM9390h = (z14.m12812k(yy4VarMo536e, wl8.f38939d) || z14.m12812k(yy4VarMo536e, wl8.f38942g)) ? rq4.m9390h(e44Var, a74Var.mo24e()) : null;
                } else if (iOrdinal != 2) {
                    fr2.m3615n();
                    return;
                }
            }
        } else if (o91Var != o91.f25014i) {
        }
        if (z) {
            AbstractC0411l1 abstractC0411l1 = (AbstractC0411l1) a74Var;
            if (obj == null) {
                b85.m950t(abstractC0411l1.mo24e(), " should always be non-null. Please report issue to the kotlinx.serialization tracker.", "Value for serializer ");
                return;
            }
            a74VarM2075k = cr4.m2075k(abstractC0411l1, this, obj);
        } else {
            a74VarM2075k = a74Var;
        }
        if (strM9390h != null) {
            rq4.m9388f(e44Var, a74Var, a74VarM2075k, strM9390h);
            rq4.m9389g(a74VarM2075k.mo24e().mo536e());
            String strMo3220a = a74VarM2075k.mo24e().mo3220a();
            this.f37146M = strM9390h;
            this.f37147N = strMo3220a;
        }
        a74VarM2075k.mo23d(this, obj);
    }

    @Override // p000.hz0, p000.eo2
    /* JADX INFO: renamed from: h */
    public final void mo153h(double d) {
        if (this.f37145L) {
            mo138F(String.valueOf(d));
        } else {
            ((tf1) this.f37139F.f40004k).m10295z(String.valueOf(d));
        }
        if (!this.f37144K.f20839h && Math.abs(d) > Double.MAX_VALUE) {
            throw z14.m12808f(Double.valueOf(d), null);
        }
    }

    @Override // p000.hz0, p000.eo2
    /* JADX INFO: renamed from: i */
    public final void mo154i(short s) {
        if (this.f37145L) {
            mo138F(String.valueOf((int) s));
        } else {
            this.f37139F.mo11531k(s);
        }
    }

    @Override // p000.hz0, p000.eo2
    /* JADX INFO: renamed from: k */
    public final void mo156k(byte b) {
        if (this.f37145L) {
            mo138F(String.valueOf((int) b));
        } else {
            this.f37139F.mo11528f(b);
        }
    }

    @Override // p000.hz0, p000.eo2
    /* JADX INFO: renamed from: l */
    public final void mo157l(boolean z) {
        if (this.f37145L) {
            mo138F(String.valueOf(z));
        } else {
            ((tf1) this.f37139F.f40004k).m10295z(String.valueOf(z));
        }
    }

    @Override // p000.hz0
    /* JADX INFO: renamed from: l0 */
    public final void mo4793l0(g48 g48Var, int i) {
        g48Var.getClass();
        int iOrdinal = this.f37141H.ordinal();
        xa1 xa1Var = this.f37139F;
        boolean z = true;
        if (iOrdinal == 1) {
            if (!xa1Var.f40003j) {
                xa1Var.m11998h(',');
            }
            xa1Var.m11997e();
            return;
        }
        if (iOrdinal == 2) {
            if (xa1Var.f40003j) {
                this.f37145L = true;
                xa1Var.m11997e();
                return;
            }
            if (i % 2 == 0) {
                xa1Var.m11998h(',');
                xa1Var.m11997e();
            } else {
                xa1Var.m11998h(':');
                xa1Var.m11999m();
                z = false;
            }
            this.f37145L = z;
            return;
        }
        if (iOrdinal != 3) {
            if (!xa1Var.f40003j) {
                xa1Var.m11998h(',');
            }
            xa1Var.m11997e();
            ld0.m6739G(this.f37140G, g48Var);
            mo138F(g48Var.mo3928g(i));
            xa1Var.m11998h(':');
            xa1Var.m11999m();
            return;
        }
        if (i == 0) {
            this.f37145L = true;
        }
        if (i == 1) {
            xa1Var.m11998h(',');
            xa1Var.m11999m();
            this.f37145L = false;
        }
    }

    @Override // p000.hz0, p000.eo2
    /* JADX INFO: renamed from: m */
    public final eo2 mo158m(g48 g48Var) {
        xa1 vi1Var = this.f37139F;
        tf1 tf1Var = (tf1) vi1Var.f40004k;
        g48Var.getClass();
        boolean zM11533a = wi8.m11533a(g48Var);
        nq9 nq9Var = this.f37141H;
        e44 e44Var = this.f37140G;
        if (zM11533a) {
            if (!(vi1Var instanceof wi1)) {
                vi1Var = new wi1(tf1Var, this.f37145L);
            }
            return new vi8(vi1Var, e44Var, nq9Var, null);
        }
        if (g48Var.mo3929h() && g48Var.equals(c54.f3730a)) {
            if (!(vi1Var instanceof vi1)) {
                vi1Var = new vi1(tf1Var, this.f37145L);
            }
            return new vi8(vi1Var, e44Var, nq9Var, null);
        }
        if (this.f37146M != null) {
            this.f37147N = g48Var.mo3220a();
        }
        return this;
    }

    @Override // p000.hz0, p000.eo2
    /* JADX INFO: renamed from: q */
    public final void mo162q(float f) {
        if (this.f37145L) {
            mo138F(String.valueOf(f));
        } else {
            ((tf1) this.f37139F.f40004k).m10295z(String.valueOf(f));
        }
        if (!this.f37144K.f20839h && Math.abs(f) > Float.MAX_VALUE) {
            throw z14.m12808f(Float.valueOf(f), null);
        }
    }

    @Override // p000.hz0, p000.eo2
    /* JADX INFO: renamed from: t */
    public final void mo165t(char c) {
        mo138F(String.valueOf(c));
    }

    @Override // p000.hz0, p000.eo2
    /* JADX INFO: renamed from: u */
    public final void mo166u(g48 g48Var, int i) {
        g48Var.getClass();
        mo138F(g48Var.mo3928g(i));
    }
}
