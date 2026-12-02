package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bg4 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2609i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f2610j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ArrayList f2611k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ List f2612l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ boolean f2613m;

    public /* synthetic */ bg4(ef5 ef5Var, ArrayList arrayList, List list, boolean z, byte b) {
        this.f2609i = b;
        this.f2610j = ef5Var;
        this.f2611k = arrayList;
        this.f2612l = list;
        this.f2613m = z;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f2609i;
        boolean z = this.f2613m;
        List list = this.f2612l;
        ArrayList arrayList = this.f2611k;
        ef5 ef5Var = this.f2610j;
        dc9 dc9Var = dc9.f5870a;
        k36 k36Var = (k36) obj;
        switch (b) {
            case 0:
                k36Var.f17233i = true;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((dg4) arrayList.get(i)).m2401m(k36Var, z);
                }
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((dg4) list.get(i2)).m2401m(k36Var, z);
                }
                k36Var.f17233i = false;
                ef5Var.getValue();
                break;
            default:
                k36Var.f17233i = true;
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ((si4) arrayList.get(i3)).m9830n(k36Var, z);
                }
                int size4 = list.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    ((si4) list.get(i4)).m9830n(k36Var, z);
                }
                k36Var.f17233i = false;
                ef5Var.getValue();
                break;
        }
        return dc9Var;
    }
}
