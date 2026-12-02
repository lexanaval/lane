package p000;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cu2 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f5102m = 0;

    /* JADX INFO: renamed from: n */
    public boolean f5103n;

    /* JADX INFO: renamed from: o */
    public Object f5104o;

    /* JADX INFO: renamed from: p */
    public Object f5105p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f5106q;

    /* JADX INFO: renamed from: r */
    public Object f5107r;

    /* JADX INFO: renamed from: s */
    public Object f5108s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f5109t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Object f5110u;

    /* JADX INFO: renamed from: v */
    public Object f5111v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ Object f5112w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu2(hu3 hu3Var, id0 id0Var, xi5 xi5Var, bi5 bi5Var, aw3 aw3Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, nn1 nn1Var) {
        super(2, nn1Var);
        this.f5104o = hu3Var;
        this.f5105p = id0Var;
        this.f5106q = xi5Var;
        this.f5107r = bi5Var;
        this.f5108s = aw3Var;
        this.f5109t = ef5Var;
        this.f5110u = ef5Var2;
        this.f5111v = ef5Var3;
        this.f5112w = ef5Var4;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f5102m;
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
        }
        return ((cu2) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f5102m;
        Object obj2 = this.f5112w;
        Object obj3 = this.f5110u;
        Object obj4 = this.f5109t;
        Object obj5 = this.f5106q;
        switch (b) {
            case 0:
                return new cu2((du2) obj2, (w73) obj5, (String) obj4, (String) obj3, nn1Var);
            case 1:
                return new cu2((hu3) this.f5104o, (id0) this.f5105p, (xi5) obj5, (bi5) this.f5107r, (aw3) this.f5108s, (ef5) obj4, (ef5) obj3, (ef5) this.f5111v, (ef5) obj2, nn1Var);
            case 2:
                return new cu2((l86) this.f5104o, (String) this.f5107r, (String) this.f5108s, (n56) this.f5105p, (String) obj4, (String) obj3, (mw4) obj5, (ck7) this.f5111v, (j39) obj2, nn1Var);
            default:
                return new cu2((e42) obj5, (ce4) this.f5107r, (ef5) this.f5108s, (ef5) obj4, (ef5) obj3, (ef5) this.f5111v, (ef5) obj2, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0150  */
    /* JADX WARN: Code duplicated, block: B:63:0x015e  */
    /* JADX WARN: Code duplicated, block: B:68:0x016f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0173  */
    /* JADX WARN: Code duplicated, block: B:72:0x0177  */
    /* JADX WARN: Code duplicated, block: B:74:0x0183  */
    /* JADX WARN: Code duplicated, block: B:85:0x020f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0214  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        du2 du2Var;
        xf5 xf5Var;
        String str;
        w73 w73Var;
        String str2;
        Throwable th;
        Throwable th2;
        dj9 dj9VarM6557d;
        kg8 kg8Var;
        y22 y22Var;
        Object obj2;
        dj9 dj9Var;
        mw4 mw4Var;
        Object objM6565l;
        ef5 ef5Var;
        Object objM2800y;
        ef5 ef5Var2;
        ef5 ef5Var3;
        byte b = this.f5102m;
        qo1 qo1Var = this.f27540j;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f5106q;
        Object obj4 = this.f5110u;
        ap1 ap1Var = ap1.f1423i;
        Object obj5 = this.f5109t;
        Object obj6 = this.f5112w;
        bc1 bc1Var = null;
        switch (b) {
            case 0:
                boolean z = this.f5103n;
                if (!z) {
                    yy4.m12769w(obj);
                    du2Var = (du2) obj6;
                    xf5Var = du2Var.f6698d;
                    w73 w73Var2 = (w73) obj3;
                    String str3 = (String) obj5;
                    str = (String) obj4;
                    this.f5104o = xf5Var;
                    this.f5105p = w73Var2;
                    this.f5107r = str3;
                    this.f5108s = str;
                    this.f5111v = du2Var;
                    this.f5103n = true;
                    if (xf5Var.mo11012f(this) == ap1Var) {
                        return ap1Var;
                    }
                    w73Var = w73Var2;
                    str2 = str3;
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    du2Var = (du2) this.f5111v;
                    String str4 = (String) this.f5108s;
                    str2 = (String) this.f5107r;
                    w73 w73Var3 = (w73) this.f5105p;
                    xf5 xf5Var2 = (xf5) this.f5104o;
                    yy4.m12769w(obj);
                    w73Var = w73Var3;
                    str = str4;
                    xf5Var = xf5Var2;
                }
                try {
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    if (((Boolean) w73Var.mo240b()).booleanValue()) {
                        rf1 rf1Var = new rf1(str2, str);
                        hz5 hz5Var = du2Var.f6696b;
                        o64 o64Var = du2Var.f6695a;
                        hz5 hz5VarM4804e = hz5Var.m4804e(du2.m2527b(str2));
                        if (z14.m12812k(du2Var.m2529c(hz5VarM4804e), rf1Var)) {
                            b04.m782t(qo1Var);
                        } else {
                            k41 k41Var = k41.f17258l;
                            hz5 hz5VarM4804e2 = hz5Var.m4804e(C0769up.m10779s(str2).mo1485c("SHA-256").mo1487e() + "." + jt4.m5874v(10, ce7.f4136j.mo1131f()) + ".tmp");
                            try {
                                o64Var.m6394i(hz5Var);
                                b04.m782t(qo1Var);
                                try {
                                    if (((Boolean) w73Var.mo240b()).booleanValue()) {
                                        String strM2764d = du2Var.f6699e.m2764d(rf1.Companion.serializer(), rf1Var);
                                        n64 n64VarM7802P = o64Var.m7802P(hz5VarM4804e2);
                                        try {
                                            te7 te7Var = new te7(n64.m7420f(n64VarM7802P));
                                            try {
                                                te7Var.mo4819D(strM2764d);
                                                te7Var.flush();
                                                n64VarM7802P.flush();
                                                try {
                                                    te7Var.close();
                                                    th2 = null;
                                                } catch (Throwable th3) {
                                                    th2 = th3;
                                                }
                                            } catch (Throwable th4) {
                                                try {
                                                    te7Var.close();
                                                } catch (Throwable th5) {
                                                    kf2.m6228h(th4, th5);
                                                }
                                                th2 = th4;
                                                break;
                                            }
                                            if (th2 != null) {
                                                throw th2;
                                            }
                                            try {
                                                n64VarM7802P.close();
                                                th = null;
                                            } catch (Throwable th6) {
                                                th = th6;
                                            }
                                        } catch (Throwable th7) {
                                            try {
                                                n64VarM7802P.close();
                                            } catch (Throwable th8) {
                                                kf2.m6228h(th7, th8);
                                            }
                                            th = th7;
                                            break;
                                        }
                                        if (th != null) {
                                            throw th;
                                        }
                                        b04.m782t(qo1Var);
                                        if (((Boolean) w73Var.mo240b()).booleanValue()) {
                                            du2Var.f6695a.mo3978f(hz5VarM4804e2, hz5VarM4804e);
                                            try {
                                                du2Var.f6695a.mo3980p(hz5VarM4804e2, false);
                                                break;
                                            } catch (IOException unused) {
                                            }
                                            b04.m782t(qo1Var);
                                        } else {
                                            du2Var.f6695a.mo3980p(hz5VarM4804e2, false);
                                        }
                                    } else {
                                        o64Var.mo3980p(hz5VarM4804e2, false);
                                    }
                                    break;
                                } catch (IOException unused2) {
                                }
                            } catch (IOException unused3) {
                            } catch (Throwable th9) {
                                try {
                                    du2Var.f6695a.mo3980p(hz5VarM4804e2, false);
                                    break;
                                } catch (IOException unused4) {
                                }
                                throw th9;
                            }
                        }
                    }
                    xf5Var.mo11013g(null);
                    return dc9Var;
                } catch (Throwable th10) {
                    xf5Var.mo11013g(null);
                    throw th10;
                }
            case 1:
                boolean z2 = this.f5103n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                hu3 hu3Var = (hu3) this.f5104o;
                ux2 ux2Var = hu3Var.f13338i;
                cy4 cy4Var = new cy4((id0) this.f5105p, (xi5) obj3, (bi5) this.f5107r, (aw3) this.f5108s, hu3Var, (ef5) obj5, (ef5) obj4, (ef5) this.f5111v, (ef5) obj6);
                this.f5103n = true;
                return ux2Var.mo418a(cy4Var, this) == ap1Var ? ap1Var : dc9Var;
            case 2:
                String str5 = (String) this.f5108s;
                String str6 = (String) this.f5107r;
                l86 l86Var = (l86) this.f5104o;
                boolean z3 = this.f5103n;
                try {
                    if (!z3) {
                        yy4.m12769w(obj);
                        kg8 kg8Var2 = l86Var.f19379o;
                        l58 l58Var = l86Var.f19351a;
                        if (!((Boolean) kg8Var2.getValue()).booleanValue() && z14.m12812k(l86Var.f19355c.getValue(), str6) && z14.m12812k(l86Var.f19359e.m10105h(), str5)) {
                            dj9VarM6557d = l58Var.m6557d((n56) this.f5105p);
                            if (dj9VarM6557d == null) {
                                this.f5103n = true;
                                objM6565l = l58Var.m6565l((String) obj5, (String) obj4, this);
                                if (objM6565l == ap1Var) {
                                    return ap1Var;
                                }
                                dj9VarM6557d = (dj9) objM6565l;
                                qo1Var.getClass();
                                b04.m782t(qo1Var);
                                kg8Var = l86Var.f19355c;
                                se7 se7Var = l86Var.f19399y;
                                if (z14.m12812k(kg8Var.getValue(), str6)) {
                                    if (dj9VarM6557d != null) {
                                        mw4Var.mo37c(dj9VarM6557d);
                                    }
                                    y22Var = l86Var.f19319J0;
                                    obj2 = ((ck7) this.f5111v).f4584i;
                                    if (obj2 == null) {
                                        z14.m12800N("request");
                                        throw null;
                                    }
                                    if (y22Var == ((y22) obj2)) {
                                        l86Var.f19319J0 = null;
                                        if (dj9VarM6557d != null) {
                                            l86Var.f19313G0 = dj9VarM6557d.f6261a;
                                            l86Var.f19315H0 = dj9VarM6557d.f6262b;
                                            if (dj9VarM6557d.f6263c) {
                                                dj9Var = dj9VarM6557d;
                                            } else {
                                                dj9Var = dj9VarM6557d;
                                            }
                                        } else {
                                            dj9Var = dj9VarM6557d;
                                        }
                                    } else {
                                        dj9Var = dj9VarM6557d;
                                    }
                                    return dj9Var;
                                }
                            } else {
                                qo1Var.getClass();
                                b04.m782t(qo1Var);
                                kg8Var = l86Var.f19355c;
                                se7 se7Var2 = l86Var.f19399y;
                                if (z14.m12812k(kg8Var.getValue(), str6)) {
                                    if (dj9VarM6557d != null) {
                                        mw4Var.mo37c(dj9VarM6557d);
                                    }
                                    y22Var = l86Var.f19319J0;
                                    obj2 = ((ck7) this.f5111v).f4584i;
                                    if (obj2 == null) {
                                        z14.m12800N("request");
                                        throw null;
                                    }
                                    if (y22Var == ((y22) obj2)) {
                                        l86Var.f19319J0 = null;
                                        if (dj9VarM6557d != null) {
                                            l86Var.f19313G0 = dj9VarM6557d.f6261a;
                                            l86Var.f19315H0 = dj9VarM6557d.f6262b;
                                            if (dj9VarM6557d.f6263c) {
                                                dj9Var = dj9VarM6557d;
                                            } else {
                                                dj9Var = dj9VarM6557d;
                                            }
                                        } else {
                                            dj9Var = dj9VarM6557d;
                                        }
                                    } else {
                                        dj9Var = dj9VarM6557d;
                                    }
                                    return dj9Var;
                                }
                            }
                        }
                    } else if (z3) {
                        yy4.m12769w(obj);
                        objM6565l = obj;
                        dj9VarM6557d = (dj9) objM6565l;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        kg8Var = l86Var.f19355c;
                        se7 se7Var3 = l86Var.f19399y;
                        if (z14.m12812k(kg8Var.getValue(), str6) && z14.m12812k(l86Var.f19359e.m10105h(), str5)) {
                            if (dj9VarM6557d != null && (mw4Var = (mw4) obj3) != null) {
                                mw4Var.mo37c(dj9VarM6557d);
                            }
                            y22Var = l86Var.f19319J0;
                            obj2 = ((ck7) this.f5111v).f4584i;
                            if (obj2 == null) {
                                z14.m12800N("request");
                                throw null;
                            }
                            if (y22Var == ((y22) obj2)) {
                                l86Var.f19319J0 = null;
                                if (dj9VarM6557d != null) {
                                    l86Var.f19313G0 = dj9VarM6557d.f6261a;
                                    l86Var.f19315H0 = dj9VarM6557d.f6262b;
                                    if (dj9VarM6557d.f6263c || ((sa6) se7Var3.f32186i.getValue()).f32009c == xa6.f40020m || ((sa6) se7Var3.f32186i.getValue()).f32009c == xa6.f40021n) {
                                        dj9Var = dj9VarM6557d;
                                    } else {
                                        j39 j39Var = (j39) obj6;
                                        sa6 sa6Var = (sa6) se7Var3.f32186i.getValue();
                                        l86Var.f19325M0 = sa6Var.f32012f;
                                        ck7 ck7Var = new ck7();
                                        dj9Var = dj9VarM6557d;
                                        g66 g66Var = new g66(l86Var.f19357d, dj9Var, lq4.m6965z(j39Var.f15656f), new qw4(l86Var, str6, str5, (byte) 6), new yh2(l86Var, (byte) 3), new C0961zw(l86Var, j39Var, (nn1) null, (byte) 3), new C0961zw(l86Var, j39Var, (nn1) null, (byte) 4), new yh2(l86Var, (byte) 4), l86Var.f19323L0, l86Var.f19367i, new mw4(l86Var, ck7Var, (byte) 25));
                                        ck7Var.f4584i = g66Var;
                                        l86Var.f19321K0 = g66Var;
                                        g66Var.m3948g(l86Var.f19325M0, sa6Var.f32009c == xa6.f40019l && sa6Var.f32010d);
                                    }
                                } else {
                                    dj9Var = dj9VarM6557d;
                                }
                            } else {
                                dj9Var = dj9VarM6557d;
                            }
                            return dj9Var;
                        }
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused5) {
                    dj9VarM6557d = null;
                }
                return null;
            default:
                ef5 ef5Var4 = (ef5) this.f5111v;
                ef5 ef5Var5 = (ef5) obj6;
                ef5 ef5Var6 = (ef5) obj5;
                boolean z4 = this.f5103n;
                try {
                    if (z4 == 0) {
                        yy4.m12769w(obj);
                        ef5 ef5Var7 = (ef5) this.f5108s;
                        List list = j59.f15756f;
                        lx5 lx5Var = (lx5) ef5Var7.getValue();
                        if (lx5Var == null || Float.intBitsToFloat((int) (((ib8) ef5Var6.getValue()).f14199a >> 32)) <= 0.0f || Float.intBitsToFloat((int) (((ib8) ef5Var6.getValue()).f14199a & 4294967295L)) <= 0.0f) {
                            return dc9Var;
                        }
                        ef5Var = (ef5) obj4;
                        try {
                            ce4 ce4Var = (ce4) this.f5107r;
                            this.f5104o = ef5Var;
                            this.f5105p = ef5Var;
                            this.f5103n = true;
                            objM2800y = e65.m2800y(lx5Var, (e42) obj3, ce4Var, pq3.f27673i, this);
                            if (objM2800y == ap1Var) {
                                return ap1Var;
                            }
                            ef5Var2 = ef5Var;
                        } catch (Exception unused6) {
                            ef5Var3 = ef5Var;
                            ef5Var2 = ef5Var3;
                        }
                    } else {
                        if (z4 != 1) {
                            if (z4 != 2) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ef5 ef5Var8 = (ef5) this.f5104o;
                            try {
                                yy4.m12769w(obj);
                                List list2 = j59.f15756f;
                                ef5Var8.setValue((List) obj);
                                ef5Var5.setValue(Boolean.valueOf(((List) ef5Var4.getValue()).isEmpty()));
                                return dc9Var;
                            } catch (CancellationException e2) {
                                throw e2;
                            } catch (Exception unused7) {
                                List list3 = j59.f15756f;
                                ef5Var4.setValue(wn2.f38991i);
                                ef5Var5.setValue(Boolean.TRUE);
                                return dc9Var;
                            }
                        }
                        ef5Var2 = (ef5) this.f5105p;
                        ef5Var3 = (ef5) this.f5104o;
                        try {
                            yy4.m12769w(obj);
                            ef5Var = ef5Var3;
                            objM2800y = obj;
                        } catch (Exception unused8) {
                            ef5Var2 = ef5Var3;
                        }
                    }
                    bc1Var = (bc1) objM2800y;
                    List list4 = j59.f15756f;
                    ef5Var2.setValue(bc1Var);
                    return dc9Var;
                } catch (CancellationException e3) {
                    throw e3;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu2(du2 du2Var, w73 w73Var, String str, String str2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f5112w = du2Var;
        this.f5106q = w73Var;
        this.f5109t = str;
        this.f5110u = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu2(e42 e42Var, ce4 ce4Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, ef5 ef5Var5, nn1 nn1Var) {
        super(2, nn1Var);
        this.f5106q = e42Var;
        this.f5107r = ce4Var;
        this.f5108s = ef5Var;
        this.f5109t = ef5Var2;
        this.f5110u = ef5Var3;
        this.f5111v = ef5Var4;
        this.f5112w = ef5Var5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu2(l86 l86Var, String str, String str2, n56 n56Var, String str3, String str4, mw4 mw4Var, ck7 ck7Var, j39 j39Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f5104o = l86Var;
        this.f5107r = str;
        this.f5108s = str2;
        this.f5105p = n56Var;
        this.f5109t = str3;
        this.f5110u = str4;
        this.f5106q = mw4Var;
        this.f5111v = ck7Var;
        this.f5112w = j39Var;
    }
}
