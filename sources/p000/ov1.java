package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ov1 implements ex2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f26329i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f26330j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f26331k;

    public ov1(C0045b4 c0045b4, ex2 ex2Var) {
        this.f26329i = (byte) 2;
        this.f26331k = c0045b4;
        this.f26330j = ex2Var;
    }

    /* JADX WARN: Code duplicated, block: B:132:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Code duplicated, block: B:43:0x009d  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:93:0x015a  */
    @Override // p000.ex2
    /* JADX INFO: renamed from: a */
    public final Object mo418a(fx2 fx2Var, nn1 nn1Var) throws Throwable {
        mv1 mv1Var;
        ox2 ox2Var;
        su7 su7Var;
        su7 su7Var2;
        Throwable th;
        px2 px2Var;
        su7 su7Var3;
        Throwable th2;
        fx2 fx2Var2;
        qx2 qx2Var;
        zx2 zx2Var;
        s10 s10Var;
        C0225g e;
        byte b = this.f26329i;
        dc9 dc9Var = dc9.f5870a;
        Object obj = ap1.f1423i;
        Object obj2 = this.f26331k;
        Object obj3 = this.f26330j;
        switch (b) {
            case 0:
                if (nn1Var instanceof mv1) {
                    mv1Var = (mv1) nn1Var;
                    int i = mv1Var.f22815m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        mv1Var.f22815m = i - Integer.MIN_VALUE;
                    } else {
                        mv1Var = new mv1(this, nn1Var);
                    }
                } else {
                    mv1Var = new mv1(this, nn1Var);
                }
                Object obj4 = mv1Var.f22814l;
                int i2 = mv1Var.f22815m;
                if (i2 == 0) {
                    yy4.m12769w(obj4);
                    y90 y90Var = new y90(fx2Var, (pv1) obj2);
                    mv1Var.f22815m = 1;
                    return ((ex2) obj3).mo418a(y90Var, mv1Var) == obj ? obj : dc9Var;
                }
                if (i2 == 1) {
                    yy4.m12769w(obj4);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                n83 n83Var = (n83) obj2;
                if (nn1Var instanceof ox2) {
                    ox2Var = (ox2) nn1Var;
                    int i3 = ox2Var.f26445m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        ox2Var.f26445m = i3 - Integer.MIN_VALUE;
                    } else {
                        ox2Var = new ox2(this, nn1Var);
                    }
                } else {
                    ox2Var = new ox2(this, nn1Var);
                }
                Object obj5 = ox2Var.f26444l;
                int i4 = ox2Var.f26445m;
                try {
                    try {
                        if (i4 == 0) {
                            yy4.m12769w(obj5);
                            ox2Var.f26447o = fx2Var;
                            ox2Var.f26445m = 1;
                            if (((ex2) obj3).mo418a(fx2Var, ox2Var) != obj) {
                            }
                            return obj;
                        }
                        if (i4 != 1) {
                            if (i4 == 2) {
                                Throwable th3 = (Throwable) ox2Var.f26448p;
                                yy4.m12769w(obj5);
                                throw th3;
                            }
                            if (i4 != 3) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            su7Var2 = (su7) ox2Var.f26448p;
                            try {
                                yy4.m12769w(obj5);
                                su7Var2.mo3172x();
                                return dc9Var;
                            } catch (Throwable th4) {
                                th = th4;
                                su7Var2.mo3172x();
                                throw th;
                            }
                        }
                        fx2Var = ox2Var.f26447o;
                        yy4.m12769w(obj5);
                        ox2Var.f26447o = null;
                        ox2Var.f26448p = su7Var;
                        ox2Var.f26445m = 3;
                        if (n83Var.mo25g(su7Var, null, ox2Var) != obj) {
                            su7Var2 = su7Var;
                            su7Var2.mo3172x();
                            return dc9Var;
                        }
                        return obj;
                    } catch (Throwable th5) {
                        su7Var2 = su7Var;
                        th = th5;
                        su7Var2.mo3172x();
                        throw th;
                    }
                    qo1 qo1Var = ox2Var.f27540j;
                    qo1Var.getClass();
                    su7Var = new su7(fx2Var, qo1Var);
                } catch (Throwable th6) {
                    iy8 iy8Var = new iy8(th6);
                    ox2Var.f26447o = null;
                    ox2Var.f26448p = th6;
                    ox2Var.f26445m = 2;
                    if (o99.m7837H(iy8Var, n83Var, th6, ox2Var) != obj) {
                        throw th6;
                    }
                }
                break;
            case 2:
                if (nn1Var instanceof px2) {
                    px2Var = (px2) nn1Var;
                    int i5 = px2Var.f28048m;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        px2Var.f28048m = i5 - Integer.MIN_VALUE;
                    } else {
                        px2Var = new px2(this, nn1Var);
                    }
                } else {
                    px2Var = new px2(this, nn1Var);
                }
                Object obj6 = px2Var.f28047l;
                int i6 = px2Var.f28048m;
                if (i6 == 0) {
                    yy4.m12769w(obj6);
                    qo1 qo1Var2 = px2Var.f27540j;
                    qo1Var2.getClass();
                    su7 su7Var4 = new su7(fx2Var, qo1Var2);
                    try {
                        px2Var.f28050o = fx2Var;
                        px2Var.f28051p = su7Var4;
                        px2Var.f28048m = 1;
                        if (((C0045b4) obj2).mo5o(su7Var4, px2Var) != obj) {
                            fx2Var2 = fx2Var;
                            su7Var3 = su7Var4;
                            su7Var3.mo3172x();
                            px2Var.f28050o = null;
                            px2Var.f28051p = null;
                            px2Var.f28048m = 2;
                            if (((ex2) obj3).mo418a(fx2Var2, px2Var) != obj) {
                                return dc9Var;
                            }
                        }
                    } catch (Throwable th7) {
                        su7Var3 = su7Var4;
                        th2 = th7;
                        su7Var3.mo3172x();
                        throw th2;
                    }
                } else {
                    if (i6 != 1) {
                        if (i6 == 2) {
                            yy4.m12769w(obj6);
                            return dc9Var;
                        }
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    su7Var3 = px2Var.f28051p;
                    fx2Var2 = px2Var.f28050o;
                    try {
                        yy4.m12769w(obj6);
                        su7Var3.mo3172x();
                        px2Var.f28050o = null;
                        px2Var.f28051p = null;
                        px2Var.f28048m = 2;
                        if (((ex2) obj3).mo418a(fx2Var2, px2Var) != obj) {
                            return dc9Var;
                        }
                    } catch (Throwable th8) {
                        th2 = th8;
                        su7Var3.mo3172x();
                        throw th2;
                    }
                }
                return obj;
            case 3:
                if (nn1Var instanceof qx2) {
                    qx2Var = (qx2) nn1Var;
                    int i7 = qx2Var.f29506m;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        qx2Var.f29506m = i7 - Integer.MIN_VALUE;
                    } else {
                        qx2Var = new qx2(this, nn1Var);
                    }
                } else {
                    qx2Var = new qx2(this, nn1Var);
                }
                Object objM7304l = qx2Var.f29505l;
                int i8 = qx2Var.f29506m;
                if (i8 == 0) {
                    yy4.m12769w(objM7304l);
                    qx2Var.f29508o = fx2Var;
                    qx2Var.f29506m = 1;
                    objM7304l = mr9.m7304l((ex2) obj3, fx2Var, qx2Var);
                    if (objM7304l != obj) {
                    }
                    return obj;
                }
                if (i8 != 1) {
                    if (i8 == 2) {
                        yy4.m12769w(objM7304l);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fx2Var = qx2Var.f29508o;
                yy4.m12769w(objM7304l);
                Throwable th9 = (Throwable) objM7304l;
                if (th9 == null) {
                    return dc9Var;
                }
                qx2Var.f29508o = null;
                qx2Var.f29506m = 2;
                if (((yw1) obj2).mo25g(fx2Var, th9, qx2Var) != obj) {
                    return dc9Var;
                }
                return obj;
            case 4:
                if (nn1Var instanceof zx2) {
                    zx2Var = (zx2) nn1Var;
                    int i9 = zx2Var.f44046m;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        zx2Var.f44046m = i9 - Integer.MIN_VALUE;
                    } else {
                        zx2Var = new zx2(this, nn1Var);
                    }
                } else {
                    zx2Var = new zx2(this, nn1Var);
                }
                Object obj7 = zx2Var.f44045l;
                int i10 = zx2Var.f44046m;
                if (i10 == 0) {
                    yy4.m12769w(obj7);
                    ov1 ov1Var = (ov1) obj3;
                    s10 s10Var2 = new s10((C0650rh) obj2, fx2Var, (byte) 4);
                    try {
                        zx2Var.f44048o = s10Var2;
                        zx2Var.f44046m = 1;
                        return ov1Var.mo418a(s10Var2, zx2Var) == obj ? obj : dc9Var;
                    } catch (C0225g e2) {
                        s10Var = s10Var2;
                        e = e2;
                    }
                } else {
                    if (i10 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    s10Var = zx2Var.f44048o;
                    try {
                        yy4.m12769w(obj7);
                        return dc9Var;
                    } catch (C0225g e3) {
                        e = e3;
                    }
                }
                if (e.f10285i != s10Var) {
                    throw e;
                }
                qo1 qo1Var3 = zx2Var.f27540j;
                qo1Var3.getClass();
                b04.m782t(qo1Var3);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                Object objM342k = AbstractC0021ak.m342k(nn1Var, fx2Var, new by2((byte) 1, (nn1) null, (o83) obj2), (ex2[]) obj3);
                return objM342k == obj ? objM342k : dc9Var;
            default:
                Object objM342k2 = AbstractC0021ak.m342k(nn1Var, fx2Var, new by2((byte) 2, (nn1) null, (q83) obj2), (ex2[]) obj3);
                return objM342k2 == obj ? objM342k2 : dc9Var;
        }
    }

    public /* synthetic */ ov1(Object obj, Object obj2, byte b) {
        this.f26329i = b;
        this.f26330j = obj;
        this.f26331k = obj2;
    }
}
