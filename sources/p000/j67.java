package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j67 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f15783m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ int f15784n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ List f15785o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j67(List list, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f15783m = b;
        this.f15785o = list;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f15783m;
        dc9 dc9Var = dc9.f5870a;
        int iIntValue = ((Number) obj).intValue();
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((j67) mo6u(nn1Var, Integer.valueOf(iIntValue))).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f15783m;
        List list = this.f15785o;
        switch (b) {
            case 0:
                j67 j67Var = new j67(list, nn1Var, (byte) 0);
                j67Var.f15784n = ((Number) obj).intValue();
                return j67Var;
            case 1:
                j67 j67Var2 = new j67(list, nn1Var, (byte) 1);
                j67Var2.f15784n = ((Number) obj).intValue();
                return j67Var2;
            default:
                j67 j67Var3 = new j67(list, nn1Var, (byte) 2);
                j67Var3.f15784n = ((Number) obj).intValue();
                return j67Var3;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f15783m;
        List list = this.f15785o;
        int i = this.f15784n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                return Boolean.valueOf(i >= list.size() + (-2));
            case 1:
                yy4.m12769w(obj);
                return Boolean.valueOf(i >= list.size() + (-2));
            default:
                yy4.m12769w(obj);
                return Boolean.valueOf(i >= list.size() + (-4));
        }
    }
}
