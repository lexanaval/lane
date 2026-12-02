package p000;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pl3 implements Closeable {

    /* JADX INFO: renamed from: H */
    public static final s68 f27425H;

    /* JADX INFO: renamed from: A */
    public final cm9 f27426A;

    /* JADX INFO: renamed from: B */
    public long f27427B;

    /* JADX INFO: renamed from: C */
    public long f27428C;

    /* JADX INFO: renamed from: D */
    public final oa1 f27429D;

    /* JADX INFO: renamed from: E */
    public final xl3 f27430E;

    /* JADX INFO: renamed from: F */
    public final C0199fa f27431F;

    /* JADX INFO: renamed from: G */
    public final LinkedHashSet f27432G;

    /* JADX INFO: renamed from: i */
    public final nl3 f27433i;

    /* JADX INFO: renamed from: j */
    public final LinkedHashMap f27434j = new LinkedHashMap();

    /* JADX INFO: renamed from: k */
    public final String f27435k;

    /* JADX INFO: renamed from: l */
    public int f27436l;

    /* JADX INFO: renamed from: m */
    public int f27437m;

    /* JADX INFO: renamed from: n */
    public boolean f27438n;

    /* JADX INFO: renamed from: o */
    public final zq8 f27439o;

    /* JADX INFO: renamed from: p */
    public final yq8 f27440p;

    /* JADX INFO: renamed from: q */
    public final yq8 f27441q;

    /* JADX INFO: renamed from: r */
    public final yq8 f27442r;

    /* JADX INFO: renamed from: s */
    public final hf3 f27443s;

    /* JADX INFO: renamed from: t */
    public long f27444t;

    /* JADX INFO: renamed from: u */
    public long f27445u;

    /* JADX INFO: renamed from: v */
    public long f27446v;

    /* JADX INFO: renamed from: w */
    public long f27447w;

    /* JADX INFO: renamed from: x */
    public final gx2 f27448x;

    /* JADX INFO: renamed from: y */
    public final s68 f27449y;

    /* JADX INFO: renamed from: z */
    public s68 f27450z;

    static {
        s68 s68Var = new s68();
        s68Var.m9639b(4, 65535);
        s68Var.m9639b(5, 16384);
        f27425H = s68Var;
    }

    public pl3(dc1 dc1Var) {
        this.f27433i = (nl3) dc1Var.f5826l;
        String str = (String) dc1Var.f5825k;
        if (str == null) {
            z14.m12800N("connectionName");
            throw null;
        }
        this.f27435k = str;
        this.f27437m = 3;
        zq8 zq8Var = (zq8) dc1Var.f5823i;
        this.f27439o = zq8Var;
        this.f27440p = zq8Var.m13093d();
        this.f27441q = zq8Var.m13093d();
        this.f27442r = zq8Var.m13093d();
        this.f27443s = hf3.f12674E;
        this.f27448x = (gx2) dc1Var.f5827m;
        s68 s68Var = new s68();
        s68Var.m9639b(4, 16777216);
        this.f27449y = s68Var;
        s68 s68Var2 = f27425H;
        this.f27450z = s68Var2;
        this.f27426A = new cm9(0);
        this.f27428C = s68Var2.m9638a();
        oa1 oa1Var = (oa1) dc1Var.f5824j;
        if (oa1Var == null) {
            z14.m12800N("socket");
            throw null;
        }
        this.f27429D = oa1Var;
        this.f27430E = new xl3((te7) oa1Var.f25078l);
        this.f27431F = new C0199fa(this, new sl3((ue7) oa1Var.f25077k), false, (byte) 6);
        this.f27432G = new LinkedHashSet();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m8442f(zq2.f43746k, zq2.f43751p, null);
    }

    /* JADX INFO: renamed from: f */
    public final void m8442f(zq2 zq2Var, zq2 zq2Var2, IOException iOException) {
        int i;
        Object[] array;
        TimeZone timeZone = wx9.f39436a;
        try {
            m8445j(zq2Var);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (this.f27434j.isEmpty()) {
                array = null;
            } else {
                array = this.f27434j.values().toArray(new wl3[0]);
                this.f27434j.clear();
            }
        }
        wl3[] wl3VarArr = (wl3[]) array;
        if (wl3VarArr != null) {
            for (wl3 wl3Var : wl3VarArr) {
                try {
                    wl3Var.m11579d(zq2Var2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f27430E.close();
        } catch (IOException unused3) {
        }
        try {
            this.f27429D.cancel();
        } catch (IOException unused4) {
        }
        this.f27440p.m12716f();
        this.f27441q.m12716f();
        this.f27442r.m12716f();
    }

    public final void flush() {
        this.f27430E.flush();
    }

    /* JADX INFO: renamed from: g */
    public final wl3 m8443g(int i) {
        wl3 wl3Var;
        synchronized (this) {
            wl3Var = (wl3) this.f27434j.get(Integer.valueOf(i));
        }
        return wl3Var;
    }

    /* JADX INFO: renamed from: i */
    public final wl3 m8444i(int i) {
        wl3 wl3Var;
        synchronized (this) {
            wl3Var = (wl3) this.f27434j.remove(Integer.valueOf(i));
            notifyAll();
        }
        return wl3Var;
    }

    /* JADX INFO: renamed from: j */
    public final void m8445j(zq2 zq2Var) {
        synchronized (this.f27430E) {
            synchronized (this) {
                if (!this.f27438n) {
                    this.f27438n = true;
                    this.f27430E.m12227j(this.f27436l, zq2Var, ux9.f36267a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m8446l(long j) {
        synchronized (this) {
            cm9.m1816b(this.f27426A, j, 0L, 2);
            long jM1817a = this.f27426A.m1817a();
            if (jM1817a >= this.f27449y.m9638a() / 2) {
                m8449u(0, jM1817a);
                cm9.m1816b(this.f27426A, 0L, jM1817a, 1);
            }
            gx2 gx2Var = this.f27448x;
            cm9 cm9Var = this.f27426A;
            gx2Var.getClass();
            cm9Var.getClass();
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m8447p(int i, boolean z, s01 s01Var, long j) {
        long j2;
        long j3;
        int iMin;
        long j4;
        if (j == 0) {
            this.f27430E.m12225g(z, i, s01Var, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        j2 = this.f27427B;
                        j3 = this.f27428C;
                        if (j2 >= j3) {
                            if (!this.f27434j.containsKey(Integer.valueOf(i))) {
                                throw new IOException("stream closed");
                            }
                            wait();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
                iMin = Math.min((int) Math.min(j, j3 - j2), this.f27430E.f40551k);
                j4 = iMin;
                this.f27427B += j4;
            }
            j -= j4;
            this.f27430E.m12225g(z && j == 0, i, s01Var, iMin);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m8448t(int i, zq2 zq2Var) {
        yq8.m12711c(this.f27440p, this.f27435k + '[' + i + "] writeSynReset", 0L, new ru0(this, i, zq2Var, (byte) 3), 6);
    }

    /* JADX INFO: renamed from: u */
    public final void m8449u(final int i, final long j) {
        yq8.m12711c(this.f27440p, this.f27435k + '[' + i + "] windowUpdate", 0L, new w73() { // from class: kl3
            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                pl3 pl3Var = this.f18236i;
                try {
                    pl3Var.f27430E.m12231u(i, j);
                } catch (IOException e) {
                    zq2 zq2Var = zq2.f43747l;
                    pl3Var.m8442f(zq2Var, zq2Var, e);
                }
                return dc9.f5870a;
            }
        }, 6);
    }
}
