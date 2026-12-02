package p000;

import java.io.IOException;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ji6 {

    /* JADX INFO: renamed from: a */
    public final tx9 f16276a;

    /* JADX INFO: renamed from: b */
    public final ig9 f16277b;

    /* JADX INFO: renamed from: c */
    public final id0 f16278c;

    /* JADX INFO: renamed from: d */
    public final wo6 f16279d;

    static {
        fv6 fv6Var = id0.f14298G;
    }

    public ji6(tx9 tx9Var, ig9 ig9Var, id0 id0Var, wo6 wo6Var) {
        this.f16276a = tx9Var;
        this.f16277b = ig9Var;
        this.f16278c = id0Var;
        this.f16279d = wo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0218  */
    /* JADX WARN: Code duplicated, block: B:113:0x0238  */
    /* JADX WARN: Code duplicated, block: B:115:0x023e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0242 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:118:0x0243  */
    /* JADX WARN: Code duplicated, block: B:120:0x0247  */
    /* JADX WARN: Code duplicated, block: B:122:0x0255  */
    /* JADX WARN: Code duplicated, block: B:124:0x0258  */
    /* JADX WARN: Code duplicated, block: B:126:0x0265  */
    /* JADX WARN: Code duplicated, block: B:129:0x0286  */
    /* JADX WARN: Code duplicated, block: B:132:0x0293  */
    /* JADX WARN: Code duplicated, block: B:134:0x0299  */
    /* JADX WARN: Code duplicated, block: B:136:0x029f  */
    /* JADX WARN: Code duplicated, block: B:140:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:142:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:45:0x0103  */
    /* JADX WARN: Code duplicated, block: B:47:0x0106  */
    /* JADX WARN: Code duplicated, block: B:49:0x0113  */
    /* JADX WARN: Code duplicated, block: B:51:0x011f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0127  */
    /* JADX WARN: Code duplicated, block: B:55:0x012d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0142  */
    /* JADX WARN: Code duplicated, block: B:60:0x0156  */
    /* JADX WARN: Code duplicated, block: B:62:0x015c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0160 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0161  */
    /* JADX WARN: Code duplicated, block: B:67:0x0165  */
    /* JADX WARN: Code duplicated, block: B:70:0x0191  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:99:0x01f3  */
    /* JADX INFO: renamed from: a */
    public final Object m5712a(String str, String str2, fi6 fi6Var, nn1 nn1Var) {
        ii6 ii6Var;
        String string;
        fi6 fi6Var2;
        String str3;
        String str4;
        long j;
        qq7 qq7Var;
        String str5;
        Object objM8840I;
        String str6;
        String str7;
        String str8;
        long j2;
        String str9;
        String str10;
        String str11;
        long j3;
        String str12;
        qq7 qq7Var2;
        nq7 nq7Var;
        String str13;
        String message;
        Object nq7Var2;
        nq7 nq7Var3;
        String str14;
        om5 om5Var;
        uc0 uc0Var;
        String str15;
        if (nn1Var instanceof ii6) {
            ii6Var = (ii6) nn1Var;
            int i = ii6Var.f14671u;
            if ((i & Integer.MIN_VALUE) != 0) {
                ii6Var.f14671u = i - Integer.MIN_VALUE;
            } else {
                ii6Var = new ii6(this, nn1Var);
            }
        } else {
            ii6Var = new ii6(this, nn1Var);
        }
        qo1 qo1Var = ii6Var.f27540j;
        Object objM10541n = ii6Var.f14669s;
        int i2 = ii6Var.f14671u;
        ig9 ig9Var = this.f16277b;
        sk5 sk5Var = sk5.f32500i;
        nn1 nn1Var2 = null;
        ap1 ap1Var = ap1.f1423i;
        try {
            switch (i2) {
                case 0:
                    yy4.m12769w(objM10541n);
                    String string2 = nl8.m7639L0(str).toString();
                    string = nl8.m7639L0(str2).toString();
                    if (string2.length() == 0 || string2.length() > 40 || string.length() > 180) {
                        return new nq7(new pk5(400, "Invalid playlist name or description", null, null, 12));
                    }
                    if (fi6Var != null && !qp4.m8863v(fi6Var)) {
                        return new nq7(new pk5(400, "Invalid playlist image", null, null, 12));
                    }
                    id0 id0Var = this.f16278c;
                    String strM5004m = id0Var.m5004m();
                    if (strM5004m == null) {
                        return new nq7(sk5Var);
                    }
                    long jM5005n = id0Var.m5005n();
                    ii6Var.f14662l = fi6Var;
                    ii6Var.f14663m = string2;
                    ii6Var.f14664n = string;
                    ii6Var.f14665o = strM5004m;
                    ii6Var.f14668r = jM5005n;
                    ii6Var.f14671u = 1;
                    Object objM2967e = ig9Var.f14558h.m2967e(false, ii6Var);
                    if (objM2967e != ap1Var) {
                        fi6Var2 = fi6Var;
                        str3 = string2;
                        objM10541n = objM2967e;
                        str4 = strM5004m;
                        j = jM5005n;
                        qq7Var = (qq7) objM10541n;
                        if (qq7Var instanceof nq7) {
                            return qq7Var;
                        }
                        if (qq7Var instanceof pq7) {
                            fr2.m3615n();
                            return null;
                        }
                        str5 = ((C0561p3) ((pq7) qq7Var).f27693a).f26708c;
                        if (nl8.m7654p0(str5)) {
                            str5 = null;
                        }
                        if (str5 == null) {
                            return new nq7(new rk5("Current user has no Lane ID"));
                        }
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        if (!m5713b(j, str4)) {
                            return new nq7(sk5Var);
                        }
                        if (fi6Var2 == null) {
                            str9 = "";
                            String str16 = str3;
                            str10 = str4;
                            str11 = str16;
                            try {
                                tx9 tx9Var = this.f16276a;
                                tp1 tp1Var = new tp1(str9, str11, string, str5);
                                ii6Var.f14662l = null;
                                ii6Var.f14663m = null;
                                ii6Var.f14664n = null;
                                ii6Var.f14665o = str10;
                                ii6Var.f14666p = null;
                                ii6Var.f14668r = j;
                                ii6Var.f14671u = 3;
                                objM10541n = tx9Var.m10541n(tp1Var, ii6Var);
                                if (objM10541n != ap1Var) {
                                    j3 = j;
                                    str12 = str10;
                                    nq7Var2 = new pq7((mi6) objM10541n);
                                    qo1Var.getClass();
                                    b04.m782t(qo1Var);
                                    if (!m5713b(j3, str12)) {
                                        return new nq7(sk5Var);
                                    }
                                    if (nq7Var2 instanceof nq7) {
                                        return nq7Var2;
                                    }
                                    if (nq7Var2 instanceof pq7) {
                                        fr2.m3615n();
                                        return null;
                                    }
                                    str14 = ((mi6) ((pq7) nq7Var2).f27693a).f22275a;
                                    if (nl8.m7654p0(str14)) {
                                        str14 = null;
                                    }
                                    if (str14 == null) {
                                        return new nq7(new rk5("Missing playlist ID"));
                                    }
                                    om5Var = om5.f25906j;
                                    uc0Var = new uc0(this, nn1Var2, (byte) 8);
                                    ii6Var.f14662l = null;
                                    ii6Var.f14663m = null;
                                    ii6Var.f14664n = null;
                                    ii6Var.f14665o = str12;
                                    ii6Var.f14666p = null;
                                    ii6Var.f14667q = str14;
                                    ii6Var.f14668r = j3;
                                    ii6Var.f14671u = 6;
                                    if (e65.m2782O(om5Var, uc0Var, ii6Var) != ap1Var) {
                                        str15 = str12;
                                        qo1Var.getClass();
                                        b04.m782t(qo1Var);
                                        return !m5713b(j3, str15) ? new nq7(sk5Var) : new pq7(str14);
                                    }
                                }
                            } catch (kd0 e) {
                                e = e;
                                j3 = j;
                                str12 = str10;
                                nq7Var = new nq7(e.f17620i);
                                nq7Var2 = nq7Var;
                            } catch (IOException unused) {
                                j3 = j;
                                str12 = str10;
                                nq7Var2 = new nq7(qk5.f28926i);
                            } catch (m48 e2) {
                                e = e2;
                                j3 = j;
                                str12 = str10;
                                message = e.getMessage();
                                if (message == null) {
                                    message = "Unknown serialization error";
                                }
                                nq7Var = new nq7(new rk5(message));
                                nq7Var2 = nq7Var;
                            } catch (m58 e3) {
                                e = e3;
                                j3 = j;
                                ii6Var.f14662l = null;
                                ii6Var.f14663m = null;
                                ii6Var.f14664n = null;
                                ii6Var.f14665o = str10;
                                ii6Var.f14666p = null;
                                ii6Var.f14668r = j3;
                                ii6Var.f14671u = 5;
                                objM10541n = AbstractC0405kw.m6409a(e.f13224i, null, ii6Var);
                                if (objM10541n != ap1Var) {
                                    str13 = str10;
                                    nq7Var3 = new nq7((InterfaceC0518ny) objM10541n);
                                    nq7 nq7Var4 = nq7Var3;
                                    str12 = str13;
                                    nq7Var2 = nq7Var4;
                                    qo1Var.getClass();
                                    b04.m782t(qo1Var);
                                    if (!m5713b(j3, str12)) {
                                        return new nq7(sk5Var);
                                    }
                                    if (nq7Var2 instanceof nq7) {
                                        return nq7Var2;
                                    }
                                    if (nq7Var2 instanceof pq7) {
                                        fr2.m3615n();
                                        return null;
                                    }
                                    str14 = ((mi6) ((pq7) nq7Var2).f27693a).f22275a;
                                    if (nl8.m7654p0(str14)) {
                                        str14 = null;
                                    }
                                    if (str14 == null) {
                                        return new nq7(new rk5("Missing playlist ID"));
                                    }
                                    om5Var = om5.f25906j;
                                    uc0Var = new uc0(this, nn1Var2, (byte) 8);
                                    ii6Var.f14662l = null;
                                    ii6Var.f14663m = null;
                                    ii6Var.f14664n = null;
                                    ii6Var.f14665o = str12;
                                    ii6Var.f14666p = null;
                                    ii6Var.f14667q = str14;
                                    ii6Var.f14668r = j3;
                                    ii6Var.f14671u = 6;
                                    if (e65.m2782O(om5Var, uc0Var, ii6Var) != ap1Var) {
                                        str15 = str12;
                                        qo1Var.getClass();
                                        b04.m782t(qo1Var);
                                        if (!m5713b(j3, str15)) {
                                        }
                                    }
                                }
                            } catch (qa1 e4) {
                                e = e4;
                                j3 = j;
                                ii6Var.f14662l = null;
                                ii6Var.f14663m = null;
                                ii6Var.f14664n = null;
                                ii6Var.f14665o = str10;
                                ii6Var.f14666p = null;
                                ii6Var.f14668r = j3;
                                ii6Var.f14671u = 4;
                                objM10541n = AbstractC0405kw.m6409a(e.f13224i, null, ii6Var);
                                if (objM10541n != ap1Var) {
                                    str13 = str10;
                                    nq7Var3 = new nq7((InterfaceC0518ny) objM10541n);
                                    nq7 nq7Var5 = nq7Var3;
                                    str12 = str13;
                                    nq7Var2 = nq7Var5;
                                    qo1Var.getClass();
                                    b04.m782t(qo1Var);
                                    if (!m5713b(j3, str12)) {
                                        return new nq7(sk5Var);
                                    }
                                    if (nq7Var2 instanceof nq7) {
                                        return nq7Var2;
                                    }
                                    if (nq7Var2 instanceof pq7) {
                                        fr2.m3615n();
                                        return null;
                                    }
                                    str14 = ((mi6) ((pq7) nq7Var2).f27693a).f22275a;
                                    if (nl8.m7654p0(str14)) {
                                        str14 = null;
                                    }
                                    if (str14 == null) {
                                        return new nq7(new rk5("Missing playlist ID"));
                                    }
                                    om5Var = om5.f25906j;
                                    uc0Var = new uc0(this, nn1Var2, (byte) 8);
                                    ii6Var.f14662l = null;
                                    ii6Var.f14663m = null;
                                    ii6Var.f14664n = null;
                                    ii6Var.f14665o = str12;
                                    ii6Var.f14666p = null;
                                    ii6Var.f14667q = str14;
                                    ii6Var.f14668r = j3;
                                    ii6Var.f14671u = 6;
                                    if (e65.m2782O(om5Var, uc0Var, ii6Var) != ap1Var) {
                                        str15 = str12;
                                        qo1Var.getClass();
                                        b04.m782t(qo1Var);
                                        if (!m5713b(j3, str15)) {
                                        }
                                    }
                                }
                            } catch (Exception e5) {
                                e = e5;
                                j3 = j;
                                str12 = str10;
                                nq7Var = new nq7(new tk5(e));
                                nq7Var2 = nq7Var;
                            }
                        } else {
                            ii6Var.f14662l = null;
                            ii6Var.f14663m = str3;
                            ii6Var.f14664n = string;
                            ii6Var.f14665o = str4;
                            ii6Var.f14666p = str5;
                            ii6Var.f14668r = j;
                            ii6Var.f14671u = 2;
                            objM8840I = qp4.m8840I(ig9Var, fi6Var2, ii6Var);
                            if (objM8840I != ap1Var) {
                                long j4 = j;
                                str6 = str4;
                                str7 = str5;
                                str8 = string;
                                objM10541n = objM8840I;
                                j2 = j4;
                                qq7Var2 = (qq7) objM10541n;
                                qo1Var.getClass();
                                b04.m782t(qo1Var);
                                if (!m5713b(j2, str6)) {
                                    return new nq7(sk5Var);
                                }
                                if (qq7Var2 instanceof nq7) {
                                    return qq7Var2;
                                }
                                if (!(qq7Var2 instanceof pq7)) {
                                    fr2.m3615n();
                                    return null;
                                }
                                String str17 = (String) ((pq7) qq7Var2).f27693a;
                                str5 = str7;
                                str11 = str3;
                                str10 = str6;
                                long j5 = j2;
                                str9 = str17;
                                string = str8;
                                j = j5;
                                tx9 tx9Var2 = this.f16276a;
                                tp1 tp1Var2 = new tp1(str9, str11, string, str5);
                                ii6Var.f14662l = null;
                                ii6Var.f14663m = null;
                                ii6Var.f14664n = null;
                                ii6Var.f14665o = str10;
                                ii6Var.f14666p = null;
                                ii6Var.f14668r = j;
                                ii6Var.f14671u = 3;
                                objM10541n = tx9Var2.m10541n(tp1Var2, ii6Var);
                                if (objM10541n != ap1Var) {
                                    j3 = j;
                                    str12 = str10;
                                    nq7Var2 = new pq7((mi6) objM10541n);
                                    qo1Var.getClass();
                                    b04.m782t(qo1Var);
                                    if (!m5713b(j3, str12)) {
                                        return new nq7(sk5Var);
                                    }
                                    if (nq7Var2 instanceof nq7) {
                                        return nq7Var2;
                                    }
                                    if (nq7Var2 instanceof pq7) {
                                        fr2.m3615n();
                                        return null;
                                    }
                                    str14 = ((mi6) ((pq7) nq7Var2).f27693a).f22275a;
                                    if (nl8.m7654p0(str14)) {
                                        str14 = null;
                                    }
                                    if (str14 == null) {
                                        return new nq7(new rk5("Missing playlist ID"));
                                    }
                                    om5Var = om5.f25906j;
                                    uc0Var = new uc0(this, nn1Var2, (byte) 8);
                                    ii6Var.f14662l = null;
                                    ii6Var.f14663m = null;
                                    ii6Var.f14664n = null;
                                    ii6Var.f14665o = str12;
                                    ii6Var.f14666p = null;
                                    ii6Var.f14667q = str14;
                                    ii6Var.f14668r = j3;
                                    ii6Var.f14671u = 6;
                                    if (e65.m2782O(om5Var, uc0Var, ii6Var) != ap1Var) {
                                        str15 = str12;
                                        qo1Var.getClass();
                                        b04.m782t(qo1Var);
                                        if (!m5713b(j3, str15)) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return ap1Var;
                case 1:
                    j = ii6Var.f14668r;
                    str4 = ii6Var.f14665o;
                    string = ii6Var.f14664n;
                    str3 = ii6Var.f14663m;
                    fi6Var2 = ii6Var.f14662l;
                    yy4.m12769w(objM10541n);
                    qq7Var = (qq7) objM10541n;
                    if (qq7Var instanceof nq7) {
                        return qq7Var;
                    }
                    if (qq7Var instanceof pq7) {
                        fr2.m3615n();
                        return null;
                    }
                    str5 = ((C0561p3) ((pq7) qq7Var).f27693a).f26708c;
                    if (nl8.m7654p0(str5)) {
                        str5 = null;
                    }
                    if (str5 == null) {
                        return new nq7(new rk5("Current user has no Lane ID"));
                    }
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    if (!m5713b(j, str4)) {
                        return new nq7(sk5Var);
                    }
                    if (fi6Var2 == null) {
                        str9 = "";
                        String str18 = str3;
                        str10 = str4;
                        str11 = str18;
                        tx9 tx9Var3 = this.f16276a;
                        tp1 tp1Var3 = new tp1(str9, str11, string, str5);
                        ii6Var.f14662l = null;
                        ii6Var.f14663m = null;
                        ii6Var.f14664n = null;
                        ii6Var.f14665o = str10;
                        ii6Var.f14666p = null;
                        ii6Var.f14668r = j;
                        ii6Var.f14671u = 3;
                        objM10541n = tx9Var3.m10541n(tp1Var3, ii6Var);
                        if (objM10541n != ap1Var) {
                            j3 = j;
                            str12 = str10;
                            nq7Var2 = new pq7((mi6) objM10541n);
                            qo1Var.getClass();
                            b04.m782t(qo1Var);
                            if (!m5713b(j3, str12)) {
                                return new nq7(sk5Var);
                            }
                            if (nq7Var2 instanceof nq7) {
                                return nq7Var2;
                            }
                            if (nq7Var2 instanceof pq7) {
                                fr2.m3615n();
                                return null;
                            }
                            str14 = ((mi6) ((pq7) nq7Var2).f27693a).f22275a;
                            if (nl8.m7654p0(str14)) {
                                str14 = null;
                            }
                            if (str14 == null) {
                                return new nq7(new rk5("Missing playlist ID"));
                            }
                            om5Var = om5.f25906j;
                            uc0Var = new uc0(this, nn1Var2, (byte) 8);
                            ii6Var.f14662l = null;
                            ii6Var.f14663m = null;
                            ii6Var.f14664n = null;
                            ii6Var.f14665o = str12;
                            ii6Var.f14666p = null;
                            ii6Var.f14667q = str14;
                            ii6Var.f14668r = j3;
                            ii6Var.f14671u = 6;
                            if (e65.m2782O(om5Var, uc0Var, ii6Var) != ap1Var) {
                                str15 = str12;
                                qo1Var.getClass();
                                b04.m782t(qo1Var);
                                if (!m5713b(j3, str15)) {
                                }
                            }
                        }
                    } else {
                        ii6Var.f14662l = null;
                        ii6Var.f14663m = str3;
                        ii6Var.f14664n = string;
                        ii6Var.f14665o = str4;
                        ii6Var.f14666p = str5;
                        ii6Var.f14668r = j;
                        ii6Var.f14671u = 2;
                        objM8840I = qp4.m8840I(ig9Var, fi6Var2, ii6Var);
                        if (objM8840I != ap1Var) {
                            long j6 = j;
                            str6 = str4;
                            str7 = str5;
                            str8 = string;
                            objM10541n = objM8840I;
                            j2 = j6;
                            qq7Var2 = (qq7) objM10541n;
                            qo1Var.getClass();
                            b04.m782t(qo1Var);
                            if (!m5713b(j2, str6)) {
                                return new nq7(sk5Var);
                            }
                            if (qq7Var2 instanceof nq7) {
                                return qq7Var2;
                            }
                            if (!(qq7Var2 instanceof pq7)) {
                                fr2.m3615n();
                                return null;
                            }
                            String str19 = (String) ((pq7) qq7Var2).f27693a;
                            str5 = str7;
                            str11 = str3;
                            str10 = str6;
                            long j7 = j2;
                            str9 = str19;
                            string = str8;
                            j = j7;
                            tx9 tx9Var4 = this.f16276a;
                            tp1 tp1Var4 = new tp1(str9, str11, string, str5);
                            ii6Var.f14662l = null;
                            ii6Var.f14663m = null;
                            ii6Var.f14664n = null;
                            ii6Var.f14665o = str10;
                            ii6Var.f14666p = null;
                            ii6Var.f14668r = j;
                            ii6Var.f14671u = 3;
                            objM10541n = tx9Var4.m10541n(tp1Var4, ii6Var);
                            if (objM10541n != ap1Var) {
                                j3 = j;
                                str12 = str10;
                                nq7Var2 = new pq7((mi6) objM10541n);
                                qo1Var.getClass();
                                b04.m782t(qo1Var);
                                if (!m5713b(j3, str12)) {
                                    return new nq7(sk5Var);
                                }
                                if (nq7Var2 instanceof nq7) {
                                    return nq7Var2;
                                }
                                if (nq7Var2 instanceof pq7) {
                                    fr2.m3615n();
                                    return null;
                                }
                                str14 = ((mi6) ((pq7) nq7Var2).f27693a).f22275a;
                                if (nl8.m7654p0(str14)) {
                                    str14 = null;
                                }
                                if (str14 == null) {
                                    return new nq7(new rk5("Missing playlist ID"));
                                }
                                om5Var = om5.f25906j;
                                uc0Var = new uc0(this, nn1Var2, (byte) 8);
                                ii6Var.f14662l = null;
                                ii6Var.f14663m = null;
                                ii6Var.f14664n = null;
                                ii6Var.f14665o = str12;
                                ii6Var.f14666p = null;
                                ii6Var.f14667q = str14;
                                ii6Var.f14668r = j3;
                                ii6Var.f14671u = 6;
                                if (e65.m2782O(om5Var, uc0Var, ii6Var) != ap1Var) {
                                    str15 = str12;
                                    qo1Var.getClass();
                                    b04.m782t(qo1Var);
                                    if (!m5713b(j3, str15)) {
                                    }
                                }
                            }
                        }
                    }
                    return ap1Var;
                case 2:
                    j2 = ii6Var.f14668r;
                    str7 = ii6Var.f14666p;
                    str6 = ii6Var.f14665o;
                    str8 = ii6Var.f14664n;
                    str3 = ii6Var.f14663m;
                    yy4.m12769w(objM10541n);
                    qq7Var2 = (qq7) objM10541n;
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    if (!m5713b(j2, str6)) {
                        return new nq7(sk5Var);
                    }
                    if (qq7Var2 instanceof nq7) {
                        return qq7Var2;
                    }
                    if (!(qq7Var2 instanceof pq7)) {
                        fr2.m3615n();
                        return null;
                    }
                    String str110 = (String) ((pq7) qq7Var2).f27693a;
                    str5 = str7;
                    str11 = str3;
                    str10 = str6;
                    long j8 = j2;
                    str9 = str110;
                    string = str8;
                    j = j8;
                    tx9 tx9Var5 = this.f16276a;
                    tp1 tp1Var5 = new tp1(str9, str11, string, str5);
                    ii6Var.f14662l = null;
                    ii6Var.f14663m = null;
                    ii6Var.f14664n = null;
                    ii6Var.f14665o = str10;
                    ii6Var.f14666p = null;
                    ii6Var.f14668r = j;
                    ii6Var.f14671u = 3;
                    objM10541n = tx9Var5.m10541n(tp1Var5, ii6Var);
                    if (objM10541n != ap1Var) {
                        j3 = j;
                        str12 = str10;
                        nq7Var2 = new pq7((mi6) objM10541n);
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        if (!m5713b(j3, str12)) {
                            return new nq7(sk5Var);
                        }
                        if (nq7Var2 instanceof nq7) {
                            return nq7Var2;
                        }
                        if (nq7Var2 instanceof pq7) {
                            fr2.m3615n();
                            return null;
                        }
                        str14 = ((mi6) ((pq7) nq7Var2).f27693a).f22275a;
                        if (nl8.m7654p0(str14)) {
                            str14 = null;
                        }
                        if (str14 == null) {
                            return new nq7(new rk5("Missing playlist ID"));
                        }
                        om5Var = om5.f25906j;
                        uc0Var = new uc0(this, nn1Var2, (byte) 8);
                        ii6Var.f14662l = null;
                        ii6Var.f14663m = null;
                        ii6Var.f14664n = null;
                        ii6Var.f14665o = str12;
                        ii6Var.f14666p = null;
                        ii6Var.f14667q = str14;
                        ii6Var.f14668r = j3;
                        ii6Var.f14671u = 6;
                        if (e65.m2782O(om5Var, uc0Var, ii6Var) != ap1Var) {
                            str15 = str12;
                            qo1Var.getClass();
                            b04.m782t(qo1Var);
                            if (!m5713b(j3, str15)) {
                            }
                        }
                    }
                    return ap1Var;
                case 3:
                    j3 = ii6Var.f14668r;
                    str12 = ii6Var.f14665o;
                    try {
                        yy4.m12769w(objM10541n);
                        nq7Var2 = new pq7((mi6) objM10541n);
                        break;
                    } catch (kd0 e6) {
                        e = e6;
                        nq7Var = new nq7(e.f17620i);
                        nq7Var2 = nq7Var;
                    } catch (IOException unused2) {
                        nq7Var2 = new nq7(qk5.f28926i);
                    } catch (m48 e7) {
                        e = e7;
                        message = e.getMessage();
                        if (message == null) {
                            message = "Unknown serialization error";
                        }
                        nq7Var = new nq7(new rk5(message));
                        nq7Var2 = nq7Var;
                    } catch (m58 e8) {
                        e = e8;
                        str10 = str12;
                        ii6Var.f14662l = null;
                        ii6Var.f14663m = null;
                        ii6Var.f14664n = null;
                        ii6Var.f14665o = str10;
                        ii6Var.f14666p = null;
                        ii6Var.f14668r = j3;
                        ii6Var.f14671u = 5;
                        objM10541n = AbstractC0405kw.m6409a(e.f13224i, null, ii6Var);
                        if (objM10541n != ap1Var) {
                            str13 = str10;
                            nq7Var3 = new nq7((InterfaceC0518ny) objM10541n);
                            nq7 nq7Var6 = nq7Var3;
                            str12 = str13;
                            nq7Var2 = nq7Var6;
                        }
                        return ap1Var;
                    } catch (qa1 e9) {
                        e = e9;
                        str10 = str12;
                        ii6Var.f14662l = null;
                        ii6Var.f14663m = null;
                        ii6Var.f14664n = null;
                        ii6Var.f14665o = str10;
                        ii6Var.f14666p = null;
                        ii6Var.f14668r = j3;
                        ii6Var.f14671u = 4;
                        objM10541n = AbstractC0405kw.m6409a(e.f13224i, null, ii6Var);
                        if (objM10541n != ap1Var) {
                            str13 = str10;
                            nq7Var3 = new nq7((InterfaceC0518ny) objM10541n);
                            nq7 nq7Var7 = nq7Var3;
                            str12 = str13;
                            nq7Var2 = nq7Var7;
                        }
                        return ap1Var;
                    } catch (Exception e10) {
                        e = e10;
                        nq7Var = new nq7(new tk5(e));
                        nq7Var2 = nq7Var;
                    }
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    if (!m5713b(j3, str12)) {
                        return new nq7(sk5Var);
                    }
                    if (nq7Var2 instanceof nq7) {
                        return nq7Var2;
                    }
                    if (nq7Var2 instanceof pq7) {
                        fr2.m3615n();
                        return null;
                    }
                    str14 = ((mi6) ((pq7) nq7Var2).f27693a).f22275a;
                    if (nl8.m7654p0(str14)) {
                        str14 = null;
                    }
                    if (str14 == null) {
                        return new nq7(new rk5("Missing playlist ID"));
                    }
                    om5Var = om5.f25906j;
                    uc0Var = new uc0(this, nn1Var2, (byte) 8);
                    ii6Var.f14662l = null;
                    ii6Var.f14663m = null;
                    ii6Var.f14664n = null;
                    ii6Var.f14665o = str12;
                    ii6Var.f14666p = null;
                    ii6Var.f14667q = str14;
                    ii6Var.f14668r = j3;
                    ii6Var.f14671u = 6;
                    if (e65.m2782O(om5Var, uc0Var, ii6Var) != ap1Var) {
                        str15 = str12;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        if (!m5713b(j3, str15)) {
                        }
                    }
                    return ap1Var;
                case 4:
                    j3 = ii6Var.f14668r;
                    str13 = ii6Var.f14665o;
                    yy4.m12769w(objM10541n);
                    nq7Var3 = new nq7((InterfaceC0518ny) objM10541n);
                    nq7 nq7Var8 = nq7Var3;
                    str12 = str13;
                    nq7Var2 = nq7Var8;
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    if (!m5713b(j3, str12)) {
                        return new nq7(sk5Var);
                    }
                    if (nq7Var2 instanceof nq7) {
                        return nq7Var2;
                    }
                    if (nq7Var2 instanceof pq7) {
                        fr2.m3615n();
                        return null;
                    }
                    str14 = ((mi6) ((pq7) nq7Var2).f27693a).f22275a;
                    if (nl8.m7654p0(str14)) {
                        str14 = null;
                    }
                    if (str14 == null) {
                        return new nq7(new rk5("Missing playlist ID"));
                    }
                    om5Var = om5.f25906j;
                    uc0Var = new uc0(this, nn1Var2, (byte) 8);
                    ii6Var.f14662l = null;
                    ii6Var.f14663m = null;
                    ii6Var.f14664n = null;
                    ii6Var.f14665o = str12;
                    ii6Var.f14666p = null;
                    ii6Var.f14667q = str14;
                    ii6Var.f14668r = j3;
                    ii6Var.f14671u = 6;
                    if (e65.m2782O(om5Var, uc0Var, ii6Var) != ap1Var) {
                        str15 = str12;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        if (!m5713b(j3, str15)) {
                        }
                    }
                    return ap1Var;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    j3 = ii6Var.f14668r;
                    str13 = ii6Var.f14665o;
                    yy4.m12769w(objM10541n);
                    nq7Var3 = new nq7((InterfaceC0518ny) objM10541n);
                    nq7 nq7Var9 = nq7Var3;
                    str12 = str13;
                    nq7Var2 = nq7Var9;
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    if (!m5713b(j3, str12)) {
                        return new nq7(sk5Var);
                    }
                    if (nq7Var2 instanceof nq7) {
                        return nq7Var2;
                    }
                    if (nq7Var2 instanceof pq7) {
                        fr2.m3615n();
                        return null;
                    }
                    str14 = ((mi6) ((pq7) nq7Var2).f27693a).f22275a;
                    if (nl8.m7654p0(str14)) {
                        str14 = null;
                    }
                    if (str14 == null) {
                        return new nq7(new rk5("Missing playlist ID"));
                    }
                    om5Var = om5.f25906j;
                    uc0Var = new uc0(this, nn1Var2, (byte) 8);
                    ii6Var.f14662l = null;
                    ii6Var.f14663m = null;
                    ii6Var.f14664n = null;
                    ii6Var.f14665o = str12;
                    ii6Var.f14666p = null;
                    ii6Var.f14667q = str14;
                    ii6Var.f14668r = j3;
                    ii6Var.f14671u = 6;
                    if (e65.m2782O(om5Var, uc0Var, ii6Var) != ap1Var) {
                        str15 = str12;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        if (!m5713b(j3, str15)) {
                        }
                    }
                    return ap1Var;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    j3 = ii6Var.f14668r;
                    str14 = ii6Var.f14667q;
                    str15 = ii6Var.f14665o;
                    yy4.m12769w(objM10541n);
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    if (!m5713b(j3, str15)) {
                    }
                default:
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (CancellationException e11) {
            throw e11;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5713b(long j, String str) {
        id0 id0Var = this.f16278c;
        return z14.m12812k(id0Var.m5004m(), str) && id0Var.m5005n() == j;
    }
}
