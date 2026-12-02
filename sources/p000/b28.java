package p000;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b28 {

    /* JADX INFO: renamed from: a */
    public static final w18 f1985a = new w18(new byte[0], 0, 0, null);

    /* JADX INFO: renamed from: b */
    public static final int f1986b;

    /* JADX INFO: renamed from: c */
    public static final int f1987c;

    /* JADX INFO: renamed from: d */
    public static final int f1988d;

    /* JADX INFO: renamed from: e */
    public static final int f1989e;

    /* JADX INFO: renamed from: f */
    public static final AtomicReferenceArray f1990f;

    /* JADX INFO: renamed from: g */
    public static final AtomicReferenceArray f1991g;

    static {
        int iIntValue;
        int i = 0;
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() << 1) - 1);
        f1986b = iHighestOneBit;
        int i2 = iHighestOneBit / 2;
        int i3 = i2 >= 1 ? i2 : 1;
        f1987c = i3;
        String property = System.getProperty("kotlinx.io.pool.size.bytes", z14.m12812k(System.getProperty("java.vm.name"), "Dalvik") ? "0" : "4194304");
        property.getClass();
        Integer numM10762Z = ul8.m10762Z(property);
        if (numM10762Z != null && (iIntValue = numM10762Z.intValue()) >= 0) {
            i = iIntValue;
        }
        f1988d = i;
        int i4 = i / i3;
        if (i4 < 8192) {
            i4 = 8192;
        }
        f1989e = i4;
        f1990f = new AtomicReferenceArray(iHighestOneBit);
        f1991g = new AtomicReferenceArray(i3);
    }

    /* JADX INFO: renamed from: a */
    public static final void m837a(w18 w18Var) {
        w18 w18Var2 = f1985a;
        w18Var.getClass();
        if (w18Var.f37969f != null || w18Var.f37970g != null) {
            fr2.m3618q("Failed requirement.");
            return;
        }
        dk7 dk7Var = w18Var.f37967d;
        if (dk7Var != null && dk7Var.f6302a != 0) {
            int iDecrementAndGet = dk7.f6301b.decrementAndGet(dk7Var);
            if (iDecrementAndGet >= 0) {
                return;
            }
            if (iDecrementAndGet != -1) {
                px7.m8568d(iDecrementAndGet + 1, "Shared copies count is negative: ");
                return;
            }
            dk7Var.f6302a = 0;
        }
        AtomicReferenceArray atomicReferenceArray = f1990f;
        int id = (int) (Thread.currentThread().getId() & (((long) f1986b) - 1));
        w18Var.f37965b = 0;
        w18Var.f37968e = true;
        while (true) {
            w18 w18Var3 = (w18) atomicReferenceArray.get(id);
            if (w18Var3 != w18Var2) {
                int i = w18Var3 != null ? w18Var3.f37966c : 0;
                if (i < 65536) {
                    w18Var.f37969f = w18Var3;
                    w18Var.f37966c = i + 8192;
                    while (!atomicReferenceArray.compareAndSet(id, w18Var3, w18Var)) {
                        if (atomicReferenceArray.get(id) != w18Var3) {
                        }
                    }
                    return;
                }
                if (f1988d <= 0) {
                    return;
                }
                w18Var.f37965b = 0;
                w18Var.f37968e = true;
                int id2 = (int) (Thread.currentThread().getId() & (((long) f1987c) - 1));
                AtomicReferenceArray atomicReferenceArray2 = f1991g;
                int i2 = 0;
                while (true) {
                    w18 w18Var4 = (w18) atomicReferenceArray2.get(id2);
                    if (w18Var4 != w18Var2) {
                        int i3 = (w18Var4 != null ? w18Var4.f37966c : 0) + 8192;
                        if (i3 <= f1989e) {
                            w18Var.f37969f = w18Var4;
                            w18Var.f37966c = i3;
                            while (!atomicReferenceArray2.compareAndSet(id2, w18Var4, w18Var)) {
                                if (atomicReferenceArray2.get(id2) != w18Var4) {
                                }
                            }
                            return;
                        }
                        int i4 = f1987c;
                        if (i2 >= i4) {
                            return;
                        }
                        i2++;
                        id2 = (id2 + 1) & (i4 - 1);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final w18 m838b() {
        AtomicReferenceArray atomicReferenceArray;
        w18 w18Var;
        w18 w18Var2;
        int id = (int) (Thread.currentThread().getId() & (((long) f1986b) - 1));
        do {
            atomicReferenceArray = f1990f;
            w18Var = f1985a;
            w18Var2 = (w18) atomicReferenceArray.getAndSet(id, w18Var);
        } while (z14.m12812k(w18Var2, w18Var));
        if (w18Var2 != null) {
            atomicReferenceArray.set(id, w18Var2.f37969f);
            w18Var2.f37969f = null;
            w18Var2.f37966c = 0;
            return w18Var2;
        }
        atomicReferenceArray.set(id, null);
        if (f1988d <= 0) {
            return new w18();
        }
        int i = f1987c;
        int id2 = (int) (Thread.currentThread().getId() & (((long) i) - 1));
        int i2 = 0;
        while (true) {
            AtomicReferenceArray atomicReferenceArray2 = f1991g;
            w18 w18Var3 = (w18) atomicReferenceArray2.getAndSet(id2, w18Var);
            if (!z14.m12812k(w18Var3, w18Var)) {
                if (w18Var3 != null) {
                    atomicReferenceArray2.set(id2, w18Var3.f37969f);
                    w18Var3.f37969f = null;
                    w18Var3.f37966c = 0;
                    return w18Var3;
                }
                atomicReferenceArray2.set(id2, null);
                if (i2 >= i) {
                    return new w18();
                }
                id2 = (id2 + 1) & (i - 1);
                i2++;
            }
        }
    }
}
