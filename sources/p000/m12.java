package p000;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m12 implements dp5 {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ long f20664m = t00.f33165a.objectFieldOffset(m12.class.getDeclaredField("top"));

    /* JADX INFO: renamed from: i */
    public final int f20665i;

    /* JADX INFO: renamed from: j */
    public final int f20666j;

    /* JADX INFO: renamed from: k */
    public final AtomicReferenceArray f20667k;

    /* JADX INFO: renamed from: l */
    public final int[] f20668l;
    private volatile /* synthetic */ long top;

    public m12(int i) {
        if (i <= 0) {
            fr2.m3611j(ov6.m8185m(i, "capacity should be positive but it is "));
            throw null;
        }
        if (i > 536870911) {
            fr2.m3611j(ov6.m8185m(i, "capacity should be less or equal to 536870911 but it is "));
            throw null;
        }
        this.top = 0L;
        int iHighestOneBit = Integer.highestOneBit((i << 2) - 1) << 1;
        this.f20665i = iHighestOneBit;
        this.f20666j = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
        int i2 = iHighestOneBit + 1;
        this.f20667k = new AtomicReferenceArray(i2);
        this.f20668l = new int[i2];
    }

    @Override // p000.dp5
    /* JADX INFO: renamed from: Q */
    public final void mo2439Q(Object obj) {
        m12 m12Var;
        obj.getClass();
        int iIdentityHashCode = ((System.identityHashCode(obj) * (-1640531527)) >>> this.f20666j) + 1;
        int i = 0;
        while (i < 8) {
            AtomicReferenceArray atomicReferenceArray = this.f20667k;
            while (true) {
                if (!atomicReferenceArray.compareAndSet(iIdentityHashCode, null, obj)) {
                    m12Var = this;
                    if (atomicReferenceArray.get(iIdentityHashCode) != null) {
                        break;
                    } else {
                        this = m12Var;
                    }
                } else {
                    if (iIdentityHashCode <= 0) {
                        fr2.m3618q("index should be positive");
                        return;
                    }
                    while (true) {
                        long j = this.top;
                        long j2 = ((((j >> 32) & 4294967295L) + 1) << 32) | ((long) iIdentityHashCode);
                        this.f20668l[iIdentityHashCode] = (int) (4294967295L & j);
                        m12 m12Var2 = this;
                        if (t00.f33165a.compareAndSwapLong(m12Var2, f20664m, j, j2)) {
                            return;
                        } else {
                            this = m12Var2;
                        }
                    }
                }
            }
            iIdentityHashCode--;
            if (iIdentityHashCode == 0) {
                iIdentityHashCode = m12Var.f20665i;
            }
            i++;
            this = m12Var;
        }
    }

    @Override // p000.dp5
    /* JADX INFO: renamed from: a */
    public final void mo2440a() {
        while (m7035i() != null) {
        }
    }

    /* JADX INFO: renamed from: g */
    public Object mo7034g() {
        return new byte[4096];
    }

    /* JADX INFO: renamed from: i */
    public final Object m7035i() {
        int i;
        m12 m12Var;
        while (true) {
            long j = this.top;
            if (j != 0) {
                long j2 = ((j >> 32) & 4294967295L) + 1;
                i = (int) (4294967295L & j);
                if (i != 0) {
                    m12Var = this;
                    if (t00.f33165a.compareAndSwapLong(m12Var, f20664m, j, (j2 << 32) | ((long) this.f20668l[i]))) {
                        break;
                    }
                    this = m12Var;
                }
            }
            i = 0;
            m12Var = this;
            break;
        }
        if (i == 0) {
            return null;
        }
        return m12Var.f20667k.getAndSet(i, null);
    }

    @Override // p000.dp5
    /* JADX INFO: renamed from: n */
    public final Object mo2441n() {
        Object objM7035i = m7035i();
        return objM7035i != null ? mo7033f(objM7035i) : mo7034g();
    }

    /* JADX INFO: renamed from: f */
    public Object mo7033f(Object obj) {
        return obj;
    }
}
