package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ng8 extends AbstractC0003a2 {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f23808a = new AtomicReference(null);

    @Override // p000.AbstractC0003a2
    /* JADX INFO: renamed from: a */
    public final boolean mo41a(AbstractC0930z1 abstractC0930z1) {
        AtomicReference atomicReference = this.f23808a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(a25.f73i);
        return true;
    }

    @Override // p000.AbstractC0003a2
    /* JADX INFO: renamed from: b */
    public final nn1[] mo42b(AbstractC0930z1 abstractC0930z1) {
        this.f23808a.set(null);
        return dz0.f6915a;
    }
}
