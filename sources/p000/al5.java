package p000;

import android.webkit.MimeTypeMap;
import java.io.IOException;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class al5 implements ot2 {

    /* JADX INFO: renamed from: a */
    public final String f1016a;

    /* JADX INFO: renamed from: b */
    public final yu5 f1017b;

    /* JADX INFO: renamed from: c */
    public final rp8 f1018c;

    /* JADX INFO: renamed from: d */
    public final rp8 f1019d;

    /* JADX INFO: renamed from: e */
    public final rp8 f1020e;

    /* JADX INFO: renamed from: f */
    public final ly3 f1021f;

    /* JADX INFO: renamed from: g */
    public final rp8 f1022g;

    public al5(String str, yu5 yu5Var, rp8 rp8Var, rp8 rp8Var2, rp8 rp8Var3, ly3 ly3Var, rp8 rp8Var4) {
        this.f1016a = str;
        this.f1017b = yu5Var;
        this.f1018c = rp8Var;
        this.f1019d = rp8Var2;
        this.f1020e = rp8Var3;
        this.f1021f = ly3Var;
        this.f1022g = rp8Var4;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0032  */
    /* JADX INFO: renamed from: d */
    public static String m366d(String str, String str2) {
        String mimeTypeFromExtension;
        if (str2 == null || ul8.m10761Y(str2, "text/plain", false)) {
            if (nl8.m7654p0(str)) {
                mimeTypeFromExtension = null;
            } else {
                String strM7635H0 = nl8.m7635H0(nl8.m7635H0(str, '#'), '?');
                String strM7633F0 = nl8.m7633F0('.', nl8.m7633F0('/', strM7635H0, strM7635H0), "");
                if (nl8.m7654p0(strM7633F0)) {
                    mimeTypeFromExtension = null;
                } else {
                    String lowerCase = strM7633F0.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    mimeTypeFromExtension = (String) oa5.f25081a.get(lowerCase);
                    if (mimeTypeFromExtension == null) {
                        mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
                    }
                }
            }
            if (mimeTypeFromExtension != null) {
                return mimeTypeFromExtension;
            }
        }
        if (str2 != null) {
            return nl8.m7634G0(str2, ';');
        }
        return null;
    }

    @Override // p000.ot2
    /* JADX INFO: renamed from: a */
    public final Object mo367a(ro2 ro2Var) {
        ub9 ub9Var = (ub9) this.f1022g.getValue();
        String str = this.f1017b.f42371e;
        ub9Var.getClass();
        return m368b(ro2Var);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0135 A[Catch: Exception -> 0x0196, PHI: r1 r13
  0x0135: PHI (r1v8 ck7) = (r1v7 ck7), (r1v7 ck7), (r1v9 ck7) binds: [B:38:0x0089, B:48:0x00d4, B:52:0x00fb] A[DONT_GENERATE, DONT_INLINE]
  0x0135: PHI (r13v4 ck7) = (r13v0 ck7), (r13v0 ck7), (r13v5 ck7) binds: [B:38:0x0089, B:48:0x00d4, B:52:0x00fb] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {Exception -> 0x0196, blocks: (B:15:0x003e, B:78:0x0193, B:20:0x004f, B:73:0x016f, B:75:0x0173, B:51:0x00f7, B:53:0x00fd, B:59:0x010b, B:61:0x0127, B:62:0x012c, B:65:0x0135, B:67:0x013c, B:69:0x014a, B:70:0x014f, B:71:0x0150, B:37:0x0084, B:39:0x008b, B:41:0x0099, B:43:0x00ae, B:45:0x00b8, B:47:0x00ca, B:49:0x00d6, B:63:0x012d, B:64:0x0134), top: B:91:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x013c A[Catch: Exception -> 0x0196, TryCatch #2 {Exception -> 0x0196, blocks: (B:15:0x003e, B:78:0x0193, B:20:0x004f, B:73:0x016f, B:75:0x0173, B:51:0x00f7, B:53:0x00fd, B:59:0x010b, B:61:0x0127, B:62:0x012c, B:65:0x0135, B:67:0x013c, B:69:0x014a, B:70:0x014f, B:71:0x0150, B:37:0x0084, B:39:0x008b, B:41:0x0099, B:43:0x00ae, B:45:0x00b8, B:47:0x00ca, B:49:0x00d6, B:63:0x012d, B:64:0x0134), top: B:91:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x016f A[Catch: Exception -> 0x0196, PHI: r0 r1
  0x016f: PHI (r0v43 java.lang.Object) = (r0v32 java.lang.Object), (r0v1 java.lang.Object) binds: [B:72:0x016d, B:20:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x016f: PHI (r1v10 ck7) = (r1v8 ck7), (r1v16 ck7) binds: [B:72:0x016d, B:20:0x004f] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {Exception -> 0x0196, blocks: (B:15:0x003e, B:78:0x0193, B:20:0x004f, B:73:0x016f, B:75:0x0173, B:51:0x00f7, B:53:0x00fd, B:59:0x010b, B:61:0x0127, B:62:0x012c, B:65:0x0135, B:67:0x013c, B:69:0x014a, B:70:0x014f, B:71:0x0150, B:37:0x0084, B:39:0x008b, B:41:0x0099, B:43:0x00ae, B:45:0x00b8, B:47:0x00ca, B:49:0x00d6, B:63:0x012d, B:64:0x0134), top: B:91:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0173 A[Catch: Exception -> 0x0196, TryCatch #2 {Exception -> 0x0196, blocks: (B:15:0x003e, B:78:0x0193, B:20:0x004f, B:73:0x016f, B:75:0x0173, B:51:0x00f7, B:53:0x00fd, B:59:0x010b, B:61:0x0127, B:62:0x012c, B:65:0x0135, B:67:0x013c, B:69:0x014a, B:70:0x014f, B:71:0x0150, B:37:0x0084, B:39:0x008b, B:41:0x0099, B:43:0x00ae, B:45:0x00b8, B:47:0x00ca, B:49:0x00d6, B:63:0x012d, B:64:0x0134), top: B:91:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f5, code lost:
    
        if (r0 != r12) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0190, code lost:
    
        if (r0 == r12) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m368b(p000.nn1 r19) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.al5.m368b(nn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public final ku2 m369c() {
        o64 o64Var;
        cf7 cf7Var = (cf7) this.f1019d.getValue();
        return (cf7Var == null || (o64Var = cf7Var.f4204b) == null) ? this.f1017b.f42372f : o64Var;
    }

    /* JADX INFO: renamed from: e */
    public final cl5 m370e() {
        C0826w8 c0826w8 = cr3.f4994b;
        yu5 yu5Var = this.f1017b;
        bl5 bl5Var = (bl5) C0863x8.m11933H(yu5Var, c0826w8);
        bl5Var.getClass();
        gv4 gv4Var = new gv4(bl5Var);
        w41 w41Var = yu5Var.f42374h;
        boolean z = w41Var.f38104i;
        if (yu5Var.f42375i.f38104i && ((al1) this.f1021f.f20542i).mo360a()) {
            if (!z) {
                if (w41Var.f38105j) {
                    gv4Var.m4301a("no-cache");
                } else {
                    gv4Var.m4301a("no-cache, no-store");
                }
            }
        } else if (z) {
            gv4Var.m4301a("only-if-cached, max-stale=2147483647");
        } else if (!z) {
            gv4Var.m4301a("no-cache, only-if-cached");
        }
        String str = (String) C0863x8.m11933H(yu5Var, cr3.f4993a);
        bl5 bl5Var2 = new bl5(s05.m9497L(gv4Var.f11848a));
        if (C0863x8.m11933H(yu5Var, cr3.f4995c) == null) {
            return new cl5(this.f1016a, str, bl5Var2, yu5Var.f42376j);
        }
        px7.m8567c();
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final zt2 m371f(bf7 bf7Var) {
        hz5 hz5VarM1155f = bf7Var.m1155f();
        ku2 ku2VarM369c = m369c();
        String str = this.f1017b.f42371e;
        if (str == null) {
            str = this.f1016a;
        }
        return AbstractC0021ak.m337f(hz5VarM1155f, ku2VarM369c, str, bf7Var, 16);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m372g(ha4 ha4Var, pn1 pn1Var) {
        yk5 yk5Var;
        s01 s01Var;
        if (pn1Var instanceof yk5) {
            yk5Var = (yk5) pn1Var;
            int i = yk5Var.f41996o;
            if ((i & Integer.MIN_VALUE) != 0) {
                yk5Var.f41996o = i - Integer.MIN_VALUE;
            } else {
                yk5Var = new yk5(this, pn1Var);
            }
        } else {
            yk5Var = new yk5(this, pn1Var);
        }
        Object obj = yk5Var.f41994m;
        int i2 = yk5Var.f41996o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            s01 s01Var2 = new s01();
            yk5Var.f41993l = s01Var2;
            yk5Var.f41996o = 1;
            Object objM10888T = v15.m10888T(ha4Var.f12445i, s01Var2, yk5Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM10888T == ap1Var) {
                return ap1Var;
            }
            s01Var = s01Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s01Var = yk5Var.f41993l;
            yy4.m12769w(obj);
        }
        return AbstractC0021ak.m338g(s01Var, m369c());
    }

    /* JADX INFO: renamed from: h */
    public final dl5 m373h(bf7 bf7Var) throws Throwable {
        Throwable th;
        dl5 dl5VarM6275L;
        try {
            ku2 ku2VarM369c = m369c();
            f92 f92Var = bf7Var.f2589i;
            if (f92Var.f9000j) {
                throw new IllegalStateException("snapshot is closed");
            }
            ue7 ue7VarM10902m = v15.m10902m(ku2VarM369c.mo3977K((hz5) f92Var.f8999i.f7349c.get(0)));
            try {
                dl5VarM6275L = kg3.m6275L(ue7VarM10902m);
                try {
                    ue7VarM10902m.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    ue7VarM10902m.close();
                } catch (Throwable th4) {
                    kf2.m6228h(th3, th4);
                }
                th = th3;
                dl5VarM6275L = null;
            }
            if (th == null) {
                return dl5VarM6275L;
            }
            throw th;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:130:0x01f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x01e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0175  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r10v1, types: [bf7] */
    /* JADX INFO: renamed from: i */
    public final Object m374i(bf7 bf7Var, dl5 dl5Var, dl5 dl5Var2, pn1 pn1Var) throws Exception {
        zk5 zk5Var;
        dl5 dl5Var3;
        rg2 rg2VarM1720a;
        rg2 rg2Var;
        ?? th;
        d92 d92VarM4459g;
        ha4 ha4Var;
        ha4 ha4Var2;
        bf7 bf7Var2 = bf7Var;
        dl5 dl5Var4 = dl5Var2;
        if (pn1Var instanceof zk5) {
            zk5Var = (zk5) pn1Var;
            int i = zk5Var.f43509r;
            if ((i & Integer.MIN_VALUE) != 0) {
                zk5Var.f43509r = i - Integer.MIN_VALUE;
            } else {
                zk5Var = new zk5(this, pn1Var);
            }
        } else {
            zk5Var = new zk5(this, pn1Var);
        }
        Object y41Var = zk5Var.f43507p;
        ap1 ap1Var = ap1.f1423i;
        int i2 = zk5Var.f43509r;
        rg2 rg2Var2 = null;
        if (i2 == 0) {
            yy4.m12769w(y41Var);
            if (!this.f1017b.f42374h.f38105j) {
                if (bf7Var2 != null) {
                    try {
                        wv8.m11693l(bf7Var2);
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused) {
                    }
                }
                return null;
            }
            z41 z41Var = (z41) this.f1020e.getValue();
            zk5Var.f43503l = bf7Var2;
            zk5Var.f43504m = dl5Var4;
            zk5Var.f43509r = 1;
            ((e02) z41Var).getClass();
            int i3 = dl5Var4.f6335a;
            if (i3 != 304 || dl5Var == null) {
                y41Var = ((200 > i3 || i3 >= 300) && !e02.f6967b.contains(new Integer(i3))) ? y41.f41272b : new y41(dl5Var4);
            } else {
                bl5 bl5Var = dl5Var.f6338d;
                bl5 bl5Var2 = dl5Var4.f6338d;
                bl5Var.getClass();
                Map map = bl5Var.f2916a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), xb1.m12042V0((Collection) entry.getValue()));
                }
                for (Map.Entry entry2 : bl5Var2.f2916a.entrySet()) {
                    String str = (String) entry2.getKey();
                    List list = (List) entry2.getValue();
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    linkedHashMap.put(lowerCase, xb1.m12042V0(list));
                }
                y41Var = new y41(new dl5(dl5Var4.f6335a, dl5Var4.f6336b, dl5Var4.f6337c, new bl5(s05.m9497L(linkedHashMap)), null, dl5Var4.f6340f));
            }
            if (y41Var != ap1Var) {
            }
            return ap1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rg2Var = zk5Var.f43506o;
            dl5Var3 = zk5Var.f43505n;
            dl5Var4 = zk5Var.f43504m;
            try {
                yy4.m12769w(y41Var);
                return rg2Var.m9276p();
            } catch (Exception e2) {
                e = e2;
                try {
                    ((d92) rg2Var.f30433j).m2279a(false);
                } catch (Exception unused2) {
                }
                ha4Var = dl5Var4.f6339e;
                if (ha4Var != null) {
                    try {
                        wv8.m11693l(ha4Var);
                    } catch (RuntimeException e3) {
                        throw e3;
                    } catch (Exception unused3) {
                    }
                }
                ha4Var2 = dl5Var3.f6339e;
                if (ha4Var2 != null) {
                    throw e;
                }
                try {
                    wv8.m11693l(ha4Var2);
                    throw e;
                } catch (RuntimeException e4) {
                    throw e4;
                } catch (Exception unused4) {
                    throw e;
                }
            }
        }
        dl5 dl5Var5 = zk5Var.f43504m;
        bf7 bf7Var3 = zk5Var.f43503l;
        yy4.m12769w(y41Var);
        dl5Var4 = dl5Var5;
        bf7Var2 = bf7Var3;
        rg2Var2 = null;
        dl5Var3 = ((y41) y41Var).f41273a;
        if (dl5Var3 == null) {
            return rg2Var2;
        }
        if (bf7Var2 != null) {
            f92 f92Var = bf7Var2.f2589i;
            h92 h92Var = f92Var.f9001k;
            synchronized (h92Var.f12389p) {
                f92Var.close();
                d92VarM4459g = h92Var.m4459g(f92Var.f8999i.f7347a);
            }
            if (d92VarM4459g != null) {
                rg2VarM1720a = new rg2(d92VarM4459g, (byte) 18);
            } else {
                rg2VarM1720a = rg2Var2;
            }
        } else {
            cf7 cf7Var = (cf7) this.f1019d.getValue();
            if (cf7Var != null) {
                String str2 = this.f1017b.f42371e;
                if (str2 == null) {
                    str2 = this.f1016a;
                }
                rg2VarM1720a = cf7Var.m1720a(str2);
            } else {
                rg2VarM1720a = rg2Var2;
            }
        }
        if (rg2VarM1720a == null) {
            return rg2Var2;
        }
        try {
            te7 te7VarM10901l = v15.m10901l(m369c().mo3976J(((d92) rg2VarM1720a.f30433j).m2280b(0), false));
            try {
                kg3.m6281R(dl5Var3, te7VarM10901l);
                try {
                    te7VarM10901l.close();
                    th = rg2Var2;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    te7VarM10901l.close();
                } catch (Throwable th4) {
                    kf2.m6228h(th3, th4);
                }
                th = th3;
            }
            if (th != 0) {
                throw th;
            }
            ha4 ha4Var3 = dl5Var3.f6339e;
            if (ha4Var3 != null) {
                ku2 ku2VarM369c = m369c();
                hz5 hz5VarM2280b = ((d92) rg2VarM1720a.f30433j).m2280b(1);
                zk5Var.f43503l = rg2Var2;
                zk5Var.f43504m = dl5Var4;
                zk5Var.f43505n = dl5Var3;
                zk5Var.f43506o = rg2VarM1720a;
                zk5Var.f43509r = 2;
                Object objM10889U = v15.m10889U(ha4Var3.f12445i, ku2VarM369c, hz5VarM2280b, zk5Var);
                if (objM10889U != ap1Var) {
                    rg2Var = rg2VarM1720a;
                    y41Var = objM10889U;
                }
                return ap1Var;
            }
            rg2Var = rg2VarM1720a;
            return rg2Var.m9276p();
        } catch (Exception e5) {
            e = e5;
            rg2Var = rg2VarM1720a;
            ((d92) rg2Var.f30433j).m2279a(false);
            ha4Var = dl5Var4.f6339e;
            if (ha4Var != null) {
                wv8.m11693l(ha4Var);
            }
            ha4Var2 = dl5Var3.f6339e;
            if (ha4Var2 != null) {
                throw e;
            }
            wv8.m11693l(ha4Var2);
            throw e;
        }
    }
}
