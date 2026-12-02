package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l72 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f19252m;

    /* JADX INFO: renamed from: n */
    public xf5 f19253n;

    /* JADX INFO: renamed from: o */
    public c82 f19254o;

    /* JADX INFO: renamed from: p */
    public byte f19255p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ c82 f19256q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l72(c82 c82Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f19252m = b;
        this.f19256q = c82Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f19252m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((l72) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f19252m;
        c82 c82Var = this.f19256q;
        switch (b) {
            case 0:
                return new l72(c82Var, nn1Var, (byte) 0);
            case 1:
                return new l72(c82Var, nn1Var, (byte) 1);
            default:
                return new l72(c82Var, nn1Var, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x010e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0178  */
    /* JADX WARN: Code duplicated, block: B:93:0x0187  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        xf5 xf5Var;
        c82 c82Var;
        Throwable th;
        xf5 xf5Var2;
        Object objM1611k;
        xf5 xf5Var3;
        c82 c82Var2;
        xf5 xf5Var4;
        u62 u62Var;
        xf5 xf5Var5;
        c82 c82Var3;
        xf5 xf5Var6;
        C0905yd c0905yd;
        byte b = this.f19252m;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        c82 c82Var4 = this.f19256q;
        switch (b) {
            case 0:
                byte b2 = this.f19255p;
                if (b2 == 0) {
                    yy4.m12769w(obj);
                    this.f19255p = (byte) 1;
                    if (c82Var4.m1608g(this) != ap1Var) {
                    }
                    return ap1Var;
                }
                if (b2 != 1) {
                    if (b2 == 2) {
                        c82Var4 = this.f19254o;
                        xf5 xf5Var7 = this.f19253n;
                        yy4.m12769w(obj);
                        xf5Var = xf5Var7;
                        try {
                            this.f19253n = xf5Var;
                            this.f19254o = c82Var4;
                            this.f19255p = (byte) 3;
                            if (c82Var4.m1621u(this) != ap1Var) {
                                c82Var = c82Var4;
                                this.f19253n = xf5Var;
                                this.f19254o = null;
                                this.f19255p = (byte) 4;
                                objM1611k = c82Var.m1611k(this);
                                if (objM1611k != ap1Var) {
                                    xf5 xf5Var8 = xf5Var;
                                    obj = objM1611k;
                                    xf5Var2 = xf5Var8;
                                    ((Boolean) obj).getClass();
                                    xf5Var2.mo11013g(null);
                                    return dc9Var;
                                }
                            }
                            return ap1Var;
                        } catch (Throwable th2) {
                            xf5 xf5Var9 = xf5Var;
                            th = th2;
                            xf5Var2 = xf5Var9;
                            xf5Var2.mo11013g(null);
                            throw th;
                        }
                    }
                    if (b2 != 3) {
                        if (b2 != 4) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        xf5Var2 = this.f19253n;
                        try {
                            yy4.m12769w(obj);
                            ((Boolean) obj).getClass();
                            xf5Var2.mo11013g(null);
                            return dc9Var;
                        } catch (Throwable th3) {
                            th = th3;
                            xf5Var2.mo11013g(null);
                            throw th;
                        }
                    }
                    c82Var = this.f19254o;
                    xf5 xf5Var10 = this.f19253n;
                    try {
                        yy4.m12769w(obj);
                        xf5Var = xf5Var10;
                        this.f19253n = xf5Var;
                        this.f19254o = null;
                        this.f19255p = (byte) 4;
                        objM1611k = c82Var.m1611k(this);
                        if (objM1611k != ap1Var) {
                            xf5 xf5Var11 = xf5Var;
                            obj = objM1611k;
                            xf5Var2 = xf5Var11;
                            ((Boolean) obj).getClass();
                            xf5Var2.mo11013g(null);
                            return dc9Var;
                        }
                        return ap1Var;
                    } catch (Throwable th4) {
                        th = th4;
                        xf5Var2 = xf5Var10;
                        xf5Var2.mo11013g(null);
                        throw th;
                    }
                }
                yy4.m12769w(obj);
                xf5Var = c82Var4.f3854j;
                this.f19253n = xf5Var;
                this.f19254o = c82Var4;
                this.f19255p = (byte) 2;
                if (xf5Var.mo11012f(this) != ap1Var) {
                    this.f19253n = xf5Var;
                    this.f19254o = c82Var4;
                    this.f19255p = (byte) 3;
                    if (c82Var4.m1621u(this) != ap1Var) {
                        c82Var = c82Var4;
                        this.f19253n = xf5Var;
                        this.f19254o = null;
                        this.f19255p = (byte) 4;
                        objM1611k = c82Var.m1611k(this);
                        if (objM1611k != ap1Var) {
                            xf5 xf5Var12 = xf5Var;
                            obj = objM1611k;
                            xf5Var2 = xf5Var12;
                            ((Boolean) obj).getClass();
                            xf5Var2.mo11013g(null);
                            return dc9Var;
                        }
                    }
                }
                return ap1Var;
            case 1:
                byte b3 = this.f19255p;
                try {
                    if (b3 == 0) {
                        yy4.m12769w(obj);
                        xf5Var3 = c82Var4.f3854j;
                        this.f19253n = xf5Var3;
                        this.f19254o = c82Var4;
                        this.f19255p = (byte) 1;
                        if (xf5Var3.mo11012f(this) != ap1Var) {
                            c82Var2 = c82Var4;
                        }
                        return ap1Var;
                    }
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            yy4.m12769w(obj);
                            return dc9Var;
                        }
                        xf5Var4 = this.f19253n;
                        try {
                            yy4.m12769w(obj);
                            u62Var = (u62) obj;
                            xf5Var4.mo11013g(null);
                            if (u62Var != null) {
                                return dc9Var;
                            }
                            this.f19253n = null;
                            this.f19255p = (byte) 3;
                            if (c82Var4.m1615o(u62Var, this) != ap1Var) {
                                return dc9Var;
                            }
                            return ap1Var;
                        } catch (Throwable th5) {
                            th = th5;
                            xf5Var4.mo11013g(null);
                            throw th;
                        }
                    }
                    c82Var2 = this.f19254o;
                    xf5 xf5Var13 = this.f19253n;
                    yy4.m12769w(obj);
                    xf5Var3 = xf5Var13;
                    this.f19253n = xf5Var3;
                    this.f19254o = null;
                    this.f19255p = (byte) 2;
                    Object objM1621u = c82Var2.m1621u(this);
                    if (objM1621u != ap1Var) {
                        xf5Var4 = xf5Var3;
                        obj = objM1621u;
                        u62Var = (u62) obj;
                        xf5Var4.mo11013g(null);
                        if (u62Var != null) {
                            return dc9Var;
                        }
                        this.f19253n = null;
                        this.f19255p = (byte) 3;
                        if (c82Var4.m1615o(u62Var, this) != ap1Var) {
                            return dc9Var;
                        }
                    }
                    return ap1Var;
                } catch (Throwable th6) {
                    th = th6;
                    xf5Var4 = xf5Var3;
                    xf5Var4.mo11013g(null);
                    throw th;
                }
            default:
                byte b4 = this.f19255p;
                try {
                    if (b4 == 0) {
                        yy4.m12769w(obj);
                        xf5Var5 = c82Var4.f3854j;
                        this.f19253n = xf5Var5;
                        this.f19254o = c82Var4;
                        this.f19255p = (byte) 1;
                        if (xf5Var5.mo11012f(this) != ap1Var) {
                            c82Var3 = c82Var4;
                        }
                        return ap1Var;
                    }
                    if (b4 != 1) {
                        if (b4 != 2) {
                            if (b4 == 3) {
                                yy4.m12769w(obj);
                                return dc9Var;
                            }
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        xf5Var6 = this.f19253n;
                        try {
                            yy4.m12769w(obj);
                            xf5Var6.mo11013g(null);
                            c0905yd = new C0905yd(c82Var4, null, (byte) 15);
                            this.f19253n = null;
                            this.f19255p = (byte) 3;
                            if (iz1.m5370t(c0905yd, this) != ap1Var) {
                                return dc9Var;
                            }
                            return ap1Var;
                        } catch (Throwable th7) {
                            th = th7;
                            xf5Var6.mo11013g(null);
                            throw th;
                        }
                    }
                    c82Var3 = this.f19254o;
                    xf5 xf5Var14 = this.f19253n;
                    yy4.m12769w(obj);
                    xf5Var5 = xf5Var14;
                    if (((Boolean) c82Var3.f3865u.getValue()).booleanValue()) {
                        c82Var3.f3868x = wn2.f38991i;
                        c82Var3.f3869y = 0L;
                        c82Var3.f3870z = 0L;
                        c82Var3.f3835A = null;
                        c82Var3.f3867w = false;
                        c82Var3.f3859o = ((Number) c82Var3.f3861q.getValue()).longValue();
                        c82Var3.f3836B = new l62();
                        c82Var3.f3837C.clear();
                        c82Var3.f3839E = 0L;
                        c82Var3.f3840F = 0;
                        c82Var3.f3841G = 0L;
                        c82Var3.f3842H = 0;
                        c82Var3.f3865u.m7181m(null, Boolean.FALSE);
                    }
                    this.f19253n = xf5Var5;
                    this.f19254o = null;
                    this.f19255p = (byte) 2;
                    Object objM1621u2 = c82Var3.m1621u(this);
                    if (objM1621u2 != ap1Var) {
                        xf5Var6 = xf5Var5;
                        obj = objM1621u2;
                        xf5Var6.mo11013g(null);
                        c0905yd = new C0905yd(c82Var4, null, (byte) 15);
                        this.f19253n = null;
                        this.f19255p = (byte) 3;
                        if (iz1.m5370t(c0905yd, this) != ap1Var) {
                            return dc9Var;
                        }
                    }
                    return ap1Var;
                } catch (Throwable th8) {
                    th = th8;
                    xf5Var6 = xf5Var5;
                    xf5Var6.mo11013g(null);
                    throw th;
                }
        }
    }
}
