package p000;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b30 implements Comparator {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f1996i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f1997j;

    public /* synthetic */ b30(Object obj, byte b) {
        this.f1996i = b;
        this.f1997j = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.f1996i;
        Object obj3 = this.f1997j;
        switch (b) {
            case 0:
                return ((Number) ((C0938z9) obj3).mo5o(obj, obj2)).intValue();
            case 1:
                for (y73 y73Var : (y73[]) obj3) {
                    int iM11861o = C0860x5.m11861o((Comparable) y73Var.mo37c(obj), (Comparable) y73Var.mo37c(obj2));
                    if (iM11861o != 0) {
                        return iM11861o;
                    }
                }
                return 0;
            case 2:
                return ((Number) ((eq5) obj3).mo5o(obj, obj2)).intValue();
            case 3:
                return ((Number) ((eq5) obj3).mo5o(obj, obj2)).intValue();
            default:
                return ((Number) ((eq5) obj3).mo5o(obj, obj2)).intValue();
        }
    }
}
