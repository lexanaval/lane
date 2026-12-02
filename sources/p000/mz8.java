package p000;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class mz8 {

    /* JADX INFO: renamed from: d */
    public static final lz8 f23054d = new lz8();

    /* JADX INFO: renamed from: a */
    public boolean f23055a;

    /* JADX INFO: renamed from: b */
    public long f23056b;

    /* JADX INFO: renamed from: c */
    public long f23057c;

    /* JADX INFO: renamed from: a */
    public mz8 mo2736a() {
        this.f23055a = false;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public mz8 mo2737b() {
        this.f23057c = 0L;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public long mo2738c() {
        if (this.f23055a) {
            return this.f23056b;
        }
        fr2.m3619r("No deadline");
        return 0L;
    }

    /* JADX INFO: renamed from: d */
    public mz8 mo2739d(long j) {
        this.f23055a = true;
        this.f23056b = j;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo2740e() {
        return this.f23055a;
    }

    /* JADX INFO: renamed from: f */
    public void mo2741f() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f23055a && this.f23056b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* JADX INFO: renamed from: g */
    public mz8 mo2742g(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        if (j >= 0) {
            this.f23057c = timeUnit.toNanos(j);
            return this;
        }
        fr2.m3611j(ml1.m7221i(j, "timeout < 0: "));
        return null;
    }
}
