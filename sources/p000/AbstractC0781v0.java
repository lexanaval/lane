package p000;

import java.util.Locale;
import java.util.Objects;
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

/* JADX INFO: renamed from: v0 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0781v0 implements up4 {

    /* JADX INFO: renamed from: l */
    public static final boolean f36335l;

    /* JADX INFO: renamed from: m */
    public static final bj4 f36336m;

    /* JADX INFO: renamed from: n */
    public static final x11 f36337n;

    /* JADX INFO: renamed from: o */
    public static final Object f36338o;

    /* JADX INFO: renamed from: i */
    public volatile Object f36339i;

    /* JADX INFO: renamed from: j */
    public volatile C0447m0 f36340j;

    /* JADX INFO: renamed from: k */
    public volatile C0744u0 f36341k;

    static {
        boolean z;
        Throwable th;
        x11 c0558p0;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        f36335l = z;
        f36336m = new bj4(AbstractC0781v0.class);
        Throwable th2 = null;
        try {
            c0558p0 = new C0707t0();
            th = null;
        } catch (Error | Exception e) {
            th = e;
            try {
                c0558p0 = new C0484n0(AtomicReferenceFieldUpdater.newUpdater(C0744u0.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C0744u0.class, C0744u0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC0781v0.class, C0744u0.class, "k"), AtomicReferenceFieldUpdater.newUpdater(AbstractC0781v0.class, C0447m0.class, "j"), AtomicReferenceFieldUpdater.newUpdater(AbstractC0781v0.class, Object.class, "i"));
            } catch (Error | Exception e2) {
                th2 = e2;
                c0558p0 = new C0558p0();
            }
        }
        f36337n = c0558p0;
        if (th2 != null) {
            bj4 bj4Var = f36336m;
            Logger loggerM1188a = bj4Var.m1188a();
            Level level = Level.SEVERE;
            loggerM1188a.log(level, "UnsafeAtomicHelper is broken!", th);
            bj4Var.m1188a().log(level, "SafeAtomicHelper is broken!", th2);
        }
        f36338o = new Object();
    }

    /* JADX INFO: renamed from: e */
    public static void m10846e(AbstractC0781v0 abstractC0781v0, boolean z) {
        C0447m0 c0447m0 = null;
        while (true) {
            for (C0744u0 c0744u0Mo7387x = f36337n.mo7387x(abstractC0781v0); c0744u0Mo7387x != null; c0744u0Mo7387x = c0744u0Mo7387x.f34922b) {
                Thread thread = c0744u0Mo7387x.f34921a;
                if (thread != null) {
                    c0744u0Mo7387x.f34921a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                z = false;
            }
            abstractC0781v0.mo831c();
            C0447m0 c0447m1 = c0447m0;
            C0447m0 c0447m0Mo7386w = f36337n.mo7386w(abstractC0781v0);
            C0447m0 c0447m2 = c0447m1;
            while (c0447m0Mo7386w != null) {
                C0447m0 c0447m3 = c0447m0Mo7386w.f20623c;
                c0447m0Mo7386w.f20623c = c0447m2;
                c0447m2 = c0447m0Mo7386w;
                c0447m0Mo7386w = c0447m3;
            }
            while (c0447m2 != null) {
                c0447m0 = c0447m2.f20623c;
                Runnable runnable = c0447m2.f20621a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof RunnableC0521o0) {
                    RunnableC0521o0 runnableC0521o0 = (RunnableC0521o0) runnable;
                    abstractC0781v0 = runnableC0521o0.f24618i;
                    if (abstractC0781v0.f36339i == runnableC0521o0) {
                        if (f36337n.mo7384l(abstractC0781v0, runnableC0521o0, m10849h(runnableC0521o0.f24619j))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = c0447m2.f20622b;
                    Objects.requireNonNull(executor);
                    m10847f(runnable, executor);
                }
                c0447m2 = c0447m0;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m10847f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            f36336m.m1188a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    /* JADX INFO: renamed from: g */
    public static Object m10848g(Object obj) throws ExecutionException {
        if (obj instanceof C0335j0) {
            RuntimeException runtimeException = ((C0335j0) obj).f15451b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof C0410l0) {
            throw new ExecutionException(((C0410l0) obj).f18878a);
        }
        if (obj == f36338o) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: h */
    public static Object m10849h(up4 up4Var) {
        Object obj;
        Throwable thM10856n;
        if (up4Var instanceof InterfaceC0595q0) {
            Object c0335j0 = ((AbstractC0781v0) up4Var).f36339i;
            if (c0335j0 instanceof C0335j0) {
                C0335j0 c0335j1 = (C0335j0) c0335j0;
                if (c0335j1.f15450a) {
                    c0335j0 = c0335j1.f15451b != null ? new C0335j0(false, c0335j1.f15451b) : C0335j0.f15449d;
                }
            }
            Objects.requireNonNull(c0335j0);
            return c0335j0;
        }
        if ((up4Var instanceof AbstractC0781v0) && (thM10856n = ((AbstractC0781v0) up4Var).m10856n()) != null) {
            return new C0410l0(thM10856n);
        }
        boolean zIsCancelled = up4Var.isCancelled();
        boolean z = true;
        if ((!f36335l) && zIsCancelled) {
            C0335j0 c0335j2 = C0335j0.f15449d;
            Objects.requireNonNull(c0335j2);
            return c0335j2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = up4Var.get();
                    break;
                } catch (Error e) {
                    e = e;
                    return new C0410l0(e);
                } catch (CancellationException e2) {
                    if (zIsCancelled) {
                        return new C0335j0(false, e2);
                    }
                    return new C0410l0(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + up4Var, e2));
                } catch (ExecutionException e3) {
                    if (!zIsCancelled) {
                        return new C0410l0(e3.getCause());
                    }
                    return new C0335j0(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + up4Var, e3));
                } catch (Exception e4) {
                    e = e4;
                    return new C0410l0(e);
                }
            } catch (InterruptedException unused) {
                z2 = z;
            } catch (Throwable th) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (!zIsCancelled) {
            return obj == null ? f36338o : obj;
        }
        return new C0335j0(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + up4Var));
    }

    @Override // p000.up4
    /* JADX INFO: renamed from: a */
    public final void mo2098a(Runnable runnable, Executor executor) {
        C0447m0 c0447m0;
        C0447m0 c0447m1 = C0447m0.f20620d;
        du4.m2557q(executor, "Executor was null.");
        if (!isDone() && (c0447m0 = this.f36340j) != c0447m1) {
            C0447m0 c0447m2 = new C0447m0(runnable, executor);
            do {
                c0447m2.f20623c = c0447m0;
                if (f36337n.mo7383k(this, c0447m0, c0447m2)) {
                    return;
                } else {
                    c0447m0 = this.f36340j;
                }
            } while (c0447m0 != c0447m1);
        }
        m10847f(runnable, executor);
    }

    /* JADX INFO: renamed from: b */
    public final void m10850b(StringBuilder sb) {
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
                } catch (ExecutionException e) {
                    sb.append("FAILURE, cause=[");
                    sb.append(e.getCause());
                    sb.append("]");
                    return;
                } catch (Exception e2) {
                    sb.append("UNKNOWN, cause=[");
                    sb.append(e2.getClass());
                    sb.append(" thrown from get()]");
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
        m10851d(sb, obj);
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        C0335j0 c0335j0;
        Object obj = this.f36339i;
        if (!(obj == null) && !(obj instanceof RunnableC0521o0)) {
            return false;
        }
        if (f36335l) {
            c0335j0 = new C0335j0(z, new CancellationException("Future.cancel() was called."));
        } else {
            c0335j0 = z ? C0335j0.f15448c : C0335j0.f15449d;
            Objects.requireNonNull(c0335j0);
        }
        boolean z2 = false;
        while (true) {
            if (f36337n.mo7384l(this, obj, c0335j0)) {
                m10846e(this, z);
                if (obj instanceof RunnableC0521o0) {
                    up4 up4Var = ((RunnableC0521o0) obj).f24619j;
                    if (up4Var instanceof InterfaceC0595q0) {
                        this = (AbstractC0781v0) up4Var;
                        obj = this.f36339i;
                        if ((obj == null) | (obj instanceof RunnableC0521o0)) {
                            z2 = true;
                        }
                    } else {
                        up4Var.cancel(z);
                    }
                }
                return true;
            }
            obj = this.f36339i;
            if (!(obj instanceof RunnableC0521o0)) {
                return z2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m10851d(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z;
        long j2;
        C0744u0 c0744u0 = C0744u0.f34920c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f36339i;
        if ((obj != null) && (!(obj instanceof RunnableC0521o0))) {
            return m10848g(obj);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C0744u0 c0744u1 = this.f36341k;
            if (c0744u1 != c0744u0) {
                C0744u0 c0744u2 = new C0744u0();
                z = true;
                while (true) {
                    x11 x11Var = f36337n;
                    x11Var.mo7381G(c0744u2, c0744u1);
                    j2 = j3;
                    if (x11Var.mo7385m(this, c0744u1, c0744u2)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                m10852j(c0744u2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f36339i;
                            if ((obj2 != null) && (!(obj2 instanceof RunnableC0521o0))) {
                                return m10848g(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m10852j(c0744u2);
                        break;
                    }
                    c0744u1 = this.f36341k;
                    if (c0744u1 != c0744u0) {
                        j3 = j2;
                    }
                }
            }
            Object obj3 = this.f36339i;
            Objects.requireNonNull(obj3);
            return m10848g(obj3);
        }
        z = true;
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.f36339i;
            if ((obj4 != null ? z : false) && (!(obj4 instanceof RunnableC0521o0))) {
                return m10848g(obj4);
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
        if (nanos + 1000 < j2) {
            String strConcat = string3.concat(" (plus ");
            long j4 = -nanos;
            long jConvert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
            long nanos2 = j4 - timeUnit.toNanos(jConvert);
            boolean z2 = (jConvert == j2 || nanos2 > 1000) ? z : false;
            if (jConvert > j2) {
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
    /* JADX INFO: renamed from: i */
    public String mo832i() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f36339i instanceof C0335j0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f36339i;
        return (obj != null) & (!(obj instanceof RunnableC0521o0));
    }

    /* JADX INFO: renamed from: j */
    public final void m10852j(C0744u0 c0744u0) {
        c0744u0.f34921a = null;
        while (true) {
            C0744u0 c0744u1 = this.f36341k;
            if (c0744u1 != C0744u0.f34920c) {
                C0744u0 c0744u2 = null;
                while (c0744u1 != null) {
                    C0744u0 c0744u3 = c0744u1.f34922b;
                    if (c0744u1.f34921a != null) {
                        c0744u2 = c0744u1;
                    } else if (c0744u2 != null) {
                        c0744u2.f34922b = c0744u3;
                        if (c0744u2.f34921a == null) {
                        }
                    } else if (f36337n.mo7385m(this, c0744u1, c0744u3)) {
                    }
                    c0744u1 = c0744u3;
                }
                return;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m10853k(Object obj) {
        if (obj == null) {
            obj = f36338o;
        }
        if (!f36337n.mo7384l(this, null, obj)) {
            return false;
        }
        m10846e(this, false);
        return true;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m10854l(Throwable th) {
        th.getClass();
        if (!f36337n.mo7384l(this, null, new C0410l0(th))) {
            return false;
        }
        m10846e(this, false);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX INFO: renamed from: m */
    public final boolean m10855m(up4 up4Var) {
        C0410l0 c0410l0;
        up4Var.getClass();
        Object obj = this.f36339i;
        if (obj != null) {
            if (obj instanceof C0335j0) {
                up4Var.cancel(((C0335j0) obj).f15450a);
            }
        } else if (up4Var.isDone()) {
            if (f36337n.mo7384l(this, null, m10849h(up4Var))) {
                m10846e(this, false);
                return true;
            }
        } else {
            RunnableC0521o0 runnableC0521o0 = new RunnableC0521o0(this, up4Var);
            if (f36337n.mo7384l(this, null, runnableC0521o0)) {
                try {
                    up4Var.mo2098a(runnableC0521o0, y82.f41511i);
                    return true;
                } catch (Throwable th) {
                    try {
                        c0410l0 = new C0410l0(th);
                    } catch (Error | Exception unused) {
                        c0410l0 = C0410l0.f18877b;
                    }
                    f36337n.mo7384l(this, runnableC0521o0, c0410l0);
                    return true;
                }
            }
            obj = this.f36339i;
            if (obj instanceof C0335j0) {
                up4Var.cancel(((C0335j0) obj).f15450a);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public final Throwable m10856n() {
        if (!(this instanceof InterfaceC0595q0)) {
            return null;
        }
        Object obj = this.f36339i;
        if (obj instanceof C0410l0) {
            return ((C0410l0) obj).f18878a;
        }
        return null;
    }

    public final String toString() {
        String strMo832i;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m10850b(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.f36339i;
            if (obj instanceof RunnableC0521o0) {
                sb.append(", setFuture=[");
                up4 up4Var = ((RunnableC0521o0) obj).f24619j;
                try {
                    if (up4Var == this) {
                        sb.append("this future");
                    } else {
                        sb.append(up4Var);
                    }
                } catch (Exception | StackOverflowError e) {
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strMo832i = mo832i();
                    if (strMo832i == null || strMo832i.isEmpty()) {
                        strMo832i = null;
                    }
                } catch (Exception | StackOverflowError e2) {
                    strMo832i = "Exception thrown from implementation: " + e2.getClass();
                }
                if (strMo832i != null) {
                    sb.append(", info=[");
                    sb.append(strMo832i);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                m10850b(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public void mo831c() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        C0744u0 c0744u0 = C0744u0.f34920c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f36339i;
            if ((obj2 != null) & (!(obj2 instanceof RunnableC0521o0))) {
                return m10848g(obj2);
            }
            C0744u0 c0744u1 = this.f36341k;
            if (c0744u1 != c0744u0) {
                C0744u0 c0744u2 = new C0744u0();
                do {
                    x11 x11Var = f36337n;
                    x11Var.mo7381G(c0744u2, c0744u1);
                    if (x11Var.mo7385m(this, c0744u1, c0744u2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f36339i;
                            } else {
                                m10852j(c0744u2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof RunnableC0521o0))));
                        return m10848g(obj);
                    }
                    c0744u1 = this.f36341k;
                } while (c0744u1 != c0744u0);
            }
            Object obj3 = this.f36339i;
            Objects.requireNonNull(obj3);
            return m10848g(obj3);
        }
        throw new InterruptedException();
    }
}
