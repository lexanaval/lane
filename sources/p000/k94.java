package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k94 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f17498m;

    /* JADX INFO: renamed from: n */
    public boolean f17499n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ b84 f17500o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k94(b84 b84Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f17498m = b;
        this.f17500o = b84Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f17498m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((k94) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f17498m;
        b84 b84Var = this.f17500o;
        switch (b) {
            case 0:
                return new k94(b84Var, nn1Var, (byte) 0);
            default:
                return new k94(b84Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f17498m;
        dc9 dc9Var = dc9.f5870a;
        b84 b84Var = this.f17500o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f17499n;
                if (!z) {
                    yy4.m12769w(obj);
                    ja6 ja6Var = (ja6) ((qx7) ((s58) b84Var.f2259a.f5825k).f31638m).m9028e(fk7.m3566a(ja6.class), null, null);
                    this.f17499n = true;
                    return ja6Var.m5554a(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.f17499n;
                if (!z2) {
                    yy4.m12769w(obj);
                    C0039az c0039az = (C0039az) ((qx7) ((s58) b84Var.f2259a.f5825k).f31638m).m9028e(fk7.m3566a(C0039az.class), null, null);
                    this.f17499n = true;
                    return c0039az.m705a(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
