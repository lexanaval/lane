package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ta8 extends zz3 {

    /* JADX INFO: renamed from: b */
    public volatile Object f33623b;

    public ta8(ax0 ax0Var) {
        super(ax0Var);
    }

    @Override // p000.zz3
    /* JADX INFO: renamed from: a */
    public final Object mo10131a(dc1 dc1Var) {
        if (this.f33623b == null) {
            return super.mo10131a(dc1Var);
        }
        Object obj = this.f33623b;
        if (obj != null) {
            return obj;
        }
        fr2.m3619r("Single instance created couldn't return value");
        return null;
    }

    @Override // p000.zz3
    /* JADX INFO: renamed from: b */
    public final Object mo10132b(dc1 dc1Var) {
        if (this.f33623b == null) {
            synchronized (this) {
                if (!(this.f33623b != null)) {
                    this.f33623b = mo10131a(dc1Var);
                }
            }
        }
        Object obj = this.f33623b;
        if (obj != null) {
            return obj;
        }
        fr2.m3619r("Single instance created couldn't return value");
        return null;
    }
}
