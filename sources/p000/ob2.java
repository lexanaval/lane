package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ob2 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f25135i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ArrayList f25136j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f25137k;

    public /* synthetic */ ob2(ArrayList arrayList, ef5 ef5Var, byte b) {
        this.f25135i = b;
        this.f25136j = arrayList;
        this.f25137k = ef5Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        byte b = this.f25135i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f25137k;
        ArrayList arrayList = this.f25136j;
        switch (b) {
            case 0:
                a14 a14Var = (a14) obj;
                if (a14Var instanceof mb2) {
                    arrayList.add(a14Var);
                } else if (a14Var instanceof nb2) {
                    arrayList.remove(((nb2) a14Var).f23496a);
                }
                ef5Var.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
            case 1:
                a14 a14Var2 = (a14) obj;
                if (a14Var2 instanceof vc2) {
                    arrayList.add(a14Var2);
                } else if (a14Var2 instanceof wc2) {
                    arrayList.remove(((wc2) a14Var2).f38508a);
                } else if (a14Var2 instanceof uc2) {
                    arrayList.remove(((uc2) a14Var2).f35409a);
                }
                ef5Var.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
            default:
                a14 a14Var3 = (a14) obj;
                if (a14Var3 instanceof fz2) {
                    arrayList.add(a14Var3);
                } else if (a14Var3 instanceof gz2) {
                    arrayList.remove(((gz2) a14Var3).f11969a);
                }
                ef5Var.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
        }
        return dc9Var;
    }
}
