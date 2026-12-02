package p000;

import android.os.Trace;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e06 {

    /* JADX INFO: renamed from: a */
    public final hj1 f6972a;

    /* JADX INFO: renamed from: b */
    public final cj1 f6973b;

    /* JADX INFO: renamed from: c */
    public final k93 f6974c;

    /* JADX INFO: renamed from: d */
    public final m83 f6975d;

    /* JADX INFO: renamed from: e */
    public final boolean f6976e;

    /* JADX INFO: renamed from: f */
    public final lb9 f6977f;

    /* JADX INFO: renamed from: g */
    public final Object f6978g;

    /* JADX INFO: renamed from: h */
    public final AtomicReference f6979h = new AtomicReference(g06.f10319k);

    /* JADX INFO: renamed from: i */
    public long f6980i = fy4.m3732R();

    /* JADX INFO: renamed from: j */
    public ye5 f6981j;

    /* JADX INFO: renamed from: k */
    public final xl7 f6982k;

    /* JADX INFO: renamed from: l */
    public final pj7 f6983l;

    public e06(hj1 hj1Var, cj1 cj1Var, k93 k93Var, af5 af5Var, m83 m83Var, boolean z, lb9 lb9Var, Object obj) {
        this.f6972a = hj1Var;
        this.f6973b = cj1Var;
        this.f6974c = k93Var;
        this.f6975d = m83Var;
        this.f6976e = z;
        this.f6977f = lb9Var;
        this.f6978g = obj;
        ye5 ye5Var = hx7.f13446a;
        ye5Var.getClass();
        this.f6981j = ye5Var;
        xl7 xl7Var = new xl7();
        xl7Var.m12238g(af5Var, k93Var.m6037C());
        this.f6982k = xl7Var;
        this.f6983l = new pj7(lb9Var.f19512k);
    }

    /* JADX INFO: renamed from: a */
    public final void m2719a() throws Exception {
        AtomicReference atomicReference = this.f6979h;
        try {
            switch (((g06) atomicReference.get()).ordinal()) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                case 3:
                case 4:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    m2720b();
                    g06 g06Var = g06.f10322n;
                    g06 g06Var2 = g06.f10323o;
                    while (!atomicReference.compareAndSet(g06Var, g06Var2)) {
                        if (atomicReference.get() != g06Var) {
                            yu6.m12720b("Unexpected state change from: " + g06Var + " to: " + g06Var2 + ".");
                            return;
                        }
                    }
                    return;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    throw new IllegalStateException("The paused composition has already been applied");
                default:
                    throw new sf1();
            }
        } catch (Exception e) {
            atomicReference.set(g06.f10317i);
            throw e;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2720b() {
        Trace.beginSection("PausedComposition:applyChanges");
        try {
            synchronized (this.f6978g) {
                try {
                    this.f6983l.m8439a(this.f6977f, this.f6982k);
                    this.f6982k.m12235c();
                    this.f6982k.m12236d();
                    this.f6982k.m12234b();
                    this.f6972a.f12889y = null;
                } catch (Throwable th) {
                    this.f6982k.m12234b();
                    this.f6972a.f12889y = null;
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m2721c() {
        return ((g06) this.f6979h.get()).compareTo(g06.f10322n) >= 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m2722d() {
        AtomicReference atomicReference;
        g06 g06Var;
        g06 g06Var2;
        do {
            atomicReference = this.f6979h;
            g06Var = g06.f10320l;
            g06Var2 = g06.f10322n;
            if (atomicReference.compareAndSet(g06Var, g06Var2)) {
                return;
            }
        } while (atomicReference.get() == g06Var);
        yu6.m12720b("Unexpected state change from: " + g06Var + " to: " + g06Var2 + ".");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x007d A[Catch: Exception -> 0x0149, TryCatch #1 {Exception -> 0x0149, blocks: (B:3:0x0004, B:6:0x001d, B:7:0x0022, B:8:0x0023, B:9:0x002a, B:10:0x002b, B:11:0x0032, B:12:0x0033, B:13:0x003d, B:14:0x003e, B:16:0x0044, B:18:0x004a, B:19:0x0065, B:21:0x0075, B:22:0x0077, B:24:0x007d, B:26:0x0083, B:27:0x009e, B:29:0x00a6, B:31:0x00ac, B:32:0x00ae, B:34:0x00b4, B:36:0x00ba, B:37:0x00d5, B:40:0x00dd, B:43:0x00ec, B:45:0x00f0, B:48:0x00f9, B:47:0x00f4, B:49:0x00fe, B:50:0x0100, B:52:0x0106, B:54:0x010c, B:55:0x0127, B:57:0x012f, B:61:0x0138, B:62:0x0139, B:63:0x0140, B:64:0x0141, B:65:0x0148, B:41:0x00e2, B:20:0x0067), top: B:71:0x0004, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a6 A[Catch: Exception -> 0x0149, TryCatch #1 {Exception -> 0x0149, blocks: (B:3:0x0004, B:6:0x001d, B:7:0x0022, B:8:0x0023, B:9:0x002a, B:10:0x002b, B:11:0x0032, B:12:0x0033, B:13:0x003d, B:14:0x003e, B:16:0x0044, B:18:0x004a, B:19:0x0065, B:21:0x0075, B:22:0x0077, B:24:0x007d, B:26:0x0083, B:27:0x009e, B:29:0x00a6, B:31:0x00ac, B:32:0x00ae, B:34:0x00b4, B:36:0x00ba, B:37:0x00d5, B:40:0x00dd, B:43:0x00ec, B:45:0x00f0, B:48:0x00f9, B:47:0x00f4, B:49:0x00fe, B:50:0x0100, B:52:0x0106, B:54:0x010c, B:55:0x0127, B:57:0x012f, B:61:0x0138, B:62:0x0139, B:63:0x0140, B:64:0x0141, B:65:0x0148, B:41:0x00e2, B:20:0x0067), top: B:71:0x0004, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x012f A[Catch: Exception -> 0x0149, TRY_LEAVE, TryCatch #1 {Exception -> 0x0149, blocks: (B:3:0x0004, B:6:0x001d, B:7:0x0022, B:8:0x0023, B:9:0x002a, B:10:0x002b, B:11:0x0032, B:12:0x0033, B:13:0x003d, B:14:0x003e, B:16:0x0044, B:18:0x004a, B:19:0x0065, B:21:0x0075, B:22:0x0077, B:24:0x007d, B:26:0x0083, B:27:0x009e, B:29:0x00a6, B:31:0x00ac, B:32:0x00ae, B:34:0x00b4, B:36:0x00ba, B:37:0x00d5, B:40:0x00dd, B:43:0x00ec, B:45:0x00f0, B:48:0x00f9, B:47:0x00f4, B:49:0x00fe, B:50:0x0100, B:52:0x0106, B:54:0x010c, B:55:0x0127, B:57:0x012f, B:61:0x0138, B:62:0x0139, B:63:0x0140, B:64:0x0141, B:65:0x0148, B:41:0x00e2, B:20:0x0067), top: B:71:0x0004, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[LOOP:1: B:22:0x0077->B:79:?, LOOP_END, SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public final boolean m2723e(t98 t98Var) throws Exception {
        long j;
        g06 g06Var = g06.f10321m;
        AtomicReference atomicReference = this.f6979h;
        try {
            int iOrdinal = ((g06) atomicReference.get()).ordinal();
            g06 g06Var2 = g06.f10320l;
            hj1 hj1Var = this.f6972a;
            cj1 cj1Var = this.f6973b;
            switch (iOrdinal) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                    k93 k93Var = this.f6974c;
                    boolean z = this.f6976e;
                    if (z) {
                        k93Var.f17497z = 0;
                        k93Var.f17496y = true;
                    }
                    this.f6981j = cj1Var.mo1749b(hj1Var, t98Var, this.f6975d);
                    if (z) {
                        if (k93Var.f17456F || k93Var.f17497z != 0) {
                            yu6.m12719a("Cannot disable reuse from root if it was caused by other groups");
                        }
                        k93Var.f17497z = -1;
                        k93Var.f17496y = false;
                    }
                    g06 g06Var3 = g06.f10319k;
                    while (!atomicReference.compareAndSet(g06Var3, g06Var2)) {
                        if (atomicReference.get() != g06Var3) {
                            yu6.m12720b("Unexpected state change from: " + g06Var3 + " to: " + g06Var2 + ".");
                            if (this.f6981j.m12616g()) {
                                m2722d();
                            }
                            return m2721c();
                        }
                    }
                    if (this.f6981j.m12616g()) {
                        m2722d();
                    }
                    return m2721c();
                case 3:
                    try {
                        while (!atomicReference.compareAndSet(g06Var2, g06Var)) {
                            if (atomicReference.get() != g06Var2) {
                                yu6.m12720b("Unexpected state change from: " + g06Var2 + " to: " + g06Var + ".");
                                j = this.f6980i;
                                this.f6980i = fy4.m3732R();
                                this.f6981j = cj1Var.mo1761n(hj1Var, t98Var, this.f6981j);
                                this.f6980i = j;
                                while (!atomicReference.compareAndSet(g06Var, g06Var2)) {
                                    if (atomicReference.get() != g06Var) {
                                        yu6.m12720b("Unexpected state change from: " + g06Var + " to: " + g06Var2 + ".");
                                        if (this.f6981j.m12616g()) {
                                            m2722d();
                                        }
                                        return m2721c();
                                    }
                                }
                                if (this.f6981j.m12616g()) {
                                    m2722d();
                                }
                                return m2721c();
                            }
                        }
                        this.f6980i = fy4.m3732R();
                        this.f6981j = cj1Var.mo1761n(hj1Var, t98Var, this.f6981j);
                        this.f6980i = j;
                        while (!atomicReference.compareAndSet(g06Var, g06Var2)) {
                            if (atomicReference.get() != g06Var) {
                                yu6.m12720b("Unexpected state change from: " + g06Var + " to: " + g06Var2 + ".");
                                if (this.f6981j.m12616g()) {
                                    m2722d();
                                }
                                return m2721c();
                            }
                        }
                        if (this.f6981j.m12616g()) {
                            m2722d();
                        }
                        return m2721c();
                    } catch (Throwable th) {
                        this.f6980i = j;
                        while (!atomicReference.compareAndSet(g06Var, g06Var2)) {
                            if (atomicReference.get() != g06Var) {
                                yu6.m12720b("Unexpected state change from: " + g06Var + " to: " + g06Var2 + ".");
                                throw th;
                            }
                        }
                        throw th;
                    }
                    j = this.f6980i;
                case 4:
                    xi1.m12178b("Recursive call to resume()");
                    throw new sf1();
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    throw new IllegalStateException("The paused composition has been applied");
                default:
                    throw new sf1();
            }
        } catch (Exception e) {
            atomicReference.set(g06.f10317i);
            throw e;
        }
    }
}
