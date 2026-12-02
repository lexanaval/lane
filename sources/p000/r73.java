package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r73 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public byte f30081m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ String f30082n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ boolean f30083o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ig9 f30084p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r73(ig9 ig9Var, nn1 nn1Var) {
        super(3, nn1Var);
        this.f30084p = ig9Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        r73 r73Var = new r73(this.f30084p, (nn1) obj3);
        r73Var.f30082n = (String) obj;
        r73Var.f30083o = zBooleanValue;
        return r73Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        String str = this.f30082n;
        boolean z = this.f30083o;
        byte b = this.f30081m;
        if (b != 0) {
            if (b == 1) {
                yy4.m12769w(obj);
                return (qq7) obj;
            }
            if (b == 2) {
                yy4.m12769w(obj);
                return (qq7) obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        ap1 ap1Var = ap1.f1423i;
        ig9 ig9Var = this.f30084p;
        if (z) {
            this.f30082n = null;
            this.f30083o = z;
            this.f30081m = (byte) 1;
            Object objM5071w = ig9.m5071w(ig9Var, dg7.f6137j, str, true, this);
            if (objM5071w != ap1Var) {
                obj = objM5071w;
                return (qq7) obj;
            }
        } else {
            this.f30082n = null;
            this.f30083o = z;
            this.f30081m = (byte) 2;
            Object objM5071w2 = ig9.m5071w(ig9Var, dg7.f6137j, str, false, this);
            if (objM5071w2 != ap1Var) {
                obj = objM5071w2;
                return (qq7) obj;
            }
        }
        return ap1Var;
    }
}
