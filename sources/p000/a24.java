package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a24 extends lq7 {

    /* JADX INFO: renamed from: j */
    public byte f63j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0557p f64k;

    /* JADX WARN: Illegal instructions before constructor call */
    public a24(C0557p c0557p) {
        nf1 nf1Var = fy5.f10216a;
        this.f64k = c0557p;
        super(nf1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f63j;
        if (b == 0) {
            this.f63j = (byte) 1;
            yy4.m12769w(obj);
            C0557p c0557p = this.f64k;
            o99.m7877w(1, c0557p);
            return c0557p.mo37c(this);
        }
        if (b != 1) {
            fr2.m3619r("This coroutine had already completed");
            return null;
        }
        this.f63j = (byte) 2;
        yy4.m12769w(obj);
        return obj;
    }
}
