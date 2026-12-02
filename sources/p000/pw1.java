package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pw1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f27999m;

    /* JADX INFO: renamed from: n */
    public byte f28000n;

    /* JADX INFO: renamed from: o */
    public boolean f28001o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f28002p;

    /* JADX INFO: renamed from: q */
    public int f28003q;

    /* JADX INFO: renamed from: r */
    public Object f28004r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pw1(sw1 sw1Var, int i, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f27999m = b;
        this.f28002p = sw1Var;
        this.f28003q = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f27999m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((pw1) mo6u((nn1) obj2, bool)).mo7w(dc9Var);
            case 1:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return ((pw1) mo6u((nn1) obj2, bool2)).mo7w(dc9Var);
            default:
                return ((pw1) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f27999m) {
            case 0:
                pw1 pw1Var = new pw1((sw1) this.f28002p, this.f28003q, nn1Var, (byte) 0);
                pw1Var.f28001o = ((Boolean) obj).booleanValue();
                return pw1Var;
            case 1:
                pw1 pw1Var2 = new pw1((sw1) this.f28002p, this.f28003q, nn1Var, (byte) 1);
                pw1Var2.f28001o = ((Boolean) obj).booleanValue();
                return pw1Var2;
            default:
                pw1 pw1Var3 = new pw1(2, nn1Var);
                pw1Var3.f28002p = obj;
                return pw1Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:40:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:65:0x017c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0181  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        int iIntValue;
        Throwable th;
        boolean z;
        ig8 ne7Var;
        ?? r1;
        ?? r2;
        boolean z2;
        int iIntValue2;
        Object obj2;
        int iHashCode;
        int i;
        boolean z3;
        v02 v02VarM7669e;
        v02 v02Var;
        String str;
        Throwable hq7Var;
        byte b = this.f27999m;
        ?? r3 = "call to 'resume' before 'invoke' with coroutine";
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                sw1 sw1Var = (sw1) this.f28002p;
                byte b2 = this.f28000n;
                try {
                    if (b2 == 0) {
                        yy4.m12769w(obj);
                        boolean z4 = this.f28001o;
                        this.f28001o = z4;
                        this.f28000n = (byte) 1;
                        obj = sw1Var.m9946h(z4, this);
                        r3 = z4;
                        if (obj == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (b2 != 1) {
                            if (b2 != 2) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            z = this.f28001o;
                            th = (Throwable) this.f28004r;
                            yy4.m12769w(obj);
                            iIntValue = ((Number) obj).intValue();
                            r2 = z;
                            ne7Var = new ne7(th, iIntValue);
                            r1 = r2;
                            return new ox5(ne7Var, Boolean.valueOf((boolean) r1));
                        }
                        boolean z5 = this.f28001o;
                        yy4.m12769w(obj);
                        r3 = z5;
                    }
                    ne7Var = (ig8) obj;
                    r1 = r3;
                    break;
                } catch (Throwable th2) {
                    if (r3 != 0) {
                        wa8 wa8VarM9941c = sw1Var.m9941c();
                        this.f28004r = th2;
                        this.f28001o = r3;
                        this.f28000n = (byte) 2;
                        Integer numM11447a = wa8VarM9941c.m11447a();
                        if (numM11447a == ap1Var) {
                            return ap1Var;
                        }
                        obj = numM11447a;
                        th = th2;
                        z = r3 == true ? 1 : 0;
                    } else {
                        iIntValue = this.f28003q;
                        th = th2;
                        r2 = r3;
                    }
                    ne7Var = new ne7(th, iIntValue);
                    r1 = r2;
                    return new ox5(ne7Var, Boolean.valueOf((boolean) r1));
                }
                return new ox5(ne7Var, Boolean.valueOf((boolean) r1));
            case 1:
                sw1 sw1Var2 = (sw1) this.f28002p;
                byte b3 = this.f28000n;
                if (b3 != 0) {
                    if (b3 == 1) {
                        z2 = this.f28001o;
                        yy4.m12769w(obj);
                    } else {
                        if (b3 != 2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.f28004r;
                        yy4.m12769w(obj);
                    }
                    iIntValue2 = ((Number) obj).intValue();
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    return new wu1(iHashCode, iIntValue2, obj2);
                }
                yy4.m12769w(obj);
                z2 = this.f28001o;
                this.f28001o = z2;
                this.f28000n = (byte) 1;
                obj = ((iu2) sw1Var2.f32965j.getValue()).m5276a(new gw1(3, null, (byte) 2), this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                if (z2) {
                    wa8 wa8VarM9941c2 = sw1Var2.m9941c();
                    this.f28004r = obj;
                    this.f28000n = (byte) 2;
                    Integer numM11447a2 = wa8VarM9941c2.m11447a();
                    if (numM11447a2 == ap1Var) {
                        return ap1Var;
                    }
                    Object obj3 = obj;
                    obj = numM11447a2;
                    obj2 = obj3;
                    iIntValue2 = ((Number) obj).intValue();
                } else {
                    Object obj4 = obj;
                    iIntValue2 = this.f28003q;
                    obj2 = obj4;
                }
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                return new wu1(iHashCode, iIntValue2, obj2);
            default:
                v02 v02Var2 = (v02) this.f28002p;
                byte b4 = this.f28000n;
                dc9 dc9Var = dc9.f5870a;
                try {
                    if (b4 == 0) {
                        yy4.m12769w(obj);
                        boolean zBooleanValue = ((Boolean) v02Var2.m10857H().getAttributes().m12202b(im3.f14766c)).booleanValue();
                        if (zBooleanValue) {
                            i = v02Var2.m10861e().f9762i;
                            nm3 nm3VarM10857H = v02Var2.m10857H();
                            if (i >= 300) {
                                xj1 attributes = nm3VarM10857H.getAttributes();
                                i90 i90Var = d22.f5381a;
                                attributes.getClass();
                                i90Var.getClass();
                                if (!attributes.m12203c().containsKey(i90Var)) {
                                    this.f28002p = v02Var2;
                                    this.f28001o = zBooleanValue;
                                    this.f28003q = i;
                                    this.f28000n = (byte) 1;
                                    Object objM8968x = qu4.m8968x(nm3VarM10857H, this);
                                    if (objM8968x == ap1Var) {
                                        return ap1Var;
                                    }
                                    z3 = zBooleanValue;
                                    obj = objM8968x;
                                }
                            }
                        } else {
                            d22.f5382b.mo7288h("Skipping default response validation for " + v02Var2.m10857H().m7668d().getUrl());
                        }
                        return dc9Var;
                    }
                    if (b4 != 1) {
                        if (b4 != 2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i = this.f28003q;
                        v02Var = (v02) this.f28004r;
                        try {
                            yy4.m12769w(obj);
                            str = (String) obj;
                            break;
                        } catch (wz8 unused) {
                            str = "<body failed decoding>";
                        }
                        if (300 > i && i < 400) {
                            hq7Var = new wj7(v02Var, str);
                        } else if (400 > i && i < 500) {
                            hq7Var = new qa1(v02Var, str);
                        } else if (500 <= i || i >= 600) {
                            hq7Var = new hq7(v02Var, str);
                        } else {
                            hq7Var = new m58(v02Var, str);
                        }
                        d22.f5382b.mo7288h("Default response validation for " + v02Var2.m10857H().m7668d().getUrl() + " failed with " + hq7Var);
                        throw hq7Var;
                    }
                    i = this.f28003q;
                    z3 = this.f28001o;
                    yy4.m12769w(obj);
                    this.f28002p = v02Var2;
                    this.f28004r = v02VarM7669e;
                    this.f28001o = z3;
                    this.f28003q = i;
                    this.f28000n = (byte) 2;
                    Object objM6230j = kf2.m6230j(v02VarM7669e, z81.f43002a, this);
                    if (objM6230j == ap1Var) {
                        return ap1Var;
                    }
                    obj = objM6230j;
                    v02Var = v02VarM7669e;
                    str = (String) obj;
                    if (300 > i) {
                        if (400 > i) {
                            if (500 <= i) {
                                hq7Var = new hq7(v02Var, str);
                            } else {
                                hq7Var = new hq7(v02Var, str);
                            }
                        } else if (500 <= i) {
                            hq7Var = new hq7(v02Var, str);
                        } else {
                            hq7Var = new hq7(v02Var, str);
                        }
                    } else if (400 > i) {
                        if (500 <= i) {
                            hq7Var = new hq7(v02Var, str);
                        } else {
                            hq7Var = new hq7(v02Var, str);
                        }
                    } else if (500 <= i) {
                        hq7Var = new hq7(v02Var, str);
                    } else {
                        hq7Var = new hq7(v02Var, str);
                    }
                    d22.f5382b.mo7288h("Default response validation for " + v02Var2.m10857H().m7668d().getUrl() + " failed with " + hq7Var);
                    throw hq7Var;
                } catch (wz8 unused2) {
                    v02Var = v02VarM7669e;
                    str = "<body failed decoding>";
                }
                nm3 nm3Var = (nm3) obj;
                nm3Var.getAttributes().m12205e(d22.f5381a, dc9Var);
                v02VarM7669e = nm3Var.m7669e();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pw1(int i, nn1 nn1Var) {
        super(i, nn1Var);
        this.f27999m = (byte) 2;
    }
}
