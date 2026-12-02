package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ac0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f488m = 0;

    /* JADX INFO: renamed from: n */
    public long f489n;

    /* JADX INFO: renamed from: o */
    public byte f490o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f491p;

    /* JADX INFO: renamed from: q */
    public Object f492q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f493r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f494s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac0(bc0 bc0Var, long j, long j2, y73 y73Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f493r = bc0Var;
        this.f489n = j;
        this.f491p = j2;
        this.f494s = y73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f488m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((ac0) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f488m;
        Object obj2 = this.f494s;
        Object obj3 = this.f493r;
        switch (b) {
            case 0:
                return new ac0((bc0) obj3, this.f489n, this.f491p, (y73) obj2, nn1Var);
            default:
                ac0 ac0Var = new ac0((el2) obj3, (t07) obj2, this.f491p, nn1Var);
                ac0Var.f492q = obj;
                return ac0Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0263  */
    /* JADX WARN: Code duplicated, block: B:111:0x0265  */
    /* JADX WARN: Code duplicated, block: B:115:0x027d  */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0076  */
    /* JADX WARN: Code duplicated, block: B:28:0x008a  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:51:0x011f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0128  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a7  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objMo37c;
        cu4 yt4Var;
        Object objMo25g;
        boolean zBooleanValue;
        Object obj2;
        yy8 yy8Var;
        re2 re2Var;
        long j;
        Object objMo906t;
        uk5 uk5Var;
        yy8 yy8Var2;
        long jM9265k;
        Object objM11865s;
        int i;
        byte b = this.f488m;
        qk5 qk5Var = qk5.f28926i;
        ap1 ap1Var = ap1.f1423i;
        Object obj3 = this.f493r;
        Object obj4 = this.f494s;
        dc9 dc9Var = dc9.f5870a;
        long j2 = this.f491p;
        switch (b) {
            case 0:
                long j3 = this.f489n;
                bc0 bc0Var = (bc0) obj3;
                ud0 ud0Var = (ud0) bc0Var.f2445g;
                mg8 mg8Var = (mg8) bc0Var.f2446h;
                byte b2 = this.f490o;
                cu4 xt4Var = zt4.f43921a;
                qo1 qo1Var = this.f27540j;
                if (b2 == 0) {
                    yy4.m12769w(obj);
                    if (bc0Var.m1001a(j3, j2)) {
                        this.f490o = (byte) 1;
                        objMo37c = ((y73) obj4).mo37c(this);
                        if (objMo37c == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        dc9Var = dc9Var;
                    }
                    return dc9Var;
                }
                if (b2 == 1) {
                    yy4.m12769w(obj);
                    objMo37c = obj;
                } else {
                    if (b2 != 2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    cu4 cu4Var = (cu4) this.f492q;
                    yy4.m12769w(obj);
                    yt4Var = cu4Var;
                    dc9Var = dc9Var;
                    j3 = j3;
                    objMo25g = obj;
                }
                zBooleanValue = ((Boolean) objMo25g).booleanValue();
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (!bc0Var.f2440b && j3 == bc0Var.f2439a) {
                    if (zBooleanValue) {
                        xt4Var = yt4Var;
                    } else if (((Number) ((ud0) bc0Var.f2442d).mo240b()).longValue() != j2 || ud0Var.mo240b() != null) {
                        xt4Var = new xt4((String) ((ud0) bc0Var.f2444f).mo240b());
                    }
                    mg8Var.m7180l(xt4Var);
                    obj2 = null;
                    bc0Var.f2447i = obj2;
                }
                return dc9Var;
                qq7 qq7Var = (qq7) objMo37c;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (bc0Var.m1001a(j3, j2)) {
                    if (qq7Var == null) {
                        obj2 = null;
                        mg8Var.m7181m(null, xt4Var);
                    } else if (qq7Var instanceof nq7) {
                        String strM5641b = (String) ud0Var.mo240b();
                        if (strM5641b == null) {
                            strM5641b = z14.m12812k((uk5) ((nq7) qq7Var).f24238a, qk5Var) ? jd4.m5641b(mc4.f21332I8, new Object[0]) : jd4.m5641b(mc4.f21612b4, new Object[0]);
                        }
                        obj2 = null;
                        mg8Var.m7181m(null, new xt4(strM5641b));
                    } else {
                        if (!(qq7Var instanceof pq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        Object obj5 = ((pq7) qq7Var).f27693a;
                        md4 md4Var = (md4) obj5;
                        md4Var.getClass();
                        boolean z = md4Var.f22066b;
                        bu4 bu4Var = bu4.f3250a;
                        if (z) {
                            ae9 ae9Var = md4Var.f22067c;
                            yt4Var = ae9Var != null ? new yt4(md4Var.f22065a, ae9Var.f655b, ae9Var.f656c, ae9Var.f660g) : new xt4(jd4.m5641b(mc4.f21851qc, new Object[0]));
                        } else {
                            yt4Var = bu4Var;
                        }
                        if (yt4Var.equals(bu4Var) || (yt4Var instanceof yt4)) {
                            C0960zv c0960zv = (C0960zv) bc0Var.f2443e;
                            Long l = new Long(j2);
                            this.f492q = yt4Var;
                            this.f490o = (byte) 2;
                            objMo25g = c0960zv.mo25g(obj5, l, this);
                            if (objMo25g == ap1Var) {
                                return ap1Var;
                            }
                            zBooleanValue = ((Boolean) objMo25g).booleanValue();
                        } else {
                            zBooleanValue = true;
                        }
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        if (!bc0Var.f2440b) {
                            if (zBooleanValue) {
                                xt4Var = yt4Var;
                            } else if (((Number) ((ud0) bc0Var.f2442d).mo240b()).longValue() != j2) {
                                xt4Var = new xt4((String) ((ud0) bc0Var.f2444f).mo240b());
                            } else {
                                xt4Var = new xt4((String) ((ud0) bc0Var.f2444f).mo240b());
                            }
                            mg8Var.m7180l(xt4Var);
                            obj2 = null;
                            bc0Var.f2447i = obj2;
                        }
                    }
                    dc9Var = dc9Var;
                    bc0Var.f2447i = obj2;
                } else {
                    dc9Var = dc9Var;
                }
                return dc9Var;
            default:
                t07 t07Var = (t07) obj4;
                el2 el2Var = (el2) obj3;
                se7 se7Var = el2Var.f7925l;
                zo1 zo1Var = (zo1) this.f492q;
                byte b3 = this.f490o;
                if (b3 != 0) {
                    if (b3 == 1) {
                        yy4.m12769w(obj);
                        objMo906t = obj;
                    } else if (b3 == 2) {
                        jM9265k = this.f489n;
                        yy4.m12769w(obj);
                        if (el2Var.m2996v(j2, t07Var) && !((Boolean) el2Var.f7917d.getValue()).booleanValue()) {
                            el2Var.f7929p = b04.m737A(zo1Var.mo672f());
                            this.f492q = null;
                            this.f489n = jM9265k;
                            this.f490o = (byte) 3;
                            if (el2Var.m2991B(t07Var, this) == ap1Var) {
                                return ap1Var;
                            }
                        }
                    } else {
                        if (b3 != 3) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                    }
                    return dc9Var;
                }
                yy4.m12769w(obj);
                p34 p34VarM2776G = el2Var.f7929p;
                if (p34VarM2776G == null) {
                    yy8Var = el2Var.f7931r;
                    if (yy8Var != null) {
                        re2Var = new re2(re2.m9265k(yy8.m12773a(yy8Var.f42536i)));
                    } else {
                        re2Var = null;
                    }
                    if (re2Var != null) {
                        j = re2Var.f30355i;
                        if (re2.m9262h(j)) {
                            rg2.m9269t(el2Var.m2993E(t07Var), qg2.COOLDOWN, null, Long.valueOf(re2.m9258d(j)), 2);
                            p34VarM2776G = null;
                        } else {
                            mg8 mg8Var2 = el2Var.f7924k;
                            wk2 wk2VarM11574a = wk2.m11574a((wk2) se7Var.f32186i.getValue(), null, 111);
                            mg8Var2.getClass();
                            mg8Var2.m7181m(null, wk2VarM11574a);
                            p34VarM2776G = e65.m2776G(r00.m9066R(el2Var), null, null, new eo1(el2Var, t07Var, null, (byte) 14), 3);
                            el2Var.f7929p = p34VarM2776G;
                        }
                    } else {
                        mg8 mg8Var3 = el2Var.f7924k;
                        wk2 wk2VarM11574a2 = wk2.m11574a((wk2) se7Var.f32186i.getValue(), null, 111);
                        mg8Var3.getClass();
                        mg8Var3.m7181m(null, wk2VarM11574a2);
                        p34VarM2776G = e65.m2776G(r00.m9066R(el2Var), null, null, new eo1(el2Var, t07Var, null, (byte) 14), 3);
                        el2Var.f7929p = p34VarM2776G;
                    }
                } else {
                    if (!p34VarM2776G.mo892g()) {
                        p34VarM2776G = null;
                    }
                    if (p34VarM2776G == null) {
                        yy8Var = el2Var.f7931r;
                        if (yy8Var != null) {
                            re2Var = new re2(re2.m9265k(yy8.m12773a(yy8Var.f42536i)));
                        } else {
                            re2Var = null;
                        }
                        if (re2Var != null) {
                            j = re2Var.f30355i;
                            if (re2.m9262h(j)) {
                                rg2.m9269t(el2Var.m2993E(t07Var), qg2.COOLDOWN, null, Long.valueOf(re2.m9258d(j)), 2);
                                p34VarM2776G = null;
                            } else {
                                mg8 mg8Var4 = el2Var.f7924k;
                                wk2 wk2VarM11574a3 = wk2.m11574a((wk2) se7Var.f32186i.getValue(), null, 111);
                                mg8Var4.getClass();
                                mg8Var4.m7181m(null, wk2VarM11574a3);
                                p34VarM2776G = e65.m2776G(r00.m9066R(el2Var), null, null, new eo1(el2Var, t07Var, null, (byte) 14), 3);
                                el2Var.f7929p = p34VarM2776G;
                            }
                        } else {
                            mg8 mg8Var5 = el2Var.f7924k;
                            wk2 wk2VarM11574a4 = wk2.m11574a((wk2) se7Var.f32186i.getValue(), null, 111);
                            mg8Var5.getClass();
                            mg8Var5.m7181m(null, wk2VarM11574a4);
                            p34VarM2776G = e65.m2776G(r00.m9066R(el2Var), null, null, new eo1(el2Var, t07Var, null, (byte) 14), 3);
                            el2Var.f7929p = p34VarM2776G;
                        }
                    }
                }
                if (p34VarM2776G != null) {
                    this.f492q = zo1Var;
                    this.f490o = (byte) 1;
                    objMo906t = p34VarM2776G.mo906t(this);
                    if (objMo906t == ap1Var) {
                        return ap1Var;
                    }
                } else if (el2Var.m2996v(j2, t07Var)) {
                    uk5Var = ((wk2) se7Var.f32186i.getValue()).f38864e;
                    if ((z14.m12812k(uk5Var, qk5Var) || ((uk5Var instanceof pk5) && ((i = ((pk5) uk5Var).f27406i) == 408 || i == 500 || (502 <= i && i < 505)))) && (yy8Var2 = el2Var.f7931r) != null) {
                        jM9265k = re2.m9265k(yy8.m12773a(yy8Var2.f42536i));
                        rg2.m9269t(el2Var.m2993E(t07Var), qg2.RETRY_SCHEDULED, null, new Long(re2.m9258d(jM9265k)), 2);
                        this.f492q = zo1Var;
                        this.f489n = jM9265k;
                        this.f490o = (byte) 2;
                        objM11865s = C0860x5.m11865s(C0860x5.m11842K(jM9265k), this);
                        if (objM11865s != ap1Var) {
                            objM11865s = dc9Var;
                        }
                        if (objM11865s == ap1Var) {
                            return ap1Var;
                        }
                        if (el2Var.m2996v(j2, t07Var)) {
                            el2Var.f7929p = b04.m737A(zo1Var.mo672f());
                            this.f492q = null;
                            this.f489n = jM9265k;
                            this.f490o = (byte) 3;
                            if (el2Var.m2991B(t07Var, this) == ap1Var) {
                                return ap1Var;
                            }
                        }
                    }
                }
                return dc9Var;
                if (el2Var.m2996v(j2, t07Var)) {
                    uk5Var = ((wk2) se7Var.f32186i.getValue()).f38864e;
                    if (z14.m12812k(uk5Var, qk5Var)) {
                        jM9265k = re2.m9265k(yy8.m12773a(yy8Var2.f42536i));
                        rg2.m9269t(el2Var.m2993E(t07Var), qg2.RETRY_SCHEDULED, null, new Long(re2.m9258d(jM9265k)), 2);
                        this.f492q = zo1Var;
                        this.f489n = jM9265k;
                        this.f490o = (byte) 2;
                        objM11865s = C0860x5.m11865s(C0860x5.m11842K(jM9265k), this);
                        if (objM11865s != ap1Var) {
                            objM11865s = dc9Var;
                        }
                        if (objM11865s == ap1Var) {
                            return ap1Var;
                        }
                        if (el2Var.m2996v(j2, t07Var)) {
                            el2Var.f7929p = b04.m737A(zo1Var.mo672f());
                            this.f492q = null;
                            this.f489n = jM9265k;
                            this.f490o = (byte) 3;
                            if (el2Var.m2991B(t07Var, this) == ap1Var) {
                                return ap1Var;
                            }
                        }
                    } else {
                        jM9265k = re2.m9265k(yy8.m12773a(yy8Var2.f42536i));
                        rg2.m9269t(el2Var.m2993E(t07Var), qg2.RETRY_SCHEDULED, null, new Long(re2.m9258d(jM9265k)), 2);
                        this.f492q = zo1Var;
                        this.f489n = jM9265k;
                        this.f490o = (byte) 2;
                        objM11865s = C0860x5.m11865s(C0860x5.m11842K(jM9265k), this);
                        if (objM11865s != ap1Var) {
                            objM11865s = dc9Var;
                        }
                        if (objM11865s == ap1Var) {
                            return ap1Var;
                        }
                        if (el2Var.m2996v(j2, t07Var)) {
                            el2Var.f7929p = b04.m737A(zo1Var.mo672f());
                            this.f492q = null;
                            this.f489n = jM9265k;
                            this.f490o = (byte) 3;
                            if (el2Var.m2991B(t07Var, this) == ap1Var) {
                                return ap1Var;
                            }
                        }
                    }
                }
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac0(el2 el2Var, t07 t07Var, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f493r = el2Var;
        this.f494s = t07Var;
        this.f491p = j;
    }
}
