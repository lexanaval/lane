package p000;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: t1 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0708t1 implements up4 {

    /* JADX INFO: renamed from: l */
    public static final boolean f33202l = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: m */
    public static final Logger f33203m = Logger.getLogger(AbstractC0708t1.class.getName());

    /* JADX INFO: renamed from: n */
    public static final iz1 f33204n;

    /* JADX INFO: renamed from: o */
    public static final Object f33205o;

    /* JADX INFO: renamed from: i */
    public volatile Object f33206i;

    /* JADX INFO: renamed from: j */
    public volatile C0522o1 f33207j;

    /* JADX INFO: renamed from: k */
    public volatile C0671s1 f33208k;

    static {
        iz1 c0633r1;
        try {
            c0633r1 = new C0559p1(AtomicReferenceFieldUpdater.newUpdater(C0671s1.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C0671s1.class, C0671s1.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC0708t1.class, C0671s1.class, "k"), AtomicReferenceFieldUpdater.newUpdater(AbstractC0708t1.class, C0522o1.class, "j"), AtomicReferenceFieldUpdater.newUpdater(AbstractC0708t1.class, Object.class, "i"));
            th = null;
        } catch (Throwable th) {
            th = th;
            c0633r1 = new C0633r1();
        }
        f33204n = c0633r1;
        if (th != null) {
            f33203m.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f33205o = new Object();
    }

    /* JADX INFO: renamed from: d */
    public static void m9993d(AbstractC0708t1 abstractC0708t1) {
        C0522o1 c0522o1;
        C0522o1 c0522o2;
        C0522o1 c0522o3 = null;
        while (true) {
            C0671s1 c0671s1 = abstractC0708t1.f33208k;
            if (f33204n.mo5381p(abstractC0708t1, c0671s1, C0671s1.f31406c)) {
                while (c0671s1 != null) {
                    Thread thread = c0671s1.f31407a;
                    if (thread != null) {
                        c0671s1.f31407a = null;
                        LockSupport.unpark(thread);
                    }
                    c0671s1 = c0671s1.f31408b;
                }
                abstractC0708t1.mo9998c();
                do {
                    c0522o1 = abstractC0708t1.f33207j;
                } while (!f33204n.mo5379n(abstractC0708t1, c0522o1, C0522o1.f24652d));
                while (true) {
                    c0522o2 = c0522o3;
                    c0522o3 = c0522o1;
                    if (c0522o3 == null) {
                        break;
                    }
                    c0522o1 = c0522o3.f24655c;
                    c0522o3.f24655c = c0522o2;
                }
                while (c0522o2 != null) {
                    c0522o3 = c0522o2.f24655c;
                    Runnable runnable = c0522o2.f24653a;
                    if (runnable instanceof RunnableC0596q1) {
                        RunnableC0596q1 runnableC0596q1 = (RunnableC0596q1) runnable;
                        abstractC0708t1 = runnableC0596q1.f28206i;
                        if (abstractC0708t1.f33206i == runnableC0596q1) {
                            if (f33204n.mo5380o(abstractC0708t1, runnableC0596q1, m9996g(runnableC0596q1.f28207j))) {
                            }
                        } else {
                            continue;
                        }
                    } else {
                        m9994e(runnable, c0522o2.f24654b);
                    }
                    c0522o2 = c0522o3;
                }
                return;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m9994e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            f33203m.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    /* JADX INFO: renamed from: f */
    public static Object m9995f(Object obj) throws ExecutionException {
        if (obj instanceof C0448m1) {
            CancellationException cancellationException = ((C0448m1) obj).f20658b;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof C0485n1) {
            throw new ExecutionException(((C0485n1) obj).f23100a);
        }
        if (obj == f33205o) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: g */
    public static Object m9996g(up4 up4Var) {
        Object obj;
        if (up4Var instanceof AbstractC0708t1) {
            Object obj2 = ((AbstractC0708t1) up4Var).f33206i;
            if (!(obj2 instanceof C0448m1)) {
                return obj2;
            }
            C0448m1 c0448m1 = (C0448m1) obj2;
            if (c0448m1.f20657a) {
                return c0448m1.f20658b != null ? new C0448m1(false, c0448m1.f20658b) : C0448m1.f20656d;
            }
            return obj2;
        }
        boolean zIsCancelled = up4Var.isCancelled();
        boolean z = true;
        if ((!f33202l) && zIsCancelled) {
            return C0448m1.f20656d;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = up4Var.get();
                    break;
                } catch (CancellationException e) {
                    if (zIsCancelled) {
                        return new C0448m1(false, e);
                    }
                    return new C0485n1(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + up4Var, e));
                } catch (ExecutionException e2) {
                    return new C0485n1(e2.getCause());
                } catch (Throwable th) {
                    return new C0485n1(th);
                }
            } catch (InterruptedException unused) {
                z2 = z;
            } catch (Throwable th2) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj == null ? f33205o : obj;
    }

    @Override // p000.up4
    /* JADX INFO: renamed from: a */
    public final void mo2098a(Runnable runnable, Executor executor) {
        C0522o1 c0522o1 = this.f33207j;
        C0522o1 c0522o2 = C0522o1.f24652d;
        if (c0522o1 != c0522o2) {
            C0522o1 c0522o3 = new C0522o1(runnable, executor);
            do {
                c0522o3.f24655c = c0522o1;
                if (f33204n.mo5379n(this, c0522o1, c0522o3)) {
                    return;
                } else {
                    c0522o1 = this.f33207j;
                }
            } while (c0522o1 != c0522o2);
        }
        m9994e(runnable, executor);
    }

    /* JADX INFO: renamed from: b */
    public final void m9997b(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (CancellationException unused) {
                    sb.append("CANCELLED");
                    return;
                } catch (RuntimeException e) {
                    sb.append("UNKNOWN, cause=[");
                    sb.append(e.getClass());
                    sb.append(" thrown from get()]");
                    return;
                } catch (ExecutionException e2) {
                    sb.append("FAILURE, cause=[");
                    sb.append(e2.getCause());
                    sb.append("]");
                    return;
                }
            } catch (InterruptedException unused2) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        C0448m1 c0448m1;
        Object obj = this.f33206i;
        if (!(obj == null) && !(obj instanceof RunnableC0596q1)) {
            return false;
        }
        if (f33202l) {
            c0448m1 = new C0448m1(z, new CancellationException("Future.cancel() was called."));
        } else {
            c0448m1 = z ? C0448m1.f20655c : C0448m1.f20656d;
        }
        boolean z2 = false;
        while (true) {
            if (f33204n.mo5380o(this, obj, c0448m1)) {
                m9993d(this);
                if (!(obj instanceof RunnableC0596q1)) {
                    break;
                }
                up4 up4Var = ((RunnableC0596q1) obj).f28207j;
                if (!(up4Var instanceof AbstractC0708t1)) {
                    up4Var.cancel(z);
                    break;
                }
                this = (AbstractC0708t1) up4Var;
                obj = this.f33206i;
                if (!(obj == null) && !(obj instanceof RunnableC0596q1)) {
                    break;
                }
                z2 = true;
            } else {
                obj = this.f33206i;
                if (!(obj instanceof RunnableC0596q1)) {
                    return z2;
                }
            }
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z;
        C0671s1 c0671s1 = C0671s1.f31406c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f33206i;
        if ((obj != null) && (!(obj instanceof RunnableC0596q1))) {
            return m9995f(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C0671s1 c0671s2 = this.f33208k;
            if (c0671s2 != c0671s1) {
                C0671s1 c0671s3 = new C0671s1();
                z = true;
                while (true) {
                    iz1 iz1Var = f33204n;
                    iz1Var.mo5377H(c0671s3, c0671s2);
                    if (iz1Var.mo5381p(this, c0671s2, c0671s3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m9999i(c0671s3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f33206i;
                            if ((obj2 != null) && (!(obj2 instanceof RunnableC0596q1))) {
                                return m9995f(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m9999i(c0671s3);
                        break;
                    }
                    c0671s2 = this.f33208k;
                    if (c0671s2 == c0671s1) {
                    }
                }
            }
            return m9995f(this.f33206i);
        }
        z = true;
        while (nanos > 0) {
            Object obj3 = this.f33206i;
            if ((obj3 != null ? z : false) && (!(obj3 instanceof RunnableC0596q1))) {
                return m9995f(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbM10176s = tc5.m10176s(j, "Waited ", " ");
        sbM10176s.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbM10176s.toString();
        if (nanos + 1000 < 0) {
            String strConcat = string3.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z2 = (jConvert == 0 || nanos2 > 1000) ? z : false;
            if (jConvert > 0) {
                String strConcat2 = strConcat + jConvert + " " + lowerCase;
                if (z2) {
                    strConcat2 = strConcat2.concat(",");
                }
                strConcat = strConcat2.concat(" ");
            }
            if (z2) {
                strConcat = ml1.m7222j(nanos2, strConcat, " nanoseconds ");
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(ml1.m7224l(string3, " for ", string));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public String mo2242h() {
        Object obj = this.f33206i;
        if (obj instanceof RunnableC0596q1) {
            StringBuilder sb = new StringBuilder("setFuture=[");
            up4 up4Var = ((RunnableC0596q1) obj).f28207j;
            return ov6.m8187o(sb, up4Var == this ? "this future" : String.valueOf(up4Var), "]");
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX INFO: renamed from: i */
    public final void m9999i(C0671s1 c0671s1) {
        c0671s1.f31407a = null;
        while (true) {
            C0671s1 c0671s2 = this.f33208k;
            if (c0671s2 != C0671s1.f31406c) {
                C0671s1 c0671s3 = null;
                while (c0671s2 != null) {
                    C0671s1 c0671s4 = c0671s2.f31408b;
                    if (c0671s2.f31407a != null) {
                        c0671s3 = c0671s2;
                    } else if (c0671s3 != null) {
                        c0671s3.f31408b = c0671s4;
                        if (c0671s3.f31407a == null) {
                        }
                    } else if (f33204n.mo5381p(this, c0671s2, c0671s4)) {
                    }
                    c0671s2 = c0671s4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f33206i instanceof C0448m1;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f33206i;
        return (obj != null) & (!(obj instanceof RunnableC0596q1));
    }

    /* JADX INFO: renamed from: j */
    public final boolean m10000j(Object obj) {
        if (obj == null) {
            obj = f33205o;
        }
        if (!f33204n.mo5380o(this, null, obj)) {
            return false;
        }
        m9993d(this);
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m10001k(Throwable th) {
        if (!f33204n.mo5380o(this, null, new C0485n1(th))) {
            return false;
        }
        m9993d(this);
        return true;
    }

    public final String toString() {
        String strMo2242h;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f33206i instanceof C0448m1) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m9997b(sb);
        } else {
            try {
                strMo2242h = mo2242h();
            } catch (RuntimeException e) {
                strMo2242h = "Exception thrown from implementation: " + e.getClass();
            }
            if (strMo2242h != null && !strMo2242h.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strMo2242h);
                sb.append("]");
            } else if (isDone()) {
                m9997b(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public void mo9998c() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        C0671s1 c0671s1 = C0671s1.f31406c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f33206i;
            if ((obj2 != null) & (!(obj2 instanceof RunnableC0596q1))) {
                return m9995f(obj2);
            }
            C0671s1 c0671s2 = this.f33208k;
            if (c0671s2 != c0671s1) {
                C0671s1 c0671s3 = new C0671s1();
                do {
                    iz1 iz1Var = f33204n;
                    iz1Var.mo5377H(c0671s3, c0671s2);
                    if (iz1Var.mo5381p(this, c0671s2, c0671s3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f33206i;
                            } else {
                                m9999i(c0671s3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof RunnableC0596q1))));
                        return m9995f(obj);
                    }
                    c0671s2 = this.f33208k;
                } while (c0671s2 != c0671s1);
            }
            return m9995f(this.f33206i);
        }
        throw new InterruptedException();
    }
}
