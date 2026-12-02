package p000;

import android.system.ErrnoException;
import android.system.OsConstants;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import javax.net.ssl.SSLException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bm3 implements InterfaceC0626qv {

    /* JADX INFO: renamed from: c */
    public static final xk7 f2933c = new xk7("[0-9a-f]{32}");

    /* JADX INFO: renamed from: d */
    public static final xk7 f2934d = new xk7("[0-9a-f]{64}");

    /* JADX INFO: renamed from: e */
    public static final Set f2935e = r00.m9108q0(new String[]{"Content-Encoding", "Content-Range", "ETag", "Last-Modified", "X-Core-Red", "X-Core-Compressed", "X-Resp-Nonce"});

    /* JADX INFO: renamed from: a */
    public final km3 f2936a;

    /* JADX INFO: renamed from: b */
    public final y73 f2937b;

    public bm3(km3 km3Var) {
        yl3 yl3Var = new yl3(1, null, (byte) 0);
        this.f2936a = km3Var;
        this.f2937b = yl3Var;
    }

    /* JADX INFO: renamed from: c */
    public static final C0664rv m1219c(ck7 ck7Var, ck7 ck7Var2, ak7 ak7Var, InterfaceC0849wv interfaceC0849wv, Integer num) {
        Object obj = ck7Var.f4584i;
        boolean z = obj == EnumC0701sv.f32908m || obj == EnumC0701sv.f32909n;
        return new C0664rv(interfaceC0849wv, (EnumC0701sv) obj, num, (Integer) ck7Var2.f4584i, z ? Long.valueOf(ak7Var.f987i) : null, z ? 65536L : null);
    }

    /* JADX INFO: renamed from: d */
    public static String m1220d(bf3 bf3Var, String str) {
        List listMo5732d = bf3Var.mo5732d(str);
        if (listMo5732d != null) {
            return (String) xb1.m12030J0(listMo5732d);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.InterfaceC0626qv
    /* JADX INFO: renamed from: a */
    public final Object mo132a(C0663ru c0663ru, pn1 pn1Var) {
        zl3 zl3Var;
        if (pn1Var instanceof zl3) {
            zl3Var = (zl3) pn1Var;
            int i = zl3Var.f43535n;
            if ((i & Integer.MIN_VALUE) != 0) {
                zl3Var.f43535n = i - Integer.MIN_VALUE;
            } else {
                zl3Var = new zl3(this, pn1Var);
            }
        } else {
            zl3Var = new zl3(this, pn1Var);
        }
        Object objM1221b = zl3Var.f43533l;
        int i2 = zl3Var.f43535n;
        if (i2 == 0) {
            yy4.m12769w(objM1221b);
            zl3Var.f43535n = 1;
            objM1221b = m1221b(c0663ru, zl3Var);
            Object obj = ap1.f1423i;
            if (objM1221b == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM1221b);
        }
        return ((C0664rv) objM1221b).f31172a;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:74:0x0111  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX INFO: renamed from: b */
    public final Object m1221b(C0663ru c0663ru, pn1 pn1Var) {
        am3 am3Var;
        bm3 bm3Var;
        ck7 ck7Var;
        ck7 ck7Var2;
        ak7 ak7Var;
        Object obj;
        int iIntValue;
        Integer numValueOf = 5;
        if (pn1Var instanceof am3) {
            am3Var = (am3) pn1Var;
            int i = am3Var.f1067q;
            if ((i & Integer.MIN_VALUE) != 0) {
                am3Var.f1067q = i - Integer.MIN_VALUE;
                bm3Var = this;
            } else {
                bm3Var = this;
                am3Var = new am3(bm3Var, pn1Var);
            }
        } else {
            bm3Var = this;
            am3Var = new am3(bm3Var, pn1Var);
        }
        Object objM9501P = am3Var.f1065o;
        int i2 = am3Var.f1067q;
        C0812vv c0812vv = C0812vv.f37602a;
        EnumC0701sv enumC0701sv = EnumC0701sv.f32905j;
        try {
            if (i2 == 0) {
                ck7 ck7VarM7217e = ml1.m7217e(objM9501P);
                ck7VarM7217e.f4584i = enumC0701sv;
                ck7 ck7Var3 = new ck7();
                ak7 ak7Var2 = new ak7();
                try {
                    C0404kv c0404kv = new C0404kv(bm3Var, ck7VarM7217e, c0663ru, ck7Var3, ak7Var2, null);
                    am3Var.f1062l = ck7VarM7217e;
                    am3Var.f1063m = ck7Var3;
                    am3Var.f1064n = ak7Var2;
                    am3Var.f1067q = 1;
                    objM9501P = s05.m9501P(4000L, c0404kv, am3Var);
                    ap1 ap1Var = ap1.f1423i;
                    if (objM9501P == ap1Var) {
                        return ap1Var;
                    }
                    ck7Var = ck7VarM7217e;
                    ck7Var2 = ck7Var3;
                    ak7Var = ak7Var2;
                } catch (Exception e) {
                    e = e;
                    ck7Var = ck7VarM7217e;
                    ck7Var2 = ck7Var3;
                    ak7Var = ak7Var2;
                    obj = ck7Var.f4584i;
                    if (obj != enumC0701sv || obj == EnumC0701sv.f32909n) {
                        iIntValue = 30;
                    } else {
                        Iterator it = d48.m2228I0(d48.m2224E0(new yx4((byte) 29), e), 8).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                numValueOf = null;
                                break;
                            }
                            Throwable th = (Throwable) it.next();
                            if ((th instanceof no3) || (th instanceof dk1) || (th instanceof SocketTimeoutException)) {
                                break;
                            }
                            Integer num = 2;
                            th.getClass();
                            if (th instanceof UnknownHostException) {
                                num = 1;
                            } else if (!(th instanceof ConnectException) && !(th instanceof NoRouteToHostException)) {
                                if (th instanceof SSLException) {
                                    num = 4;
                                } else if (th instanceof ErrnoException) {
                                    int i3 = ((ErrnoException) th).errno;
                                    if (i3 == OsConstants.ECONNRESET) {
                                        num = 3;
                                    } else if (i3 != OsConstants.ECONNREFUSED && i3 != OsConstants.ENETUNREACH && i3 != OsConstants.EHOSTUNREACH) {
                                        if (i3 == OsConstants.ETIMEDOUT) {
                                            num = numValueOf;
                                        } else {
                                            num = null;
                                        }
                                    }
                                } else {
                                    num = null;
                                }
                            }
                            if (num != null) {
                                numValueOf = Integer.valueOf(num.intValue());
                                break;
                            }
                        }
                        iIntValue = numValueOf != null ? numValueOf.intValue() : 24;
                    }
                    return m1219c(ck7Var, ck7Var2, ak7Var, c0812vv, Integer.valueOf(iIntValue));
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ak7Var = am3Var.f1064n;
                ck7Var2 = am3Var.f1063m;
                ck7Var = am3Var.f1062l;
                try {
                    yy4.m12769w(objM9501P);
                } catch (Exception e2) {
                    e = e2;
                    obj = ck7Var.f4584i;
                    if (obj != enumC0701sv) {
                        iIntValue = 30;
                    } else {
                        iIntValue = 30;
                    }
                    return m1219c(ck7Var, ck7Var2, ak7Var, c0812vv, Integer.valueOf(iIntValue));
                }
            }
            C0664rv c0664rv = (C0664rv) objM9501P;
            return c0664rv == null ? m1219c(ck7Var, ck7Var2, ak7Var, c0812vv, numValueOf) : c0664rv;
        } catch (CancellationException e3) {
            throw e3;
        }
    }
}
