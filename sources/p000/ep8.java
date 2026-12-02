package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ep8 implements e42, nn1 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ fp8 f8172i;

    /* JADX INFO: renamed from: j */
    public final t61 f8173j;

    /* JADX INFO: renamed from: k */
    public t61 f8174k;

    /* JADX INFO: renamed from: l */
    public gt6 f8175l = gt6.f11791j;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ fp8 f8176m;

    public ep8(fp8 fp8Var, t61 t61Var) {
        this.f8176m = fp8Var;
        this.f8172i = fp8Var;
        this.f8173j = t61Var;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: G */
    public final float mo848G(long j) {
        return this.f8172i.mo848G(j);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: H0 */
    public final int mo849H0(float f) {
        return this.f8172i.mo849H0(f);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: P0 */
    public final long mo850P0(long j) {
        return this.f8172i.mo850P0(j);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: S0 */
    public final float mo851S0(long j) {
        return this.f8172i.mo851S0(j);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: U */
    public final long mo852U(float f) {
        return this.f8172i.mo852U(f);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b */
    public final float mo184b() {
        return this.f8172i.mo184b();
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b0 */
    public final float mo854b0(int i) {
        return this.f8172i.mo854b0(i);
    }

    /* JADX INFO: renamed from: c */
    public final Object m3135c(gt6 gt6Var, nn1 nn1Var) {
        t61 t61Var = new t61(1, iz1.m5335C(nn1Var));
        t61Var.m10088v();
        this.f8175l = gt6Var;
        this.f8174k = t61Var;
        return t61Var.m10086t();
    }

    /* JADX INFO: renamed from: d */
    public final long m3136d() {
        fp8 fp8Var = this.f8176m;
        long jMo850P0 = fp8Var.mo850P0(C0823w5.m11355R(fp8Var).f33823I.mo7995d());
        long j = fp8Var.f9783G;
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jMo850P0 >> 32)) - ((int) (j >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jMo850P0 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f)) & 4294967295L);
    }

    /* JADX INFO: renamed from: e */
    public final zj9 m3137e() {
        return C0823w5.m11355R(this.f8176m).f33823I;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: e0 */
    public final float mo858e0(float f) {
        return f / this.f8172i.mo184b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m3138f(long j, m83 m83Var, ev0 ev0Var) {
        cp8 cp8Var;
        Throwable th;
        xf8 xf8Var;
        t61 t61Var;
        if (ev0Var instanceof cp8) {
            cp8Var = (cp8) ev0Var;
            int i = cp8Var.f4921o;
            if ((i & Integer.MIN_VALUE) != 0) {
                cp8Var.f4921o = i - Integer.MIN_VALUE;
            } else {
                cp8Var = new cp8(this, ev0Var);
            }
        } else {
            cp8Var = new cp8(this, ev0Var);
        }
        Object objMo5o = cp8Var.f4919m;
        int i2 = cp8Var.f4921o;
        if (i2 != 0) {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf8Var = cp8Var.f4918l;
            try {
                yy4.m12769w(objMo5o);
                xf8Var.mo895i(r61.f30047j);
                return objMo5o;
            } catch (Throwable th2) {
                th = th2;
                xf8Var.mo895i(r61.f30047j);
                throw th;
            }
        }
        yy4.m12769w(objMo5o);
        if (j <= 0 && (t61Var = this.f8174k) != null) {
            t61Var.mo913k(new oq7(new ht6(j)));
        }
        xf8 xf8VarM2776G = e65.m2776G(this.f8176m.m7465b1(), null, null, new rz4(j, this, (nn1) null), 3);
        try {
            cp8Var.f4918l = xf8VarM2776G;
            cp8Var.f4921o = 1;
            objMo5o = m83Var.mo5o(this, cp8Var);
            Object obj = ap1.f1423i;
            if (objMo5o == obj) {
                return obj;
            }
            xf8Var = xf8VarM2776G;
            xf8Var.mo895i(r61.f30047j);
            return objMo5o;
        } catch (Throwable th3) {
            th = th3;
            xf8Var = xf8VarM2776G;
            xf8Var.mo895i(r61.f30047j);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m3139g(long j, m83 m83Var, pn1 pn1Var) {
        dp8 dp8Var;
        if (pn1Var instanceof dp8) {
            dp8Var = (dp8) pn1Var;
            int i = dp8Var.f6498n;
            if ((i & Integer.MIN_VALUE) != 0) {
                dp8Var.f6498n = i - Integer.MIN_VALUE;
            } else {
                dp8Var = new dp8(this, pn1Var);
            }
        } else {
            dp8Var = new dp8(this, pn1Var);
        }
        Object obj = dp8Var.f6496l;
        int i2 = dp8Var.f6498n;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            dp8Var.f6498n = 1;
            Object objM3138f = m3138f(j, m83Var, dp8Var);
            Object obj2 = ap1.f1423i;
            return objM3138f == obj2 ? obj2 : objM3138f;
        } catch (ht6 unused) {
            return null;
        }
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: k */
    public final void mo913k(Object obj) {
        fp8 fp8Var = this.f8176m;
        synchronized (fp8Var.f9780D) {
            fp8Var.f9779C.m6256j(this);
        }
        this.f8173j.mo913k(obj);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: k0 */
    public final float mo188k0() {
        return this.f8172i.mo188k0();
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: q */
    public final qo1 mo914q() {
        return tn2.f34412i;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: r0 */
    public final float mo859r0(float f) {
        return this.f8172i.mo184b() * f;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: v */
    public final long mo860v(float f) {
        return this.f8172i.mo860v(f);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: w */
    public final long mo861w(long j) {
        return this.f8172i.mo861w(j);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: z0 */
    public final int mo862z0(long j) {
        return this.f8172i.mo862z0(j);
    }
}
