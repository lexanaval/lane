package p000;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g99 extends AtomicReference implements Runnable {

    /* JADX INFO: renamed from: l */
    public static final f61 f10745l = new f61((byte) 2);

    /* JADX INFO: renamed from: m */
    public static final f61 f10746m = new f61((byte) 2);

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10747i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ h99 f10748j;

    /* JADX INFO: renamed from: k */
    public final Object f10749k;

    public g99(h99 h99Var, Callable callable) {
        this.f10748j = h99Var;
        callable.getClass();
        this.f10749k = callable;
    }

    /* JADX INFO: renamed from: a */
    public final void m3984a(Object obj) {
        byte b = this.f10747i;
        h99 h99Var = this.f10748j;
        switch (b) {
            case 0:
                h99Var.m10855m((up4) obj);
                break;
            default:
                h99Var.m10853k(obj);
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3985b(Thread thread) {
        Runnable runnable = (Runnable) get();
        r14 r14Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof r14;
            f61 f61Var = f10746m;
            if (!z2) {
                if (runnable != f61Var) {
                    break;
                }
            } else {
                r14Var = (r14) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == f61Var || compareAndSet(runnable, f61Var)) {
                z = Thread.interrupted() || z;
                LockSupport.park(r14Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zIsDone;
        Thread threadCurrentThread = Thread.currentThread();
        Object objM12777b = null;
        if (compareAndSet(null, threadCurrentThread)) {
            byte b = this.f10747i;
            h99 h99Var = this.f10748j;
            switch (b) {
                case 0:
                    zIsDone = h99Var.isDone();
                    break;
                default:
                    zIsDone = h99Var.isDone();
                    break;
            }
            f61 f61Var = f10745l;
            if (!zIsDone) {
                Object obj = this.f10749k;
                try {
                    switch (b) {
                        case 0:
                            rg1 rg1Var = (rg1) obj;
                            objM12777b = ((yz1) rg1Var.f30429j).m12777b((q55) rg1Var.f30430k);
                            break;
                        default:
                            objM12777b = ((Callable) obj).call();
                            break;
                    }
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(threadCurrentThread, f61Var)) {
                            m3985b(threadCurrentThread);
                        }
                        switch (b) {
                            case 0:
                                h99Var.m10854l(th);
                                return;
                            default:
                                h99Var.m10854l(th);
                                return;
                        }
                    } catch (Throwable th2) {
                        if (!compareAndSet(threadCurrentThread, f61Var)) {
                            m3985b(threadCurrentThread);
                        }
                        m3984a(objM12777b);
                        throw th2;
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, f61Var)) {
                m3985b(threadCurrentThread);
            }
            if (zIsDone) {
                return;
            }
            m3984a(objM12777b);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        String string;
        Runnable runnable = (Runnable) get();
        if (runnable == f10745l) {
            str = "running=[DONE]";
        } else if (runnable instanceof r14) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(", ");
        byte b = this.f10747i;
        Object obj = this.f10749k;
        switch (b) {
            case 0:
                string = ((rg1) obj).toString();
                break;
            default:
                string = ((Callable) obj).toString();
                break;
        }
        sb.append(string);
        return sb.toString();
    }

    public g99(h99 h99Var, rg1 rg1Var) {
        this.f10748j = h99Var;
        this.f10749k = rg1Var;
    }
}
