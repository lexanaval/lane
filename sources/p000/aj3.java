package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class aj3 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public boolean f881m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ej3 f882n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean f883o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj3(ej3 ej3Var, boolean z, nn1 nn1Var) {
        super(1, nn1Var);
        this.f882n = ej3Var;
        this.f883o = z;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((aj3) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new aj3(this.f882n, this.f883o, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f881m;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        C0308i8 c0308i8 = this.f882n.f7811b;
        this.f881m = true;
        c0308i8.getClass();
        Object objM3512g = ((fh3) c0308i8.f41330j).m3512g(this.f883o, false, this);
        ap1 ap1Var = ap1.f1423i;
        return objM3512g == ap1Var ? ap1Var : objM3512g;
    }
}
