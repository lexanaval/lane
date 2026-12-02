package p000;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xz0 implements f14 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f41074a = 1;

    /* JADX INFO: renamed from: b */
    public final Object f41075b;

    public xz0(hf3 hf3Var) {
        hf3Var.getClass();
        this.f41075b = hf3Var;
    }

    /* JADX INFO: renamed from: d */
    public static int m12352d(dq7 dq7Var, int i) {
        String strM274a = dq7Var.f6526n.m274a("Retry-After");
        if (strM274a == null) {
            strM274a = null;
        }
        if (strM274a == null) {
            return i;
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        patternCompile.getClass();
        if (patternCompile.matcher(strM274a).matches()) {
            return Integer.valueOf(strM274a).intValue();
        }
        return Integer.MAX_VALUE;
    }

    @Override // p000.f14
    /* JADX INFO: renamed from: a */
    public final dq7 mo3275a(ig4 ig4Var) {
        boolean z;
        gq7 gq7Var;
        List list;
        byte b;
        boolean z2;
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        p71 p71Var;
        switch (this.f41074a) {
            case 0:
                hf3 hf3Var = (hf3) this.f41075b;
                C0953zo c0953zo = (C0953zo) ig4Var.f14539i;
                dc1 dc1VarM13083g = c0953zo.m13083g();
                mp3 mp3Var = (mp3) c0953zo.f43661b;
                af3 af3Var = (af3) c0953zo.f43663d;
                rn7 rn7Var = (rn7) c0953zo.f43664e;
                if (rn7Var != null) {
                    t85 t85VarMo8809b = rn7Var.mo8809b();
                    if (t85VarMo8809b != null) {
                        dc1VarM13083g.m2325w("Content-Type", t85VarMo8809b.f33533a);
                    }
                    long jMo8808a = rn7Var.mo8808a();
                    if (jMo8808a != -1) {
                        dc1VarM13083g.m2325w("Content-Length", String.valueOf(jMo8808a));
                        ((C0333iz) dc1VarM13083g.f5825k).m5332b("Transfer-Encoding");
                    } else {
                        dc1VarM13083g.m2325w("Transfer-Encoding", "chunked");
                        ((C0333iz) dc1VarM13083g.f5825k).m5332b("Content-Length");
                    }
                }
                if (af3Var.m274a("Host") == null) {
                    z = false;
                    dc1VarM13083g.m2325w("Host", wx9.m11722h(mp3Var, false));
                } else {
                    z = false;
                }
                if (af3Var.m274a("Connection") == null) {
                    dc1VarM13083g.m2325w("Connection", "Keep-Alive");
                }
                if (af3Var.m274a("Accept-Encoding") == null && af3Var.m274a("Range") == null) {
                    dc1VarM13083g.m2325w("Accept-Encoding", "gzip");
                    z = true;
                }
                mp3Var.getClass();
                if (af3Var.m274a("User-Agent") == null) {
                    dc1VarM13083g.m2325w("User-Agent", "okhttp/5.3.2");
                }
                C0953zo c0953zo2 = new C0953zo(dc1VarM13083g);
                dq7 dq7VarM5068f = ig4Var.m5068f(c0953zo2);
                af3 af3Var2 = dq7VarM5068f.f6526n;
                kn3.m6350b(hf3Var, (mp3) c0953zo2.f43661b, af3Var2);
                cq7 cq7VarM2446f = dq7VarM5068f.m2446f();
                cq7VarM2446f.f4956a = c0953zo2;
                if (z) {
                    String strM274a = af3Var2.m274a("Content-Encoding");
                    if (strM274a == null) {
                        strM274a = null;
                    }
                    if ("gzip".equalsIgnoreCase(strM274a) && kn3.m6349a(dq7VarM5068f) && (gq7Var = dq7VarM5068f.f6527o) != null) {
                        ud3 ud3Var = new ud3(gq7Var.mo3605T());
                        C0333iz c0333izM8853l = qp4.m8853l(af3Var2);
                        c0333izM8853l.m5332b("Content-Encoding");
                        c0333izM8853l.m5332b("Content-Length");
                        cq7VarM2446f.f4961f = qp4.m8853l(qp4.m8851j(c0333izM8853l));
                        String strM274a2 = af3Var2.m274a("Content-Type");
                        cq7VarM2446f.f4962g = new kf7(strM274a2 == null ? null : strM274a2, -1L, new ue7(ud3Var));
                    }
                }
                return cq7VarM2446f.m2059a();
            default:
                C0953zo c0953zo3 = (C0953zo) ig4Var.f14539i;
                ye7 ye7Var = (ye7) ig4Var.f14537g;
                List listM12074y0 = wn2.f38991i;
                dq7 dq7Var = null;
                int i = 0;
                C0953zo c0953zoM12353b = c0953zo3;
                while (true) {
                    boolean z3 = true;
                    while (true) {
                        c0953zoM12353b.getClass();
                        if (ye7Var.f41773s == null) {
                            synchronized (ye7Var) {
                                if (ye7Var.f41775u) {
                                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                                }
                                if (ye7Var.f41774t || ye7Var.f41777w || ye7Var.f41776v) {
                                    throw new IllegalStateException("Check failed.");
                                }
                            }
                            if (z3) {
                                er5 er5Var = ye7Var.f41763i;
                                List list2 = listM12074y0;
                                zq8 zq8Var = er5Var.f8282B;
                                om2 om2Var = ye7Var.f41766l;
                                int i2 = er5Var.f8306w;
                                int i3 = er5Var.f8307x;
                                int i4 = ig4Var.f14533c;
                                int i5 = ig4Var.f14534d;
                                boolean z4 = er5Var.f8288e;
                                boolean z5 = er5Var.f8289f;
                                mp3 mp3Var2 = (mp3) c0953zoM12353b.f43661b;
                                mp3Var2.getClass();
                                if (z14.m12812k(mp3Var2.f22587a, "https")) {
                                    SSLSocketFactory sSLSocketFactory2 = er5Var.f8298o;
                                    if (sSLSocketFactory2 != null) {
                                        HostnameVerifier hostnameVerifier2 = er5Var.f8302s;
                                        p71Var = er5Var.f8303t;
                                        sSLSocketFactory = sSLSocketFactory2;
                                        hostnameVerifier = hostnameVerifier2;
                                    } else {
                                        fr2.m3619r("CLEARTEXT-only client");
                                    }
                                } else {
                                    sSLSocketFactory = null;
                                    hostnameVerifier = null;
                                    p71Var = null;
                                }
                                C0953zo c0953zo4 = c0953zoM12353b;
                                list = list2;
                                b = 20;
                                lf7 lf7Var = new lf7(zq8Var, om2Var, i2, i3, i4, i5, z4, z5, new C0345ja(mp3Var2.f22590d, mp3Var2.f22591e, er5Var.f8294k, er5Var.f8297n, sSLSocketFactory, hostnameVerifier, p71Var, er5Var.f8296m, er5Var.f8301r, er5Var.f8300q, er5Var.f8295l), ye7Var.f41763i.f8281A, ye7Var, c0953zo4);
                                c0953zoM12353b = c0953zo4;
                                er5 er5Var2 = ye7Var.f41763i;
                                ye7Var.f41770p = er5Var2.f8289f ? new dt2(lf7Var, er5Var2.f8282B) : new ct7(lf7Var, b);
                            } else {
                                list = listM12074y0;
                                b = 20;
                            }
                            try {
                                if (ye7Var.f41779y) {
                                    throw new IOException("Canceled");
                                }
                                try {
                                } catch (IOException e) {
                                    if (!m12354c(e, ye7Var, c0953zoM12353b)) {
                                        byte[] bArr = ux9.f36267a;
                                        Iterator it = list.iterator();
                                        while (it.hasNext()) {
                                            kf2.m6228h(e, (Exception) it.next());
                                        }
                                        throw e;
                                    }
                                    listM12074y0 = xb1.m12074y0(list, e);
                                    ye7Var.m12626d(true);
                                    z3 = false;
                                }
                            } catch (Throwable th) {
                                ye7Var.m12626d(true);
                                throw th;
                            }
                        } else {
                            fr2.m3619r("Check failed.");
                        }
                        break;
                    }
                    cq7 cq7VarM2446f2 = ig4Var.m5068f(c0953zoM12353b).m2446f();
                    cq7VarM2446f2.f4956a = c0953zoM12353b;
                    cq7VarM2446f2.f4966k = dq7Var != null ? qr4.m8890F(dq7Var) : null;
                    dq7 dq7VarM2059a = cq7VarM2446f2.m2059a();
                    qr2 qr2Var = ye7Var.f41773s;
                    c0953zoM12353b = m12353b(dq7VarM2059a, qr2Var);
                    if (c0953zoM12353b == null) {
                        if (qr2Var != null && qr2Var.f29255d) {
                            if (ye7Var.f41772r) {
                                throw new IllegalStateException("Check failed.");
                            }
                            ye7Var.f41772r = true;
                            ye7Var.f41767m.m8335i();
                        }
                        z2 = false;
                    } else {
                        z2 = false;
                        rn7 rn7Var2 = (rn7) c0953zoM12353b.f43664e;
                        if (rn7Var2 == null || !(rn7Var2 instanceof si8)) {
                            ux9.m10819b(dq7VarM2059a.f6527o);
                            int i6 = i + 1;
                            if (i6 > b) {
                                throw new ProtocolException("Too many follow-up requests: " + i6);
                            }
                            ye7Var.m12626d(true);
                            listM12074y0 = list;
                            dq7Var = dq7VarM2059a;
                            i = i6;
                        }
                    }
                    ye7Var.m12626d(z2);
                    return dq7VarM2059a;
                }
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0142  */
    /* JADX WARN: Code duplicated, block: B:103:0x014c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0171  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:80:0x0103  */
    /* JADX WARN: Code duplicated, block: B:89:0x0123  */
    /* JADX WARN: Code duplicated, block: B:93:0x012f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0140 A[DONT_INVERT] */
    /* JADX INFO: renamed from: b */
    public final C0953zo m12353b(dq7 dq7Var, qr2 qr2Var) throws ProtocolException {
        er5 er5Var;
        String strM274a;
        C0953zo c0953zo;
        lp3 lp3Var;
        mp3 mp3VarM6926a;
        dc1 dc1VarM13083g;
        boolean z;
        rn7 rn7Var;
        dq7 dq7Var2;
        rt7 rt7Var = qr2Var != null ? qr2Var.m8881c().f43251c : null;
        int i = dq7Var.f6524l;
        C0953zo c0953zo2 = dq7Var.f6521i;
        String str = (String) c0953zo2.f43662c;
        if (i == 307 || i == 308) {
            er5Var = (er5) this.f41075b;
            if (er5Var.f8291h) {
                strM274a = dq7Var.f6526n.m274a("Location");
                if (strM274a == null) {
                    strM274a = null;
                }
                c0953zo = dq7Var.f6521i;
                if (strM274a != null) {
                    mp3 mp3Var = (mp3) c0953zo.f43661b;
                    mp3Var.getClass();
                    try {
                        lp3Var = new lp3();
                        lp3Var.m6928c(mp3Var, strM274a);
                    } catch (IllegalArgumentException unused) {
                        lp3Var = null;
                    }
                    if (lp3Var != null) {
                        mp3VarM6926a = lp3Var.m6926a();
                    } else {
                        mp3VarM6926a = null;
                    }
                    if (mp3VarM6926a != null && (z14.m12812k(mp3VarM6926a.f22587a, ((mp3) c0953zo.f43661b).f22587a) || er5Var.f8292i)) {
                        dc1VarM13083g = c0953zo.m13083g();
                        if (e72.m2830x(str)) {
                            int i2 = dq7Var.f6524l;
                            z = !str.equals("PROPFIND") || i2 == 308 || i2 == 307;
                            if (!str.equals("PROPFIND") || i2 == 308 || i2 == 307) {
                                dc1VarM13083g.m2298A(str, z ? (rn7) c0953zo.f43664e : null);
                            } else {
                                dc1VarM13083g.m2298A("GET", null);
                            }
                            if (!z) {
                                ((C0333iz) dc1VarM13083g.f5825k).m5332b("Transfer-Encoding");
                                ((C0333iz) dc1VarM13083g.f5825k).m5332b("Content-Length");
                                ((C0333iz) dc1VarM13083g.f5825k).m5332b("Content-Type");
                            }
                        }
                        if (!wx9.m11715a((mp3) c0953zo.f43661b, mp3VarM6926a)) {
                            ((C0333iz) dc1VarM13083g.f5825k).m5332b("Authorization");
                        }
                        dc1VarM13083g.f5823i = mp3VarM6926a;
                        return new C0953zo(dc1VarM13083g);
                    }
                }
            }
        } else {
            if (i == 401) {
                ((er5) this.f41075b).f8290g.getClass();
                return null;
            }
            if (i == 421) {
                rn7 rn7Var2 = (rn7) c0953zo2.f43664e;
                if ((rn7Var2 == null || !(rn7Var2 instanceof si8)) && qr2Var != null && !z14.m12812k(qr2Var.f29253b.mo2118h().f19693i.f15950h.f22590d, qr2Var.f29254c.mo4607i().mo1787h().f31127a.f15950h.f22590d)) {
                    ze7 ze7VarM8881c = qr2Var.m8881c();
                    synchronized (ze7VarM8881c) {
                        ze7VarM8881c.f43259k = true;
                    }
                    return dq7Var.f6521i;
                }
            } else if (i == 503) {
                dq7 dq7Var3 = dq7Var.f6531s;
                if ((dq7Var3 == null || dq7Var3.f6524l != 503) && m12352d(dq7Var, Integer.MAX_VALUE) == 0) {
                    return dq7Var.f6521i;
                }
            } else {
                if (i == 407) {
                    rt7Var.getClass();
                    if (rt7Var.f31128b.type() != Proxy.Type.HTTP) {
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    }
                    ((er5) this.f41075b).f8296m.getClass();
                    return null;
                }
                if (i != 408) {
                    switch (i) {
                        case 300:
                        case 301:
                        case 302:
                        case 303:
                            er5Var = (er5) this.f41075b;
                            if (er5Var.f8291h) {
                                strM274a = dq7Var.f6526n.m274a("Location");
                                if (strM274a == null) {
                                    strM274a = null;
                                }
                                c0953zo = dq7Var.f6521i;
                                if (strM274a != null) {
                                    mp3 mp3Var2 = (mp3) c0953zo.f43661b;
                                    mp3Var2.getClass();
                                    lp3Var = new lp3();
                                    lp3Var.m6928c(mp3Var2, strM274a);
                                    if (lp3Var != null) {
                                        mp3VarM6926a = lp3Var.m6926a();
                                    } else {
                                        mp3VarM6926a = null;
                                    }
                                    if (mp3VarM6926a != null) {
                                        dc1VarM13083g = c0953zo.m13083g();
                                        if (e72.m2830x(str)) {
                                            int i3 = dq7Var.f6524l;
                                            if (str.equals("PROPFIND")) {
                                            }
                                            if (str.equals("PROPFIND")) {
                                                dc1VarM13083g.m2298A(str, z ? (rn7) c0953zo.f43664e : null);
                                            } else {
                                                dc1VarM13083g.m2298A(str, z ? (rn7) c0953zo.f43664e : null);
                                            }
                                            if (!z) {
                                                ((C0333iz) dc1VarM13083g.f5825k).m5332b("Transfer-Encoding");
                                                ((C0333iz) dc1VarM13083g.f5825k).m5332b("Content-Length");
                                                ((C0333iz) dc1VarM13083g.f5825k).m5332b("Content-Type");
                                            }
                                        }
                                        if (!wx9.m11715a((mp3) c0953zo.f43661b, mp3VarM6926a)) {
                                            ((C0333iz) dc1VarM13083g.f5825k).m5332b("Authorization");
                                        }
                                        dc1VarM13083g.f5823i = mp3VarM6926a;
                                        return new C0953zo(dc1VarM13083g);
                                    }
                                }
                            }
                        default:
                            return null;
                    }
                } else if (((er5) this.f41075b).f8288e && (((rn7Var = (rn7) c0953zo2.f43664e) == null || !(rn7Var instanceof si8)) && (((dq7Var2 = dq7Var.f6531s) == null || dq7Var2.f6524l != 408) && m12352d(dq7Var, 0) <= 0))) {
                    return dq7Var.f6521i;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m12354c(IOException iOException, ye7 ye7Var, C0953zo c0953zo) {
        rn7 rn7Var;
        boolean z = iOException instanceof pk1;
        if (!((er5) this.f41075b).f8288e) {
            return false;
        }
        if ((!z && (((rn7Var = (rn7) c0953zo.f43664e) != null && (rn7Var instanceof si8)) || (iOException instanceof FileNotFoundException))) || (iOException instanceof ProtocolException)) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            if (!(iOException instanceof SocketTimeoutException) || !z) {
                return false;
            }
        } else if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        qr2 qr2Var = ye7Var.f41780z;
        if (qr2Var == null || !qr2Var.f29256e) {
            return false;
        }
        tr2 tr2Var = ye7Var.f41770p;
        tr2Var.getClass();
        lf7 lf7VarMo2118h = tr2Var.mo2118h();
        qr2 qr2Var2 = ye7Var.f41780z;
        return lf7VarMo2118h.m6808a(qr2Var2 != null ? qr2Var2.m8881c() : null);
    }

    public xz0(er5 er5Var) {
        er5Var.getClass();
        this.f41075b = er5Var;
    }
}
