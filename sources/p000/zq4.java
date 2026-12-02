package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zq4 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43760i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f43761j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f43762k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f43763l;

    public /* synthetic */ zq4(Object obj, Object obj2, Object obj3, byte b) {
        this.f43760i = b;
        this.f43761j = obj;
        this.f43762k = obj2;
        this.f43763l = obj3;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f43760i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f43763l;
        Object obj4 = this.f43762k;
        Object obj5 = this.f43761j;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    ar4.m555f((fq4) obj5, (y73) obj4, (y73) obj3, 0, k93Var, fq4.f9801c, 8);
                }
                break;
            default:
                String str = (String) obj;
                bc1 bc1Var = (bc1) obj2;
                str.getClass();
                if (str.equals(((ef5) obj5).getValue())) {
                    if (bc1Var != null) {
                        ((Map) obj4).put(str, bc1Var);
                    }
                    ((ef5) obj3).setValue(bc1Var);
                }
                break;
        }
        return dc9Var;
    }
}
