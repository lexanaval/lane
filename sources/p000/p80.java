package p000;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class p80 extends mz8 {

    /* JADX INFO: renamed from: h */
    public static final tf1 f26933h;

    /* JADX INFO: renamed from: i */
    public static p80 f26934i;

    /* JADX INFO: renamed from: j */
    public static final ReentrantLock f26935j;

    /* JADX INFO: renamed from: k */
    public static final Condition f26936k;

    /* JADX INFO: renamed from: l */
    public static final char f26937l;

    /* JADX INFO: renamed from: m */
    public static final long f26938m;

    /* JADX INFO: renamed from: e */
    public byte f26939e;

    /* JADX INFO: renamed from: f */
    public int f26940f = -1;

    /* JADX INFO: renamed from: g */
    public long f26941g;

    static {
        tf1 tf1Var = new tf1((byte) 8);
        tf1Var.f33881k = new p80[8];
        f26933h = tf1Var;
        ReentrantLock reentrantLock = new ReentrantLock();
        f26935j = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        conditionNewCondition.getClass();
        f26936k = conditionNewCondition;
        f26937l = (char) 60000;
        f26938m = 60000000000L;
    }

    /* JADX INFO: renamed from: h */
    public final void m8334h() {
        long j = this.f23057c;
        boolean z = this.f23055a;
        if (j != 0 || z) {
            ReentrantLock reentrantLock = f26935j;
            reentrantLock.lock();
            try {
                if (this.f26939e != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.f26939e = (byte) 1;
                C0860x5.m11833B(this);
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m8335i() {
        ReentrantLock reentrantLock = f26935j;
        reentrantLock.lock();
        try {
            byte b = this.f26939e;
            boolean z = false;
            this.f26939e = (byte) 0;
            if (b == 1) {
                f26933h.m10293x(this);
            } else if (b == 2) {
                z = true;
            }
            return z;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: j */
    public void mo6784j() {
    }
}
