package p000;

import android.content.Context;
import com.skiy.lane.internal.C0103N;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: lm */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0432lm implements dg5, AutoCloseable {

    /* JADX INFO: renamed from: j */
    public final Context f20035j;

    /* JADX INFO: renamed from: l */
    public boolean f20037l;

    /* JADX INFO: renamed from: n */
    public final ch5 f20039n;

    /* JADX INFO: renamed from: i */
    public final C0358jn f20034i = new C0358jn(new C0308i8(2, C0103N.f4874a, C0103N.class, "setExtendedBuffer", "b21(JZ)V", 0, (byte) 4));

    /* JADX INFO: renamed from: k */
    public final AtomicLong f20036k = new AtomicLong(0);

    /* JADX INFO: renamed from: m */
    public final Object f20038m = new Object();

    public C0432lm(Context context) {
        this.f20035j = context.getApplicationContext();
        C0083c6 c0083c6 = new C0083c6(this, (byte) 4);
        m41 m41Var = new m41(this, (byte) 13);
        ch5 ch5Var = new ch5();
        ch5Var.f4311b = c0083c6;
        ch5Var.f4312c = m41Var;
        ch5Var.f4313d = co2.f4694i;
        wn2 wn2Var = wn2.f38991i;
        ch5Var.f4315f = wn2Var;
        ch5Var.f4316g = wn2Var;
        this.f20039n = ch5Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f20038m) {
            this.f20037l = true;
            long andSet = this.f20036k.getAndSet(0L);
            if (andSet != 0) {
                C0103N.f4874a.b01(andSet);
            }
            this.f20039n.m1740d();
        }
    }

    /* JADX INFO: renamed from: f */
    public final n90 m6889f() throws m90 {
        long[] jArrB23 = C0103N.f4874a.b23(m6890g());
        if (jArrB23.length == 3 && jArrB23[0] == 0) {
            return new n90(jArrB23[1], jArrB23[2]);
        }
        throw new m90("Native audio cache is unavailable");
    }

    /* JADX INFO: renamed from: g */
    public final long m6890g() {
        long jLongValue;
        synchronized (this.f20038m) {
            jLongValue = 0;
            if (!this.f20037l) {
                long j = this.f20036k.get();
                Long lValueOf = Long.valueOf(j);
                if (j == 0) {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    jLongValue = lValueOf.longValue();
                } else {
                    File file = new File(this.f20035j.getNoBackupFilesDir(), "lane-audio");
                    if (!file.isDirectory() && !file.mkdirs()) {
                        throw new IllegalStateException("Native audio storage is unavailable");
                    }
                    InputStream inputStreamOpen = this.f20035j.getAssets().open("lane-audio-ca.pem");
                    try {
                        inputStreamOpen.getClass();
                        byte[] bArrM11350M = C0823w5.m11350M(inputStreamOpen);
                        inputStreamOpen.close();
                        File fileM7523J = ni0.m7523J(file, bArrM11350M);
                        C0103N c0103n = C0103N.f4874a;
                        String absolutePath = file.getAbsolutePath();
                        absolutePath.getClass();
                        String absolutePath2 = fileM7523J.getAbsolutePath();
                        absolutePath2.getClass();
                        long jB00 = c0103n.b00(absolutePath, absolutePath2);
                        if (jB00 == 0) {
                            throw new IllegalStateException("Native audio initialization failed");
                        }
                        this.f20036k.set(jB00);
                        jLongValue = jB00;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            b04.m775m(inputStreamOpen, th);
                            throw th2;
                        }
                    }
                }
            }
        }
        return jLongValue;
    }

    /* JADX INFO: renamed from: i */
    public final void m6891i() {
        File file = new File(this.f20035j.getCacheDir(), "playback_audio_v1");
        if (file.exists()) {
            pu2 pu2Var = new pu2(new c42(file));
            while (true) {
                boolean z = true;
                while (pu2Var.hasNext()) {
                    File file2 = (File) pu2Var.next();
                    if (file2.delete() || !file2.exists()) {
                        if (!z) {
                        }
                    }
                    z = false;
                }
                return;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m6892j(long j, List list) {
        synchronized (this.f20038m) {
            this.f20039n.m1742h(j, list);
        }
    }

    /* JADX INFO: renamed from: l */
    public final eh5 m6893l(long j) {
        Long lM9064P;
        Long lM9064P2;
        Long lM9064P3;
        Long lM9064P4;
        Long lM9064P5;
        Long lM9064P6;
        Long lM9064P7;
        Object[] objArrB20 = C0103N.f4874a.b20(j);
        Object objM9065Q = r00.m9065Q(0, objArrB20);
        String str = null;
        long[] jArr = objM9065Q instanceof long[] ? (long[]) objM9065Q : null;
        boolean z = (jArr == null || (lM9064P7 = r00.m9064P(jArr, 1)) == null || lM9064P7.longValue() != 1) ? false : true;
        int iLongValue = (jArr == null || (lM9064P6 = r00.m9064P(jArr, 0)) == null) ? 4 : (int) lM9064P6.longValue();
        long jLongValue = 0;
        long jLongValue2 = (jArr == null || (lM9064P5 = r00.m9064P(jArr, 2)) == null) ? 0L : lM9064P5.longValue();
        long jLongValue3 = (jArr == null || (lM9064P4 = r00.m9064P(jArr, 3)) == null) ? 0L : lM9064P4.longValue();
        int iLongValue2 = (jArr == null || (lM9064P3 = r00.m9064P(jArr, 4)) == null) ? 1 : (int) lM9064P3.longValue();
        Object objM9065Q2 = r00.m9065Q(1, objArrB20);
        String str2 = objM9065Q2 instanceof String ? (String) objM9065Q2 : null;
        if (str2 != null && str2.length() > 0) {
            str = str2;
        }
        long jLongValue4 = (jArr == null || (lM9064P2 = r00.m9064P(jArr, 5)) == null) ? 0L : lM9064P2.longValue();
        if (jArr != null && (lM9064P = r00.m9064P(jArr, 6)) != null) {
            jLongValue = lM9064P.longValue();
        }
        return new eh5(iLongValue, z, jLongValue2, jLongValue3, iLongValue2, str, jLongValue4, jLongValue);
    }

    public final void reset() {
        synchronized (this.f20038m) {
            C0103N.f4874a.b03(this.f20036k.get());
            this.f20039n.m1740d();
        }
    }
}
