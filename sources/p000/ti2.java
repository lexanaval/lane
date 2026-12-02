package p000;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ti2 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f33975m = 1;

    /* JADX INFO: renamed from: n */
    public long f33976n;

    /* JADX INFO: renamed from: o */
    public byte f33977o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f33978p;

    /* JADX INFO: renamed from: q */
    public Object f33979q;

    /* JADX INFO: renamed from: r */
    public Object f33980r;

    /* JADX INFO: renamed from: s */
    public Object f33981s;

    /* JADX INFO: renamed from: t */
    public Object f33982t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Object f33983u;

    /* JADX INFO: renamed from: v */
    public Object f33984v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ Object f33985w;

    /* JADX INFO: renamed from: x */
    public Object f33986x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ Object f33987y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti2(wo6 wo6Var, jk4 jk4Var, String str, long j, C0561p3 c0561p3, String str2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f33983u = wo6Var;
        this.f33984v = jk4Var;
        this.f33985w = str;
        this.f33978p = j;
        this.f33986x = c0561p3;
        this.f33987y = str2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f33975m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((ti2) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f33975m;
        Object obj2 = this.f33987y;
        Object obj3 = this.f33985w;
        Object obj4 = this.f33983u;
        switch (b) {
            case 0:
                return new ti2((zi2) this.f33981s, (fh2) obj4, (t07) obj3, this.f33978p, (rg2) obj2, nn1Var);
            default:
                return new ti2((wo6) obj4, (jk4) this.f33984v, (String) obj3, this.f33978p, (C0561p3) this.f33986x, (String) obj2, nn1Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        zi2 zi2Var;
        t07 t07Var;
        rg2 rg2Var;
        fh2 fh2Var;
        xf5 xf5Var;
        long j;
        xf5 xf5Var2;
        Object objM12973c;
        Object nq7Var;
        Object objM6409a;
        Object objM6409a2;
        long j2;
        String str;
        wo6 wo6Var;
        String str2;
        C0561p3 c0561p3;
        Object objM12313e;
        byte b = this.f33975m;
        Object obj2 = this.f33987y;
        Object obj3 = this.f33985w;
        Object obj4 = this.f33983u;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                byte b2 = this.f33977o;
                try {
                    if (b2 == 0) {
                        yy4.m12769w(obj);
                        zi2Var = (zi2) this.f33981s;
                        xf5 xf5Var3 = zi2Var.f43418m;
                        fh2 fh2Var2 = (fh2) obj4;
                        t07Var = (t07) obj3;
                        rg2 rg2Var2 = (rg2) obj2;
                        this.f33979q = xf5Var3;
                        this.f33980r = zi2Var;
                        this.f33982t = fh2Var2;
                        this.f33984v = t07Var;
                        this.f33986x = rg2Var2;
                        long j3 = this.f33978p;
                        this.f33976n = j3;
                        this.f33977o = (byte) 1;
                        if (xf5Var3.mo11012f(this) == ap1Var) {
                            return ap1Var;
                        }
                        rg2Var = rg2Var2;
                        fh2Var = fh2Var2;
                        xf5Var = xf5Var3;
                        j = j3;
                    } else {
                        if (b2 != 1) {
                            if (b2 != 2) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            xf5Var2 = (xf5) this.f33979q;
                            try {
                                yy4.m12769w(obj);
                                objM12973c = obj;
                                qq7 qq7Var = (qq7) objM12973c;
                                xf5Var2.mo11013g(null);
                                return qq7Var;
                            } catch (Throwable th) {
                                th = th;
                                xf5Var2.mo11013g(null);
                                throw th;
                            }
                        }
                        long j4 = this.f33976n;
                        rg2 rg2Var3 = (rg2) this.f33986x;
                        t07 t07Var2 = (t07) this.f33984v;
                        fh2 fh2Var3 = (fh2) this.f33982t;
                        zi2 zi2Var2 = (zi2) this.f33980r;
                        xf5Var = (xf5) this.f33979q;
                        yy4.m12769w(obj);
                        rg2Var = rg2Var3;
                        t07Var = t07Var2;
                        fh2Var = fh2Var3;
                        j = j4;
                        zi2Var = zi2Var2;
                    }
                    this.f33979q = xf5Var;
                    this.f33980r = null;
                    this.f33982t = null;
                    this.f33984v = null;
                    this.f33986x = null;
                    this.f33977o = (byte) 2;
                    Set set = zi2.f43405q;
                    objM12973c = zi2Var.m12973c(fh2Var, t07Var, j, rg2Var, this);
                    if (objM12973c == ap1Var) {
                        return ap1Var;
                    }
                    xf5Var2 = xf5Var;
                    qq7 qq7Var2 = (qq7) objM12973c;
                    xf5Var2.mo11013g(null);
                    return qq7Var2;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2 = xf5Var;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            default:
                byte b3 = this.f33977o;
                try {
                    if (b3 != 0) {
                        if (b3 == 1) {
                            long j5 = this.f33976n;
                            str2 = (String) this.f33982t;
                            c0561p3 = (C0561p3) this.f33981s;
                            String str3 = (String) this.f33980r;
                            wo6 wo6Var2 = (wo6) this.f33979q;
                            yy4.m12769w(obj);
                            str = str3;
                            wo6Var = wo6Var2;
                            j2 = j5;
                        } else {
                            if (b3 != 2) {
                                if (b3 == 3) {
                                    yy4.m12769w(obj);
                                    objM6409a = obj;
                                    nq7Var = new nq7((InterfaceC0518ny) objM6409a);
                                    return nq7Var;
                                }
                                if (b3 != 4) {
                                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                yy4.m12769w(obj);
                                objM6409a2 = obj;
                                nq7Var = new nq7((InterfaceC0518ny) objM6409a2);
                                return nq7Var;
                            }
                            wo6Var = (wo6) this.f33979q;
                            yy4.m12769w(obj);
                            objM12313e = obj;
                        }
                        wo6Var.f39071s = null;
                        nq7Var = new pq7(dc9.f5870a);
                        return nq7Var;
                    }
                    yy4.m12769w(obj);
                    wo6 wo6Var3 = (wo6) obj4;
                    jk4 jk4Var = (jk4) this.f33984v;
                    String str4 = (String) obj3;
                    long j6 = this.f33978p;
                    C0561p3 c0561p4 = (C0561p3) this.f33986x;
                    String str5 = (String) obj2;
                    ig9 ig9Var = wo6Var3.f39055c;
                    this.f33979q = wo6Var3;
                    this.f33980r = str4;
                    this.f33981s = c0561p4;
                    this.f33982t = str5;
                    this.f33976n = j6;
                    this.f33977o = (byte) 1;
                    j2 = j6;
                    if (ig9Var.f14560j.m7627s(jk4Var, false, str4, j2, this) == ap1Var) {
                        return ap1Var;
                    }
                    str = str4;
                    wo6Var = wo6Var3;
                    str2 = str5;
                    c0561p3 = c0561p4;
                    if (wo6.m11616O(wo6Var, str, j2)) {
                        xs7 xs7Var = wo6Var.f39056d;
                        String str6 = c0561p3.f26708c;
                        this.f33979q = wo6Var;
                        this.f33980r = null;
                        this.f33981s = null;
                        this.f33982t = null;
                        this.f33977o = (byte) 2;
                        objM12313e = xs7Var.m12313e(str6, str2, this);
                        if (objM12313e == ap1Var) {
                            return ap1Var;
                        }
                        wo6Var.f39071s = null;
                    }
                    nq7Var = new pq7(dc9.f5870a);
                    break;
                } catch (CancellationException e) {
                    throw e;
                } catch (kd0 e2) {
                    nq7Var = new nq7(e2.f17620i);
                } catch (IOException unused) {
                    return new nq7(qk5.f28926i);
                } catch (m48 e3) {
                    String message = e3.getMessage();
                    if (message == null) {
                        message = "Unknown serialization error";
                    }
                    nq7Var = new nq7(new rk5(message));
                } catch (m58 e4) {
                    this.f33979q = null;
                    this.f33980r = null;
                    this.f33981s = null;
                    this.f33982t = null;
                    this.f33977o = (byte) 4;
                    objM6409a2 = AbstractC0405kw.m6409a(e4.f13224i, null, this);
                    if (objM6409a2 == ap1Var) {
                        return ap1Var;
                    }
                } catch (qa1 e5) {
                    this.f33979q = null;
                    this.f33980r = null;
                    this.f33981s = null;
                    this.f33982t = null;
                    this.f33977o = (byte) 3;
                    objM6409a = AbstractC0405kw.m6409a(e5.f13224i, null, this);
                    if (objM6409a == ap1Var) {
                        return ap1Var;
                    }
                } catch (Exception e6) {
                    nq7Var = new nq7(new tk5(e6));
                }
                return nq7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti2(zi2 zi2Var, fh2 fh2Var, t07 t07Var, long j, rg2 rg2Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f33981s = zi2Var;
        this.f33983u = fh2Var;
        this.f33985w = t07Var;
        this.f33978p = j;
        this.f33987y = rg2Var;
    }
}
