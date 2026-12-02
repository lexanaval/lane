package p000;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ql3 implements sr2 {

    /* JADX INFO: renamed from: g */
    public static final List f28936g = wx9.m11724j(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority"});

    /* JADX INFO: renamed from: h */
    public static final List f28937h = wx9.m11724j(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade"});

    /* JADX INFO: renamed from: a */
    public final ze7 f28938a;

    /* JADX INFO: renamed from: b */
    public final ig4 f28939b;

    /* JADX INFO: renamed from: c */
    public final pl3 f28940c;

    /* JADX INFO: renamed from: d */
    public volatile wl3 f28941d;

    /* JADX INFO: renamed from: e */
    public final bb7 f28942e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f28943f;

    public ql3(er5 er5Var, ze7 ze7Var, ig4 ig4Var, pl3 pl3Var) {
        er5Var.getClass();
        pl3Var.getClass();
        this.f28938a = ze7Var;
        this.f28939b = ig4Var;
        this.f28940c = pl3Var;
        List list = er5Var.f8301r;
        bb7 bb7Var = bb7.f2430o;
        this.f28942e = list.contains(bb7Var) ? bb7Var : bb7.f2429n;
    }

    @Override // p000.sr2
    /* JADX INFO: renamed from: a */
    public final ze8 mo4599a(dq7 dq7Var) {
        wl3 wl3Var = this.f28941d;
        wl3Var.getClass();
        return wl3Var.f38927p;
    }

    @Override // p000.sr2
    /* JADX INFO: renamed from: b */
    public final fb8 mo4600b(C0953zo c0953zo, long j) {
        c0953zo.getClass();
        wl3 wl3Var = this.f28941d;
        wl3Var.getClass();
        return wl3Var.f38928q;
    }

    @Override // p000.sr2
    /* JADX INFO: renamed from: c */
    public final void mo4601c() throws SocketTimeoutException {
        wl3 wl3Var = this.f28941d;
        wl3Var.getClass();
        wl3Var.f38928q.close();
    }

    @Override // p000.sr2
    public final void cancel() {
        this.f28943f = true;
        wl3 wl3Var = this.f28941d;
        if (wl3Var != null) {
            wl3Var.m11581g(zq2.f43751p);
        }
    }

    @Override // p000.sr2
    /* JADX INFO: renamed from: d */
    public final boolean mo4602d() {
        boolean z;
        wl3 wl3Var = this.f28941d;
        if (wl3Var != null) {
            synchronized (wl3Var) {
                ul3 ul3Var = wl3Var.f38927p;
                z = ul3Var.f35835j && ul3Var.f35837l.m9479r();
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.sr2
    /* JADX INFO: renamed from: e */
    public final long mo4603e(dq7 dq7Var) {
        if (kn3.m6349a(dq7Var)) {
            return wx9.m11719e(dq7Var);
        }
        return 0L;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002c  */
    @Override // p000.sr2
    /* JADX INFO: renamed from: f */
    public final cq7 mo4604f(boolean z) throws IOException {
        af3 af3Var;
        boolean z2;
        wl3 wl3Var = this.f28941d;
        if (wl3Var == null) {
            bf2.m1141l("stream wasn't created");
            return null;
        }
        synchronized (wl3Var) {
            while (true) {
                if (!wl3Var.f38925n.isEmpty() || wl3Var.m11582h() != null) {
                    break;
                }
                if (!z) {
                    wl3Var.f38921j.getClass();
                    tl3 tl3Var = wl3Var.f38928q;
                    z2 = tl3Var.f34343k || tl3Var.f34341i;
                }
                if (z2) {
                    wl3Var.f38929r.m8334h();
                }
                try {
                    try {
                        wl3Var.wait();
                        if (z2) {
                            wl3Var.f38929r.m11067k();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    if (z2) {
                        wl3Var.f38929r.m11067k();
                    }
                    throw th;
                }
            }
            if (wl3Var.f38925n.isEmpty()) {
                IOException iOException = wl3Var.f38932u;
                if (iOException != null) {
                    throw iOException;
                }
                zq2 zq2VarM11582h = wl3Var.m11582h();
                zq2VarM11582h.getClass();
                throw new ti8(zq2VarM11582h);
            }
            Object objRemoveFirst = wl3Var.f38925n.removeFirst();
            objRemoveFirst.getClass();
            af3Var = (af3) objRemoveFirst;
        }
        bb7 bb7Var = this.f28942e;
        ArrayList arrayList = new ArrayList(20);
        int size = af3Var.size();
        C0950zl c0950zlM5868p = null;
        for (int i = 0; i < size; i++) {
            String strM8852k = qp4.m8852k(af3Var, i);
            String strM8854m = qp4.m8854m(af3Var, i);
            if (strM8852k.equals(":status")) {
                c0950zlM5868p = jt4.m5868p("HTTP/1.1 ".concat(strM8854m));
            } else if (!f28937h.contains(strM8852k)) {
                arrayList.add(strM8852k);
                arrayList.add(nl8.m7639L0(strM8854m).toString());
            }
        }
        if (c0950zlM5868p == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        cq7 cq7Var = new cq7();
        cq7Var.f4957b = bb7Var;
        cq7Var.f4958c = c0950zlM5868p.f43516j;
        cq7Var.f4959d = (String) c0950zlM5868p.f43518l;
        cq7Var.f4961f = qp4.m8853l(new af3((String[]) arrayList.toArray(new String[0])));
        if (z && cq7Var.f4958c == 100) {
            return null;
        }
        return cq7Var;
    }

    @Override // p000.sr2
    /* JADX INFO: renamed from: g */
    public final void mo4605g() {
        this.f28940c.flush();
    }

    @Override // p000.sr2
    /* JADX INFO: renamed from: h */
    public final je8 mo4606h() {
        wl3 wl3Var = this.f28941d;
        wl3Var.getClass();
        return wl3Var;
    }

    @Override // p000.sr2
    /* JADX INFO: renamed from: i */
    public final rr2 mo4607i() {
        return this.f28938a;
    }

    @Override // p000.sr2
    /* JADX INFO: renamed from: j */
    public final void mo4608j(C0953zo c0953zo) throws IOException {
        int i;
        wl3 wl3Var;
        boolean z;
        c0953zo.getClass();
        if (this.f28941d != null) {
            return;
        }
        boolean z2 = ((rn7) c0953zo.f43664e) != null;
        af3 af3Var = (af3) c0953zo.f43663d;
        ArrayList arrayList = new ArrayList(af3Var.size() + 4);
        arrayList.add(new te3(te3.f33804f, (String) c0953zo.f43662c));
        k41 k41Var = te3.f33805g;
        mp3 mp3Var = (mp3) c0953zo.f43661b;
        mp3Var.getClass();
        String strM7271b = mp3Var.m7271b();
        String strM7273d = mp3Var.m7273d();
        if (strM7273d != null) {
            strM7271b = strM7271b + '?' + strM7273d;
        }
        arrayList.add(new te3(k41Var, strM7271b));
        String strM274a = af3Var.m274a("Host");
        if (strM274a != null) {
            arrayList.add(new te3(te3.f33807i, strM274a));
        }
        arrayList.add(new te3(te3.f33806h, mp3Var.f22587a));
        int size = af3Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strM8852k = qp4.m8852k(af3Var, i2);
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = strM8852k.toLowerCase(locale);
            lowerCase.getClass();
            if (!f28936g.contains(lowerCase) || (lowerCase.equals("te") && qp4.m8854m(af3Var, i2).equals("trailers"))) {
                arrayList.add(new te3(lowerCase, qp4.m8854m(af3Var, i2)));
            }
        }
        pl3 pl3Var = this.f28940c;
        pl3Var.getClass();
        boolean z3 = !z2;
        synchronized (pl3Var.f27430E) {
            synchronized (pl3Var) {
                if (pl3Var.f27437m > 1073741823) {
                    pl3Var.m8445j(zq2.f43750o);
                }
                if (pl3Var.f27438n) {
                    throw new pk1();
                }
                i = pl3Var.f27437m;
                pl3Var.f27437m = i + 2;
                wl3Var = new wl3(i, pl3Var, z3, false, null);
                z = !z2 || pl3Var.f27427B >= pl3Var.f27428C || wl3Var.f38923l >= wl3Var.f38924m;
                if (wl3Var.m11584j()) {
                    pl3Var.f27434j.put(Integer.valueOf(i), wl3Var);
                }
            }
            pl3Var.f27430E.m12228l(z3, i, arrayList);
        }
        if (z) {
            pl3Var.f27430E.flush();
        }
        this.f28941d = wl3Var;
        boolean z4 = this.f28943f;
        wl3 wl3Var2 = this.f28941d;
        if (z4) {
            wl3Var2.getClass();
            wl3Var2.m11581g(zq2.f43751p);
            bf2.m1141l("Canceled");
            return;
        }
        wl3Var2.getClass();
        vl3 vl3Var = wl3Var2.f38929r;
        long j = this.f28939b.f14534d;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vl3Var.mo2742g(j, timeUnit);
        wl3 wl3Var3 = this.f28941d;
        wl3Var3.getClass();
        wl3Var3.f38930s.mo2742g(this.f28939b.f14535e, timeUnit);
    }
}
