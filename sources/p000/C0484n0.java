package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: n0 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0484n0 extends x11 {

    /* JADX INFO: renamed from: v */
    public final AtomicReferenceFieldUpdater f23063v;

    /* JADX INFO: renamed from: w */
    public final AtomicReferenceFieldUpdater f23064w;

    /* JADX INFO: renamed from: x */
    public final AtomicReferenceFieldUpdater f23065x;

    /* JADX INFO: renamed from: y */
    public final AtomicReferenceFieldUpdater f23066y;

    /* JADX INFO: renamed from: z */
    public final AtomicReferenceFieldUpdater f23067z;

    public C0484n0(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f23063v = atomicReferenceFieldUpdater;
        this.f23064w = atomicReferenceFieldUpdater2;
        this.f23065x = atomicReferenceFieldUpdater3;
        this.f23066y = atomicReferenceFieldUpdater4;
        this.f23067z = atomicReferenceFieldUpdater5;
    }

    @Override // p000.x11
    /* JADX INFO: renamed from: G */
    public final void mo7381G(C0744u0 c0744u0, C0744u0 c0744u1) {
        this.f23064w.lazySet(c0744u0, c0744u1);
    }

    @Override // p000.x11
    /* JADX INFO: renamed from: H */
    public final void mo7382H(C0744u0 c0744u0, Thread thread) {
        this.f23063v.lazySet(c0744u0, thread);
    }

    @Override // p000.x11
    /* JADX INFO: renamed from: k */
    public final boolean mo7383k(AbstractC0781v0 abstractC0781v0, C0447m0 c0447m0, C0447m0 c0447m1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f23066y;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC0781v0, c0447m0, c0447m1)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC0781v0) == c0447m0);
        return false;
    }

    @Override // p000.x11
    /* JADX INFO: renamed from: l */
    public final boolean mo7384l(AbstractC0781v0 abstractC0781v0, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f23067z;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC0781v0, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC0781v0) == obj);
        return false;
    }

    @Override // p000.x11
    /* JADX INFO: renamed from: m */
    public final boolean mo7385m(AbstractC0781v0 abstractC0781v0, C0744u0 c0744u0, C0744u0 c0744u1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f23065x;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC0781v0, c0744u0, c0744u1)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC0781v0) == c0744u0);
        return false;
    }

    @Override // p000.x11
    /* JADX INFO: renamed from: w */
    public final C0447m0 mo7386w(AbstractC0781v0 abstractC0781v0) {
        return (C0447m0) this.f23066y.getAndSet(abstractC0781v0, C0447m0.f20620d);
    }

    @Override // p000.x11
    /* JADX INFO: renamed from: x */
    public final C0744u0 mo7387x(AbstractC0781v0 abstractC0781v0) {
        return (C0744u0) this.f23065x.getAndSet(abstractC0781v0, C0744u0.f34920c);
    }
}
