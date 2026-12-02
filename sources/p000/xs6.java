package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xs6 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int f40839m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xs6(int i, nn1 nn1Var) {
        super(1, nn1Var);
        this.f40839m = i;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((xs6) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new xs6(this.f40839m, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        yy4.m12769w(obj);
        oa1 oa1Var = ys6.f42306b;
        ox5[] ox5VarArr = r41.f29964b[this.f40839m];
        ArrayList arrayList = new ArrayList(ox5VarArr.length);
        for (ox5 ox5Var : ox5VarArr) {
            arrayList.add(new ws6((qs6) ox5Var.f26456i, (String) ox5Var.f26457j));
        }
        return new ys6((ws6[]) arrayList.toArray(new ws6[0]));
    }
}
