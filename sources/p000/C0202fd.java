package p000;

/* JADX INFO: renamed from: fd */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0202fd implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9213i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f9214j;

    public /* synthetic */ C0202fd(byte b, int i, w73 w73Var) {
        this.f9213i = b;
        this.f9214j = w73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f9213i;
        w73 w73Var = this.f9214j;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    lq3.m6935a(du4.m2566z(), ec4.m2880a((dl8) cj8.f4417D.getValue(), new Object[0], k93Var), null, w73Var != null ? bc1.f2451e : AbstractC0498ne.f23708b, k93Var, 0, 4);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                zl5.m13022a(i15.m4828F(1), w73Var, (k93) obj);
                break;
            case 2:
                k93 k93Var2 = (k93) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    k93Var2.m6056W();
                } else {
                    o99.m7873s(this.f9214j, null, false, null, null, null, AbstractC0021ak.f926d, k93Var2, 805306368, 510);
                }
                break;
            case 3:
                k93 k93Var3 = (k93) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    k93Var3.m6056W();
                } else {
                    o99.m7873s(this.f9214j, null, false, null, null, null, AbstractC0021ak.f927e, k93Var3, 805306368, 510);
                }
                break;
            case 4:
                k93 k93Var4 = (k93) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!k93Var4.m6053T(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    k93Var4.m6056W();
                } else {
                    o99.m7873s(this.f9214j, null, false, null, null, null, j15.f15517l, k93Var4, 805306368, 510);
                }
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                qm4.m8772c(i15.m4828F(1), w73Var, (k93) obj);
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                qm4.m8770a(i15.m4828F(1), w73Var, (k93) obj);
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                k93 k93Var5 = (k93) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!k93Var5.m6053T(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    k93Var5.m6056W();
                } else {
                    lq3.m6935a(y95.m12505A(), ec4.m2880a((dl8) ok8.f25776e0.getValue(), new Object[0], k93Var5), null, w73Var != null ? bc1.f2451e : hq6.f13222b, k93Var5, 0, 4);
                }
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                k93 k93Var6 = (k93) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (!k93Var6.m6053T(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    k93Var6.m6056W();
                } else {
                    lq3.m6935a(du4.m2566z(), ec4.m2880a((dl8) kk8.f18193j0.getValue(), new Object[0], k93Var6), null, w73Var != null ? bc1.f2451e : hq6.f13222b, k93Var6, 0, 4);
                }
                break;
            case 9:
                ((Integer) obj2).getClass();
                qx6.m9017b(i15.m4828F(1), w73Var, (k93) obj);
                break;
            default:
                ((Integer) obj2).getClass();
                vz4.m11192f(i15.m4828F(1), w73Var, (k93) obj);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ C0202fd(w73 w73Var, byte b) {
        this.f9213i = b;
        this.f9214j = w73Var;
    }
}
