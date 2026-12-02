package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gz4 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f11970m;

    /* JADX INFO: renamed from: n */
    public boolean f11971n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ l57 f11972o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gz4(l57 l57Var, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f11970m = b;
        this.f11972o = l57Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f11970m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((gz4) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f11970m;
        l57 l57Var = this.f11972o;
        switch (b) {
            case 0:
                return new gz4(l57Var, nn1Var, (byte) 0);
            default:
                return new gz4(l57Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f11970m;
        l57 l57Var = this.f11972o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f11971n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f11971n = true;
                    Object objM6541a = l57.m6541a(l57Var, false, this, 3);
                    return objM6541a == ap1Var ? ap1Var : objM6541a;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.f11971n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f11971n = true;
                    Object objM6541a2 = l57.m6541a(l57Var, false, this, 3);
                    return objM6541a2 == ap1Var ? ap1Var : objM6541a2;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
