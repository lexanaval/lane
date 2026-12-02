package p000;

import com.skiy.lane.internal.C0103N;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pg5 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ gg5 f27250m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ zg5 f27251n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f27252o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg5(gg5 gg5Var, zg5 zg5Var, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f27250m = gg5Var;
        this.f27251n = zg5Var;
        this.f27252o = j;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((pg5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new pg5(this.f27250m, this.f27251n, this.f27252o, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Integer numM10762Z;
        Integer numM10762Z2;
        yy4.m12769w(obj);
        if (!((Boolean) this.f27250m.mo240b()).booleanValue()) {
            return null;
        }
        String[] strArrB06 = C0103N.f4874a.b06(this.f27252o);
        int iIntValue = 0;
        String str = (String) r00.m9065Q(0, strArrB06);
        int iIntValue2 = (str == null || (numM10762Z2 = ul8.m10762Z(str)) == null) ? -1 : numM10762Z2.intValue();
        String str2 = (String) r00.m9065Q(1, strArrB06);
        if (str2 != null && (numM10762Z = ul8.m10762Z(str2)) != null) {
            iIntValue = numM10762Z.intValue();
        }
        String str3 = (String) r00.m9065Q(2, strArrB06);
        if (str3 == null) {
            str3 = "";
        }
        String str4 = (String) r00.m9065Q(3, strArrB06);
        return new dh5(iIntValue2, iIntValue, str3, str4 != null ? str4 : "");
    }
}
