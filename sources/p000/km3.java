package p000;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import java.io.Closeable;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class km3 implements zo1, Closeable {

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ long f18263s = t00.f33165a.objectFieldOffset(km3.class.getDeclaredField("closed"));
    private volatile /* synthetic */ int closed = 0;

    /* JADX INFO: renamed from: i */
    public final ir5 f18264i;

    /* JADX INFO: renamed from: j */
    public final r34 f18265j;

    /* JADX INFO: renamed from: k */
    public final qo1 f18266k;

    /* JADX INFO: renamed from: l */
    public final bo3 f18267l;

    /* JADX INFO: renamed from: m */
    public final bo3 f18268m;

    /* JADX INFO: renamed from: n */
    public final bo3 f18269n;

    /* JADX INFO: renamed from: o */
    public final bo3 f18270o;

    /* JADX INFO: renamed from: p */
    public final xj1 f18271p;

    /* JADX INFO: renamed from: q */
    public final rg2 f18272q;

    /* JADX INFO: renamed from: r */
    public final pm3 f18273r;

    public km3(ir5 ir5Var, pm3 pm3Var) {
        this.f18264i = ir5Var;
        qo1 qo1Var = ir5Var.f15057p;
        ko3 ko3Var = ko3.f18367w;
        r34 r34Var = new r34((p34) qo1Var.mo89O(ko3Var));
        this.f18265j = r34Var;
        this.f18266k = ir5Var.f15057p.mo88J(r34Var);
        this.f18267l = new bo3(new hn2[]{bo3.f3008i, bo3.f3009j, bo3.f3010k, bo3.f3011l, bo3.f3012m}, (byte) 1);
        this.f18268m = new bo3(new hn2[]{bo3.f3013n, bo3.f3014o, bo3.f3015p, bo3.f3016q, bo3.f3017r}, (byte) 2);
        hn2 hn2Var = bo3.f3018s;
        hn2 hn2Var2 = bo3.f3019t;
        hn2 hn2Var3 = bo3.f3020u;
        hn2 hn2Var4 = bo3.f3021v;
        hn2 hn2Var5 = bo3.f3022w;
        bo3 bo3Var = new bo3(new hn2[]{hn2Var, hn2Var2, hn2Var3, hn2Var4, hn2Var5}, (byte) 3);
        this.f18269n = bo3Var;
        this.f18270o = new bo3(new hn2[]{bo3.f3005f, bo3.f3006g, bo3.f3007h}, (byte) 0);
        this.f18271p = new xj1();
        this.f18272q = new rg2((byte) 8);
        pm3 pm3Var2 = new pm3();
        this.f18273r = pm3Var2;
        bo3Var.m99g(hn2Var4, new rm3(this, ir5Var, null));
        bo3Var.m99g(hn2Var5, new C0383ka(this, null, (byte) 2));
        pm3Var2.m8451a(jo3.f16512b, new va3((byte) 29));
        pm3Var2.m8451a(iy0.f15355c, new va3((byte) 29));
        pm3Var2.m8451a(qa2.f28559d, new va3((byte) 29));
        pm3Var2.f27497c.put("DefaultTransformers", new va3((byte) 27));
        pm3Var2.m8451a(zo3.f43680b, new va3((byte) 29));
        oa1 oa1Var = im3.f14765b;
        pm3Var2.m8451a(oa1Var, new va3((byte) 29));
        if (pm3Var.f27499e) {
            pm3Var2.m8451a(fo3.f9706d, new va3((byte) 29));
        }
        pm3Var2.f27499e = pm3Var.f27499e;
        pm3Var2.f27495a.putAll(pm3Var.f27495a);
        pm3Var2.f27496b.putAll(pm3Var.f27496b);
        pm3Var2.f27497c.putAll(pm3Var.f27497c);
        pm3Var2.m8451a(zn3.f43637b, new va3((byte) 29));
        i90 i90Var = d22.f5381a;
        pm3Var2.m8451a(oa1Var, new xp1(pm3Var2));
        Iterator it = pm3Var2.f27495a.values().iterator();
        while (it.hasNext()) {
            ((y73) it.next()).mo37c(this);
        }
        Iterator it2 = pm3Var2.f27497c.values().iterator();
        while (it2.hasNext()) {
            ((y73) it2.next()).mo37c(this);
        }
        this.f18268m.m99g(bo3.f3013n, new yw1(this, (nn1) null, (byte) 4));
        tm3.f34379k.incrementAndGet(ir5Var);
        oo1 oo1VarMo89O = this.f18266k.mo89O(ko3Var);
        oo1VarMo89O.getClass();
        ((p34) oo1VarMo89O).mo878S(new mi3(ir5Var, (byte) 3));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Exception {
        boolean zIsTerminated;
        if (t00.f33165a.compareAndSwapInt(this, f18263s, 0, 1)) {
            xj1 xj1Var = (xj1) this.f18271p.m12202b(an3.f1092a);
            for (i90 i90Var : xb1.m12040T0(xj1Var.m12203c().keySet())) {
                i90Var.getClass();
                Object objM12202b = xj1Var.m12202b(i90Var);
                if (objM12202b instanceof AutoCloseable) {
                    AutoCloseable autoCloseable = (AutoCloseable) objM12202b;
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                    } else if (autoCloseable instanceof ExecutorService) {
                        ExecutorService executorService = (ExecutorService) autoCloseable;
                        if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                            executorService.shutdown();
                            boolean z = false;
                            while (!zIsTerminated) {
                                try {
                                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                } catch (InterruptedException unused) {
                                    if (!z) {
                                        executorService.shutdownNow();
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    } else if (autoCloseable instanceof TypedArray) {
                        ((TypedArray) autoCloseable).recycle();
                    } else if (autoCloseable instanceof MediaMetadataRetriever) {
                        ((MediaMetadataRetriever) autoCloseable).release();
                    } else {
                        if (!(autoCloseable instanceof MediaDrm)) {
                            px7.m8572i();
                            return;
                        }
                        ((MediaDrm) autoCloseable).release();
                    }
                }
            }
            this.f18265j.m9145q0();
        }
    }

    @Override // p000.zo1
    /* JADX INFO: renamed from: f */
    public final qo1 mo672f() {
        return this.f18266k;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m6332g(ho3 ho3Var, nn1 nn1Var) {
        jm3 jm3Var;
        if (nn1Var instanceof jm3) {
            jm3Var = (jm3) nn1Var;
            int i = jm3Var.f16427n;
            if ((i & Integer.MIN_VALUE) != 0) {
                jm3Var.f16427n = i - Integer.MIN_VALUE;
            } else {
                jm3Var = new jm3(this, nn1Var);
            }
        } else {
            jm3Var = new jm3(this, nn1Var);
        }
        Object objM93a = jm3Var.f16425l;
        int i2 = jm3Var.f16427n;
        if (i2 == 0) {
            yy4.m12769w(objM93a);
            this.f18272q.m9278r(o99.f25039a);
            Object obj = ho3Var.f13111d;
            jm3Var.f16427n = 1;
            objM93a = this.f18267l.m93a(ho3Var, obj, jm3Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM93a == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM93a);
        }
        objM93a.getClass();
        return (nm3) objM93a;
    }

    public final String toString() {
        return "HttpClient[" + this.f18264i + ']';
    }
}
