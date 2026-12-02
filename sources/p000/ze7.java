package p000;

import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ze7 extends nl3 implements rr2 {

    /* JADX INFO: renamed from: b */
    public final zq8 f43250b;

    /* JADX INFO: renamed from: c */
    public final rt7 f43251c;

    /* JADX INFO: renamed from: d */
    public final Socket f43252d;

    /* JADX INFO: renamed from: e */
    public final Socket f43253e;

    /* JADX INFO: renamed from: f */
    public final ie3 f43254f;

    /* JADX INFO: renamed from: g */
    public final bb7 f43255g;

    /* JADX INFO: renamed from: h */
    public final oa1 f43256h;

    /* JADX INFO: renamed from: i */
    public pl3 f43257i;

    /* JADX INFO: renamed from: j */
    public boolean f43258j;

    /* JADX INFO: renamed from: k */
    public boolean f43259k;

    /* JADX INFO: renamed from: l */
    public int f43260l;

    /* JADX INFO: renamed from: m */
    public int f43261m;

    /* JADX INFO: renamed from: n */
    public int f43262n;

    /* JADX INFO: renamed from: o */
    public int f43263o;

    /* JADX INFO: renamed from: p */
    public final ArrayList f43264p;

    /* JADX INFO: renamed from: q */
    public long f43265q;

    public ze7(zq8 zq8Var, om2 om2Var, rt7 rt7Var, Socket socket, Socket socket2, ie3 ie3Var, bb7 bb7Var, oa1 oa1Var) {
        rt7Var.getClass();
        socket.getClass();
        socket2.getClass();
        bb7Var.getClass();
        oa1Var.getClass();
        this.f43250b = zq8Var;
        this.f43251c = rt7Var;
        this.f43252d = socket;
        this.f43253e = socket2;
        this.f43254f = ie3Var;
        this.f43255g = bb7Var;
        this.f43256h = oa1Var;
        this.f43263o = 1;
        this.f43264p = new ArrayList();
        this.f43265q = Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: c */
    public static void m12921c(er5 er5Var, rt7 rt7Var, IOException iOException) {
        er5Var.getClass();
        rt7Var.getClass();
        iOException.getClass();
        if (rt7Var.f31128b.type() != Proxy.Type.DIRECT) {
            C0345ja c0345ja = rt7Var.f31127a;
            c0345ja.f15949g.connectFailed(c0345ja.f15950h.m7276g(), rt7Var.f31128b.address(), iOException);
        }
        ct7 ct7Var = er5Var.f8281A;
        synchronized (ct7Var) {
            ((LinkedHashSet) ct7Var.f5083j).add(rt7Var);
        }
    }

    @Override // p000.nl3
    /* JADX INFO: renamed from: a */
    public final void mo7608a(pl3 pl3Var, s68 s68Var) {
        s68Var.getClass();
        synchronized (this) {
            this.f43263o = (s68Var.f31699a & 8) != 0 ? s68Var.f31700b[3] : Integer.MAX_VALUE;
        }
    }

    @Override // p000.rr2
    public final void cancel() {
        wx9.m11717c(this.f43252d);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12922d(C0345ja c0345ja, ArrayList arrayList) {
        mp3 mp3Var = c0345ja.f15950h;
        String str = mp3Var.f22590d;
        TimeZone timeZone = wx9.f39436a;
        if (this.f43264p.size() < this.f43263o && !this.f43258j) {
            rt7 rt7Var = this.f43251c;
            C0345ja c0345ja2 = rt7Var.f31127a;
            C0345ja c0345ja3 = rt7Var.f31127a;
            if (c0345ja2.m5540a(c0345ja)) {
                if (!z14.m12812k(str, c0345ja3.f15950h.f22590d)) {
                    if (this.f43257i != null && arrayList != null && !arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            rt7 rt7Var2 = (rt7) obj;
                            Proxy.Type type = rt7Var2.f31128b.type();
                            Proxy.Type type2 = Proxy.Type.DIRECT;
                            if (type == type2 && rt7Var.f31128b.type() == type2 && z14.m12812k(rt7Var.f31129c, rt7Var2.f31129c)) {
                                if (c0345ja.f15946d != br5.f3177a) {
                                    break;
                                }
                                TimeZone timeZone2 = wx9.f39436a;
                                mp3 mp3Var2 = c0345ja3.f15950h;
                                if (mp3Var.f22591e != mp3Var2.f22591e) {
                                    break;
                                }
                                boolean zM12812k = z14.m12812k(str, mp3Var2.f22590d);
                                ie3 ie3Var = this.f43254f;
                                if (!zM12812k) {
                                    if (!this.f43259k && ie3Var != null) {
                                        List listM5042a = ie3Var.m5042a();
                                        if (!listM5042a.isEmpty()) {
                                            Object obj2 = listM5042a.get(0);
                                            obj2.getClass();
                                            if (!br5.m1314c(str, (X509Certificate) obj2)) {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                try {
                                    p71 p71Var = c0345ja.f15947e;
                                    p71Var.getClass();
                                    ie3Var.getClass();
                                    List listM5042a2 = ie3Var.m5042a();
                                    str.getClass();
                                    listM5042a2.getClass();
                                    Iterator it = p71Var.f26895a.iterator();
                                    if (!it.hasNext()) {
                                        return true;
                                    }
                                    ml1.m7233u(it.next());
                                    throw null;
                                } catch (SSLPeerUnverifiedException unused) {
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000.rr2
    /* JADX INFO: renamed from: e */
    public final void mo1785e() {
        synchronized (this) {
            this.f43258j = true;
        }
    }

    @Override // p000.rr2
    /* JADX INFO: renamed from: f */
    public final void mo1786f(ye7 ye7Var, IOException iOException) {
        synchronized (this) {
            if (!(iOException instanceof ti8)) {
                if (!(this.f43257i != null) || (iOException instanceof pk1)) {
                    this.f43258j = true;
                    if (this.f43261m == 0) {
                        if (iOException != null) {
                            m12921c(ye7Var.f41763i, this.f43251c, iOException);
                        }
                        this.f43260l++;
                    }
                }
            } else if (((ti8) iOException).f34007i == zq2.f43750o) {
                int i = this.f43262n + 1;
                this.f43262n = i;
                if (i > 1) {
                    this.f43258j = true;
                    this.f43260l++;
                }
            } else if (((ti8) iOException).f34007i != zq2.f43751p || !ye7Var.f41779y) {
                this.f43258j = true;
                this.f43260l++;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m12923g(boolean z) {
        long j;
        TimeZone timeZone = wx9.f39436a;
        long jNanoTime = System.nanoTime();
        if (this.f43252d.isClosed() || this.f43253e.isClosed() || this.f43253e.isInputShutdown() || this.f43253e.isOutputShutdown()) {
            return false;
        }
        pl3 pl3Var = this.f43257i;
        if (pl3Var != null) {
            synchronized (pl3Var) {
                return !pl3Var.f27438n && (pl3Var.f27446v >= pl3Var.f27445u || jNanoTime < pl3Var.f27447w);
            }
        }
        synchronized (this) {
            j = jNanoTime - this.f43265q;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        Socket socket = this.f43253e;
        ue7 ue7Var = (ue7) this.f43256h.f25077k;
        socket.getClass();
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !ue7Var.m10707r();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    @Override // p000.rr2
    /* JADX INFO: renamed from: h */
    public final rt7 mo1787h() {
        return this.f43251c;
    }

    /* JADX INFO: renamed from: i */
    public final void m12924i() throws SocketException {
        this.f43265q = System.nanoTime();
        bb7 bb7Var = this.f43255g;
        if (bb7Var == bb7.f2429n || bb7Var == bb7.f2430o) {
            this.f43253e.setSoTimeout(0);
            hf3 hf3Var = hf3.f12688n;
            gx2 gx2Var = gx2.f11900a;
            zq8 zq8Var = this.f43250b;
            dc1 dc1Var = new dc1();
            dc1Var.f5823i = zq8Var;
            dc1Var.f5826l = nl3.f24019a;
            dc1Var.f5827m = gx2.f11900a;
            oa1 oa1Var = this.f43256h;
            String str = this.f43251c.f31127a.f15950h.f22590d;
            oa1Var.getClass();
            str.getClass();
            dc1Var.f5824j = oa1Var;
            dc1Var.f5825k = wx9.f39437b + ' ' + str;
            dc1Var.f5826l = this;
            dc1Var.f5827m = gx2Var;
            pl3 pl3Var = new pl3(dc1Var);
            this.f43257i = pl3Var;
            s68 s68Var = pl3.f27425H;
            this.f43263o = (s68Var.f31699a & 8) != 0 ? s68Var.f31700b[3] : Integer.MAX_VALUE;
            xl3 xl3Var = pl3Var.f27430E;
            synchronized (xl3Var) {
                if (xl3Var.f40552l) {
                    throw new IOException("closed");
                }
                Logger logger = xl3.f40548n;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(wx9.m11718d(">> CONNECTION " + il3.f14731a.mo1487e(), new Object[0]));
                }
                xl3Var.f40549i.m10268g(il3.f14731a);
                xl3Var.f40549i.flush();
            }
            xl3 xl3Var2 = pl3Var.f27430E;
            s68 s68Var2 = pl3Var.f27449y;
            xl3Var2.getClass();
            s68Var2.getClass();
            synchronized (xl3Var2) {
                if (xl3Var2.f40552l) {
                    throw new IOException("closed");
                }
                xl3Var2.m12226i(0, Integer.bitCount(s68Var2.f31699a) * 6, 4, 0);
                for (int i = 0; i < 10; i++) {
                    if ((s68Var2.f31699a & (1 << i)) != 0) {
                        te7 te7Var = xl3Var2.f40549i;
                        if (te7Var.f33867k) {
                            throw new IllegalStateException("closed");
                        }
                        s01 s01Var = te7Var.f33866j;
                        x18 x18VarM9463P = s01Var.m9463P(2);
                        byte[] bArr = x18VarM9463P.f39588a;
                        int i2 = x18VarM9463P.f39590c;
                        bArr[i2] = (byte) ((i >>> 8) & 255);
                        bArr[i2 + 1] = (byte) (i & 255);
                        x18VarM9463P.f39590c = i2 + 2;
                        s01Var.f31374j += 2;
                        te7Var.m10267f();
                        xl3Var2.f40549i.m10272p(s68Var2.f31700b[i]);
                    }
                }
                xl3Var2.f40549i.flush();
            }
            int iM9638a = pl3Var.f27449y.m9638a();
            if (iM9638a != 65535) {
                pl3Var.f27430E.m12231u(0, iM9638a - 65535);
            }
            yq8.m12711c(pl3Var.f27439o.m13093d(), pl3Var.f27435k, 0L, pl3Var.f27431F, 6);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        rt7 rt7Var = this.f43251c;
        sb.append(rt7Var.f31127a.f15950h.f22590d);
        sb.append(':');
        sb.append(rt7Var.f31127a.f15950h.f22591e);
        sb.append(", proxy=");
        sb.append(rt7Var.f31128b);
        sb.append(" hostAddress=");
        sb.append(rt7Var.f31129c);
        sb.append(" cipherSuite=");
        ie3 ie3Var = this.f43254f;
        sb.append(ie3Var != null ? ie3Var.f14422b : "none");
        sb.append(" protocol=");
        sb.append(this.f43255g);
        sb.append('}');
        return sb.toString();
    }
}
