package p000;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w51 implements f14 {

    /* JADX INFO: renamed from: b */
    public static final w51 f38226b = new w51(0);

    /* JADX INFO: renamed from: c */
    public static final w51 f38227c = new w51(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f38228a;

    public /* synthetic */ w51(byte b) {
        this.f38228a = b;
    }

    /* JADX WARN: Code duplicated, block: B:160:0x0337  */
    /* JADX WARN: Code duplicated, block: B:191:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:208:0x0436 A[Catch: IOException -> 0x047c, TryCatch #12 {IOException -> 0x047c, blocks: (B:165:0x033f, B:166:0x0346, B:167:0x035f, B:178:0x0394, B:183:0x03a1, B:186:0x03aa, B:194:0x03bf, B:201:0x0414, B:203:0x0427, B:206:0x0430, B:213:0x0445, B:216:0x0452, B:217:0x0476, B:208:0x0436, B:200:0x0402, B:219:0x0478, B:220:0x047b, B:189:0x03b2, B:190:0x03b9, B:175:0x0370, B:196:0x03de, B:199:0x03e9), top: B:246:0x033f, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:227:0x0485 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r28v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v4, types: [long] */
    @Override // p000.f14
    /* JADX INFO: renamed from: a */
    public final dq7 mo3275a(ig4 ig4Var) throws Throwable {
        cq7 cq7VarM8882d;
        IOException iOException;
        ?? r2;
        dq7 dq7VarM2059a;
        dq7 dq7VarM2059a2;
        int i;
        gq7 gq7Var;
        boolean z;
        dq7 dq7VarM2059a3;
        sr2 hl3Var;
        int i2;
        ?? r3 = 1;
        byte b = 5;
        String str = null;
        switch (this.f38228a) {
            case 0:
                qr2 qr2Var = (qr2) ig4Var.f14538h;
                qr2Var.getClass();
                ye7 ye7Var = qr2Var.f29252a;
                sr2 sr2Var = qr2Var.f29254c;
                C0953zo c0953zo = (C0953zo) ig4Var.f14539i;
                rn7 rn7Var = (rn7) c0953zo.f43664e;
                af3 af3Var = (af3) c0953zo.f43663d;
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean z2 = e72.m2830x((String) c0953zo.f43662c) && rn7Var != null;
                boolean zEqualsIgnoreCase = "upgrade".equalsIgnoreCase(af3Var.m274a("Connection"));
                try {
                    try {
                        sr2Var.mo4608j(c0953zo);
                        if (z2) {
                            try {
                                if ("100-continue".equalsIgnoreCase(af3Var.m274a("Expect"))) {
                                    try {
                                        try {
                                            sr2Var.mo4605g();
                                            cq7VarM8882d = qr2Var.m8882d(true);
                                        } catch (IOException e) {
                                            e = e;
                                            cq7VarM8882d = null;
                                            r3 = jCurrentTimeMillis;
                                            if (e instanceof pk1) {
                                                throw e;
                                            }
                                            throw e;
                                        }
                                    } catch (IOException e2) {
                                        qr2Var.m8883e(e2);
                                        throw e2;
                                    }
                                } else {
                                    cq7VarM8882d = null;
                                }
                                if (cq7VarM8882d == null) {
                                    try {
                                        if (rn7Var.mo9359c()) {
                                            try {
                                                sr2Var.mo4605g();
                                                rn7Var.mo8810d(new te7(qr2Var.m8880b(c0953zo, true)));
                                            } catch (IOException e3) {
                                                qr2Var.m8883e(e3);
                                                throw e3;
                                            }
                                        } else {
                                            te7 te7Var = new te7(qr2Var.m8880b(c0953zo, false));
                                            rn7Var.mo8810d(te7Var);
                                            te7Var.close();
                                        }
                                        r3 = jCurrentTimeMillis;
                                    } catch (IOException e4) {
                                        e = e4;
                                        r3 = jCurrentTimeMillis;
                                        if (e instanceof pk1) {
                                            throw e;
                                        }
                                        throw e;
                                    }
                                } else {
                                    r3 = jCurrentTimeMillis;
                                    try {
                                        ye7Var.m12628f(qr2Var, true, false, false, false, null);
                                        if (!(qr2Var.m8881c().f43257i != null)) {
                                            sr2Var.mo4607i().mo1785e();
                                        }
                                    } catch (IOException e5) {
                                        e = e5;
                                        if ((e instanceof pk1) || !qr2Var.f29256e) {
                                            throw e;
                                        }
                                        iOException = e;
                                        r2 = r3;
                                    }
                                }
                            } catch (IOException e6) {
                                e = e6;
                                r3 = jCurrentTimeMillis;
                                cq7VarM8882d = null;
                                if (e instanceof pk1) {
                                    throw e;
                                }
                                throw e;
                            }
                        } else {
                            r3 = jCurrentTimeMillis;
                            ye7Var.m12628f(qr2Var, true, false, false, false, null);
                            cq7VarM8882d = null;
                        }
                        if (rn7Var == null || !rn7Var.mo9359c()) {
                            try {
                                sr2Var.mo4601c();
                            } catch (IOException e7) {
                                qr2Var.m8883e(e7);
                                throw e7;
                            }
                        }
                        iOException = null;
                        r2 = r3;
                        while (true) {
                            i = dq7VarM2059a2.f6524l;
                            gq7Var = dq7VarM2059a.f6527o;
                            if (i == 100 || (102 <= i && i < 200)) {
                                cq7 cq7VarM8882d2 = qr2Var.m8882d(false);
                                cq7VarM8882d2.getClass();
                                cq7VarM8882d2.f4956a = c0953zo;
                                cq7VarM8882d2.f4960e = qr2Var.m8881c().f43254f;
                                cq7VarM8882d2.f4967l = r2;
                                cq7VarM8882d2.f4968m = System.currentTimeMillis();
                                dq7VarM2059a2 = cq7VarM8882d2.m2059a();
                                dq7VarM2059a = dq7VarM2059a2;
                            }
                        }
                    } catch (IOException e8) {
                        qr2Var.m8883e(e8);
                        throw e8;
                    }
                    break;
                } catch (IOException e9) {
                    e = e9;
                }
                if (cq7VarM8882d == null) {
                    try {
                        cq7VarM8882d = qr2Var.m8882d(false);
                        cq7VarM8882d.getClass();
                    } catch (IOException e10) {
                        if (iOException == null) {
                            throw e10;
                        }
                        kf2.m6228h(iOException, e10);
                        throw iOException;
                    }
                }
                cq7 cq7Var = cq7VarM8882d;
                cq7Var.f4956a = c0953zo;
                cq7Var.f4960e = qr2Var.m8881c().f43254f;
                cq7Var.f4967l = r2;
                cq7Var.f4968m = System.currentTimeMillis();
                dq7VarM2059a = cq7Var.m2059a();
                dq7VarM2059a2 = dq7VarM2059a;
                if (i != 101) {
                    z = false;
                } else {
                    if (qr2Var.m8881c().f43257i != null) {
                        throw new ProtocolException("Unexpected 101 code on HTTP/2 connection");
                    }
                    String strM274a = dq7VarM2059a.f6526n.m274a("Connection");
                    if (strM274a == null) {
                        strM274a = null;
                    }
                    if ("upgrade".equalsIgnoreCase(strM274a)) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (zEqualsIgnoreCase && z) {
                    cq7 cq7VarM2446f = dq7VarM2059a.m2446f();
                    cq7VarM2446f.f4962g = new rc9(gq7Var.mo4258g(), gq7Var.mo3606f());
                    cq7VarM2446f.f4963h = qr2Var.m8884f();
                    dq7VarM2059a3 = cq7VarM2446f.m2059a();
                } else {
                    try {
                        String strM274a2 = dq7VarM2059a.f6526n.m274a("Content-Type");
                        if (strM274a2 == null) {
                            strM274a2 = null;
                        }
                        long jMo4603e = sr2Var.mo4603e(dq7VarM2059a);
                        kf7 kf7Var = new kf7(strM274a2, jMo4603e, new ue7(new pr2(qr2Var, sr2Var.mo4599a(dq7VarM2059a), jMo4603e, false)));
                        cq7 cq7VarM2446f2 = dq7VarM2059a.m2446f();
                        cq7VarM2446f2.f4962g = kf7Var;
                        cq7VarM2446f2.f4970o = new C0769up((byte) 5);
                        dq7VarM2059a3 = cq7VarM2446f2.m2059a();
                    } catch (IOException e11) {
                        qr2Var.m8883e(e11);
                        throw e11;
                    }
                }
                C0953zo c0953zo2 = dq7VarM2059a3.f6521i;
                c0953zo2.getClass();
                if ("close".equalsIgnoreCase(((af3) c0953zo2.f43663d).m274a("Connection"))) {
                    sr2Var.mo4607i().mo1785e();
                } else {
                    String strM274a3 = dq7VarM2059a3.f6526n.m274a("Connection");
                    if ("close".equalsIgnoreCase(strM274a3 != null ? strM274a3 : null)) {
                        sr2Var.mo4607i().mo1785e();
                    }
                }
                if ((i != 204 && i != 205) || dq7VarM2059a3.f6527o.mo3606f() <= 0) {
                    return dq7VarM2059a3;
                }
                throw new ProtocolException("HTTP " + i + " had non-zero Content-Length: " + dq7VarM2059a3.f6527o.mo3606f());
            case 1:
                ye7 ye7Var2 = (ye7) ig4Var.f14537g;
                synchronized (ye7Var2) {
                    if (!ye7Var2.f41778x) {
                        throw new IllegalStateException("released");
                    }
                    if (ye7Var2.f41775u || ye7Var2.f41774t || ye7Var2.f41777w || ye7Var2.f41776v) {
                        throw new IllegalStateException("Check failed.");
                    }
                }
                tr2 tr2Var = ye7Var2.f41770p;
                tr2Var.getClass();
                ze7 ze7VarMo2116f = tr2Var.mo2116f();
                er5 er5Var = ye7Var2.f41763i;
                ze7VarMo2116f.getClass();
                er5Var.getClass();
                int i3 = ig4Var.f14534d;
                oa1 oa1Var = ze7VarMo2116f.f43256h;
                pl3 pl3Var = ze7VarMo2116f.f43257i;
                if (pl3Var != null) {
                    hl3Var = new ql3(er5Var, ze7VarMo2116f, ig4Var, pl3Var);
                } else {
                    ze7VarMo2116f.f43253e.setSoTimeout(i3);
                    mz8 mz8VarMo1812c = ((ue7) oa1Var.f25077k).f35566i.mo1812c();
                    long j = i3;
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    mz8VarMo1812c.mo2742g(j, timeUnit);
                    ((te7) oa1Var.f25078l).f33865i.mo2419c().mo2742g(ig4Var.f14535e, timeUnit);
                    hl3Var = new hl3(er5Var, ze7VarMo2116f, oa1Var);
                }
                qr2 qr2Var2 = new qr2(ye7Var2, tr2Var, hl3Var);
                ye7Var2.f41773s = qr2Var2;
                ye7Var2.f41780z = qr2Var2;
                synchronized (ye7Var2) {
                    ye7Var2.f41774t = true;
                    ye7Var2.f41775u = true;
                }
                if (!ye7Var2.f41779y) {
                    return ig4.m5063a(ig4Var, 0, qr2Var2, null, 61).m5068f((C0953zo) ig4Var.f14539i);
                }
                bf2.m1141l("Canceled");
                return null;
            default:
                System.currentTimeMillis();
                C0953zo c0953zo3 = (C0953zo) ig4Var.f14539i;
                c0953zo3.getClass();
                dz3 dz3Var = new dz3(c0953zo3, str, b);
                s41 s41VarM2829w = (s41) c0953zo3.f43666g;
                if (s41VarM2829w == null) {
                    int i4 = s41.f31538n;
                    s41VarM2829w = e72.m2829w((af3) c0953zo3.f43663d);
                    c0953zo3.f43666g = s41VarM2829w;
                }
                if (s41VarM2829w.f31548j) {
                    dz3Var = new dz3(str, str, b);
                }
                C0953zo c0953zo4 = (C0953zo) dz3Var.f6937j;
                dq7 dq7Var = (dq7) dz3Var.f6938k;
                if (c0953zo4 == null) {
                    if (dq7Var == null) {
                        return new dq7(c0953zo3, bb7.f2427l, "Unsatisfiable Request (only-if-cached)", 504, null, new af3((String[]) new ArrayList(20).toArray(new String[0])), gq7.f11654i, null, null, null, null, -1L, System.currentTimeMillis(), null, c79.f3824h);
                    }
                    cq7 cq7VarM2446f3 = dq7Var.m2446f();
                    dq7 dq7VarM8890F = qr4.m8890F(dq7Var);
                    cq7.m2058b("cacheResponse", dq7VarM8890F);
                    cq7VarM2446f3.f4965j = dq7VarM8890F;
                    return cq7VarM2446f3.m2059a();
                }
                dq7 dq7VarM5068f = ig4Var.m5068f(c0953zo4);
                if (dq7Var != null) {
                    if (dq7VarM5068f.f6524l == 304) {
                        cq7 cq7VarM2446f4 = dq7Var.m2446f();
                        af3 af3Var2 = dq7Var.f6526n;
                        af3 af3Var3 = dq7VarM5068f.f6526n;
                        ArrayList arrayList = new ArrayList(20);
                        int i5 = 0;
                        for (int size = af3Var2.size(); i5 < size; size = i2) {
                            String strM8852k = qp4.m8852k(af3Var2, i5);
                            String str2 = str;
                            String strM8854m = qp4.m8854m(af3Var2, i5);
                            if ("Warning".equalsIgnoreCase(strM8852k)) {
                                i2 = size;
                                if (ul8.m10761Y(strM8854m, "1", false)) {
                                }
                                i5++;
                                str = str2;
                            } else {
                                i2 = size;
                            }
                            if ("Content-Length".equalsIgnoreCase(strM8852k) || "Content-Encoding".equalsIgnoreCase(strM8852k) || "Content-Type".equalsIgnoreCase(strM8852k) || !kf2.m6241u(strM8852k) || af3Var3.m274a(strM8852k) == null) {
                                arrayList.add(strM8852k);
                                arrayList.add(nl8.m7639L0(strM8854m).toString());
                            }
                            i5++;
                            str = str2;
                        }
                        ?? r28 = str;
                        int size2 = af3Var3.size();
                        for (int i6 = 0; i6 < size2; i6++) {
                            String strM8852k2 = qp4.m8852k(af3Var3, i6);
                            if (!"Content-Length".equalsIgnoreCase(strM8852k2) && !"Content-Encoding".equalsIgnoreCase(strM8852k2) && !"Content-Type".equalsIgnoreCase(strM8852k2) && kf2.m6241u(strM8852k2)) {
                                String strM8854m2 = qp4.m8854m(af3Var3, i6);
                                arrayList.add(strM8852k2);
                                arrayList.add(nl8.m7639L0(strM8854m2).toString());
                            }
                        }
                        cq7VarM2446f4.f4961f = qp4.m8853l(new af3((String[]) arrayList.toArray(new String[0])));
                        cq7VarM2446f4.f4967l = dq7VarM5068f.f6532t;
                        cq7VarM2446f4.f4968m = dq7VarM5068f.f6533u;
                        dq7 dq7VarM8890F2 = qr4.m8890F(dq7Var);
                        cq7.m2058b("cacheResponse", dq7VarM8890F2);
                        cq7VarM2446f4.f4965j = dq7VarM8890F2;
                        dq7 dq7VarM8890F3 = qr4.m8890F(dq7VarM5068f);
                        cq7.m2058b("networkResponse", dq7VarM8890F3);
                        cq7VarM2446f4.f4964i = dq7VarM8890F3;
                        cq7VarM2446f4.m2059a();
                        dq7VarM5068f.f6527o.close();
                        throw r28;
                    }
                    ux9.m10819b(dq7Var.f6527o);
                }
                cq7 cq7VarM2446f5 = dq7VarM5068f.m2446f();
                dq7 dq7VarM8890F4 = dq7Var != null ? qr4.m8890F(dq7Var) : null;
                cq7.m2058b("cacheResponse", dq7VarM8890F4);
                cq7VarM2446f5.f4965j = dq7VarM8890F4;
                dq7 dq7VarM8890F5 = qr4.m8890F(dq7VarM5068f);
                cq7.m2058b("networkResponse", dq7VarM8890F5);
                cq7VarM2446f5.f4964i = dq7VarM8890F5;
                return cq7VarM2446f5.m2059a();
        }
    }
}
