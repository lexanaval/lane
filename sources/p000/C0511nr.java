package p000;

/* JADX INFO: renamed from: nr */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0511nr extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f24250m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f24251n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f24252o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0511nr(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f24250m = b;
        this.f24251n = obj;
        this.f24252o = obj2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f24250m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                ((C0511nr) mo38t(nn1Var)).mo7w(dc9Var);
                break;
            default:
                ((C0511nr) mo38t(nn1Var)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f24250m;
        Object obj = this.f24252o;
        Object obj2 = this.f24251n;
        switch (b) {
            case 0:
                return new C0511nr((C0585pr) obj2, obj, nn1Var, (byte) 0);
            default:
                return new C0511nr((ef5) obj2, (n59) obj, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f24250m;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f24252o;
        Object obj3 = this.f24251n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                C0585pr c0585pr = (C0585pr) obj3;
                c0585pr.m8477d();
                Object objM8476c = c0585pr.m8476c(obj2);
                c0585pr.f27702c.f11763j.setValue(objM8476c);
                c0585pr.f27704e.setValue(objM8476c);
                break;
            default:
                yy4.m12769w(obj);
                ((ef5) obj3).setValue((n59) obj2);
                break;
        }
        return dc9Var;
    }
}
