package p000;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w60 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f38274m;

    /* JADX INFO: renamed from: n */
    public boolean f38275n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ boolean f38276o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f38277p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f38278q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w60(boolean z, boolean z2, op9 op9Var, ef5 ef5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f38274m = (byte) 9;
        this.f38275n = z;
        this.f38276o = z2;
        this.f38277p = op9Var;
        this.f38278q = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws Throwable {
        byte b = this.f38274m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((w60) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((w60) mo6u((nn1) obj2, bool)).mo7w(dc9Var);
            case 2:
                ((w60) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 3:
                return ((w60) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 4:
                return ((w60) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((w60) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((w60) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((w60) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((w60) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 9:
                ((w60) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            default:
                return ((w60) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f38274m;
        Object obj2 = this.f38278q;
        switch (b) {
            case 0:
                return new w60((y60) this.f38277p, (fb4) obj2, this.f38276o, nn1Var, (byte) 0);
            case 1:
                w60 w60Var = new w60((gi2) this.f38277p, (ef5) obj2, nn1Var);
                w60Var.f38276o = ((Boolean) obj).booleanValue();
                return w60Var;
            case 2:
                return new w60(this.f38275n, (el2) this.f38277p, this.f38276o, (ef5) obj2, nn1Var);
            case 3:
                w60 w60Var2 = new w60(this.f38276o, (v85) obj2, nn1Var);
                w60Var2.f38277p = obj;
                return w60Var2;
            case 4:
                return new w60((vm6) this.f38277p, (sm6) obj2, this.f38276o, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new w60((jf5) this.f38277p, this.f38275n, this.f38276o, (ef5) obj2, nn1Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new w60(this.f38276o, (fj0) this.f38277p, (sq0) obj2, nn1Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new w60((y73) this.f38277p, this.f38276o, (l12) obj2, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new w60((ca7) this.f38277p, (String) obj2, this.f38276o, nn1Var, (byte) 8);
            case 9:
                return new w60(this.f38275n, this.f38276o, (op9) this.f38277p, (ef5) obj2, nn1Var);
            default:
                return new w60((op9) this.f38277p, this.f38276o, (t07) obj2, nn1Var, (byte) 10);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        Object value;
        Object objM1583i;
        Object value2;
        Object value3;
        Object objM9326g;
        Object value4;
        fj0 fj0Var;
        sq0 sq0Var;
        Object objM8207d;
        Object value5;
        Object value6;
        byte b = this.f38274m;
        qo1 qo1Var = this.f27540j;
        boolean z = false;
        ap1 ap1Var = ap1.f1423i;
        Object obj2 = this.f38278q;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                boolean z2 = this.f38276o;
                y60 y60Var = (y60) this.f38277p;
                boolean z3 = this.f38275n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        objM1583i = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                mg8 mg8Var = y60Var.f41396d;
                do {
                    value = mg8Var.getValue();
                } while (!mg8Var.m7179k(value, n60.m7419a((n60) value, null, null, null, false, null, null, true, null, false, false, null, 0L, false, 16223)));
                this.f38275n = true;
                objM1583i = y60Var.f41394b.m1583i((fb4) obj2, z2, this);
                if (objM1583i == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) objM1583i;
                if (qq7Var instanceof pq7) {
                    mg8 mg8Var2 = y60Var.f41396d;
                    do {
                        value3 = mg8Var2.getValue();
                    } while (!mg8Var2.m7179k(value3, n60.m7419a((n60) value3, null, null, null, false, null, Boolean.valueOf(z2), false, null, false, false, null, 0L, false, 16191)));
                } else {
                    if (!(qq7Var instanceof nq7)) {
                        fr2.m3615n();
                        return null;
                    }
                    mg8 mg8Var3 = y60Var.f41396d;
                    do {
                        value2 = mg8Var3.getValue();
                    } while (!mg8Var3.m7179k(value2, n60.m7419a((n60) value2, null, null, null, false, jd4.m5641b(mc4.f21779m4, new Object[0]), null, false, null, false, false, null, 0L, false, 16223)));
                }
                return dc9Var;
            case 1:
                boolean z4 = this.f38276o;
                boolean z5 = this.f38275n;
                if (!z5) {
                    yy4.m12769w(obj);
                    if (z4) {
                        gi2 gi2Var = (gi2) this.f38277p;
                        iw1 iw1VarM9492G = s05.m9492G(new zq0((ef5) obj2, (byte) 16));
                        this.f38276o = z4;
                        this.f38275n = true;
                        if (gi2Var.m4102c(iw1VarM9492G, this) == ap1Var) {
                            return ap1Var;
                        }
                    }
                } else {
                    if (!z5) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            case 2:
                ef5 ef5Var = (ef5) obj2;
                yy4.m12769w(obj);
                if (this.f38275n && ((wk2) ef5Var.getValue()).m11575b()) {
                    el2 el2Var = (el2) this.f38277p;
                    wk2 wk2Var = (wk2) ef5Var.getValue();
                    boolean z6 = this.f38276o;
                    el2Var.getClass();
                    wk2Var.getClass();
                    t07 t07Var = wk2Var.f38860a;
                    if (t07Var != null && wk2Var.m11575b() && ((Boolean) el2Var.f7926m.f32186i.getValue()).booleanValue() && ((Boolean) el2Var.f7922i.mo240b()).booleanValue() && t07Var.equals(el2Var.f7916c.f32186i.getValue()) && t07Var.equals(((wk2) el2Var.f7924k.getValue()).f38860a)) {
                        rg2.m9269t(el2Var.m2993E(t07Var), z6 ? wk2Var.f38865f ? qg2.SUMMARY_LISTED : qg2.BANNER_LISTED : qg2.ENTRY_SESSION_MISMATCH, null, null, 6);
                    }
                }
                return dc9Var;
            case 3:
                zo1 zo1Var = (zo1) this.f38277p;
                boolean z7 = this.f38275n;
                if (!z7) {
                    yy4.m12769w(obj);
                    if (this.f38276o) {
                        iw1 iw1VarM9492G2 = s05.m9492G(new hq0((hc5) zo1Var.mo672f().mo89O(ko3.f18370z), (byte) 2));
                        lb3 lb3Var = new lb3((v85) obj2, zo1Var, null);
                        this.f38277p = null;
                        this.f38275n = true;
                        if (jo7.m5810q(iw1VarM9492G2, lb3Var, this) == ap1Var) {
                            return ap1Var;
                        }
                    }
                } else {
                    if (!z7) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            case 4:
                sm6 sm6Var = (sm6) obj2;
                vm6 vm6Var = (vm6) this.f38277p;
                g00 g00Var = vm6Var.f37297l;
                LinkedHashSet linkedHashSet = vm6Var.f37296k;
                boolean z8 = this.f38275n;
                if (z8) {
                    if (z8) {
                        yy4.m12769w(obj);
                        objM9326g = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                rm6 rm6Var = vm6Var.f37287b;
                LinkedHashSet linkedHashSetM4848r = i15.m4848r(vm6Var.f37294i, vm6Var.f37295j);
                Set setM12046Y0 = xb1.m12046Y0(linkedHashSet);
                boolean z9 = this.f38276o;
                this.f38275n = true;
                objM9326g = rm6Var.m9326g(sm6Var, linkedHashSetM4848r, setM12046Y0, z9, this);
                if (objM9326g == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var2 = (qq7) objM9326g;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (z14.m12812k(vm6Var.f37292g, sm6Var)) {
                    if (qq7Var2 instanceof pq7) {
                        jm6 jm6Var = (jm6) ((pq7) qq7Var2).f27693a;
                        vm6Var.f37299n = jm6Var.f16442b;
                        for (hm6 hm6Var : jm6Var.f16441a) {
                            String str = hm6Var.f13012a.f15651a;
                            if (!vm6Var.m11079b(str) && linkedHashSet.add(str)) {
                                g00Var.addLast(hm6Var);
                            }
                        }
                        if (!g00Var.isEmpty()) {
                            vm6Var.f37298m = wn2.f38991i;
                            vm6Var.m11078a();
                        }
                        vm6Var.m11082e(true);
                    } else {
                        if (!(qq7Var2 instanceof nq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        mg8 mg8Var4 = vm6Var.f37290e;
                        do {
                            value4 = mg8Var4.getValue();
                        } while (!mg8Var4.m7179k(value4, xm6.m12239a((xm6) value4, null, false, true, null, false, false, false, 243)));
                    }
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                yy4.m12769w(obj);
                jf5 jf5Var = (jf5) this.f38277p;
                if (((Boolean) ((ef5) obj2).getValue()).booleanValue() && this.f38275n && this.f38276o) {
                    z = true;
                }
                jf5Var.m5687H1(Boolean.valueOf(z));
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                boolean z10 = this.f38275n;
                try {
                    if (!z10) {
                        yy4.m12769w(obj);
                        if (this.f38276o && (fj0Var = (fj0) this.f38277p) != null && (sq0Var = (sq0) obj2) != null) {
                            this.f38275n = true;
                            if (((C0798vh) sq0Var).m11029e(fj0Var, this) == ap1Var) {
                                return ap1Var;
                            }
                        }
                        return dc9Var;
                    }
                    if (!z10) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    break;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                boolean z11 = this.f38275n;
                if (!z11) {
                    yy4.m12769w(obj);
                    ex2 ex2VarM5373w = iz1.m5373w(s05.m9492G(new aw0(this.f38276o, (l12) obj2, (byte) 6)));
                    vd0 vd0Var = new vd0((y73) this.f38277p, (byte) 4);
                    this.f38275n = true;
                    if (ex2VarM5373w.mo418a(vd0Var, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z11) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                boolean z12 = this.f38275n;
                if (!z12) {
                    yy4.m12769w(obj);
                    l57 l57Var = ((ca7) this.f38277p).f3982b;
                    String str2 = (String) obj2;
                    if (this.f38276o) {
                        str2 = null;
                    }
                    this.f38275n = true;
                    l57Var.getClass();
                    if (l57Var.m6552l(new g57(l57Var, str2, true, null), this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z12) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            case 9:
                op9 op9Var = (op9) this.f38277p;
                boolean z13 = this.f38276o;
                boolean z14 = this.f38275n;
                yy4.m12769w(obj);
                ef5 ef5Var2 = (ef5) obj2;
                if (!((kp9) ef5Var2.getValue()).f18455p && (!z14 || !z13)) {
                    op9Var.m8114w();
                }
                if (!((kp9) ef5Var2.getValue()).f18455p && z14 && z13 && op9Var.m8110A() != null && !((kp9) op9Var.f26055h.f32186i.getValue()).f18453n) {
                    op9Var.m8115x(false);
                }
                return dc9Var;
            default:
                op9 op9Var2 = (op9) this.f38277p;
                mg8 mg8Var5 = op9Var2.f26054g;
                boolean z15 = this.f38275n;
                if (z15) {
                    if (z15) {
                        yy4.m12769w(obj);
                        objM8207d = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                C0554ox c0554ox = op9Var2.f26049b;
                boolean z16 = this.f38276o;
                this.f38275n = true;
                objM8207d = c0554ox.m8207d(z16, this);
                if (objM8207d == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var3 = (qq7) objM8207d;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (z14.m12812k(op9Var2.m8110A(), (t07) obj2)) {
                    if (qq7Var3 instanceof pq7) {
                        do {
                            value6 = mg8Var5.getValue();
                        } while (!mg8Var5.m7179k(value6, kp9.m6375a((kp9) value6, null, null, 0L, null, false, false, false, false, null, false, false, null, (no9) ((pq7) qq7Var3).f27693a, false, null, 53247)));
                    } else {
                        if (!(qq7Var3 instanceof nq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        do {
                            value5 = mg8Var5.getValue();
                        } while (!mg8Var5.m7179k(value5, kp9.m6375a((kp9) value5, null, null, 0L, null, false, false, false, false, null, false, false, null, null, false, (uk5) ((nq7) qq7Var3).f24238a, 40959)));
                    }
                }
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w60(jf5 jf5Var, boolean z, boolean z2, ef5 ef5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f38274m = (byte) 5;
        this.f38277p = jf5Var;
        this.f38275n = z;
        this.f38276o = z2;
        this.f38278q = ef5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w60(Object obj, Object obj2, boolean z, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f38274m = b;
        this.f38277p = obj;
        this.f38278q = obj2;
        this.f38276o = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w60(Object obj, boolean z, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f38274m = b;
        this.f38277p = obj;
        this.f38276o = z;
        this.f38278q = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w60(boolean z, fj0 fj0Var, sq0 sq0Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f38274m = (byte) 6;
        this.f38276o = z;
        this.f38277p = fj0Var;
        this.f38278q = sq0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w60(boolean z, el2 el2Var, boolean z2, ef5 ef5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f38274m = (byte) 2;
        this.f38275n = z;
        this.f38277p = el2Var;
        this.f38276o = z2;
        this.f38278q = ef5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w60(boolean z, v85 v85Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f38274m = (byte) 3;
        this.f38276o = z;
        this.f38278q = v85Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w60(gi2 gi2Var, ef5 ef5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f38274m = (byte) 1;
        this.f38277p = gi2Var;
        this.f38278q = ef5Var;
    }
}
