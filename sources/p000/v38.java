package p000;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v38 extends y18 {

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ AtomicReferenceArray f36507o;

    public v38(long j, v38 v38Var, int i) {
        super(j, v38Var, i);
        this.f36507o = new AtomicReferenceArray(u38.f35063f);
    }

    @Override // p000.y18
    /* JADX INFO: renamed from: g */
    public final int mo4435g() {
        return u38.f35063f;
    }

    @Override // p000.y18
    /* JADX INFO: renamed from: h */
    public final void mo4436h(int i, qo1 qo1Var) {
        this.f36507o.set(i, u38.f35062e);
        m12395i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f41187l + ", hashCode=" + hashCode() + ']';
    }
}
