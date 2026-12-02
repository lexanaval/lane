package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mn0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f22495m = 1;

    /* JADX INFO: renamed from: n */
    public byte f22496n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f22497o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f22498p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ Object f22499q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f22500r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f22501s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f22502t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mn0(long j, long j2, nn1 nn1Var, jk4 jk4Var, fr6 fr6Var, String str, String str2) {
        super(2, nn1Var);
        this.f22499q = fr6Var;
        this.f22500r = jk4Var;
        this.f22501s = str;
        this.f22497o = j;
        this.f22502t = str2;
        this.f22498p = j2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f22495m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((mn0) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f22495m;
        Object obj2 = this.f22502t;
        Object obj3 = this.f22501s;
        Object obj4 = this.f22500r;
        switch (b) {
            case 0:
                mn0 mn0Var = new mn0((qn0) obj4, (lo0) obj3, this.f22497o, this.f22498p, (t07) obj2, nn1Var);
                mn0Var.f22499q = obj;
                return mn0Var;
            default:
                jk4 jk4Var = (jk4) obj4;
                long j = this.f22498p;
                return new mn0(this.f22497o, j, nn1Var, jk4Var, (fr6) this.f22499q, (String) obj3, (String) obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x03d9 A[LOOP:5: B:113:0x03d9->B:150:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:115:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:118:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:120:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:121:0x0401  */
    /* JADX WARN: Code duplicated, block: B:123:0x0405  */
    /* JADX WARN: Code duplicated, block: B:124:0x041a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x041c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0437  */
    /* JADX WARN: Code duplicated, block: B:149:0x0432 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        Object objMo5o;
        dc9 dc9Var;
        qn0 qn0Var;
        qq7 qq7Var;
        qq7 qq7Var2;
        Object objM8792i;
        Object value;
        rn0 rn0Var;
        cm0 cm0Var;
        Object value2;
        rn0 rn0Var2;
        cm0 cm0VarM1815a;
        cm0 cm0Var2;
        fr6 fr6Var;
        Object objMo5o2;
        mg8 mg8Var;
        Object value3;
        Object value4;
        boolean zM3631f;
        mg8 mg8Var2;
        Object value5;
        Object value6;
        Object value7;
        byte b = this.f22495m;
        qo1 qo1Var = this.f27540j;
        Object obj2 = this.f22500r;
        ap1 ap1Var = ap1.f1423i;
        Object obj3 = this.f22501s;
        Object obj4 = this.f22502t;
        dc9 dc9Var2 = dc9.f5870a;
        switch (b) {
            case 0:
                t07 t07Var = (t07) obj4;
                qn0 qn0Var2 = (qn0) obj2;
                mg8 mg8Var3 = qn0Var2.f29045l;
                zo1 zo1Var = (zo1) this.f22499q;
                byte b2 = this.f22496n;
                if (b2 != 0) {
                    if (b2 == 1) {
                        yy4.m12769w(obj);
                        objMo5o = obj;
                    } else {
                        if (b2 != 2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                        objM8792i = obj;
                        qn0Var = qn0Var2;
                        dc9Var = dc9Var2;
                        qq7Var = null;
                    }
                    qq7Var2 = (qq7) objM8792i;
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    if (qn0Var.m8789f(this.f22497o, this.f22498p, t07Var)) {
                        do {
                            value2 = mg8Var3.getValue();
                            rn0Var2 = (rn0) value2;
                            cm0VarM1815a = rn0Var2.f30792p;
                            if (cm0VarM1815a != null) {
                                if (!cm0VarM1815a.f4641f) {
                                    if (qq7Var2 instanceof pq7) {
                                        cm0VarM1815a = cm0.m1815a(cm0VarM1815a, null, (fj0) ((pq7) qq7Var2).f27693a, null, null, 227);
                                    } else if (qq7Var2 instanceof nq7) {
                                        cm0VarM1815a = cm0.m1815a(cm0VarM1815a, null, null, e65.m2790n((zo0) ((nq7) qq7Var2).f24238a), null, 199);
                                    } else {
                                        if (qq7Var2 != null) {
                                            fr2.m3615n();
                                            return qq7Var;
                                        }
                                        cm0VarM1815a = cm0.m1815a(cm0VarM1815a, null, null, jd4.m5641b(mc4.f21351Jc, new Object[0]), null, 199);
                                    }
                                }
                                cm0Var2 = cm0VarM1815a;
                            } else {
                                cm0Var2 = qq7Var;
                            }
                        } while (!mg8Var3.m7179k(value2, rn0.m9332a(rn0Var2, 0L, null, null, null, null, null, null, false, false, false, false, null, null, null, cm0Var2, 32767)));
                    }
                    return dc9Var;
                }
                yy4.m12769w(obj);
                C0308i8 c0308i8 = qn0Var2.f29039f;
                String str = ((lo0) obj3).f20106a;
                this.f22499q = zo1Var;
                this.f22496n = (byte) 1;
                objMo5o = c0308i8.mo5o(str, this);
                if (objMo5o == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var3 = (qq7) objMo5o;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                dc9Var = dc9Var2;
                qn0Var = qn0Var2;
                if (qn0Var.m8789f(this.f22497o, this.f22498p, t07Var)) {
                    if (!(qq7Var3 instanceof nq7)) {
                        if (qq7Var3 instanceof pq7) {
                            lo0 lo0Var = (lo0) ((pq7) qq7Var3).f27693a;
                            while (true) {
                                Object value8 = mg8Var3.getValue();
                                rn0 rn0Var3 = (rn0) value8;
                                cm0 cm0Var3 = rn0Var3.f30792p;
                                lo0 lo0Var2 = lo0Var;
                                if (mg8Var3.m7179k(value8, rn0.m9332a(rn0Var3, 0L, null, null, null, null, null, null, false, false, false, false, null, null, null, cm0Var3 != null ? cm0.m1815a(cm0Var3, lo0Var, null, null, null, 254) : null, 32767))) {
                                    if (lo0Var2.f20110e > 0) {
                                        C0758ue c0758ue = new C0758ue(qn0Var, lo0Var2, this.f22497o, this.f22498p, t07Var, (nn1) null);
                                        qn0Var = qn0Var;
                                        t07Var = t07Var;
                                        qq7Var = null;
                                        e65.m2776G(zo1Var, null, null, c0758ue, 3);
                                    } else {
                                        qq7Var = null;
                                    }
                                    ij0 ij0Var = lo0Var2.f20109d.f30860n;
                                    if (ij0Var != null) {
                                        this.f22499q = qq7Var;
                                        this.f22496n = (byte) 2;
                                        objM8792i = qn0Var.m8792i(ij0Var, this.f22497o, t07Var, this);
                                        if (objM8792i == ap1Var) {
                                            return ap1Var;
                                        }
                                        qq7Var2 = (qq7) objM8792i;
                                    } else {
                                        qq7Var2 = qq7Var;
                                    }
                                    qo1Var.getClass();
                                    b04.m782t(qo1Var);
                                    if (qn0Var.m8789f(this.f22497o, this.f22498p, t07Var)) {
                                        do {
                                            value2 = mg8Var3.getValue();
                                            rn0Var2 = (rn0) value2;
                                            cm0VarM1815a = rn0Var2.f30792p;
                                            if (cm0VarM1815a != null) {
                                                if (!cm0VarM1815a.f4641f) {
                                                    if (qq7Var2 instanceof pq7) {
                                                        cm0VarM1815a = cm0.m1815a(cm0VarM1815a, null, (fj0) ((pq7) qq7Var2).f27693a, null, null, 227);
                                                    } else if (qq7Var2 instanceof nq7) {
                                                        cm0VarM1815a = cm0.m1815a(cm0VarM1815a, null, null, e65.m2790n((zo0) ((nq7) qq7Var2).f24238a), null, 199);
                                                    } else if (qq7Var2 != null) {
                                                        cm0VarM1815a = cm0.m1815a(cm0VarM1815a, null, null, jd4.m5641b(mc4.f21351Jc, new Object[0]), null, 199);
                                                    } else {
                                                        fr2.m3615n();
                                                    }
                                                }
                                                cm0Var2 = cm0VarM1815a;
                                            } else {
                                                cm0Var2 = qq7Var;
                                            }
                                        } while (!mg8Var3.m7179k(value2, rn0.m9332a(rn0Var2, 0L, null, null, null, null, null, null, false, false, false, false, null, null, null, cm0Var2, 32767)));
                                    }
                                } else {
                                    lo0Var = lo0Var2;
                                }
                            }
                        } else {
                            qq7Var = null;
                            fr2.m3615n();
                        }
                        return qq7Var;
                    }
                    do {
                        value = mg8Var3.getValue();
                        rn0Var = (rn0) value;
                        cm0Var = rn0Var.f30792p;
                    } while (!mg8Var3.m7179k(value, rn0.m9332a(rn0Var, 0L, null, null, null, null, null, null, false, false, false, false, null, null, null, cm0Var != null ? cm0.m1815a(cm0Var, null, null, e65.m2790n((zo0) ((nq7) qq7Var3).f24238a), null, 199) : null, 32767)));
                }
                return dc9Var;
            default:
                String str2 = (String) obj4;
                String str3 = (String) obj3;
                fr6 fr6Var2 = (fr6) this.f22499q;
                byte b3 = this.f22496n;
                long j = this.f22497o;
                long j2 = this.f22498p;
                if (b3 == 0) {
                    yy4.m12769w(obj);
                    fr6Var = fr6Var2;
                    try {
                        this.f22496n = (byte) 1;
                        objMo5o2 = fr6Var.f9875f.mo5o((jk4) obj2, this);
                        if (objMo5o2 == ap1Var) {
                            return ap1Var;
                        }
                        qq7 qq7Var4 = (qq7) objMo5o2;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        zM3631f = fr6Var.m3631f(j, str3);
                        w73 w73Var = fr6Var.f9877h;
                        w73 w73Var2 = fr6Var.f9876g;
                        mg8Var2 = fr6Var.f9881l;
                        if (!zM3631f) {
                        }
                        if (fr6Var.m3631f(j, str3)) {
                            fr6Var.f9862F = null;
                            do {
                                value5 = mg8Var2.getValue();
                            } while (!mg8Var2.m7179k(value5, fs6.m3650b((fs6) value5, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 267911167)));
                        }
                        return dc9Var2;
                    } catch (Throwable th) {
                        th = th;
                        if (fr6Var.m3631f(j, str3)) {
                            fr6Var.f9862F = null;
                            mg8Var = fr6Var.f9881l;
                            do {
                                value3 = mg8Var.getValue();
                            } while (!mg8Var.m7179k(value3, fs6.m3650b((fs6) value3, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 267911167)));
                        }
                        throw th;
                    }
                }
                try {
                    if (b3 == 1) {
                        yy4.m12769w(obj);
                        objMo5o2 = obj;
                        fr6Var = fr6Var2;
                        qq7 qq7Var5 = (qq7) objMo5o2;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        zM3631f = fr6Var.m3631f(j, str3);
                        w73 w73Var3 = fr6Var.f9877h;
                        w73 w73Var4 = fr6Var.f9876g;
                        mg8Var2 = fr6Var.f9881l;
                        if (!zM3631f && z14.m12812k(w73Var4.mo240b(), str2) && ((Number) w73Var3.mo240b()).longValue() == j2) {
                            if (qq7Var5 instanceof nq7) {
                                do {
                                    value7 = mg8Var2.getValue();
                                } while (!mg8Var2.m7179k(value7, fs6.m3650b((fs6) value7, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, v15.m10907r((uk5) ((nq7) qq7Var5).f24238a), false, null, false, null, null, false, 266338303)));
                            } else {
                                if (!(qq7Var5 instanceof pq7)) {
                                    throw new sf1();
                                }
                                do {
                                    value6 = mg8Var2.getValue();
                                } while (!mg8Var2.m7179k(value6, fs6.m3650b((fs6) value6, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 267386879)));
                                f11 f11Var = fr6Var.f9883n;
                                yj6 yj6Var = new yj6(j2, str3, str2);
                                this.f22496n = (byte) 2;
                                if (f11Var.mo3251b(this, yj6Var) == ap1Var) {
                                    return ap1Var;
                                }
                            }
                        } else if (fr6Var.m3631f(j, str3) && z14.m12812k(w73Var4.mo240b(), str2) && ((Number) w73Var3.mo240b()).longValue() == j2) {
                            fr6Var.f9862F = null;
                            do {
                                value5 = mg8Var2.getValue();
                            } while (!mg8Var2.m7179k(value5, fs6.m3650b((fs6) value5, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 267911167)));
                        }
                        return dc9Var2;
                    }
                    if (b3 != 2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    fr6Var = fr6Var2;
                } catch (Throwable th2) {
                    th = th2;
                    fr6Var = fr6Var2;
                    if (fr6Var.m3631f(j, str3) && z14.m12812k(fr6Var.f9876g.mo240b(), str2) && ((Number) fr6Var.f9877h.mo240b()).longValue() == j2) {
                        fr6Var.f9862F = null;
                        mg8Var = fr6Var.f9881l;
                        do {
                            value3 = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value3, fs6.m3650b((fs6) value3, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 267911167)));
                    }
                    throw th;
                }
                if (fr6Var.m3631f(j, str3) && z14.m12812k(fr6Var.f9876g.mo240b(), str2) && ((Number) fr6Var.f9877h.mo240b()).longValue() == j2) {
                    fr6Var.f9862F = null;
                    mg8 mg8Var4 = fr6Var.f9881l;
                    do {
                        value4 = mg8Var4.getValue();
                    } while (!mg8Var4.m7179k(value4, fs6.m3650b((fs6) value4, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 267911167)));
                }
                return dc9Var2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mn0(qn0 qn0Var, lo0 lo0Var, long j, long j2, t07 t07Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f22500r = qn0Var;
        this.f22501s = lo0Var;
        this.f22497o = j;
        this.f22498p = j2;
        this.f22502t = t07Var;
    }
}
