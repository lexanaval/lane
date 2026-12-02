package p000;

import android.content.Context;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class db2 implements nt2, AutoCloseable {

    /* JADX INFO: renamed from: i */
    public final so1 f5793i;

    /* JADX INFO: renamed from: j */
    public final rp8 f5794j;

    /* JADX INFO: renamed from: k */
    public final xf5 f5795k;

    public db2(hz5 hz5Var) {
        f22 f22Var = p92.f26968a;
        b12 b12Var = b12.f1947k;
        b12Var.getClass();
        this.f5793i = b12Var;
        this.f5794j = new rp8(new C0083c6(hz5Var, (byte) 27));
        this.f5795k = new xf5();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        cf7 cf7Var;
        rp8 rp8Var = this.f5794j;
        if (!rp8Var.mo3196a() || (cf7Var = (cf7) rp8Var.getValue()) == null) {
            return;
        }
        try {
            wv8.m11690i(cf7Var.f4205c);
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    @Override // p000.nt2
    /* JADX INFO: renamed from: f */
    public final ot2 mo2287f(Object obj, yu5 yu5Var, ff7 ff7Var) {
        rd9 rd9Var = (rd9) obj;
        rd9Var.getClass();
        String str = rd9Var.f30338c;
        yu5Var.getClass();
        if (!yu5Var.f42374h.f38104i || yu5Var.f42371e != null) {
            return null;
        }
        if (z14.m12812k(str, "https") || z14.m12812k(str, "http")) {
            return new q21(this, rd9Var, (byte) 2);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m2288g(Context context, ff7 ff7Var, cf7 cf7Var, cf7 cf7Var2, String str, pn1 pn1Var) {
        bb2 bb2Var;
        bf7 bf7Var;
        Throwable th;
        Boolean bool;
        Long l;
        bf7 bf7Var2;
        Throwable th2;
        Boolean bool2;
        Throwable th3;
        Long l2;
        if (pn1Var instanceof bb2) {
            bb2Var = (bb2) pn1Var;
            int i = bb2Var.f2411s;
            if ((i & Integer.MIN_VALUE) != 0) {
                bb2Var.f2411s = i - Integer.MIN_VALUE;
            } else {
                bb2Var = new bb2(this, pn1Var);
            }
        } else {
            bb2Var = new bb2(this, pn1Var);
        }
        Object obj = bb2Var.f2409q;
        int i2 = bb2Var.f2411s;
        if (i2 == 0) {
            yy4.m12769w(obj);
            bf7 bf7VarM1721b = cf7Var.m1721b(str);
            if (bf7VarM1721b == null) {
                return Boolean.FALSE;
            }
            try {
                au2 au2VarMo3974B = cf7Var.f4204b.mo3974B(bf7VarM1721b.m1155f());
                if (au2VarMo3974B == null || (l = (Long) au2VarMo3974B.f1682e) == null) {
                    bool = Boolean.FALSE;
                } else {
                    long jLongValue = l.longValue();
                    if (1 > jLongValue || jLongValue >= 8388609) {
                        bool = Boolean.FALSE;
                    } else {
                        yq3 yq3Var = new yq3(context);
                        yq3Var.f42225c = bf7VarM1721b.m1155f();
                        yq3Var.f42237o = new mf7(du4.m2546f(128, 128));
                        yq3Var.f42234l = w41.f38102n;
                        br3 br3VarM12708a = yq3Var.m12708a();
                        bb2Var.f2404l = cf7Var;
                        bb2Var.f2405m = cf7Var2;
                        bb2Var.f2406n = str;
                        bb2Var.f2407o = bf7VarM1721b;
                        bb2Var.f2408p = bf7VarM1721b;
                        bb2Var.f2411s = 1;
                        Object objM3494b = ff7Var.m3494b(br3VarM12708a, bb2Var);
                        Object obj2 = ap1.f1423i;
                        if (objM3494b == obj2) {
                            return obj2;
                        }
                        bf7Var2 = bf7VarM1721b;
                        obj = objM3494b;
                        bf7Var = bf7Var2;
                    }
                }
                kf2.m6232l(bf7VarM1721b, null);
                return bool;
            } catch (Throwable th4) {
                bf7Var = bf7VarM1721b;
                th = th4;
                throw th;
            }
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        bf7Var = bb2Var.f2408p;
        bf7Var2 = bb2Var.f2407o;
        str = bb2Var.f2406n;
        cf7Var2 = bb2Var.f2405m;
        cf7Var = bb2Var.f2404l;
        try {
            yy4.m12769w(obj);
        } catch (Throwable th5) {
            th = th5;
            try {
                throw th;
            } catch (Throwable th6) {
                kf2.m6232l(bf7Var, th);
                throw th6;
            }
        }
        if (obj instanceof wn8) {
            rg2 rg2VarM1720a = cf7Var2.m1720a(str);
            o64 o64Var = cf7Var2.f4204b;
            if (rg2VarM1720a == null) {
                bool2 = Boolean.FALSE;
            } else {
                try {
                    ze8 ze8VarMo3977K = cf7Var.f4204b.mo3977K(bf7Var2.m1155f());
                    try {
                        hz5 hz5VarM2280b = ((d92) rg2VarM1720a.f30433j).m2280b(1);
                        o64Var.getClass();
                        hz5VarM2280b.getClass();
                        te7 te7Var = new te7(o64Var.mo3976J(hz5VarM2280b, false));
                        try {
                            l2 = new Long(te7Var.m10270j(ze8VarMo3977K));
                            try {
                                te7Var.close();
                                th3 = null;
                            } catch (Throwable th7) {
                                th3 = th7;
                            }
                        } catch (Throwable th8) {
                            try {
                                te7Var.close();
                            } catch (Throwable th9) {
                                kf2.m6228h(th8, th9);
                            }
                            th3 = th8;
                            l2 = null;
                        }
                        if (th3 != null) {
                            throw th3;
                        }
                        z14.m12818q(l2.longValue());
                        try {
                            ((jz3) ze8VarMo3977K).close();
                            th2 = null;
                        } catch (Throwable th10) {
                            th2 = th10;
                        }
                        if (th2 != null) {
                            throw th2;
                        }
                        hz5 hz5VarM2280b2 = ((d92) rg2VarM1720a.f30433j).m2280b(0);
                        o64Var.getClass();
                        hz5VarM2280b2.getClass();
                        ((tv5) o64Var.mo3976J(hz5VarM2280b2, false)).close();
                        qo1 qo1Var = bb2Var.f27540j;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        ((d92) rg2VarM1720a.f30433j).m2279a(true);
                        bool2 = Boolean.TRUE;
                    } catch (Throwable th11) {
                        try {
                            ((jz3) ze8VarMo3977K).close();
                        } catch (Throwable th12) {
                            kf2.m6228h(th11, th12);
                        }
                        th2 = th11;
                    }
                } catch (Throwable th13) {
                    try {
                        ((d92) rg2VarM1720a.f30433j).m2279a(false);
                    } catch (IOException | IllegalStateException unused) {
                    }
                    throw th13;
                }
            }
        } else {
            bool2 = Boolean.FALSE;
        }
        kf2.m6232l(bf7Var, null);
        return bool2;
    }
}
