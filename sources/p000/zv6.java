package p000;

import java.io.IOException;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zv6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f43983m = 0;

    /* JADX INFO: renamed from: n */
    public byte f43984n;

    /* JADX INFO: renamed from: o */
    public long f43985o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f43986p;

    /* JADX INFO: renamed from: q */
    public Object f43987q;

    /* JADX INFO: renamed from: r */
    public Object f43988r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f43989s;

    /* JADX INFO: renamed from: t */
    public Object f43990t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Object f43991u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv6(l58 l58Var, String str, String str2, e19 e19Var, String str3, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f43987q = l58Var;
        this.f43988r = str;
        this.f43989s = str2;
        this.f43990t = e19Var;
        this.f43991u = str3;
        this.f43986p = j;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f43983m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((zv6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((zv6) mo6u((nn1) obj2, Long.valueOf(((Number) obj).longValue()))).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f43983m;
        Object obj2 = this.f43991u;
        Object obj3 = this.f43989s;
        switch (b) {
            case 0:
                return new zv6((dw6) obj3, (t07) obj2, this.f43986p, nn1Var);
            default:
                zv6 zv6Var = new zv6((l58) this.f43987q, (String) this.f43988r, (String) obj3, (e19) this.f43990t, (String) obj2, this.f43986p, nn1Var);
                zv6Var.f43985o = ((Number) obj).longValue();
                return zv6Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0269  */
    /* JADX WARN: Code duplicated, block: B:140:0x0317 A[Catch: all -> 0x0366, TryCatch #4 {all -> 0x0366, blocks: (B:138:0x0311, B:140:0x0317, B:141:0x031c, B:145:0x0334, B:146:0x0338, B:134:0x02ed, B:136:0x02fe), top: B:158:0x02ed }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0331  */
    /* JADX WARN: Code duplicated, block: B:145:0x0334 A[Catch: all -> 0x0366, TryCatch #4 {all -> 0x0366, blocks: (B:138:0x0311, B:140:0x0317, B:141:0x031c, B:145:0x0334, B:146:0x0338, B:134:0x02ed, B:136:0x02fe), top: B:158:0x02ed }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0362  */
    /* JADX WARN: Code duplicated, block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x014b  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:95:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:96:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:98:0x01cc  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        long j;
        dw6 dw6Var;
        xf5 xf5Var;
        t07 t07Var;
        Object objM2585d;
        xf5 xf5Var2;
        xw6 xw6Var;
        Long l;
        xw6 xw6Var2;
        jx1 jx1Var;
        String str;
        xv6 xv6Var;
        long j2;
        long j3;
        Object objM12949g;
        Object nq7Var;
        Object obj2;
        Object objM10559t;
        Object nq7Var2;
        Object objM6409a;
        Object objM6409a2;
        String message;
        w69 w69Var;
        n56 n56Var;
        byte b = this.f43983m;
        ap1 ap1Var = ap1.f1423i;
        long j4 = this.f43986p;
        Object obj3 = this.f43991u;
        Object obj4 = this.f43989s;
        switch (b) {
            case 0:
                byte b2 = this.f43984n;
                try {
                    if (b2 != 0) {
                        if (b2 != 1) {
                            if (b2 != 2) {
                                if (b2 != 3) {
                                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                xf5Var2 = (xf5) this.f43987q;
                                try {
                                    yy4.m12769w(obj);
                                } catch (Throwable th) {
                                    th = th;
                                }
                                break;
                            } else {
                                long j5 = this.f43985o;
                                t07Var = (t07) this.f43990t;
                                dw6Var = (dw6) this.f43988r;
                                xf5 xf5Var3 = (xf5) this.f43987q;
                                try {
                                    yy4.m12769w(obj);
                                    xf5Var = xf5Var3;
                                    j = j5;
                                    objM2585d = obj;
                                    xw6Var = (xw6) objM2585d;
                                    if (xw6Var == null) {
                                        xw6Var = new xw6(0L);
                                    }
                                    long jMax = Math.max(xw6Var.f40991b, j);
                                    l = new Long(xw6Var.f40992c);
                                    if (l.longValue() <= j) {
                                        l = null;
                                    }
                                    xw6Var2 = new xw6(xw6Var.f40990a, jMax, l != null ? l.longValue() : 0L);
                                    dw6Var.f6804s.put(t07Var.f33186c, xw6Var2);
                                    jx1Var = dw6Var.f6790e;
                                    str = t07Var.f33186c;
                                    xv6Var = new xv6(dw6Var, t07Var, (byte) 1);
                                    this.f43987q = xf5Var;
                                    this.f43988r = null;
                                    this.f43990t = null;
                                    this.f43984n = (byte) 3;
                                    if (jx1Var.m5891b(str, xw6Var2, xv6Var, this) != ap1Var) {
                                        return ap1Var;
                                    }
                                    xf5Var2 = xf5Var;
                                } catch (Throwable th2) {
                                    th = th2;
                                    xf5Var2 = xf5Var3;
                                }
                            }
                            xf5Var2.mo11013g(null);
                            throw th;
                        }
                        j = this.f43985o;
                        t07Var = (t07) this.f43990t;
                        dw6Var = (dw6) this.f43988r;
                        xf5Var = (xf5) this.f43987q;
                        yy4.m12769w(obj);
                        xf5Var = xf5Var2;
                        xf5Var.mo11013g(null);
                        return dc9.f5870a;
                    }
                    yy4.m12769w(obj);
                    dw6 dw6Var2 = (dw6) obj4;
                    xf5 xf5Var4 = dw6Var2.f6803r;
                    t07 t07Var2 = (t07) obj3;
                    this.f43987q = xf5Var4;
                    this.f43988r = dw6Var2;
                    this.f43990t = t07Var2;
                    this.f43985o = j4;
                    this.f43984n = (byte) 1;
                    if (xf5Var4.mo11012f(this) == ap1Var) {
                        return ap1Var;
                    }
                    j = j4;
                    dw6Var = dw6Var2;
                    xf5Var = xf5Var4;
                    t07Var = t07Var2;
                    dw6Var.getClass();
                    if (z14.m12812k(dw6Var.f6787b.f32186i.getValue(), t07Var)) {
                        String str2 = t07Var.f33186c;
                        this.f43987q = xf5Var;
                        this.f43988r = dw6Var;
                        this.f43990t = t07Var;
                        this.f43985o = j;
                        this.f43984n = (byte) 2;
                        objM2585d = dw6Var.m2585d(str2, this);
                        if (objM2585d == ap1Var) {
                            return ap1Var;
                        }
                        xw6Var = (xw6) objM2585d;
                        if (xw6Var == null) {
                            xw6Var = new xw6(0L);
                        }
                        long jMax2 = Math.max(xw6Var.f40991b, j);
                        l = new Long(xw6Var.f40992c);
                        if (l.longValue() <= j) {
                            l = null;
                        }
                        if (l != null) {
                        }
                        xw6Var2 = new xw6(xw6Var.f40990a, jMax2, l != null ? l.longValue() : 0L);
                        dw6Var.f6804s.put(t07Var.f33186c, xw6Var2);
                        jx1Var = dw6Var.f6790e;
                        str = t07Var.f33186c;
                        xv6Var = new xv6(dw6Var, t07Var, (byte) 1);
                        this.f43987q = xf5Var;
                        this.f43988r = null;
                        this.f43990t = null;
                        this.f43984n = (byte) 3;
                        if (jx1Var.m5891b(str, xw6Var2, xv6Var, this) != ap1Var) {
                            return ap1Var;
                        }
                        xf5Var2 = xf5Var;
                        xf5Var = xf5Var2;
                    }
                    xf5Var.mo11013g(null);
                    return dc9.f5870a;
                } catch (Throwable th3) {
                    th = th3;
                    xf5Var2 = xf5Var;
                }
                break;
            default:
                String str3 = (String) obj3;
                String str4 = (String) this.f43988r;
                String str5 = (String) obj4;
                l58 l58Var = (l58) this.f43987q;
                dz3 dz3Var = l58Var.f19168b;
                w73 w73Var = l58Var.f19173g;
                long j6 = this.f43985o;
                byte b3 = this.f43984n;
                qk5 qk5Var = qk5.f28926i;
                try {
                    if (b3 != 0) {
                        if (b3 == 1) {
                            yy4.m12769w(obj);
                            j3 = j6;
                            objM12949g = obj;
                            j2 = j4;
                        } else {
                            if (b3 == 2) {
                                try {
                                    yy4.m12769w(obj);
                                    objM10559t = obj;
                                    obj2 = obj4;
                                    j3 = j6;
                                    j2 = j4;
                                    nq7Var2 = new pq7((w69) objM10559t);
                                    break;
                                } catch (kd0 e) {
                                    e = e;
                                    obj2 = obj4;
                                    j3 = j6;
                                    j2 = j4;
                                    nq7Var2 = new nq7(e.f17620i);
                                } catch (IOException unused) {
                                    obj2 = obj4;
                                    j3 = j6;
                                    j2 = j4;
                                    nq7Var = new nq7(qk5Var);
                                    if (!(nq7Var instanceof nq7)) {
                                        if (nq7Var instanceof pq7) {
                                            fr2.m3615n();
                                            return null;
                                        }
                                        qo1 qo1Var = this.f27540j;
                                        qo1Var.getClass();
                                        b04.m782t(qo1Var);
                                        w69Var = (w69) ((pq7) nq7Var).f27693a;
                                        if (l58Var.m6570r(j2, str4)) {
                                            nq7Var = new nq7(sk5.f32500i);
                                        } else {
                                            if (nl8.m7654p0(w69Var.f38305a)) {
                                            }
                                            nq7Var = new nq7(new rk5("Invalid effect stream response"));
                                        }
                                    }
                                    return nq7Var;
                                } catch (m48 e2) {
                                    e = e2;
                                    obj2 = obj4;
                                    j3 = j6;
                                    j2 = j4;
                                    message = e.getMessage();
                                    if (message == null) {
                                        message = "Unknown serialization error";
                                    }
                                    nq7Var2 = new nq7(new rk5(message));
                                } catch (m58 e3) {
                                    e = e3;
                                    obj2 = obj4;
                                    j3 = j6;
                                    j2 = j4;
                                    this.f43985o = j3;
                                    this.f43984n = (byte) 4;
                                    objM6409a2 = AbstractC0405kw.m6409a(e.f13224i, null, this);
                                    if (objM6409a2 == ap1Var) {
                                        return ap1Var;
                                    }
                                    nq7Var2 = new nq7((InterfaceC0518ny) objM6409a2);
                                } catch (qa1 e4) {
                                    e = e4;
                                    obj2 = obj4;
                                    j3 = j6;
                                    j2 = j4;
                                    this.f43985o = j3;
                                    this.f43984n = (byte) 3;
                                    objM6409a = AbstractC0405kw.m6409a(e.f13224i, null, this);
                                    if (objM6409a == ap1Var) {
                                        return ap1Var;
                                    }
                                    nq7Var2 = new nq7((InterfaceC0518ny) objM6409a);
                                } catch (Exception e5) {
                                    e = e5;
                                    obj2 = obj4;
                                    j3 = j6;
                                    j2 = j4;
                                    nq7Var2 = new nq7(new tk5(e));
                                }
                                nq7Var = nq7Var2;
                                if (!(nq7Var instanceof nq7)) {
                                    if (nq7Var instanceof pq7) {
                                        qo1 qo1Var2 = this.f27540j;
                                        qo1Var2.getClass();
                                        b04.m782t(qo1Var2);
                                        w69Var = (w69) ((pq7) nq7Var).f27693a;
                                        if (l58Var.m6570r(j2, str4)) {
                                            nq7Var = new nq7(sk5.f32500i);
                                        } else {
                                            if (nl8.m7654p0(w69Var.f38305a)) {
                                            }
                                            nq7Var = new nq7(new rk5("Invalid effect stream response"));
                                        }
                                    } else {
                                        fr2.m3615n();
                                    }
                                }
                                return nq7Var;
                            }
                            if (b3 == 3) {
                                yy4.m12769w(obj);
                                objM6409a = obj;
                                obj2 = obj4;
                                j3 = j6;
                                j2 = j4;
                                nq7Var2 = new nq7((InterfaceC0518ny) objM6409a);
                                nq7Var = nq7Var2;
                                if (!(nq7Var instanceof nq7)) {
                                    if (nq7Var instanceof pq7) {
                                        qo1 qo1Var3 = this.f27540j;
                                        qo1Var3.getClass();
                                        b04.m782t(qo1Var3);
                                        w69Var = (w69) ((pq7) nq7Var).f27693a;
                                        if (l58Var.m6570r(j2, str4)) {
                                            nq7Var = new nq7(sk5.f32500i);
                                        } else {
                                            if (nl8.m7654p0(w69Var.f38305a)) {
                                            }
                                            nq7Var = new nq7(new rk5("Invalid effect stream response"));
                                        }
                                    } else {
                                        fr2.m3615n();
                                    }
                                }
                                return nq7Var;
                            }
                            if (b3 == 4) {
                                yy4.m12769w(obj);
                                objM6409a2 = obj;
                                obj2 = obj4;
                                j3 = j6;
                                j2 = j4;
                                nq7Var2 = new nq7((InterfaceC0518ny) objM6409a2);
                                nq7Var = nq7Var2;
                                if (!(nq7Var instanceof nq7)) {
                                    if (nq7Var instanceof pq7) {
                                        qo1 qo1Var4 = this.f27540j;
                                        qo1Var4.getClass();
                                        b04.m782t(qo1Var4);
                                        w69Var = (w69) ((pq7) nq7Var).f27693a;
                                        if (l58Var.m6570r(j2, str4)) {
                                            nq7Var = new nq7(sk5.f32500i);
                                        } else {
                                            if (nl8.m7654p0(w69Var.f38305a) && z14.m12812k(w69Var.f38306b, str5)) {
                                                n56 n56Var2 = new n56(w69Var.f38305a, w69Var.f38307c, w69Var.f38309e, w69Var.f38310f, w69Var.f38311g, w69Var.f38312h, w69Var.f38313i, (Long) l58Var.f19174h.mo240b(), w69Var.f38315k, null, false, 3200);
                                                if (((Boolean) w73Var.mo240b()).booleanValue()) {
                                                    n56Var = n56Var2;
                                                } else {
                                                    String str6 = (String) this.f43988r;
                                                    String str7 = (String) obj2;
                                                    xk7 xk7Var = db6.f5817a;
                                                    String str8 = w69Var.f38305a;
                                                    long jMin = w69Var.f38308d;
                                                    if (nl8.m7641c0(nl8.m7634G0(str8, '?'), "/telegram/stream/", true)) {
                                                        jMin = Math.min(jMin, 240L);
                                                    }
                                                    dz3.m2683z(dz3Var, str6, str7, null, n56Var2, jMin, (e19) this.f43990t, null, j3, 64);
                                                    n56Var = n56Var2;
                                                }
                                                return new pq7(n56Var);
                                            }
                                            nq7Var = new nq7(new rk5("Invalid effect stream response"));
                                        }
                                    } else {
                                        fr2.m3615n();
                                    }
                                }
                                return nq7Var;
                            }
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                    yy4.m12769w(obj);
                    n56 n56VarM2681n = dz3.m2681n(dz3Var, (String) this.f43988r, (String) obj4, null, (e19) this.f43990t, null, j6, 16);
                    if (n56VarM2681n == null || ((Boolean) w73Var.mo240b()).booleanValue()) {
                        j2 = j4;
                    } else {
                        j2 = j4;
                        if (!l58Var.m6570r(j2, str4)) {
                            return new pq7(n56VarM2681n);
                        }
                    }
                    if (((Boolean) w73Var.mo240b()).booleanValue()) {
                        return new nq7(qk5Var);
                    }
                    zg5 zg5Var = l58Var.f19172f;
                    j3 = j6;
                    this.f43985o = j3;
                    this.f43984n = (byte) 1;
                    objM12949g = zg5Var.m12949g(str5, str3, this);
                    if (objM12949g == ap1Var) {
                        return ap1Var;
                    }
                    nq7Var = (qq7) objM12949g;
                    if (nq7Var == null) {
                        try {
                            tx9 tx9Var = l58Var.f19167a;
                            String strM6554a = l58Var.m6554a();
                            this.f43985o = j3;
                            obj2 = obj4;
                            try {
                                this.f43984n = (byte) 2;
                                objM10559t = tx9Var.m10559t(str5, str3, strM6554a, this);
                                if (objM10559t == ap1Var) {
                                    return ap1Var;
                                }
                                nq7Var2 = new pq7((w69) objM10559t);
                            } catch (kd0 e6) {
                                e = e6;
                                nq7Var2 = new nq7(e.f17620i);
                            } catch (IOException unused2) {
                                nq7Var = new nq7(qk5Var);
                                if (!(nq7Var instanceof nq7)) {
                                    if (nq7Var instanceof pq7) {
                                        fr2.m3615n();
                                        return null;
                                    }
                                    qo1 qo1Var5 = this.f27540j;
                                    qo1Var5.getClass();
                                    b04.m782t(qo1Var5);
                                    w69Var = (w69) ((pq7) nq7Var).f27693a;
                                    if (l58Var.m6570r(j2, str4)) {
                                        nq7Var = new nq7(sk5.f32500i);
                                    } else {
                                        if (nl8.m7654p0(w69Var.f38305a)) {
                                        }
                                        nq7Var = new nq7(new rk5("Invalid effect stream response"));
                                    }
                                }
                                return nq7Var;
                            } catch (m48 e7) {
                                e = e7;
                                message = e.getMessage();
                                if (message == null) {
                                    message = "Unknown serialization error";
                                }
                                nq7Var2 = new nq7(new rk5(message));
                            } catch (m58 e8) {
                                e = e8;
                                this.f43985o = j3;
                                this.f43984n = (byte) 4;
                                objM6409a2 = AbstractC0405kw.m6409a(e.f13224i, null, this);
                                if (objM6409a2 == ap1Var) {
                                    return ap1Var;
                                }
                                nq7Var2 = new nq7((InterfaceC0518ny) objM6409a2);
                            } catch (qa1 e9) {
                                e = e9;
                                this.f43985o = j3;
                                this.f43984n = (byte) 3;
                                objM6409a = AbstractC0405kw.m6409a(e.f13224i, null, this);
                                if (objM6409a == ap1Var) {
                                    return ap1Var;
                                }
                                nq7Var2 = new nq7((InterfaceC0518ny) objM6409a);
                            } catch (Exception e10) {
                                e = e10;
                                nq7Var2 = new nq7(new tk5(e));
                            }
                        } catch (kd0 e11) {
                            e = e11;
                            obj2 = obj4;
                            nq7Var2 = new nq7(e.f17620i);
                        } catch (IOException unused3) {
                            obj2 = obj4;
                            nq7Var = new nq7(qk5Var);
                            if (!(nq7Var instanceof nq7)) {
                                if (nq7Var instanceof pq7) {
                                    fr2.m3615n();
                                    return null;
                                }
                                qo1 qo1Var6 = this.f27540j;
                                qo1Var6.getClass();
                                b04.m782t(qo1Var6);
                                w69Var = (w69) ((pq7) nq7Var).f27693a;
                                if (l58Var.m6570r(j2, str4)) {
                                    nq7Var = new nq7(sk5.f32500i);
                                } else {
                                    if (nl8.m7654p0(w69Var.f38305a)) {
                                    }
                                    nq7Var = new nq7(new rk5("Invalid effect stream response"));
                                }
                            }
                            return nq7Var;
                        } catch (m48 e12) {
                            e = e12;
                            obj2 = obj4;
                            message = e.getMessage();
                            if (message == null) {
                                message = "Unknown serialization error";
                            }
                            nq7Var2 = new nq7(new rk5(message));
                        } catch (m58 e13) {
                            e = e13;
                            obj2 = obj4;
                            this.f43985o = j3;
                            this.f43984n = (byte) 4;
                            objM6409a2 = AbstractC0405kw.m6409a(e.f13224i, null, this);
                            if (objM6409a2 == ap1Var) {
                                return ap1Var;
                            }
                            nq7Var2 = new nq7((InterfaceC0518ny) objM6409a2);
                        } catch (qa1 e14) {
                            e = e14;
                            obj2 = obj4;
                            this.f43985o = j3;
                            this.f43984n = (byte) 3;
                            objM6409a = AbstractC0405kw.m6409a(e.f13224i, null, this);
                            if (objM6409a == ap1Var) {
                                return ap1Var;
                            }
                            nq7Var2 = new nq7((InterfaceC0518ny) objM6409a);
                        } catch (Exception e15) {
                            e = e15;
                            obj2 = obj4;
                            nq7Var2 = new nq7(new tk5(e));
                        }
                        nq7Var = nq7Var2;
                        break;
                    } else {
                        obj2 = obj4;
                    }
                    if (!(nq7Var instanceof nq7)) {
                        if (nq7Var instanceof pq7) {
                            fr2.m3615n();
                            return null;
                        }
                        qo1 qo1Var7 = this.f27540j;
                        qo1Var7.getClass();
                        b04.m782t(qo1Var7);
                        w69Var = (w69) ((pq7) nq7Var).f27693a;
                        if (l58Var.m6570r(j2, str4)) {
                            nq7Var = new nq7(sk5.f32500i);
                        } else {
                            if (nl8.m7654p0(w69Var.f38305a)) {
                            }
                            nq7Var = new nq7(new rk5("Invalid effect stream response"));
                        }
                    }
                    return nq7Var;
                } catch (CancellationException e16) {
                    throw e16;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv6(dw6 dw6Var, t07 t07Var, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f43989s = dw6Var;
        this.f43991u = t07Var;
        this.f43986p = j;
    }
}
