package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a28 {

    /* JADX INFO: renamed from: a */
    public static final x18 f83a = new x18(new byte[0], 0, 0, false, false);

    /* JADX INFO: renamed from: b */
    public static final int f84b;

    /* JADX INFO: renamed from: c */
    public static final AtomicReference[] f85c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() << 1) - 1);
        f84b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        f85c = atomicReferenceArr;
    }

    /* JADX INFO: renamed from: a */
    public static final void m73a(x18 x18Var) {
        x18Var.getClass();
        if (x18Var.f39593f != null || x18Var.f39594g != null) {
            fr2.m3618q("Failed requirement.");
            return;
        }
        if (x18Var.f39591d) {
            return;
        }
        AtomicReference atomicReference = f85c[(int) (Thread.currentThread().getId() & (((long) f84b) - 1))];
        x18 x18Var2 = f83a;
        x18 x18Var3 = (x18) atomicReference.getAndSet(x18Var2);
        if (x18Var3 == x18Var2) {
            return;
        }
        int i = x18Var3 != null ? x18Var3.f39590c : 0;
        if (i >= 65536) {
            atomicReference.set(x18Var3);
            return;
        }
        x18Var.f39593f = x18Var3;
        x18Var.f39589b = 0;
        x18Var.f39590c = i + 8192;
        atomicReference.set(x18Var);
    }

    /* JADX INFO: renamed from: b */
    public static final x18 m74b() {
        AtomicReference atomicReference = f85c[(int) (Thread.currentThread().getId() & (((long) f84b) - 1))];
        x18 x18Var = f83a;
        x18 x18Var2 = (x18) atomicReference.getAndSet(x18Var);
        if (x18Var2 == x18Var) {
            return new x18();
        }
        if (x18Var2 == null) {
            atomicReference.set(null);
            return new x18();
        }
        atomicReference.set(x18Var2.f39593f);
        x18Var2.f39593f = null;
        x18Var2.f39590c = 0;
        return x18Var2;
    }
}
