package p000;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h81 extends y18 {

    /* JADX INFO: renamed from: o */
    public final f11 f12347o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ AtomicReferenceArray f12348p;

    public h81(long j, h81 h81Var, f11 f11Var, int i) {
        super(j, h81Var, i);
        this.f12347o = f11Var;
        this.f12348p = new AtomicReferenceArray(h11.f12018b << 1);
    }

    @Override // p000.y18
    /* JADX INFO: renamed from: g */
    public final int mo4435g() {
        return h11.f12018b;
    }

    @Override // p000.y18
    /* JADX INFO: renamed from: h */
    public final void mo4436h(int i, qo1 qo1Var) {
        f11 f11Var;
        int i2 = h11.f12018b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.f12348p.get(i << 1);
        while (true) {
            Object objM4438l = m4438l(i);
            boolean z2 = objM4438l instanceof yk9;
            f11Var = this.f12347o;
            if (z2 || (objM4438l instanceof zk9)) {
                if (m4437k(i, objM4438l, z ? h11.f12026j : h11.f12027k)) {
                    m4440n(i, null);
                    m4439m(i, !z);
                    if (z) {
                        f11Var.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (objM4438l == h11.f12026j || objM4438l == h11.f12027k) {
                    break;
                }
                if (objM4438l != h11.f12023g && objM4438l != h11.f12022f) {
                    if (objM4438l == h11.f12025i || objM4438l == h11.f12020d || objM4438l == h11.f12028l) {
                        return;
                    }
                    fr2.m3619r(ov6.m8186n(objM4438l, "unexpected state: "));
                    return;
                }
            }
        }
        m4440n(i, null);
        if (z) {
            f11Var.getClass();
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m4437k(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i << 1) + 1;
        do {
            atomicReferenceArray = this.f12348p;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final Object m4438l(int i) {
        return this.f12348p.get((i << 1) + 1);
    }

    /* JADX INFO: renamed from: m */
    public final void m4439m(int i, boolean z) {
        if (z) {
            f11 f11Var = this.f12347o;
            f11Var.getClass();
            f11Var.m3249P((this.f41187l * ((long) h11.f12018b)) + ((long) i));
        }
        m12395i();
    }

    /* JADX INFO: renamed from: n */
    public final void m4440n(int i, Object obj) {
        this.f12348p.set(i << 1, obj);
    }

    /* JADX INFO: renamed from: o */
    public final void m4441o(int i, jl9 jl9Var) {
        this.f12348p.set((i << 1) + 1, jl9Var);
    }
}
