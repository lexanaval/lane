package p000;

import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lf7 {

    /* JADX INFO: renamed from: a */
    public final zq8 f19685a;

    /* JADX INFO: renamed from: b */
    public final om2 f19686b;

    /* JADX INFO: renamed from: c */
    public final int f19687c;

    /* JADX INFO: renamed from: d */
    public final int f19688d;

    /* JADX INFO: renamed from: e */
    public final int f19689e;

    /* JADX INFO: renamed from: f */
    public final int f19690f;

    /* JADX INFO: renamed from: g */
    public final boolean f19691g;

    /* JADX INFO: renamed from: h */
    public final boolean f19692h;

    /* JADX INFO: renamed from: i */
    public final C0345ja f19693i;

    /* JADX INFO: renamed from: j */
    public final ct7 f19694j;

    /* JADX INFO: renamed from: k */
    public final ye7 f19695k;

    /* JADX INFO: renamed from: l */
    public final boolean f19696l;

    /* JADX INFO: renamed from: m */
    public tf1 f19697m;

    /* JADX INFO: renamed from: n */
    public if7 f19698n;

    /* JADX INFO: renamed from: o */
    public rt7 f19699o;

    /* JADX INFO: renamed from: p */
    public final g00 f19700p;

    public lf7(zq8 zq8Var, om2 om2Var, int i, int i2, int i3, int i4, boolean z, boolean z2, C0345ja c0345ja, ct7 ct7Var, ye7 ye7Var, C0953zo c0953zo) {
        zq8Var.getClass();
        ct7Var.getClass();
        this.f19685a = zq8Var;
        this.f19686b = om2Var;
        this.f19687c = i;
        this.f19688d = i2;
        this.f19689e = i3;
        this.f19690f = i4;
        this.f19691g = z;
        this.f19692h = z2;
        this.f19693i = c0345ja;
        this.f19694j = ct7Var;
        this.f19695k = ye7Var;
        this.f19696l = !z14.m12812k((String) c0953zo.f43662c, "GET");
        this.f19700p = new g00();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6808a(ze7 ze7Var) {
        if7 if7Var;
        rt7 rt7Var;
        if (this.f19700p.isEmpty() && this.f19699o == null) {
            if (ze7Var != null) {
                synchronized (ze7Var) {
                    rt7Var = null;
                    if (ze7Var.f43260l == 0 && ze7Var.f43258j && wx9.m11715a(ze7Var.f43251c.f31127a.f15950h, this.f19693i.f15950h)) {
                        rt7Var = ze7Var.f43251c;
                    }
                }
                if (rt7Var != null) {
                    this.f19699o = rt7Var;
                    return true;
                }
            }
            tf1 tf1Var = this.f19697m;
            if ((tf1Var == null || tf1Var.f33880j >= ((ArrayList) tf1Var.f33881k).size()) && (if7Var = this.f19698n) != null) {
                return if7Var.m5049a();
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f A[Catch: all -> 0x0326, TRY_LEAVE, TryCatch #1 {, blocks: (B:6:0x000f, B:8:0x0013, B:10:0x001e, B:12:0x002e, B:18:0x003f), top: B:171:0x000f }] */
    /* JADX INFO: renamed from: b */
    public final wt7 m6809b() {
        br7 br7Var;
        ck1 ck1VarM6810c;
        String hostAddress;
        int port;
        List listM13034m;
        boolean zContains;
        Socket socketM12630h;
        ze7 ze7Var = this.f19695k.f41771q;
        if (ze7Var != null) {
            boolean zM12923g = ze7Var.m12923g(this.f19696l);
            synchronized (ze7Var) {
                boolean z = ze7Var.f43258j;
                if (!zM12923g) {
                    ze7Var.f43258j = true;
                    socketM12630h = this.f19695k.m12630h();
                } else if (z) {
                    socketM12630h = this.f19695k.m12630h();
                } else {
                    mp3 mp3Var = ze7Var.f43251c.f31127a.f15950h;
                    mp3 mp3Var2 = this.f19693i.f15950h;
                    if (mp3Var.f22591e == mp3Var2.f22591e && z14.m12812k(mp3Var.f22590d, mp3Var2.f22590d)) {
                        socketM12630h = null;
                    } else {
                        socketM12630h = this.f19695k.m12630h();
                    }
                }
            }
            if (this.f19695k.f41771q == null) {
                if (socketM12630h != null) {
                    wx9.m11717c(socketM12630h);
                }
                br7Var = null;
            } else {
                if (socketM12630h != null) {
                    fr2.m3619r("Check failed.");
                    return null;
                }
                br7Var = new br7(ze7Var);
            }
        } else {
            br7Var = null;
        }
        if (br7Var != null) {
            return br7Var;
        }
        br7 br7VarM6811d = m6811d(null, null);
        if (br7VarM6811d != null) {
            return br7VarM6811d;
        }
        if (!this.f19700p.isEmpty()) {
            return (wt7) this.f19700p.removeFirst();
        }
        rt7 rt7Var = this.f19699o;
        if (rt7Var != null) {
            this.f19699o = null;
            ck1VarM6810c = m6810c(rt7Var, null);
        } else {
            tf1 tf1Var = this.f19697m;
            if (tf1Var == null || tf1Var.f33880j >= ((ArrayList) tf1Var.f33881k).size()) {
                if7 if7Var = this.f19698n;
                if (if7Var == null) {
                    if7Var = new if7(this.f19693i, this.f19694j, this.f19695k, this.f19692h);
                    this.f19698n = if7Var;
                }
                if (!if7Var.m5049a()) {
                    bf2.m1141l("exhausted all routes");
                    return null;
                }
                if (!if7Var.m5049a()) {
                    bf2.m1136e();
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                while (if7Var.f14497c < if7Var.f14496b.size()) {
                    C0345ja c0345ja = (C0345ja) if7Var.f14498d;
                    if (if7Var.f14497c >= if7Var.f14496b.size()) {
                        throw new SocketException("No route to " + c0345ja.f15950h.f22590d + "; exhausted proxy configurations: " + if7Var.f14496b);
                    }
                    List list = if7Var.f14496b;
                    int i = if7Var.f14497c;
                    if7Var.f14497c = i + 1;
                    Proxy proxy = (Proxy) list.get(i);
                    ArrayList arrayList2 = new ArrayList();
                    if7Var.f14500f = arrayList2;
                    if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                        mp3 mp3Var3 = c0345ja.f15950h;
                        hostAddress = mp3Var3.f22590d;
                        port = mp3Var3.f22591e;
                    } else {
                        SocketAddress socketAddressAddress = proxy.address();
                        if (!(socketAddressAddress instanceof InetSocketAddress)) {
                            px7.m8573j(socketAddressAddress.getClass(), "Proxy.address() is not an InetSocketAddress: ");
                            return null;
                        }
                        InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                        InetAddress address = inetSocketAddress.getAddress();
                        if (address == null) {
                            hostAddress = inetSocketAddress.getHostName();
                            hostAddress.getClass();
                        } else {
                            hostAddress = address.getHostAddress();
                            hostAddress.getClass();
                        }
                        port = inetSocketAddress.getPort();
                    }
                    if (1 > port || port >= 65536) {
                        throw new SocketException("No route to " + hostAddress + ':' + port + "; port is out of range");
                    }
                    if (proxy.type() == Proxy.Type.SOCKS) {
                        arrayList2.add(InetSocketAddress.createUnresolved(hostAddress, port));
                    } else {
                        xk7 xk7Var = nr9.f24284a;
                        hostAddress.getClass();
                        if (nr9.f24284a.m12222d(hostAddress)) {
                            listM13034m = zl5.m13004D(InetAddress.getByName(hostAddress));
                        } else {
                            try {
                                InetAddress[] allByName = InetAddress.getAllByName(hostAddress);
                                allByName.getClass();
                                List listM9104o0 = r00.m9104o0(allByName);
                                if (listM9104o0.isEmpty()) {
                                    throw new UnknownHostException(c0345ja.f15943a + " returned no addresses for " + hostAddress);
                                }
                                listM13034m = listM9104o0;
                            } catch (NullPointerException e) {
                                UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(hostAddress));
                                unknownHostException.initCause(e);
                                throw unknownHostException;
                            }
                        }
                        if (if7Var.f14495a && listM13034m.size() >= 2) {
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj : listM13034m) {
                                if (((InetAddress) obj) instanceof Inet6Address) {
                                    arrayList3.add(obj);
                                } else {
                                    arrayList4.add(obj);
                                }
                            }
                            if (!arrayList3.isEmpty() && !arrayList4.isEmpty()) {
                                byte[] bArr = ux9.f36267a;
                                Iterator it = arrayList3.iterator();
                                Iterator it2 = arrayList4.iterator();
                                bp4 bp4VarM13037p = zl5.m13037p();
                                while (true) {
                                    if (!it.hasNext() && !it2.hasNext()) {
                                        break;
                                    }
                                    if (it.hasNext()) {
                                        bp4VarM13037p.add(it.next());
                                    }
                                    if (it2.hasNext()) {
                                        bp4VarM13037p.add(it2.next());
                                    }
                                }
                                listM13034m = zl5.m13034m(bp4VarM13037p);
                            }
                        }
                        Iterator it3 = listM13034m.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(new InetSocketAddress((InetAddress) it3.next(), port));
                        }
                    }
                    Iterator it4 = ((List) if7Var.f14500f).iterator();
                    while (it4.hasNext()) {
                        rt7 rt7Var2 = new rt7((C0345ja) if7Var.f14498d, proxy, (InetSocketAddress) it4.next());
                        ct7 ct7Var = (ct7) if7Var.f14499e;
                        synchronized (ct7Var) {
                            zContains = ((LinkedHashSet) ct7Var.f5083j).contains(rt7Var2);
                        }
                        if (zContains) {
                            ((ArrayList) if7Var.f14501g).add(rt7Var2);
                        } else {
                            arrayList.add(rt7Var2);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        break;
                    }
                }
                if (arrayList.isEmpty()) {
                    xb1.m12045Y(arrayList, (ArrayList) if7Var.f14501g);
                    ((ArrayList) if7Var.f14501g).clear();
                }
                tf1 tf1Var2 = new tf1(arrayList);
                this.f19697m = tf1Var2;
                if (this.f19695k.f41779y) {
                    bf2.m1141l("Canceled");
                    return null;
                }
                if (tf1Var2.f33880j >= arrayList.size()) {
                    bf2.m1136e();
                    return null;
                }
                int i2 = tf1Var2.f33880j;
                tf1Var2.f33880j = i2 + 1;
                ck1VarM6810c = m6810c((rt7) arrayList.get(i2), arrayList);
            } else {
                int i3 = tf1Var.f33880j;
                ArrayList arrayList5 = (ArrayList) tf1Var.f33881k;
                if (i3 >= arrayList5.size()) {
                    bf2.m1136e();
                    return null;
                }
                int i4 = tf1Var.f33880j;
                tf1Var.f33880j = i4 + 1;
                ck1VarM6810c = m6810c((rt7) arrayList5.get(i4), null);
            }
        }
        br7 br7VarM6811d2 = m6811d(ck1VarM6810c, ck1VarM6810c.f4550k);
        return br7VarM6811d2 != null ? br7VarM6811d2 : ck1VarM6810c;
    }

    /* JADX INFO: renamed from: c */
    public final ck1 m6810c(rt7 rt7Var, ArrayList arrayList) throws UnknownServiceException {
        bb7 bb7Var = bb7.f2430o;
        rt7Var.getClass();
        C0345ja c0345ja = rt7Var.f31127a;
        if (c0345ja.f15945c == null) {
            if (!c0345ja.f15952j.contains(rk1.f30665f)) {
                throw new UnknownServiceException("CLEARTEXT communication not enabled for client");
            }
            String str = rt7Var.f31127a.f15950h.f22590d;
            r36 r36Var = r36.f29918a;
            if (!r36.f29918a.mo3035h(str)) {
                throw new UnknownServiceException(ml1.m7224l("CLEARTEXT communication to ", str, " not permitted by network security policy"));
            }
        } else if (c0345ja.f15951i.contains(bb7Var)) {
            throw new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS");
        }
        C0953zo c0953zo = null;
        if (rt7Var.f31128b.type() == Proxy.Type.HTTP) {
            C0345ja c0345ja2 = rt7Var.f31127a;
            if (c0345ja2.f15945c != null || c0345ja2.f15951i.contains(bb7Var)) {
                dc1 dc1Var = new dc1((byte) 14);
                dc1Var.f5823i = rt7Var.f31127a.f15950h;
                dc1Var.m2298A("CONNECT", null);
                dc1Var.m2325w("Host", wx9.m11722h(rt7Var.f31127a.f15950h, true));
                dc1Var.m2325w("Proxy-Connection", "Keep-Alive");
                dc1Var.m2325w("User-Agent", "okhttp/5.3.2");
                c0953zo = new C0953zo(dc1Var);
                fq7 fq7Var = gq7.f11654i;
                ArrayList arrayList2 = new ArrayList(20);
                qp4.m8861t("Proxy-Authenticate");
                qp4.m8862u("OkHttp-Preemptive", "Proxy-Authenticate");
                int i = 0;
                while (i < arrayList2.size()) {
                    if ("Proxy-Authenticate".equalsIgnoreCase((String) arrayList2.get(i))) {
                        arrayList2.remove(i);
                        arrayList2.remove(i);
                        i -= 2;
                    }
                    i += 2;
                }
                arrayList2.add("Proxy-Authenticate");
                arrayList2.add(nl8.m7639L0("OkHttp-Preemptive").toString());
                new af3((String[]) arrayList2.toArray(new String[0]));
                fq7Var.getClass();
            }
        }
        return new ck1(this.f19685a, this.f19686b, this.f19687c, this.f19688d, this.f19689e, this.f19690f, this.f19691g, this.f19695k, this, rt7Var, arrayList, c0953zo, -1, false);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c A[Catch: all -> 0x0062, TryCatch #0 {, blocks: (B:14:0x0033, B:19:0x003c, B:22:0x0044), top: B:48:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    /* JADX WARN: Code duplicated, block: B:22:0x0044 A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #0 {, blocks: (B:14:0x0033, B:19:0x003c, B:22:0x0044), top: B:48:0x0033 }] */
    /* JADX INFO: renamed from: d */
    public final br7 m6811d(ck1 ck1Var, ArrayList arrayList) {
        ze7 ze7Var;
        boolean z;
        Socket socketM12630h;
        om2 om2Var = this.f19686b;
        boolean z2 = this.f19696l;
        C0345ja c0345ja = this.f19693i;
        ye7 ye7Var = this.f19695k;
        boolean z3 = ck1Var != null && ck1Var.mo586c();
        Iterator it = ((ConcurrentLinkedQueue) om2Var.f25886d).iterator();
        it.getClass();
        while (true) {
            if (!it.hasNext()) {
                ze7Var = null;
                break;
            }
            ze7Var = (ze7) it.next();
            ze7Var.getClass();
            synchronized (ze7Var) {
                if (z3) {
                    if (!(ze7Var.f43257i != null)) {
                        z = false;
                    } else if (ze7Var.m12922d(c0345ja, arrayList)) {
                        ye7Var.m12623a(ze7Var);
                        z = true;
                    } else {
                        z = false;
                    }
                } else if (ze7Var.m12922d(c0345ja, arrayList)) {
                    z = false;
                } else {
                    ye7Var.m12623a(ze7Var);
                    z = true;
                }
            }
            if (z) {
                if (ze7Var.m12923g(z2)) {
                    break;
                }
                synchronized (ze7Var) {
                    ze7Var.f43258j = true;
                    socketM12630h = ye7Var.m12630h();
                }
                if (socketM12630h != null) {
                    wx9.m11717c(socketM12630h);
                }
            }
        }
        if (ze7Var == null) {
            return null;
        }
        if (ck1Var != null) {
            this.f19699o = ck1Var.f4549j;
            Socket socket = ck1Var.f4556q;
            if (socket != null) {
                wx9.m11717c(socket);
            }
        }
        return new br7(ze7Var);
    }
}
