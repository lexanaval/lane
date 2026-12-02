package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v87 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36769i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f36770j;

    public /* synthetic */ v87(Object obj, byte b) {
        this.f36769i = b;
        this.f36770j = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, l74] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v3, types: [pe5] */
    /* JADX WARN: Type inference failed for: r9v2, types: [pe5] */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f36769i;
        Object obj = this.f36770j;
        switch (b) {
            case 0:
                return ((b89) obj).f2277d.getValue();
            case 1:
                return ((b89) obj).m961f();
            case 2:
                return ((b89) obj).f2277d.getValue();
            case 3:
                return ((b89) obj).m961f();
            case 4:
                return ((b89) obj).f2277d.getValue();
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((b89) obj).m961f();
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((b89) obj).f2277d.getValue();
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((b89) obj).m961f();
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((b89) obj).f2277d.getValue();
            case 9:
                return ((b89) obj).m961f();
            case 10:
                return ((b89) obj).f2277d.getValue();
            case 11:
                return ((b89) obj).m961f();
            case 12:
                return ((b89) obj).f2277d.getValue();
            case 13:
                return ((b89) obj).m961f();
            default:
                ArrayList arrayList = ((n93) obj).f23446a;
                xe5 xe5Var = new xe5(arrayList.size());
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ?? r4 = (l74) arrayList.get(i);
                    Object obj2 = r4.f19261b;
                    int i2 = r4.f19260a;
                    Object c44Var = obj2 != null ? new c44(Integer.valueOf(i2), r4.f19261b) : Integer.valueOf(i2);
                    int iM12115f = xe5Var.m12115f(c44Var);
                    boolean z = iM12115f < 0;
                    Object obj3 = z ? null : xe5Var.f40202c[iM12115f];
                    if (obj3 != null) {
                        if (obj3 instanceof pe5) {
                            ?? r8 = (pe5) obj3;
                            r8.m8393a(r4);
                            r4 = r8;
                        } else {
                            Object[] objArr = bp5.f3094a;
                            ?? pe5Var = new pe5(2);
                            pe5Var.m8393a(obj3);
                            pe5Var.m8393a(r4);
                            r4 = pe5Var;
                        }
                    }
                    if (z) {
                        int i3 = ~iM12115f;
                        xe5Var.f40201b[i3] = c44Var;
                        xe5Var.f40202c[i3] = r4;
                    } else {
                        xe5Var.f40202c[iM12115f] = r4;
                    }
                }
                return new qd5(xe5Var);
        }
    }
}
