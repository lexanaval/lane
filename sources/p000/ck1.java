package p000;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ck1 implements wt7, rr2 {

    /* JADX INFO: renamed from: a */
    public final zq8 f4540a;

    /* JADX INFO: renamed from: b */
    public final om2 f4541b;

    /* JADX INFO: renamed from: c */
    public final int f4542c;

    /* JADX INFO: renamed from: d */
    public final int f4543d;

    /* JADX INFO: renamed from: e */
    public final int f4544e;

    /* JADX INFO: renamed from: f */
    public final int f4545f;

    /* JADX INFO: renamed from: g */
    public final boolean f4546g;

    /* JADX INFO: renamed from: h */
    public final ye7 f4547h;

    /* JADX INFO: renamed from: i */
    public final lf7 f4548i;

    /* JADX INFO: renamed from: j */
    public final rt7 f4549j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f4550k;

    /* JADX INFO: renamed from: l */
    public final C0953zo f4551l;

    /* JADX INFO: renamed from: m */
    public final int f4552m;

    /* JADX INFO: renamed from: n */
    public final boolean f4553n;

    /* JADX INFO: renamed from: o */
    public volatile boolean f4554o;

    /* JADX INFO: renamed from: p */
    public Socket f4555p;

    /* JADX INFO: renamed from: q */
    public Socket f4556q;

    /* JADX INFO: renamed from: r */
    public ie3 f4557r;

    /* JADX INFO: renamed from: s */
    public bb7 f4558s;

    /* JADX INFO: renamed from: t */
    public oa1 f4559t;

    /* JADX INFO: renamed from: u */
    public ze7 f4560u;

    public ck1(zq8 zq8Var, om2 om2Var, int i, int i2, int i3, int i4, boolean z, ye7 ye7Var, lf7 lf7Var, rt7 rt7Var, ArrayList arrayList, C0953zo c0953zo, int i5, boolean z2) {
        rt7Var.getClass();
        this.f4540a = zq8Var;
        this.f4541b = om2Var;
        this.f4542c = i;
        this.f4543d = i2;
        this.f4544e = i3;
        this.f4545f = i4;
        this.f4546g = z;
        this.f4547h = ye7Var;
        this.f4548i = lf7Var;
        this.f4549j = rt7Var;
        this.f4550k = arrayList;
        this.f4551l = c0953zo;
        this.f4552m = i5;
        this.f4553n = z2;
    }

    @Override // p000.wt7
    /* JADX INFO: renamed from: a */
    public final wt7 mo584a() {
        return new ck1(this.f4540a, this.f4541b, this.f4542c, this.f4543d, this.f4544e, this.f4545f, this.f4546g, this.f4547h, this.f4548i, this.f4549j, this.f4550k, this.f4551l, this.f4552m, this.f4553n);
    }

    @Override // p000.wt7
    /* JADX INFO: renamed from: b */
    public final ze7 mo585b() {
        ct7 ct7Var = this.f4547h.f41763i.f8281A;
        rt7 rt7Var = this.f4549j;
        synchronized (ct7Var) {
            rt7Var.getClass();
            ((LinkedHashSet) ct7Var.f5083j).remove(rt7Var);
        }
        ze7 ze7Var = this.f4560u;
        ze7Var.getClass();
        this.f4549j.getClass();
        br7 br7VarM6811d = this.f4548i.m6811d(this, this.f4550k);
        if (br7VarM6811d != null) {
            return br7VarM6811d.f3186a;
        }
        synchronized (ze7Var) {
            om2 om2Var = this.f4541b;
            TimeZone timeZone = wx9.f39436a;
            ((ConcurrentLinkedQueue) om2Var.f25886d).add(ze7Var);
            ((yq8) om2Var.f25884b).m12714d((af7) om2Var.f25885c, 0L);
            this.f4547h.m12623a(ze7Var);
        }
        return ze7Var;
    }

    @Override // p000.wt7
    /* JADX INFO: renamed from: c */
    public final boolean mo586c() {
        return this.f4558s != null;
    }

    @Override // p000.wt7
    public final void cancel() {
        this.f4554o = true;
        Socket socket = this.f4555p;
        if (socket != null) {
            wx9.m11717c(socket);
        }
    }

    @Override // p000.wt7
    /* JADX INFO: renamed from: d */
    public final vt7 mo587d() {
        Socket socket;
        Socket socket2;
        rt7 rt7Var = this.f4549j;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f4547h.f41762A;
        if (this.f4555p != null) {
            fr2.m3619r("TCP already connected");
            return null;
        }
        copyOnWriteArrayList.add(this);
        boolean z = false;
        try {
            try {
                rt7Var.f31129c.getClass();
                m1788i();
                z = true;
                vt7 vt7Var = new vt7(this, (Throwable) null, 6);
                copyOnWriteArrayList.remove(this);
                return vt7Var;
            } catch (IOException e) {
                C0345ja c0345ja = rt7Var.f31127a;
                if (rt7Var.f31128b.type() != Proxy.Type.DIRECT) {
                    C0345ja c0345ja2 = rt7Var.f31127a;
                    c0345ja2.f15949g.connectFailed(c0345ja2.f15950h.m7276g(), rt7Var.f31128b.address(), e);
                }
                rt7Var.f31129c.getClass();
                vt7 vt7Var2 = new vt7(this, e, 2);
                copyOnWriteArrayList.remove(this);
                if (!z && (socket2 = this.f4555p) != null) {
                    wx9.m11717c(socket2);
                }
                return vt7Var2;
            }
        } catch (Throwable th) {
            copyOnWriteArrayList.remove(this);
            if (!z && (socket = this.f4555p) != null) {
                wx9.m11717c(socket);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:79:0x011d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0121  */
    @Override // p000.wt7
    /* JADX INFO: renamed from: g */
    public final vt7 mo588g() throws Throwable {
        ck1 ck1VarM1791l;
        Socket socket;
        ck1 ck1Var;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f4547h.f41762A;
        Socket socket2 = this.f4555p;
        ck1 ck1Var2 = null;
        if (socket2 == null) {
            fr2.m3618q("TCP not connected");
            return null;
        }
        if (mo586c()) {
            fr2.m3619r("already connected");
            return null;
        }
        rt7 rt7Var = this.f4549j;
        C0345ja c0345ja = rt7Var.f31127a;
        InetSocketAddress inetSocketAddress = rt7Var.f31129c;
        C0345ja c0345ja2 = rt7Var.f31127a;
        List list = c0345ja.f15952j;
        copyOnWriteArrayList.add(this);
        boolean z = false;
        try {
            try {
                if (this.f4551l != null) {
                    vt7 vt7VarM1790k = m1790k();
                    if (vt7VarM1790k.f37562c != null) {
                        copyOnWriteArrayList.remove(this);
                        Socket socket3 = this.f4556q;
                        if (socket3 != null) {
                            wx9.m11717c(socket3);
                        }
                        wx9.m11717c(socket2);
                        return vt7VarM1790k;
                    }
                }
                if (c0345ja2.f15945c != null) {
                    oa1 oa1Var = this.f4559t;
                    if (oa1Var == null) {
                        z14.m12800N("socket");
                        throw null;
                    }
                    if (((ue7) oa1Var.f25077k).f35567j.m9479r()) {
                        oa1 oa1Var2 = this.f4559t;
                        if (oa1Var2 == null) {
                            z14.m12800N("socket");
                            throw null;
                        }
                        if (((te7) oa1Var2.f25078l).f33866j.m9479r()) {
                            SSLSocketFactory sSLSocketFactory = c0345ja2.f15945c;
                            mp3 mp3Var = c0345ja2.f15950h;
                            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket2, mp3Var.f22590d, mp3Var.f22591e, true);
                            socketCreateSocket.getClass();
                            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
                            ck1 ck1VarM1792m = m1792m(list, sSLSocket);
                            rk1 rk1Var = (rk1) list.get(ck1VarM1792m.f4552m);
                            ck1VarM1791l = ck1VarM1792m.m1791l(list, sSLSocket);
                            try {
                                rk1Var.m9304a(sSLSocket, ck1VarM1792m.f4553n);
                                m1789j(sSLSocket, rk1Var);
                                ck1Var = ck1VarM1791l;
                            } catch (IOException e) {
                                e = e;
                                inetSocketAddress.getClass();
                                if (this.f4546g && !(e instanceof ProtocolException) && !(e instanceof InterruptedIOException) && ((!(e instanceof SSLHandshakeException) || !(e.getCause() instanceof CertificateException)) && !(e instanceof SSLPeerUnverifiedException) && (e instanceof SSLException))) {
                                    ck1Var2 = ck1VarM1791l;
                                }
                                vt7 vt7Var = new vt7(this, ck1Var2, e);
                                copyOnWriteArrayList.remove(this);
                                if (!z) {
                                    socket = this.f4556q;
                                    if (socket != null) {
                                        wx9.m11717c(socket);
                                    }
                                    wx9.m11717c(socket2);
                                }
                                return vt7Var;
                            }
                        }
                    }
                    throw new IOException("TLS tunnel buffered too many bytes!");
                }
                this.f4556q = socket2;
                List list2 = c0345ja2.f15951i;
                bb7 bb7Var = bb7.f2430o;
                if (!list2.contains(bb7Var)) {
                    bb7Var = bb7.f2427l;
                }
                this.f4558s = bb7Var;
                ck1Var = null;
                try {
                    zq8 zq8Var = this.f4540a;
                    om2 om2Var = this.f4541b;
                    rt7 rt7Var2 = this.f4549j;
                    Socket socket4 = this.f4556q;
                    socket4.getClass();
                    ie3 ie3Var = this.f4557r;
                    bb7 bb7Var2 = this.f4558s;
                    bb7Var2.getClass();
                    oa1 oa1Var3 = this.f4559t;
                    if (oa1Var3 == null) {
                        z14.m12800N("socket");
                        throw null;
                    }
                    ze7 ze7Var = new ze7(zq8Var, om2Var, rt7Var2, socket2, socket4, ie3Var, bb7Var2, oa1Var3);
                    this.f4560u = ze7Var;
                    ze7Var.m12924i();
                    inetSocketAddress.getClass();
                    try {
                        vt7 vt7Var2 = new vt7(this, (Throwable) null, 6);
                        copyOnWriteArrayList.remove(this);
                        return vt7Var2;
                    } catch (IOException e2) {
                        e = e2;
                        z = true;
                        ck1VarM1791l = ck1Var;
                        inetSocketAddress.getClass();
                        if (this.f4546g) {
                            ck1Var2 = ck1VarM1791l;
                        }
                        vt7 vt7Var3 = new vt7(this, ck1Var2, e);
                        copyOnWriteArrayList.remove(this);
                        if (!z) {
                            socket = this.f4556q;
                            if (socket != null) {
                                wx9.m11717c(socket);
                            }
                            wx9.m11717c(socket2);
                        }
                        return vt7Var3;
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        copyOnWriteArrayList.remove(this);
                        if (!z) {
                            Socket socket5 = this.f4556q;
                            if (socket5 != null) {
                                wx9.m11717c(socket5);
                            }
                            wx9.m11717c(socket2);
                        }
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                }
            } catch (IOException e4) {
                e = e4;
                ck1VarM1791l = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // p000.rr2
    /* JADX INFO: renamed from: h */
    public final rt7 mo1787h() {
        return this.f4549j;
    }

    /* JADX INFO: renamed from: i */
    public final void m1788i() throws IOException {
        Socket socketCreateSocket;
        Proxy.Type type = this.f4549j.f31128b.type();
        int i = type == null ? -1 : bk1.f2774a[type.ordinal()];
        if (i == 1 || i == 2) {
            socketCreateSocket = this.f4549j.f31127a.f15944b.createSocket();
            socketCreateSocket.getClass();
        } else {
            socketCreateSocket = new Socket(this.f4549j.f31128b);
        }
        this.f4555p = socketCreateSocket;
        if (this.f4554o) {
            bf2.m1141l("canceled");
            return;
        }
        socketCreateSocket.setSoTimeout(this.f4545f);
        try {
            r36 r36Var = r36.f29918a;
            r36.f29918a.mo3033e(socketCreateSocket, this.f4549j.f31129c, this.f4544e);
            try {
                this.f4559t = new oa1(new s58(socketCreateSocket));
            } catch (NullPointerException e) {
                if (z14.m12812k(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f4549j.f31129c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m1789j(SSLSocket sSLSocket, rk1 rk1Var) {
        bb7 bb7VarM13114t;
        C0345ja c0345ja = this.f4549j.f31127a;
        try {
            if (rk1Var.f30667b) {
                r36 r36Var = r36.f29918a;
                r36.f29918a.mo3032d(sSLSocket, c0345ja.f15950h.f22590d, c0345ja.f15951i);
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            session.getClass();
            ie3 ie3VarM2773D = e65.m2773D(session);
            HostnameVerifier hostnameVerifier = c0345ja.f15946d;
            hostnameVerifier.getClass();
            if (hostnameVerifier.verify(c0345ja.f15950h.f22590d, session)) {
                p71 p71Var = c0345ja.f15947e;
                p71Var.getClass();
                this.f4557r = new ie3(ie3VarM2773D.f14421a, ie3VarM2773D.f14422b, ie3VarM2773D.f14423c, new C0053bc(p71Var, ie3VarM2773D, c0345ja, (byte) 18));
                c0345ja.f15950h.f22590d.getClass();
                Iterator it = p71Var.f26895a.iterator();
                String strMo3034f = null;
                if (it.hasNext()) {
                    ml1.m7233u(it.next());
                    throw null;
                }
                if (rk1Var.f30667b) {
                    r36 r36Var2 = r36.f29918a;
                    strMo3034f = r36.f29918a.mo3034f(sSLSocket);
                }
                this.f4556q = sSLSocket;
                this.f4559t = new oa1(new s58(sSLSocket));
                if (strMo3034f != null) {
                    bb7.f2425j.getClass();
                    bb7VarM13114t = C0958zt.m13114t(strMo3034f);
                } else {
                    bb7VarM13114t = bb7.f2427l;
                }
                this.f4558s = bb7VarM13114t;
                r36 r36Var3 = r36.f29918a;
                r36.f29918a.getClass();
                return;
            }
            List listM5042a = ie3VarM2773D.m5042a();
            if (listM5042a.isEmpty()) {
                throw new SSLPeerUnverifiedException("Hostname " + c0345ja.f15950h.f22590d + " not verified (no certificates)");
            }
            Object obj = listM5042a.get(0);
            obj.getClass();
            X509Certificate x509Certificate = (X509Certificate) obj;
            StringBuilder sb = new StringBuilder("\n            |Hostname ");
            sb.append(c0345ja.f15950h.f22590d);
            sb.append(" not verified:\n            |    certificate: ");
            p71 p71Var2 = p71.f26894c;
            StringBuilder sb2 = new StringBuilder("sha256/");
            k41 k41Var = k41.f17258l;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            encoded.getClass();
            sb2.append(C0769up.m10781y(encoded).mo1485c("SHA-256").mo1484a());
            sb.append(sb2.toString());
            sb.append("\n            |    DN: ");
            sb.append(x509Certificate.getSubjectDN().getName());
            sb.append("\n            |    subjectAltNames: ");
            sb.append(xb1.m12073x0(br5.m1312a(x509Certificate, 7), br5.m1312a(x509Certificate, 2)));
            sb.append("\n            ");
            throw new SSLPeerUnverifiedException(ol8.m8085K(sb.toString()));
        } catch (Throwable th) {
            r36 r36Var4 = r36.f29918a;
            r36.f29918a.getClass();
            wx9.m11717c(sSLSocket);
            throw th;
        }
    }

    /* JADX INFO: renamed from: k */
    public final vt7 m1790k() throws IOException {
        C0953zo c0953zo = this.f4551l;
        c0953zo.getClass();
        String str = "CONNECT " + wx9.m11722h(this.f4549j.f31127a.f15950h, true) + " HTTP/1.1";
        oa1 oa1Var = this.f4559t;
        if (oa1Var == null) {
            z14.m12800N("socket");
            throw null;
        }
        hl3 hl3Var = new hl3(null, this, oa1Var);
        oa1 oa1Var2 = this.f4559t;
        if (oa1Var2 == null) {
            z14.m12800N("socket");
            throw null;
        }
        mz8 mz8VarMo1812c = ((ue7) oa1Var2.f25077k).f35566i.mo1812c();
        long j = this.f4542c;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        mz8VarMo1812c.mo2742g(j, timeUnit);
        oa1 oa1Var3 = this.f4559t;
        if (oa1Var3 == null) {
            z14.m12800N("socket");
            throw null;
        }
        ((te7) oa1Var3.f25078l).f33865i.mo2419c().mo2742g(this.f4543d, timeUnit);
        hl3Var.m4610l((af3) c0953zo.f43663d, str);
        hl3Var.mo4601c();
        cq7 cq7VarMo4604f = hl3Var.mo4604f(false);
        cq7VarMo4604f.getClass();
        cq7VarMo4604f.f4956a = c0953zo;
        dq7 dq7VarM2059a = cq7VarMo4604f.m2059a();
        int i = dq7VarM2059a.f6524l;
        long jM11719e = wx9.m11719e(dq7VarM2059a);
        if (jM11719e != -1) {
            fl3 fl3VarM4609k = hl3Var.m4609k((mp3) dq7VarM2059a.f6521i.f43661b, jM11719e);
            wx9.m11720f(fl3VarM4609k, Integer.MAX_VALUE);
            fl3VarM4609k.close();
        }
        if (i == 200) {
            return new vt7(this, (Throwable) null, 6);
        }
        if (i == 407) {
            bf2.m1141l("Failed to authenticate with proxy");
            return null;
        }
        bf2.m1141l(ov6.m8185m(i, "Unexpected response code for CONNECT: "));
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final ck1 m1791l(List list, SSLSocket sSLSocket) {
        String[] strArr;
        String[] strArr2;
        int i = this.f4552m;
        int size = list.size();
        for (int i2 = i + 1; i2 < size; i2++) {
            rk1 rk1Var = (rk1) list.get(i2);
            rk1Var.getClass();
            if (rk1Var.f30666a && (((strArr = rk1Var.f30669d) == null || ux9.m10823f(strArr, sSLSocket.getEnabledProtocols(), yh5.f41882j)) && ((strArr2 = rk1Var.f30668c) == null || ux9.m10823f(strArr2, sSLSocket.getEnabledCipherSuites(), m91.f21042c)))) {
                return new ck1(this.f4540a, this.f4541b, this.f4542c, this.f4543d, this.f4544e, this.f4545f, this.f4546g, this.f4547h, this.f4548i, this.f4549j, this.f4550k, this.f4551l, i2, i != -1);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final ck1 m1792m(List list, SSLSocket sSLSocket) throws UnknownServiceException {
        if (this.f4552m != -1) {
            return this;
        }
        ck1 ck1VarM1791l = m1791l(list, sSLSocket);
        if (ck1VarM1791l != null) {
            return ck1VarM1791l;
        }
        StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
        sb.append(this.f4553n);
        sb.append(", modes=");
        sb.append(list);
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        enabledProtocols.getClass();
        String string = Arrays.toString(enabledProtocols);
        string.getClass();
        sb.append(", supported protocols=");
        sb.append(string);
        throw new UnknownServiceException(sb.toString());
    }

    @Override // p000.rr2
    /* JADX INFO: renamed from: e */
    public final void mo1785e() {
    }

    @Override // p000.rr2
    /* JADX INFO: renamed from: f */
    public final void mo1786f(ye7 ye7Var, IOException iOException) {
    }
}
