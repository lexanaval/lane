package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dz5 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ez5 f6947m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ String f6948n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ y73 f6949o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dz5(ez5 ez5Var, String str, y73 y73Var, nn1 nn1Var) {
        super(1, nn1Var);
        this.f6947m = ez5Var;
        this.f6948n = str;
        this.f6949o = y73Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((dz5) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new dz5(this.f6947m, this.f6948n, this.f6949o, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        yy4.m12769w(obj);
        qu7 qu7VarMo2194W = this.f6947m.f8624b.mo2194W(this.f6948n);
        try {
            Object objMo37c = this.f6949o.mo37c(qu7VarMo2194W);
            kf2.m6232l(qu7VarMo2194W, null);
            return objMo37c;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                kf2.m6232l(qu7VarMo2194W, th);
                throw th2;
            }
        }
    }
}
