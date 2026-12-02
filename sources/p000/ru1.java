package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ru1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f31143m;

    /* JADX INFO: renamed from: n */
    public g79 f31144n;

    /* JADX INFO: renamed from: o */
    public byte f31145o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f31146p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ cs7 f31147q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ y73 f31148r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ru1(cs7 cs7Var, nn1 nn1Var, y73 y73Var, byte b) {
        super(2, nn1Var);
        this.f31143m = b;
        this.f31147q = cs7Var;
        this.f31148r = y73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f31143m;
        dc9 dc9Var = dc9.f5870a;
        h79 h79Var = (h79) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((ru1) mo6u(nn1Var, h79Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f31143m) {
            case 0:
                ru1 ru1Var = new ru1(this.f31147q, nn1Var, this.f31148r, (byte) 0);
                ru1Var.f31146p = obj;
                return ru1Var;
            default:
                ru1 ru1Var2 = new ru1(this.f31147q, nn1Var, this.f31148r, (byte) 1);
                ru1Var2.f31146p = obj;
                return ru1Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0083 A[PHI: r0 r1
  0x0083: PHI (r0v15 g79) = (r0v14 g79), (r0v14 g79), (r0v20 g79) binds: [B:22:0x0071, B:24:0x0081, B:15:0x003d] A[DONT_GENERATE, DONT_INLINE]
  0x0083: PHI (r1v11 h79) = (r1v10 h79), (r1v10 h79), (r1v16 h79) binds: [B:22:0x0071, B:24:0x0081, B:15:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0096 A[PHI: r0 r14
  0x0096: PHI (r0v17 h79) = (r0v16 h79), (r0v22 h79) binds: [B:26:0x0094, B:14:0x0035] A[DONT_GENERATE, DONT_INLINE]
  0x0096: PHI (r14v31 java.lang.Object) = (r14v29 java.lang.Object), (r14v0 java.lang.Object) binds: [B:26:0x0094, B:14:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:57:0x0124 A[PHI: r0 r1
  0x0124: PHI (r0v4 g79) = (r0v3 g79), (r0v3 g79), (r0v9 g79) binds: [B:54:0x0112, B:56:0x0122, B:47:0x00de] A[DONT_GENERATE, DONT_INLINE]
  0x0124: PHI (r1v3 h79) = (r1v2 h79), (r1v2 h79), (r1v8 h79) binds: [B:54:0x0112, B:56:0x0122, B:47:0x00de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x0138 A[PHI: r0 r14
  0x0138: PHI (r0v6 h79) = (r0v5 h79), (r0v11 h79) binds: [B:58:0x0136, B:46:0x00d6] A[DONT_GENERATE, DONT_INLINE]
  0x0138: PHI (r14v12 java.lang.Object) = (r14v10 java.lang.Object), (r14v0 java.lang.Object) binds: [B:58:0x0136, B:46:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x0144  */
    /* JADX WARN: Code duplicated, block: B:65:0x014f  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        g79 g79Var;
        h79 h79Var;
        g79 g79Var2;
        h79 h79Var2;
        Boolean boolMo3215b;
        Object obj2;
        g79 g79Var3;
        h79 h79Var3;
        g79 g79Var4;
        h79 h79Var4;
        Boolean boolMo3215b2;
        Object obj3;
        byte b = this.f31143m;
        g79 g79Var5 = g79.f10686j;
        ap1 ap1Var = ap1.f1423i;
        cs7 cs7Var = this.f31147q;
        y73 y73Var = this.f31148r;
        switch (b) {
            case 0:
                byte b2 = this.f31145o;
                if (b2 == 0) {
                    yy4.m12769w(obj);
                    h79 h79Var5 = (h79) this.f31146p;
                    this.f31146p = h79Var5;
                    this.f31144n = g79Var5;
                    this.f31145o = (byte) 1;
                    Boolean boolMo3215b3 = h79Var5.mo3215b(this);
                    if (boolMo3215b3 != ap1Var) {
                        g79Var = g79Var5;
                        h79Var = h79Var5;
                        obj = boolMo3215b3;
                    }
                    return ap1Var;
                }
                if (b2 == 1) {
                    g79 g79Var6 = this.f31144n;
                    h79 h79Var6 = (h79) this.f31146p;
                    yy4.m12769w(obj);
                    g79Var = g79Var6;
                    h79Var = h79Var6;
                } else {
                    if (b2 == 2) {
                        g79Var2 = this.f31144n;
                        h79Var = (h79) this.f31146p;
                        yy4.m12769w(obj);
                        g79 g79Var7 = g79Var2;
                        h79Var2 = h79Var;
                        qu1 qu1Var = new qu1((byte) 0, null, y73Var);
                        this.f31146p = h79Var2;
                        this.f31144n = null;
                        this.f31145o = (byte) 3;
                        obj = h79Var2.mo3214a(g79Var7, qu1Var, this);
                        if (obj != ap1Var) {
                            this.f31146p = obj;
                            this.f31145o = (byte) 4;
                            boolMo3215b = h79Var2.mo3215b(this);
                            if (boolMo3215b != ap1Var) {
                                Object obj4 = obj;
                                obj = boolMo3215b;
                                obj2 = obj4;
                            }
                        }
                        return ap1Var;
                    }
                    if (b2 == 3) {
                        h79Var2 = (h79) this.f31146p;
                        yy4.m12769w(obj);
                        this.f31146p = obj;
                        this.f31145o = (byte) 4;
                        boolMo3215b = h79Var2.mo3215b(this);
                        if (boolMo3215b != ap1Var) {
                            Object obj5 = obj;
                            obj = boolMo3215b;
                            obj2 = obj5;
                        }
                        return ap1Var;
                    }
                    if (b2 != 4) {
                        if (b2 == 5) {
                            yy4.m12769w(obj);
                            return obj;
                        }
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = this.f31146p;
                    yy4.m12769w(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    cs7Var.m2103d().m8292a();
                }
                return obj2;
                g79Var2 = g79Var;
                if (((Boolean) obj).booleanValue()) {
                    g79 g79Var8 = g79Var2;
                    h79Var2 = h79Var;
                    qu1 qu1Var2 = new qu1((byte) 0, null, y73Var);
                    this.f31146p = h79Var2;
                    this.f31144n = null;
                    this.f31145o = (byte) 3;
                    obj = h79Var2.mo3214a(g79Var8, qu1Var2, this);
                    if (obj != ap1Var) {
                        this.f31146p = obj;
                        this.f31145o = (byte) 4;
                        boolMo3215b = h79Var2.mo3215b(this);
                        if (boolMo3215b != ap1Var) {
                            Object obj6 = obj;
                            obj = boolMo3215b;
                            obj2 = obj6;
                            if (!((Boolean) obj).booleanValue()) {
                                cs7Var.m2103d().m8292a();
                            }
                            return obj2;
                        }
                    }
                } else {
                    p24 p24VarM2103d = cs7Var.m2103d();
                    this.f31146p = h79Var;
                    this.f31144n = g79Var2;
                    this.f31145o = (byte) 2;
                    if (p24VarM2103d.m8293b(this) != ap1Var) {
                        g79 g79Var9 = g79Var2;
                        h79Var2 = h79Var;
                        qu1 qu1Var3 = new qu1((byte) 0, null, y73Var);
                        this.f31146p = h79Var2;
                        this.f31144n = null;
                        this.f31145o = (byte) 3;
                        obj = h79Var2.mo3214a(g79Var9, qu1Var3, this);
                        if (obj != ap1Var) {
                            this.f31146p = obj;
                            this.f31145o = (byte) 4;
                            boolMo3215b = h79Var2.mo3215b(this);
                            if (boolMo3215b != ap1Var) {
                                Object obj7 = obj;
                                obj = boolMo3215b;
                                obj2 = obj7;
                                if (!((Boolean) obj).booleanValue()) {
                                    cs7Var.m2103d().m8292a();
                                }
                                return obj2;
                            }
                        }
                    }
                }
                return ap1Var;
            default:
                byte b3 = this.f31145o;
                if (b3 == 0) {
                    yy4.m12769w(obj);
                    h79 h79Var7 = (h79) this.f31146p;
                    this.f31146p = h79Var7;
                    this.f31144n = g79Var5;
                    this.f31145o = (byte) 1;
                    Boolean boolMo3215b4 = h79Var7.mo3215b(this);
                    if (boolMo3215b4 != ap1Var) {
                        g79Var3 = g79Var5;
                        h79Var3 = h79Var7;
                        obj = boolMo3215b4;
                    }
                    return ap1Var;
                }
                if (b3 == 1) {
                    g79 g79Var10 = this.f31144n;
                    h79 h79Var8 = (h79) this.f31146p;
                    yy4.m12769w(obj);
                    g79Var3 = g79Var10;
                    h79Var3 = h79Var8;
                } else {
                    if (b3 == 2) {
                        g79Var4 = this.f31144n;
                        h79Var3 = (h79) this.f31146p;
                        yy4.m12769w(obj);
                        g79 g79Var11 = g79Var4;
                        h79Var4 = h79Var3;
                        qu1 qu1Var4 = new qu1((byte) 1, null, y73Var);
                        this.f31146p = h79Var4;
                        this.f31144n = null;
                        this.f31145o = (byte) 3;
                        obj = h79Var4.mo3214a(g79Var11, qu1Var4, this);
                        if (obj != ap1Var) {
                            this.f31146p = obj;
                            this.f31145o = (byte) 4;
                            boolMo3215b2 = h79Var4.mo3215b(this);
                            if (boolMo3215b2 != ap1Var) {
                                Object obj8 = obj;
                                obj = boolMo3215b2;
                                obj3 = obj8;
                            }
                        }
                        return ap1Var;
                    }
                    if (b3 == 3) {
                        h79Var4 = (h79) this.f31146p;
                        yy4.m12769w(obj);
                        this.f31146p = obj;
                        this.f31145o = (byte) 4;
                        boolMo3215b2 = h79Var4.mo3215b(this);
                        if (boolMo3215b2 != ap1Var) {
                            Object obj9 = obj;
                            obj = boolMo3215b2;
                            obj3 = obj9;
                        }
                        return ap1Var;
                    }
                    if (b3 != 4) {
                        if (b3 == 5) {
                            yy4.m12769w(obj);
                            return obj;
                        }
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj3 = this.f31146p;
                    yy4.m12769w(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    cs7Var.m2103d().m8292a();
                }
                return obj3;
                g79Var4 = g79Var3;
                if (((Boolean) obj).booleanValue()) {
                    g79 g79Var12 = g79Var4;
                    h79Var4 = h79Var3;
                    qu1 qu1Var5 = new qu1((byte) 1, null, y73Var);
                    this.f31146p = h79Var4;
                    this.f31144n = null;
                    this.f31145o = (byte) 3;
                    obj = h79Var4.mo3214a(g79Var12, qu1Var5, this);
                    if (obj != ap1Var) {
                        this.f31146p = obj;
                        this.f31145o = (byte) 4;
                        boolMo3215b2 = h79Var4.mo3215b(this);
                        if (boolMo3215b2 != ap1Var) {
                            Object obj10 = obj;
                            obj = boolMo3215b2;
                            obj3 = obj10;
                            if (!((Boolean) obj).booleanValue()) {
                                cs7Var.m2103d().m8292a();
                            }
                            return obj3;
                        }
                    }
                } else {
                    p24 p24VarM2103d2 = cs7Var.m2103d();
                    this.f31146p = h79Var3;
                    this.f31144n = g79Var4;
                    this.f31145o = (byte) 2;
                    if (p24VarM2103d2.m8293b(this) != ap1Var) {
                        g79 g79Var13 = g79Var4;
                        h79Var4 = h79Var3;
                        qu1 qu1Var6 = new qu1((byte) 1, null, y73Var);
                        this.f31146p = h79Var4;
                        this.f31144n = null;
                        this.f31145o = (byte) 3;
                        obj = h79Var4.mo3214a(g79Var13, qu1Var6, this);
                        if (obj != ap1Var) {
                            this.f31146p = obj;
                            this.f31145o = (byte) 4;
                            boolMo3215b2 = h79Var4.mo3215b(this);
                            if (boolMo3215b2 != ap1Var) {
                                Object obj11 = obj;
                                obj = boolMo3215b2;
                                obj3 = obj11;
                                if (!((Boolean) obj).booleanValue()) {
                                    cs7Var.m2103d().m8292a();
                                }
                                return obj3;
                            }
                        }
                    }
                }
                return ap1Var;
        }
    }
}
