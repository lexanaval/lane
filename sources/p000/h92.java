package p000;

import java.io.EOFException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h92 implements AutoCloseable {

    /* JADX INFO: renamed from: z */
    public static final xk7 f12381z = new xk7("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: i */
    public final hz5 f12382i;

    /* JADX INFO: renamed from: j */
    public final long f12383j;

    /* JADX INFO: renamed from: k */
    public final hz5 f12384k;

    /* JADX INFO: renamed from: l */
    public final hz5 f12385l;

    /* JADX INFO: renamed from: m */
    public final hz5 f12386m;

    /* JADX INFO: renamed from: n */
    public final LinkedHashMap f12387n;

    /* JADX INFO: renamed from: o */
    public final q41 f12388o;

    /* JADX INFO: renamed from: p */
    public final Object f12389p;

    /* JADX INFO: renamed from: q */
    public long f12390q;

    /* JADX INFO: renamed from: r */
    public int f12391r;

    /* JADX INFO: renamed from: s */
    public te7 f12392s;

    /* JADX INFO: renamed from: t */
    public boolean f12393t;

    /* JADX INFO: renamed from: u */
    public boolean f12394u;

    /* JADX INFO: renamed from: v */
    public boolean f12395v;

    /* JADX INFO: renamed from: w */
    public boolean f12396w;

    /* JADX INFO: renamed from: x */
    public boolean f12397x;

    /* JADX INFO: renamed from: y */
    public final g92 f12398y;

    public h92(long j, o64 o64Var, hz5 hz5Var) {
        this.f12382i = hz5Var;
        this.f12383j = j;
        if (j <= 0) {
            fr2.m3618q("maxSize <= 0");
            throw null;
        }
        this.f12384k = hz5Var.m4804e("journal");
        this.f12385l = hz5Var.m4804e("journal.tmp");
        this.f12386m = hz5Var.m4804e("journal.bkp");
        this.f12387n = new LinkedHashMap(0, 0.75f, true);
        co8 co8VarM6133c = ka5.m6133c();
        f22 f22Var = p92.f26968a;
        b12 b12Var = b12.f1947k;
        ro1 ro1Var = so1.f32627j;
        this.f12388o = iz1.m5358e(x11.m11770E(co8VarM6133c, b12Var.mo818b0(1)));
        this.f12389p = new Object();
        this.f12398y = new g92(o64Var);
    }

    /* JADX INFO: renamed from: B */
    public static void m4455B(String str) {
        if (f12381z.m12222d(str)) {
            return;
        }
        fr2.m3611j(ml1.m7224l("keys must match regex [a-z0-9_-]{1,120}: \"", str, "\""));
    }

    /* JADX INFO: renamed from: A */
    public final void m4456A() {
        while (this.f12390q > this.f12383j) {
            for (e92 e92Var : this.f12387n.values()) {
                if (!e92Var.f7352f) {
                    m4467y(e92Var);
                }
            }
            return;
        }
        this.f12396w = false;
    }

    /* JADX INFO: renamed from: H */
    public final void m4457H() {
        synchronized (this.f12389p) {
            te7 te7Var = this.f12392s;
            if (te7Var != null) {
                te7Var.close();
            }
            te7 te7Var2 = new te7(this.f12398y.mo3976J(this.f12385l, false));
            try {
                te7Var2.mo4819D("libcore.io.DiskLruCache");
                te7Var2.writeByte(10);
                te7Var2.mo4819D("1");
                te7Var2.writeByte(10);
                te7Var2.m10271l(3L);
                te7Var2.writeByte(10);
                te7Var2.m10271l(2L);
                te7Var2.writeByte(10);
                te7Var2.writeByte(10);
                for (e92 e92Var : this.f12387n.values()) {
                    if (e92Var.f7353g != null) {
                        te7Var2.mo4819D("DIRTY");
                        te7Var2.writeByte(32);
                        te7Var2.mo4819D(e92Var.f7347a);
                        te7Var2.writeByte(10);
                    } else {
                        te7Var2.mo4819D("CLEAN");
                        te7Var2.writeByte(32);
                        te7Var2.mo4819D(e92Var.f7347a);
                        for (long j : e92Var.f7348b) {
                            te7Var2.writeByte(32);
                            te7Var2.m10271l(j);
                        }
                        te7Var2.writeByte(10);
                    }
                }
                try {
                    te7Var2.close();
                    th = null;
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    te7Var2.close();
                } catch (Throwable th3) {
                    kf2.m6228h(th, th3);
                }
            }
            if (th != null) {
                throw th;
            }
            boolean zM6397u = this.f12398y.m6397u(this.f12384k);
            g92 g92Var = this.f12398y;
            if (zM6397u) {
                g92Var.mo3978f(this.f12384k, this.f12386m);
                this.f12398y.mo3978f(this.f12385l, this.f12384k);
                this.f12398y.mo3980p(this.f12386m, false);
            } else {
                g92Var.mo3978f(this.f12385l, this.f12384k);
            }
            this.f12392s = m4463p();
            this.f12391r = 0;
            this.f12393t = false;
            this.f12397x = false;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f12389p) {
            if (!this.f12394u || this.f12395v) {
                this.f12395v = true;
            } else {
                for (e92 e92Var : (e92[]) this.f12387n.values().toArray(new e92[0])) {
                    d92 d92Var = e92Var.f7353g;
                    if (d92Var != null) {
                        e92 e92Var2 = (e92) d92Var.f5694b;
                        if (z14.m12812k(e92Var2.f7353g, d92Var)) {
                            e92Var2.f7352f = true;
                        }
                    }
                }
                m4456A();
                iz1.m5366m(this.f12388o, null);
                te7 te7Var = this.f12392s;
                te7Var.getClass();
                te7Var.close();
                this.f12392s = null;
                this.f12395v = true;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x010c A[Catch: all -> 0x0119, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:8:0x0013, B:12:0x001a, B:14:0x0022, B:16:0x0032, B:17:0x0037, B:20:0x003d, B:22:0x0057, B:24:0x0066, B:26:0x0076, B:28:0x007d, B:23:0x005b, B:32:0x009d, B:34:0x00a4, B:35:0x00a8, B:37:0x00b9, B:39:0x00bd, B:44:0x00f8, B:46:0x0103, B:50:0x010c, B:40:0x00d5, B:42:0x00ea, B:43:0x00f5, B:31:0x008d, B:53:0x0111, B:54:0x0118), top: B:58:0x0003 }] */
    /* JADX INFO: renamed from: f */
    public final void m4458f(d92 d92Var, boolean z) {
        synchronized (this.f12389p) {
            e92 e92Var = (e92) d92Var.f5694b;
            if (!z14.m12812k(e92Var.f7353g, d92Var)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!z || e92Var.f7352f) {
                for (int i = 0; i < 2; i++) {
                    this.f12398y.m6395l((hz5) e92Var.f7350d.get(i));
                }
            } else {
                for (int i2 = 0; i2 < 2; i2++) {
                    if (((boolean[]) d92Var.f5695c)[i2] && !this.f12398y.m6397u((hz5) e92Var.f7350d.get(i2))) {
                        d92Var.m2279a(false);
                    }
                }
                for (int i3 = 0; i3 < 2; i3++) {
                    hz5 hz5Var = (hz5) e92Var.f7350d.get(i3);
                    hz5 hz5Var2 = (hz5) e92Var.f7349c.get(i3);
                    boolean zM6397u = this.f12398y.m6397u(hz5Var);
                    g92 g92Var = this.f12398y;
                    if (zM6397u) {
                        g92Var.mo3978f(hz5Var, hz5Var2);
                    } else {
                        e65.m2794s(g92Var, (hz5) e92Var.f7349c.get(i3));
                    }
                    long j = e92Var.f7348b[i3];
                    Long l = (Long) this.f12398y.m6392A(hz5Var2).f1682e;
                    long jLongValue = l != null ? l.longValue() : 0L;
                    e92Var.f7348b[i3] = jLongValue;
                    this.f12390q = (this.f12390q - j) + jLongValue;
                }
            }
            e92Var.f7353g = null;
            if (e92Var.f7352f) {
                m4467y(e92Var);
            } else {
                this.f12391r++;
                te7 te7Var = this.f12392s;
                te7Var.getClass();
                if (z || e92Var.f7351e) {
                    e92Var.f7351e = true;
                    te7Var.mo4819D("CLEAN");
                    te7Var.writeByte(32);
                    te7Var.mo4819D(e92Var.f7347a);
                    for (long j2 : e92Var.f7348b) {
                        te7Var.writeByte(32);
                        te7Var.m10271l(j2);
                    }
                    te7Var.writeByte(10);
                } else {
                    this.f12387n.remove(e92Var.f7347a);
                    te7Var.mo4819D("REMOVE");
                    te7Var.writeByte(32);
                    te7Var.mo4819D(e92Var.f7347a);
                    te7Var.writeByte(10);
                }
                te7Var.flush();
                if (this.f12390q > this.f12383j) {
                    m4462l();
                } else if (this.f12391r >= 2000) {
                    m4462l();
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final d92 m4459g(String str) {
        synchronized (this.f12389p) {
            if (this.f12395v) {
                throw new IllegalStateException("cache is closed");
            }
            m4455B(str);
            m4461j();
            e92 e92Var = (e92) this.f12387n.get(str);
            if ((e92Var != null ? e92Var.f7353g : null) == null && (e92Var == null || e92Var.f7354h == 0)) {
                if (this.f12396w || this.f12397x) {
                    m4462l();
                } else {
                    te7 te7Var = this.f12392s;
                    te7Var.getClass();
                    te7Var.mo4819D("DIRTY");
                    te7Var.writeByte(32);
                    te7Var.mo4819D(str);
                    te7Var.writeByte(10);
                    te7Var.flush();
                    if (!this.f12393t) {
                        if (e92Var == null) {
                            e92Var = new e92(this, str);
                            this.f12387n.put(str, e92Var);
                        }
                        d92 d92Var = new d92(this, e92Var);
                        e92Var.f7353g = d92Var;
                        return d92Var;
                    }
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public final f92 m4460i(String str) {
        f92 f92VarM2866a;
        synchronized (this.f12389p) {
            if (this.f12395v) {
                throw new IllegalStateException("cache is closed");
            }
            m4455B(str);
            m4461j();
            e92 e92Var = (e92) this.f12387n.get(str);
            if (e92Var == null || (f92VarM2866a = e92Var.m2866a()) == null) {
                return null;
            }
            this.f12391r++;
            te7 te7Var = this.f12392s;
            te7Var.getClass();
            te7Var.mo4819D("READ");
            te7Var.writeByte(32);
            te7Var.mo4819D(str);
            te7Var.writeByte(10);
            te7Var.flush();
            if (this.f12391r >= 2000) {
                m4462l();
            }
            return f92VarM2866a;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m4461j() {
        synchronized (this.f12389p) {
            if (!this.f12394u) {
                this.f12398y.mo3980p(this.f12385l, false);
                if (this.f12398y.m6397u(this.f12386m)) {
                    boolean zM6397u = this.f12398y.m6397u(this.f12384k);
                    g92 g92Var = this.f12398y;
                    hz5 hz5Var = this.f12386m;
                    if (zM6397u) {
                        g92Var.mo3980p(hz5Var, false);
                    } else {
                        g92Var.mo3978f(hz5Var, this.f12384k);
                    }
                }
                if (this.f12398y.m6397u(this.f12384k)) {
                    try {
                        try {
                            m4465u();
                            m4464t();
                            this.f12394u = true;
                        } catch (IOException unused) {
                            close();
                            e65.m2797v(this.f12398y, this.f12382i);
                            this.f12395v = false;
                            m4457H();
                            this.f12394u = true;
                        }
                    } catch (Throwable th) {
                        this.f12395v = false;
                        throw th;
                    }
                } else {
                    m4457H();
                    this.f12394u = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m4462l() {
        e65.m2776G(this.f12388o, null, null, new C0935z6(this, null, (byte) 10), 3);
    }

    /* JADX INFO: renamed from: p */
    public final te7 m4463p() {
        return new te7(new gt2(new tv5(new FileOutputStream(this.f12384k.toFile(), true), new mz8()), new s11(this, (byte) 14)));
    }

    /* JADX INFO: renamed from: t */
    public final void m4464t() {
        Iterator it = this.f12387n.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            e92 e92Var = (e92) it.next();
            int i = 0;
            if (e92Var.f7353g == null) {
                while (i < 2) {
                    j += e92Var.f7348b[i];
                    i++;
                }
            } else {
                e92Var.f7353g = null;
                while (i < 2) {
                    hz5 hz5Var = (hz5) e92Var.f7349c.get(i);
                    g92 g92Var = this.f12398y;
                    g92Var.m6395l(hz5Var);
                    g92Var.m6395l((hz5) e92Var.f7350d.get(i));
                    i++;
                }
                it.remove();
            }
        }
        this.f12390q = j;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00be  */
    /* JADX INFO: renamed from: u */
    public final void m4465u() throws Throwable {
        ue7 ue7Var = new ue7(this.f12398y.f10724k.mo3977K(this.f12384k));
        try {
            String strM10710w = ue7Var.m10710w(Long.MAX_VALUE);
            String strM10710w2 = ue7Var.m10710w(Long.MAX_VALUE);
            String strM10710w3 = ue7Var.m10710w(Long.MAX_VALUE);
            String strM10710w4 = ue7Var.m10710w(Long.MAX_VALUE);
            String strM10710w5 = ue7Var.m10710w(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strM10710w) || !"1".equals(strM10710w2) || !z14.m12812k(String.valueOf(3), strM10710w3) || !z14.m12812k(String.valueOf(2), strM10710w4) || strM10710w5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strM10710w + ", " + strM10710w2 + ", " + strM10710w3 + ", " + strM10710w4 + ", " + strM10710w5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m4466w(ue7Var.m10710w(Long.MAX_VALUE));
                    i++;
                } catch (EOFException unused) {
                    this.f12391r = i - this.f12387n.size();
                    if (ue7Var.m10707r()) {
                        this.f12392s = m4463p();
                    } else {
                        m4457H();
                    }
                    try {
                        ue7Var.close();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                    if (th == null) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                ue7Var.close();
            } catch (Throwable th3) {
                kf2.m6228h(th, th3);
            }
            if (th == null) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m4466w(String str) throws IOException {
        String strSubstring;
        int iM7651m0 = nl8.m7651m0(str, ' ', 0, 6);
        if (iM7651m0 == -1) {
            bf2.m1141l("unexpected journal line: ".concat(str));
            return;
        }
        int i = iM7651m0 + 1;
        int iM7651m1 = nl8.m7651m0(str, ' ', i, 4);
        LinkedHashMap linkedHashMap = this.f12387n;
        if (iM7651m1 == -1) {
            strSubstring = str.substring(i);
            if (iM7651m0 == 6 && ul8.m10761Y(str, "REMOVE", false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iM7651m1);
        }
        Object e92Var = linkedHashMap.get(strSubstring);
        if (e92Var == null) {
            e92Var = new e92(this, strSubstring);
            linkedHashMap.put(strSubstring, e92Var);
        }
        e92 e92Var2 = (e92) e92Var;
        if (iM7651m1 == -1 || iM7651m0 != 5 || !ul8.m10761Y(str, "CLEAN", false)) {
            if (iM7651m1 == -1 && iM7651m0 == 5 && ul8.m10761Y(str, "DIRTY", false)) {
                e92Var2.f7353g = new d92(this, e92Var2);
                return;
            } else {
                if (iM7651m1 == -1 && iM7651m0 == 4 && ul8.m10761Y(str, "READ", false)) {
                    return;
                }
                bf2.m1141l("unexpected journal line: ".concat(str));
                return;
            }
        }
        List listM7664z0 = nl8.m7664z0(str.substring(iM7651m1 + 1), new char[]{' '});
        e92Var2.f7351e = true;
        e92Var2.f7353g = null;
        if (listM7664z0.size() != 2) {
            px7.m8570g(listM7664z0, "unexpected journal line: ");
            return;
        }
        try {
            int size = listM7664z0.size();
            for (int i2 = 0; i2 < size; i2++) {
                e92Var2.f7348b[i2] = Long.parseLong((String) listM7664z0.get(i2));
            }
        } catch (NumberFormatException unused) {
            px7.m8570g(listM7664z0, "unexpected journal line: ");
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m4467y(e92 e92Var) {
        te7 te7Var;
        int i = e92Var.f7354h;
        String str = e92Var.f7347a;
        if (i > 0 && (te7Var = this.f12392s) != null) {
            te7Var.mo4819D("DIRTY");
            te7Var.writeByte(32);
            te7Var.mo4819D(str);
            te7Var.writeByte(10);
            te7Var.flush();
        }
        if (e92Var.f7354h > 0 || e92Var.f7353g != null) {
            e92Var.f7352f = true;
            return;
        }
        for (int i2 = 0; i2 < 2; i2++) {
            this.f12398y.m6395l((hz5) e92Var.f7349c.get(i2));
            long j = this.f12390q;
            long[] jArr = e92Var.f7348b;
            this.f12390q = j - jArr[i2];
            jArr[i2] = 0;
        }
        this.f12391r++;
        te7 te7Var2 = this.f12392s;
        if (te7Var2 != null) {
            te7Var2.mo4819D("REMOVE");
            te7Var2.writeByte(32);
            te7Var2.mo4819D(str);
            te7Var2.writeByte(10);
            te7Var2.flush();
        }
        this.f12387n.remove(str);
        if (this.f12391r >= 2000) {
            m4462l();
        }
    }
}
