package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kt8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public byte f18585m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ j74 f18586n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ot8 f18587o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f18588p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt8(j74 j74Var, ot8 ot8Var, boolean z, nn1 nn1Var) {
        super(2, nn1Var);
        this.f18586n = j74Var;
        this.f18587o = ot8Var;
        this.f18588p = z;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((kt8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new kt8(this.f18586n, this.f18587o, this.f18588p, nn1Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x004c A[RETURN] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f18585m;
        dc9 dc9Var = dc9.f5870a;
        if (b == 0) {
            yy4.m12769w(obj);
            int iOrdinal = this.f18586n.ordinal();
            ot8 ot8Var = this.f18587o;
            ap1 ap1Var = ap1.f1423i;
            switch (iOrdinal) {
                case 17:
                    pv8 pv8Var = ot8Var.f26219A;
                    this.f18585m = (byte) 1;
                    pv8Var.m8540c(false, this);
                    if (dc9Var == ap1Var) {
                        return ap1Var;
                    }
                    break;
                case 18:
                    pv8 pv8Var2 = ot8Var.f26219A;
                    this.f18585m = (byte) 3;
                    if (pv8Var2.m8554s(this.f18588p, this) == ap1Var) {
                        return ap1Var;
                    }
                    break;
                case 19:
                    pv8 pv8Var3 = ot8Var.f26219A;
                    this.f18585m = (byte) 2;
                    pv8Var3.m8541d(this);
                    if (dc9Var == ap1Var) {
                        return ap1Var;
                    }
                    break;
            }
        } else {
            if (b != 1 && b != 2 && b != 3) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        return dc9Var;
    }
}
