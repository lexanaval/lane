package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cg8 implements li9 {

    /* JADX INFO: renamed from: i */
    public final li9 f4259i;

    /* JADX INFO: renamed from: j */
    public final long f4260j;

    public cg8(li9 li9Var, long j) {
        this.f4259i = li9Var;
        this.f4260j = j;
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: a */
    public final boolean mo1727a() {
        return this.f4259i.mo1727a();
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: d */
    public final long mo1728d(AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        return this.f4259i.mo1728d(abstractC0476mt, abstractC0476mt2, abstractC0476mt3) + this.f4260j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cg8)) {
            return false;
        }
        cg8 cg8Var = (cg8) obj;
        return cg8Var.f4260j == this.f4260j && z14.m12812k(cg8Var.f4259i, this.f4259i);
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: h */
    public final AbstractC0476mt mo1729h(long j, AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        long j2 = this.f4260j;
        return j < j2 ? abstractC0476mt3 : this.f4259i.mo1729h(j - j2, abstractC0476mt, abstractC0476mt2, abstractC0476mt3);
    }

    public final int hashCode() {
        return Long.hashCode(this.f4260j) + (this.f4259i.hashCode() * 31);
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: u */
    public final AbstractC0476mt mo1730u(long j, AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        long j2 = this.f4260j;
        return j < j2 ? abstractC0476mt : this.f4259i.mo1730u(j - j2, abstractC0476mt, abstractC0476mt2, abstractC0476mt3);
    }
}
