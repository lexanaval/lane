package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: vb */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0792vb extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f36817m;

    /* JADX INFO: renamed from: n */
    public boolean f36818n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean f36819o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f36820p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f36821q;

    /* JADX INFO: renamed from: r */
    public Object f36822r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f36823s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0792vb(el2 el2Var, t07 t07Var, sh2 sh2Var, long j, boolean z, nn1 nn1Var) {
        super(2, nn1Var);
        this.f36817m = (byte) 4;
        this.f36822r = el2Var;
        this.f36823s = t07Var;
        this.f36820p = sh2Var;
        this.f36821q = j;
        this.f36819o = z;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f36817m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((C0792vb) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f36817m;
        Object obj2 = this.f36820p;
        Object obj3 = this.f36823s;
        switch (b) {
            case 0:
                long j = this.f36821q;
                return new C0792vb((C0866xb) this.f36822r, (za4) obj3, this.f36819o, (String) obj2, j, nn1Var, (byte) 0);
            case 1:
                long j2 = this.f36821q;
                return new C0792vb((C0795ve) this.f36822r, (C0943ze) obj3, this.f36819o, (String) obj2, j2, nn1Var, (byte) 1);
            case 2:
                return new C0792vb((C0288hp) obj3, (String) obj2, this.f36821q, this.f36819o, nn1Var);
            case 3:
                long j3 = this.f36821q;
                return new C0792vb((c50) this.f36822r, (fb4) obj3, this.f36819o, (String) obj2, j3, nn1Var, (byte) 3);
            case 4:
                return new C0792vb((el2) this.f36822r, (t07) obj3, (sh2) obj2, this.f36821q, this.f36819o, nn1Var);
            default:
                boolean z = this.f36819o;
                return new C0792vb((xh8) this.f36822r, (uh8) obj3, this.f36821q, (y73) obj2, z, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0076  */
    /* JADX WARN: Type inference failed for: r0v32, types: [boolean, fp] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object value;
        Object objM12019i;
        Object value2;
        Object value3;
        Object value4;
        Object objMo37c;
        byte b = this.f36817m;
        qo1 qo1Var = this.f27540j;
        boolean z = this.f36819o;
        long j = this.f36821q;
        Object obj2 = this.f36820p;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f36823s;
        switch (b) {
            case 0:
                boolean z2 = this.f36818n;
                if (!z2) {
                    yy4.m12769w(obj);
                    ig9 ig9Var = ((C0866xb) this.f36822r).f40036c;
                    this.f36818n = true;
                    if (ig9Var.f14560j.m7624p((za4) obj3, this.f36819o, (String) obj2, this.f36821q, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            case 1:
                String str = (String) obj2;
                C0795ve c0795ve = (C0795ve) this.f36822r;
                boolean z3 = this.f36818n;
                try {
                    if (!z3) {
                        yy4.m12769w(obj);
                        C0056bf c0056bf = c0795ve.f36937d;
                        za4 za4Var = ((C0943ze) obj3).f43203a;
                        this.f36818n = true;
                        objM12019i = ((C0866xb) c0056bf.f41330j).m12019i(za4Var, z, this);
                        if (objM12019i == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (!z3) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                        objM12019i = obj;
                    }
                    qq7 qq7Var = (qq7) objM12019i;
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    boolean zM11003a = c0795ve.m11003a(j, str);
                    mg8 mg8Var = c0795ve.f36939f;
                    if (zM11003a) {
                        if (qq7Var instanceof pq7) {
                            boolean z4 = this.f36819o;
                            while (true) {
                                Object value5 = mg8Var.getValue();
                                boolean z5 = z4;
                                if (!mg8Var.m7179k(value5, C0943ze.m12920a((C0943ze) value5, null, null, null, false, false, false, false, null, false, z5, false, 3071))) {
                                    z4 = z5;
                                }
                            }
                        } else {
                            if (!(qq7Var instanceof nq7)) {
                                throw new sf1();
                            }
                            do {
                                value2 = mg8Var.getValue();
                            } while (!mg8Var.m7179k(value2, C0943ze.m12920a((C0943ze) value2, null, null, null, false, false, false, false, jd4.m5641b(mc4.f21732j4, new Object[0]), false, false, false, 3839)));
                        }
                        if (c0795ve.m11003a(j, str)) {
                            do {
                                value3 = mg8Var.getValue();
                            } while (!mg8Var.m7179k(value3, C0943ze.m12920a((C0943ze) value3, null, null, null, false, false, false, false, null, false, false, false, 2047)));
                        }
                    } else if (c0795ve.m11003a(j, str)) {
                        do {
                            value4 = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value4, C0943ze.m12920a((C0943ze) value4, null, null, null, false, false, false, false, null, false, false, false, 2047)));
                    }
                    return dc9Var;
                } catch (Throwable th) {
                    if (c0795ve.m11003a(j, str)) {
                        mg8 mg8Var2 = c0795ve.f36939f;
                        do {
                            value = mg8Var2.getValue();
                        } while (!mg8Var2.m7179k(value, C0943ze.m12920a((C0943ze) value, null, null, null, false, false, false, false, null, false, false, false, 2047)));
                    }
                    throw th;
                }
            case 2:
                String str2 = (String) obj2;
                C0288hp c0288hp = (C0288hp) obj3;
                ?? r0 = this.f36818n;
                try {
                    if (r0 == 0) {
                        yy4.m12769w(obj);
                        C0214fp c0214fp = (C0214fp) c0288hp.f13148k;
                        if (c0214fp == null || j >= c0214fp.f9738b) {
                            C0214fp c0214fp2 = new C0214fp(j, str2);
                            c0288hp.f13148k = c0214fp2;
                            C0431ll.m6874x();
                            if (str2 != null && z) {
                                ((C0029ap) c0288hp.f13144g).mo240b();
                            }
                            f11 f11Var = (f11) c0288hp.f13147j;
                            this.f36822r = c0214fp2;
                            this.f36818n = true;
                            if (f11Var.mo3251b(this, c0214fp2) == ap1Var) {
                                return ap1Var;
                            }
                        }
                    } else {
                        if (r0 != 1) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                    if (r0 == ((C0214fp) c0288hp.f13148k)) {
                        ((C0308i8) c0288hp.f13146i).mo5o(new Long(r0.f9738b), null);
                    }
                }
                return dc9Var;
            case 3:
                boolean z6 = this.f36818n;
                if (!z6) {
                    yy4.m12769w(obj);
                    ig9 ig9Var2 = ((c50) this.f36822r).f3714c;
                    this.f36818n = true;
                    if (ig9Var2.f14560j.m7625q((fb4) obj3, this.f36819o, (String) obj2, this.f36821q, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z6) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            case 4:
                boolean z7 = this.f36818n;
                if (!z7) {
                    yy4.m12769w(obj);
                    rg2 rg2Var = ((el2) this.f36822r).f7918e;
                    s58 s58Var = new s58(((t07) obj3).f33186c, (sh2) obj2);
                    this.f36818n = true;
                    if (rg2Var.m9282w(s58Var, this.f36821q, this.f36819o, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z7) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            default:
                uh8 uh8Var = (uh8) obj3;
                ko3 ko3Var = ko3.f18367w;
                xh8 xh8Var = (xh8) this.f36822r;
                boolean z8 = this.f36818n;
                try {
                    if (!z8) {
                        yy4.m12769w(obj);
                        if (xh8Var.m12166a(uh8Var, j)) {
                            this.f36818n = true;
                            objMo37c = ((y73) obj2).mo37c(this);
                            if (objMo37c == ap1Var) {
                                return ap1Var;
                            }
                        } else {
                            xf8 xf8Var = xh8Var.f40331n;
                            qo1Var.getClass();
                            if (xf8Var == qo1Var.mo89O(ko3Var)) {
                                xh8Var.f40331n = null;
                            }
                        }
                        return dc9Var;
                    }
                    if (!z8) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objMo37c = obj;
                    qq7 qq7Var2 = (qq7) objMo37c;
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    if (xh8Var.m12166a(uh8Var, j)) {
                        xh8.m12165b(xh8Var, qq7Var2, false, z, 2);
                        if (xh8Var.f40331n == qo1Var.mo89O(ko3Var)) {
                            xh8Var.f40331n = null;
                        }
                    } else if (xh8Var.f40331n == qo1Var.mo89O(ko3Var)) {
                        xh8Var.f40331n = null;
                    }
                    return dc9Var;
                } catch (Throwable th2) {
                    xf8 xf8Var2 = xh8Var.f40331n;
                    qo1Var.getClass();
                    if (xf8Var2 == qo1Var.mo89O(ko3Var)) {
                        xh8Var.f40331n = null;
                    }
                    throw th2;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0792vb(C0288hp c0288hp, String str, long j, boolean z, nn1 nn1Var) {
        super(2, nn1Var);
        this.f36817m = (byte) 2;
        this.f36823s = c0288hp;
        this.f36820p = str;
        this.f36821q = j;
        this.f36819o = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0792vb(xh8 xh8Var, uh8 uh8Var, long j, y73 y73Var, boolean z, nn1 nn1Var) {
        super(2, nn1Var);
        this.f36817m = (byte) 5;
        this.f36822r = xh8Var;
        this.f36823s = uh8Var;
        this.f36821q = j;
        this.f36820p = y73Var;
        this.f36819o = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0792vb(Object obj, Object obj2, boolean z, String str, long j, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f36817m = b;
        this.f36822r = obj;
        this.f36823s = obj2;
        this.f36819o = z;
        this.f36820p = str;
        this.f36821q = j;
    }
}
