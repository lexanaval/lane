package p000;

import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: renamed from: w */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0817w extends k32 implements qt6, n74, f38, jj1, ip5, xx3, y93 {

    /* JADX INFO: renamed from: A */
    public boolean f37863A;

    /* JADX INFO: renamed from: B */
    public String f37864B;

    /* JADX INFO: renamed from: C */
    public tr7 f37865C;

    /* JADX INFO: renamed from: D */
    public boolean f37866D;

    /* JADX INFO: renamed from: E */
    public w73 f37867E;

    /* JADX INFO: renamed from: F */
    public final f03 f37868F;

    /* JADX INFO: renamed from: G */
    public nx3 f37869G;

    /* JADX INFO: renamed from: H */
    public z93 f37870H;

    /* JADX INFO: renamed from: I */
    public String f37871I = "idle";

    /* JADX INFO: renamed from: J */
    public j32 f37872J;

    /* JADX INFO: renamed from: K */
    public d37 f37873K;

    /* JADX INFO: renamed from: L */
    public sk3 f37874L;

    /* JADX INFO: renamed from: M */
    public final he5 f37875M;

    /* JADX INFO: renamed from: N */
    public long f37876N;

    /* JADX INFO: renamed from: O */
    public d37 f37877O;

    /* JADX INFO: renamed from: P */
    public ee5 f37878P;

    /* JADX INFO: renamed from: Q */
    public boolean f37879Q;

    /* JADX INFO: renamed from: R */
    public xf8 f37880R;

    /* JADX INFO: renamed from: y */
    public ee5 f37881y;

    /* JADX INFO: renamed from: z */
    public nx3 f37882z;

    public AbstractC0817w(ee5 ee5Var, nx3 nx3Var, boolean z, boolean z2, String str, tr7 tr7Var, w73 w73Var) {
        this.f37881y = ee5Var;
        this.f37882z = nx3Var;
        this.f37863A = z;
        this.f37864B = str;
        this.f37865C = tr7Var;
        this.f37866D = z2;
        this.f37867E = w73Var;
        this.f37868F = new f03(ee5Var, 0, new C0557p(1, this, AbstractC0817w.class, "onFocusChange", "onFocusChange(Z)V", 0, (byte) 0));
        int i = gu4.f11819a;
        this.f37875M = new he5(6);
        this.f37876N = 0L;
        ee5 ee5Var2 = this.f37881y;
        this.f37878P = ee5Var2;
        this.f37879Q = ee5Var2 == null;
    }

    /* JADX INFO: renamed from: A1 */
    public boolean mo4022A1(KeyEvent keyEvent) {
        return false;
    }

    @Override // p000.ip5
    /* JADX INFO: renamed from: B0 */
    public final void mo3222B0() {
        if (this.f37863A) {
            bz4.m1402p(this, new C0446m(this, (byte) 0));
        }
    }

    /* JADX INFO: renamed from: B1 */
    public void mo4023B1(KeyEvent keyEvent) {
        m11219C1();
    }

    /* JADX INFO: renamed from: C1 */
    public final void m11219C1() {
        ye8 ye8Var = (ye8) z14.m12822v(this, oj1.f25539v);
        if (ye8Var != null) {
            ye8Var.mo7586a();
        }
        this.f37867E.mo240b();
    }

    /* JADX INFO: renamed from: D1 */
    public final void m11220D1(ee5 ee5Var, nx3 nx3Var, boolean z, boolean z2, String str, tr7 tr7Var, w73 w73Var) {
        boolean z3;
        boolean z4;
        boolean z5 = true;
        if (z14.m12812k(this.f37878P, ee5Var)) {
            z3 = false;
        } else {
            m11222s1();
            this.f37878P = ee5Var;
            this.f37881y = ee5Var;
            z3 = true;
        }
        if (!z14.m12812k(this.f37882z, nx3Var)) {
            this.f37882z = nx3Var;
            z3 = true;
        }
        if (this.f37863A != z) {
            this.f37863A = z;
            if (z) {
                mo3222B0();
            }
            z3 = true;
        }
        boolean z6 = this.f37866D;
        f03 f03Var = this.f37868F;
        if (z6 != z2) {
            if (z2) {
                m5993n1(f03Var);
            } else {
                m5994o1(f03Var);
                m11222s1();
            }
            tt4.m10367B(this);
            if (!z2) {
                j32 j32Var = this.f37870H;
                if (j32Var != null) {
                    m5994o1(j32Var);
                }
                this.f37870H = null;
                this.f37871I = "idle";
            }
            this.f37866D = z2;
        }
        if (!z14.m12812k(this.f37864B, str)) {
            this.f37864B = str;
            tt4.m10367B(this);
        }
        if (!z14.m12812k(this.f37865C, tr7Var)) {
            this.f37865C = tr7Var;
            tt4.m10367B(this);
        }
        this.f37867E = w73Var;
        boolean z7 = this.f37879Q;
        ee5 ee5Var2 = this.f37878P;
        if (z7 == (ee5Var2 == null)) {
            z5 = z3;
            z4 = z7;
        } else {
            z4 = ee5Var2 == null;
            this.f37879Q = z4;
            if (z4 || this.f37872J != null) {
                z7 = z4;
                z5 = z3;
                z4 = z7;
            }
        }
        if (z5) {
            j32 j32Var2 = this.f37872J;
            if (j32Var2 != null) {
                m5994o1(j32Var2);
            } else if (!z4) {
            }
            this.f37872J = null;
            m11228y1();
        }
        f03Var.m3225r1(this.f37881y);
    }

    /* JADX INFO: renamed from: F */
    public void mo3598F(ft6 ft6Var, gt6 gt6Var, long j) {
        long j2 = ((j >> 33) << 32) | (((j << 32) >> 33) & 4294967295L);
        this.f37876N = (((long) Float.floatToRawIntBits((int) (j2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L);
        m11228y1();
        if (this.f37866D) {
            if (this.f37870H == null) {
                z93 z93Var = new z93(this);
                m5993n1(z93Var);
                this.f37870H = z93Var;
            }
            if (gt6Var == gt6.f11791j) {
                byte b = ft6Var.f9988f;
                if (b == 4) {
                    e65.m2776G(m7465b1(), null, null, new C0780v(this, null, (byte) 0), 3);
                } else if (b == 5) {
                    e65.m2776G(m7465b1(), null, null, new C0780v(this, null, (byte) 1), 3);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0077 A[RETURN] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p000.n74
    /* JADX INFO: renamed from: N */
    public final boolean mo3542N(KeyEvent keyEvent) {
        boolean z;
        m11228y1();
        long jM2466H = ds7.m2466H(keyEvent);
        boolean z2 = this.f37866D;
        he5 he5Var = this.f37875M;
        if (z2 && ds7.m2468J(keyEvent) == 2 && ds7.m2469K(keyEvent)) {
            if (he5Var.m4485b(jM2466H)) {
                z = false;
            } else {
                d37 d37Var = new d37(this.f37876N);
                he5Var.m4490g(jM2466H, d37Var);
                if (this.f37881y != null) {
                    e65.m2776G(m7465b1(), null, null, new C0743u(this, d37Var, null, (byte) 2), 3);
                }
                z = true;
            }
            if (mo4022A1(keyEvent) || z) {
                return true;
            }
            return false;
        }
        if (this.f37866D && ds7.m2468J(keyEvent) == 1 && ds7.m2469K(keyEvent)) {
            d37 d37Var2 = (d37) he5Var.m4489f(jM2466H);
            if (d37Var2 != null) {
                if (this.f37881y != null) {
                    e65.m2776G(m7465b1(), null, null, new C0743u(this, d37Var2, null, (byte) 3), 3);
                }
                mo4023B1(keyEvent);
            }
            if (d37Var2 != null) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.f38
    /* JADX INFO: renamed from: T0 */
    public final void mo519T0(o38 o38Var) {
        tr7 tr7Var = this.f37865C;
        if (tr7Var != null) {
            m38.m7097o(o38Var, tr7Var.f34579a);
        }
        String str = this.f37864B;
        C0446m c0446m = new C0446m(this, (byte) 1);
        z64[] z64VarArr = m38.f20786a;
        o38Var.mo1515a(b38.f2016b, new C0191f2(str, c0446m));
        if (this.f37866D) {
            this.f37868F.mo519T0(o38Var);
        } else {
            o38Var.mo1515a(l38.f19080j, dc9.f5870a);
        }
        mo4028q1(o38Var);
    }

    @Override // p000.f38
    /* JADX INFO: renamed from: U0 */
    public final boolean mo3301U0() {
        return true;
    }

    @Override // p000.y93
    /* JADX INFO: renamed from: a0 */
    public final String mo10149a0() {
        return this.f37871I;
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: c1 */
    public final boolean mo558c1() {
        return false;
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        mo3222B0();
        if (!this.f37879Q) {
            m11228y1();
        }
        if (this.f37866D) {
            m5993n1(this.f37868F);
        }
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        m11222s1();
        if (this.f37878P == null) {
            this.f37881y = null;
        }
        j32 j32Var = this.f37872J;
        if (j32Var != null) {
            m5994o1(j32Var);
        }
        this.f37872J = null;
        z93 z93Var = this.f37870H;
        if (z93Var != null) {
            m5994o1(z93Var);
        }
        this.f37870H = null;
    }

    @Override // p000.n74
    /* JADX INFO: renamed from: n */
    public final boolean mo3543n(KeyEvent keyEvent) {
        return false;
    }

    /* JADX INFO: renamed from: r1 */
    public final boolean m11221r1() {
        ck7 ck7Var = new ck7();
        vz4.m11177P(this, z93.f43037x, new C0534od(new C0020aj(ck7Var, (byte) 1), (byte) 8));
        if (ck7Var.f4584i == null) {
            int i = ha1.f12440b;
            ViewParent parent = l14.m6449D(this).getParent();
            while (parent != null && (parent instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) parent;
                if (!viewGroup.shouldDelayChildPressedState()) {
                    parent = viewGroup.getParent();
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0073 A[LOOP:0: B:16:0x0037->B:26:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0076 A[EDGE_INSN: B:30:0x0076->B:27:0x0076 BREAK  A[LOOP:0: B:16:0x0037->B:26:0x0073], SYNTHETIC] */
    /* JADX INFO: renamed from: s1 */
    public final void m11222s1() {
        ee5 ee5Var = this.f37881y;
        he5 he5Var = this.f37875M;
        if (ee5Var != null) {
            d37 d37Var = this.f37873K;
            if (d37Var != null) {
                ee5Var.m2886b(new c37(d37Var));
            }
            d37 d37Var2 = this.f37877O;
            if (d37Var2 != null) {
                ee5Var.m2886b(new c37(d37Var2));
            }
            sk3 sk3Var = this.f37874L;
            if (sk3Var != null) {
                ee5Var.m2886b(new tk3(sk3Var));
            }
            Object[] objArr = he5Var.f12619c;
            long[] jArr = he5Var.f12617a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                ee5Var.m2886b(new c37((d37) objArr[(i << 3) + i3]));
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
        this.f37873K = null;
        this.f37877O = null;
        this.f37874L = null;
        he5Var.m4484a();
    }

    /* JADX INFO: renamed from: t1 */
    public final long m11223t1(long j) {
        long jMo850P0 = C0823w5.m11355R(this).f33821G.mo850P0(((zj9) z14.m12822v(this, oj1.f25537t)).mo7995d());
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jMo850P0 >> 32)) - ((int) (j >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jMo850P0 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f)) & 4294967295L);
    }

    /* JADX INFO: renamed from: u1 */
    public final void m11224u1(boolean z) {
        ee5 ee5Var = this.f37881y;
        if (ee5Var != null) {
            xf8 xf8Var = this.f37880R;
            if (xf8Var == null || !xf8Var.mo892g()) {
                d37 d37Var = z ? this.f37877O : this.f37873K;
                if (d37Var != null) {
                    c37 c37Var = new c37(d37Var);
                    p34 p34Var = (p34) ((q41) m7465b1()).f28327j.mo89O(ko3.f18367w);
                    e65.m2776G(m7465b1(), null, null, new C0594q(ee5Var, c37Var, p34Var != null ? p34Var.mo878S(new C0483n(ee5Var, c37Var, (byte) 0)) : null, null, (byte) 0), 3);
                }
            } else {
                xf8 xf8Var2 = this.f37880R;
                if (xf8Var2 != null) {
                    xf8Var2.mo895i(null);
                }
            }
            if (z) {
                this.f37877O = null;
            } else {
                this.f37873K = null;
            }
        }
    }

    /* JADX INFO: renamed from: v1 */
    public final void m11225v1(long j, boolean z) {
        ee5 ee5Var = this.f37881y;
        if (ee5Var != null) {
            xf8 xf8Var = this.f37880R;
            if (xf8Var == null || !xf8Var.mo892g()) {
                d37 d37Var = z ? this.f37877O : this.f37873K;
                if (d37Var != null) {
                    e65.m2776G(m7465b1(), null, null, new C0669s(d37Var, ee5Var, null), 3);
                }
            } else {
                xf8Var.mo895i(null);
                e65.m2776G(m7465b1(), null, null, new C0631r(xf8Var, j, ee5Var, (nn1) null, (byte) 0), 3);
            }
            if (z) {
                this.f37877O = null;
            } else {
                this.f37873K = null;
            }
        }
    }

    /* JADX INFO: renamed from: w1 */
    public final void m11226w1(px3 px3Var) {
        ee5 ee5Var = this.f37881y;
        if (ee5Var != null) {
            d37 d37Var = new d37(px3Var.f28054c);
            if (m11221r1()) {
                this.f37880R = e65.m2776G(m7465b1(), null, null, new C0706t(ee5Var, d37Var, this, null, (byte) 0), 3);
            } else {
                this.f37877O = d37Var;
                e65.m2776G(m7465b1(), null, null, new C0669s(ee5Var, d37Var, null, (byte) 1), 3);
            }
        }
    }

    /* JADX INFO: renamed from: x1 */
    public final void m11227x1(nt6 nt6Var) {
        ee5 ee5Var = this.f37881y;
        if (ee5Var != null) {
            d37 d37Var = new d37(nt6Var.f24345c);
            if (m11221r1()) {
                this.f37880R = e65.m2776G(m7465b1(), null, null, new C0706t(ee5Var, d37Var, this, null, (byte) 1), 3);
            } else {
                this.f37873K = d37Var;
                e65.m2776G(m7465b1(), null, null, new C0669s(ee5Var, d37Var, null, (byte) 2), 3);
            }
        }
    }

    /* JADX INFO: renamed from: y1 */
    public final void m11228y1() {
        if (this.f37872J == null) {
            nx3 nx3Var = this.f37863A ? this.f37869G : this.f37882z;
            if (nx3Var != null) {
                ee5 ee5Var = this.f37881y;
                if (ee5Var == null) {
                    ee5Var = new ee5();
                    this.f37881y = ee5Var;
                }
                this.f37868F.m3225r1(ee5Var);
                ee5 ee5Var2 = this.f37881y;
                ee5Var2.getClass();
                j32 j32VarMo3919a = nx3Var.mo3919a(ee5Var2);
                m5993n1(j32VarMo3919a);
                this.f37872J = j32VarMo3919a;
            }
        }
    }

    /* JADX INFO: renamed from: z1 */
    public void mo4029z1() {
    }

    /* JADX INFO: renamed from: q1 */
    public void mo4028q1(o38 o38Var) {
    }
}
