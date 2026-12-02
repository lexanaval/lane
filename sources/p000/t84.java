package p000;

import com.skiy.lane.internal.C0103N;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t84 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f33528m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ long f33529n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f33530o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t84(Object obj, long j, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f33528m = b;
        this.f33530o = obj;
        this.f33529n = j;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f33528m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((t84) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((t84) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                ((t84) mo6u((nn1) obj2, (xy7) obj)).mo7w(dc9Var);
                return dc9Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f33528m) {
            case 0:
                return new t84((dg5) this.f33530o, this.f33529n, nn1Var, (byte) 0);
            case 1:
                return new t84((zg5) this.f33530o, this.f33529n, nn1Var, (byte) 1);
            default:
                t84 t84Var = new t84(this.f33529n, nn1Var);
                t84Var.f33530o = obj;
                return t84Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f33528m;
        long j = this.f33529n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                C0432lm c0432lm = (C0432lm) ((dg5) this.f33530o);
                long j2 = this.f33529n;
                return j2 < 0 ? "[]" : C0103N.f4874a.b04(c0432lm.f20036k.get(), 1, j2, 0L, "");
            case 1:
                yy4.m12769w(obj);
                dg5 dg5Var = ((zg5) this.f33530o).f43350a;
                long[] jArrB07 = C0103N.f4874a.b07(j);
                return (jArrB07.length == 3 && jArrB07[0] == 0) ? new fg5(jArrB07[1], jArrB07[2]) : new fg5(0L, 0L);
            default:
                yy4.m12769w(obj);
                zy7 zy7Var = ((xy7) this.f33530o).f41067a;
                zy7Var.m13169d(zy7Var.f44116k, j, 1);
                return dc9.f5870a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t84(long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f33528m = (byte) 2;
        this.f33529n = j;
    }
}
