package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: p1 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0559p1 extends iz1 {

    /* JADX INFO: renamed from: n */
    public final AtomicReferenceFieldUpdater f26579n;

    /* JADX INFO: renamed from: o */
    public final AtomicReferenceFieldUpdater f26580o;

    /* JADX INFO: renamed from: p */
    public final AtomicReferenceFieldUpdater f26581p;

    /* JADX INFO: renamed from: q */
    public final AtomicReferenceFieldUpdater f26582q;

    /* JADX INFO: renamed from: r */
    public final AtomicReferenceFieldUpdater f26583r;

    public C0559p1(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f26579n = atomicReferenceFieldUpdater;
        this.f26580o = atomicReferenceFieldUpdater2;
        this.f26581p = atomicReferenceFieldUpdater3;
        this.f26582q = atomicReferenceFieldUpdater4;
        this.f26583r = atomicReferenceFieldUpdater5;
    }

    @Override // p000.iz1
    /* JADX INFO: renamed from: H */
    public final void mo5377H(C0671s1 c0671s1, C0671s1 c0671s2) {
        this.f26580o.lazySet(c0671s1, c0671s2);
    }

    @Override // p000.iz1
    /* JADX INFO: renamed from: I */
    public final void mo5378I(C0671s1 c0671s1, Thread thread) {
        this.f26579n.lazySet(c0671s1, thread);
    }

    @Override // p000.iz1
    /* JADX INFO: renamed from: n */
    public final boolean mo5379n(AbstractC0708t1 abstractC0708t1, C0522o1 c0522o1, C0522o1 c0522o2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f26582q;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC0708t1, c0522o1, c0522o2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC0708t1) == c0522o1);
        return false;
    }

    @Override // p000.iz1
    /* JADX INFO: renamed from: o */
    public final boolean mo5380o(AbstractC0708t1 abstractC0708t1, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f26583r;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC0708t1, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC0708t1) == obj);
        return false;
    }

    @Override // p000.iz1
    /* JADX INFO: renamed from: p */
    public final boolean mo5381p(AbstractC0708t1 abstractC0708t1, C0671s1 c0671s1, C0671s1 c0671s2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f26581p;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC0708t1, c0671s1, c0671s2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC0708t1) == c0671s1);
        return false;
    }
}
