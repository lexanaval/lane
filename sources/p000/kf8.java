package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kf8 extends l04 {

    /* JADX INFO: renamed from: i */
    public int f17785i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ jf8 f17786j;

    public kf8(jf8 jf8Var) {
        this.f17786j = jf8Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17785i < this.f17786j.m5694e();
    }

    @Override // p000.l04
    public final int nextInt() {
        int i = this.f17785i;
        this.f17785i = i + 1;
        return this.f17786j.m5692c(i);
    }
}
