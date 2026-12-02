package p000;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hl3 implements sr2 {

    /* JADX INFO: renamed from: f */
    public static final af3 f12965f;

    /* JADX INFO: renamed from: a */
    public final er5 f12966a;

    /* JADX INFO: renamed from: b */
    public final rr2 f12967b;

    /* JADX INFO: renamed from: c */
    public final oa1 f12968c;

    /* JADX INFO: renamed from: d */
    public byte f12969d;

    /* JADX INFO: renamed from: e */
    public final gf3 f12970e;

    static {
        af3 af3Var = af3.f691j;
        String[] strArr = (String[]) Arrays.copyOf(new String[]{"OkHttp-Response-Body", "Truncated"}, 2);
        if (strArr.length % 2 != 0) {
            fr2.m3618q("Expected alternating header names and values");
            return;
        }
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        int length = strArr2.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (strArr2[i2] == null) {
                fr2.m3618q("Headers cannot be null");
                return;
            }
            strArr2[i2] = nl8.m7639L0(strArr[i2]).toString();
        }
        int iM12280o = xo4.m12280o(0, strArr2.length - 1, 2);
        if (iM12280o >= 0) {
            while (true) {
                String str = strArr2[i];
                String str2 = strArr2[i + 1];
                qp4.m8861t(str);
                qp4.m8862u(str2, str);
                if (i == iM12280o) {
                    break;
                } else {
                    i += 2;
                }
            }
        }
        f12965f = new af3(strArr2);
    }

    public hl3(er5 er5Var, rr2 rr2Var, oa1 oa1Var) {
        oa1Var.getClass();
        this.f12966a = er5Var;
        this.f12967b = rr2Var;
        this.f12968c = oa1Var;
        ue7 ue7Var = (ue7) oa1Var.f25077k;
        gf3 gf3Var = new gf3();
        gf3Var.f11007b = ue7Var;
        gf3Var.f11006a = 262144L;
        this.f12970e = gf3Var;
    }

    @Override // p000.sr2
    /* JADX INFO: renamed from: a */
    public final ze8 mo4599a(dq7 dq7Var) {
        C0953zo c0953zo = dq7Var.f6521i;
        if (!kn3.m6349a(dq7Var)) {
            return m4609k((mp3) c0953zo.f43661b, 0L);
        }
        String strM274a = dq7Var.f6526n.m274a("Transfer-Encoding");
        if (strM274a == null) {
            strM274a = null;
        }
        if ("chunked".equalsIgnoreCase(strM274a)) {
            mp3 mp3Var = (mp3) c0953zo.f43661b;
            if (this.f12969d == 4) {
                this.f12969d = (byte) 5;
                return new el3(this, mp3Var);
            }
            px7.m8568d(this.f12969d, "state: ");
            return null;
        }
        long jM11719e = wx9.m11719e(dq7Var);
        if (jM11719e != -1) {
            return m4609k((mp3) c0953zo.f43661b, jM11719e);
        }
        mp3 mp3Var2 = (mp3) c0953zo.f43661b;
        if (this.f12969d != 4) {
            px7.m8568d(this.f12969d, "state: ");
            return null;
        }
        this.f12969d = (byte) 5;
        this.f12967b.mo1785e();
        mp3Var2.getClass();
        return new gl3(this, mp3Var2);
    }

    @Override // p000.sr2
    /* JADX INFO: renamed from: b */
    public final fb8 mo4600b(C0953zo c0953zo, long j) throws ProtocolException {
        c0953zo.getClass();
        rn7 rn7Var = (rn7) c0953zo.f43664e;
        if (rn7Var != null && rn7Var.mo9359c()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if ("chunked".equalsIgnoreCase(((af3) c0953zo.f43663d).m274a("Transfer-Encoding"))) {
            if (this.f12969d == 1) {
                this.f12969d = (byte) 2;
                return new dl3(this);
            }
            px7.m8568d(this.f12969d, "state: ");
            return null;
        }
        if (j == -1) {
            fr2.m3619r("Cannot stream a request body without chunked encoding or a known content length!");
            return null;
        }
        if (this.f12969d == 1) {
            this.f12969d = (byte) 2;
            return new gt2(this);
        }
        px7.m8568d(this.f12969d, "state: ");
        return null;
    }

    @Override // p000.sr2
    /* JADX INFO: renamed from: c */
    public final void mo4601c() {
        ((te7) this.f12968c.f25078l).flush();
    }

    @Override // p000.sr2
    public final void cancel() {
        this.f12967b.cancel();
    }

    @Override // p000.sr2
    /* JADX INFO: renamed from: d */
    public final boolean mo4602d() {
        return this.f12969d == 6;
    }

    @Override // p000.sr2
    /* JADX INFO: renamed from: e */
    public final long mo4603e(dq7 dq7Var) {
        if (!kn3.m6349a(dq7Var)) {
            return 0L;
        }
        String strM274a = dq7Var.f6526n.m274a("Transfer-Encoding");
        if (strM274a == null) {
            strM274a = null;
        }
        if ("chunked".equalsIgnoreCase(strM274a)) {
            return -1L;
        }
        return wx9.m11719e(dq7Var);
    }

    @Override // p000.sr2
    /* JADX INFO: renamed from: f */
    public final cq7 mo4604f(boolean z) {
        gf3 gf3Var = this.f12970e;
        byte b = this.f12969d;
        if (b != 0 && b != 1 && b != 2 && b != 3) {
            px7.m8568d(this.f12969d, "state: ");
            return null;
        }
        try {
            String strM10710w = ((ue7) gf3Var.f11007b).m10710w(gf3Var.f11006a);
            gf3Var.f11006a -= (long) strM10710w.length();
            C0950zl c0950zlM5868p = jt4.m5868p(strM10710w);
            int i = c0950zlM5868p.f43516j;
            cq7 cq7Var = new cq7();
            cq7Var.f4957b = (bb7) c0950zlM5868p.f43517k;
            cq7Var.f4958c = i;
            cq7Var.f4959d = (String) c0950zlM5868p.f43518l;
            cq7Var.f4961f = qp4.m8853l(gf3Var.m4072c());
            if (z && i == 100) {
                return null;
            }
            if (i == 100) {
                this.f12969d = (byte) 3;
                return cq7Var;
            }
            if (102 > i || i >= 200) {
                this.f12969d = (byte) 4;
                return cq7Var;
            }
            this.f12969d = (byte) 3;
            return cq7Var;
        } catch (EOFException e) {
            throw new IOException("unexpected end of stream on ".concat(this.f12967b.mo1787h().f31127a.f15950h.m7275f()), e);
        }
    }

    @Override // p000.sr2
    /* JADX INFO: renamed from: g */
    public final void mo4605g() {
        ((te7) this.f12968c.f25078l).flush();
    }

    @Override // p000.sr2
    /* JADX INFO: renamed from: h */
    public final je8 mo4606h() {
        return this.f12968c;
    }

    @Override // p000.sr2
    /* JADX INFO: renamed from: i */
    public final rr2 mo4607i() {
        return this.f12967b;
    }

    @Override // p000.sr2
    /* JADX INFO: renamed from: j */
    public final void mo4608j(C0953zo c0953zo) {
        c0953zo.getClass();
        Proxy.Type type = this.f12967b.mo1787h().f31128b.type();
        type.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((String) c0953zo.f43662c);
        sb.append(' ');
        mp3 mp3Var = (mp3) c0953zo.f43661b;
        if (z14.m12812k(mp3Var.f22587a, "https") || type != Proxy.Type.HTTP) {
            String strM7271b = mp3Var.m7271b();
            String strM7273d = mp3Var.m7273d();
            if (strM7273d != null) {
                strM7271b = strM7271b + '?' + strM7273d;
            }
            sb.append(strM7271b);
        } else {
            sb.append(mp3Var);
        }
        sb.append(" HTTP/1.1");
        m4610l((af3) c0953zo.f43663d, sb.toString());
    }

    /* JADX INFO: renamed from: k */
    public final fl3 m4609k(mp3 mp3Var, long j) {
        if (this.f12969d == 4) {
            this.f12969d = (byte) 5;
            return new fl3(this, mp3Var, j);
        }
        px7.m8568d(this.f12969d, "state: ");
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final void m4610l(af3 af3Var, String str) {
        if (this.f12969d != 0) {
            px7.m8568d(this.f12969d, "state: ");
            return;
        }
        oa1 oa1Var = this.f12968c;
        te7 te7Var = (te7) oa1Var.f25078l;
        te7Var.mo4819D(str);
        te7Var.mo4819D("\r\n");
        int size = af3Var.size();
        int i = 0;
        while (true) {
            te7 te7Var2 = (te7) oa1Var.f25078l;
            if (i >= size) {
                te7Var2.mo4819D("\r\n");
                this.f12969d = (byte) 1;
                return;
            } else {
                te7Var2.mo4819D(qp4.m8852k(af3Var, i));
                te7Var2.mo4819D(": ");
                te7Var2.mo4819D(qp4.m8854m(af3Var, i));
                te7Var2.mo4819D("\r\n");
                i++;
            }
        }
    }
}
