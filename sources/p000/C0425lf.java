package p000;

/* JADX INFO: renamed from: lf */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0425lf implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f19656i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f19657j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f19658k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f19659l;

    public /* synthetic */ C0425lf(float f, y73 y73Var, ob5 ob5Var, int i) {
        this.f19656i = (byte) 7;
        this.f19657j = f;
        this.f19658k = y73Var;
        this.f19659l = ob5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f19656i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f19659l;
        float f = this.f19657j;
        Object obj4 = this.f19658k;
        switch (b) {
            case 0:
                ce4 ce4Var = (ce4) obj4;
                bh1 bh1Var = (bh1) obj3;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    hz0.m4759Q(null, new C0964zz(8.0f, true, new fr2((byte) 3)), new C0964zz(f, true, new fr2((byte) 3)), null, 0, 0, e72.m2831y(879927511, new C0821w3(ce4Var, bh1Var, (byte) 5), k93Var), k93Var, 1572864, 57);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                z14.m12805c((w73) obj4, f, (x52) obj3, (k93) obj, i15.m4828F(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                jt4.m5856d((w73) obj4, f, (pa6) obj3, (k93) obj, i15.m4828F(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                k15.m5947d((w73) obj4, f, (bh1) obj3, (k93) obj, i15.m4828F(391));
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(1);
                cy6.m2166c(f, iM4828F, (k93) obj, (ob5) obj3, (String) obj4);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                fy6.m3839b((jg8) obj4, (ob5) obj3, f, (k93) obj, i15.m4828F(1));
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                cr4.m2065a((w73) obj4, f, (n47) obj3, (k93) obj, i15.m4828F(1));
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                v15.m10890a(f, (y73) obj4, (ob5) obj3, (k93) obj, i15.m4828F(385));
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).getClass();
                bz4.m1389c((w73) obj4, f, (oi7) obj3, (k93) obj, i15.m4828F(1));
                break;
            default:
                ((Integer) obj2).getClass();
                bv4.m1338f((w73) obj4, f, (ai8) obj3, (k93) obj, i15.m4828F(1));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ C0425lf(byte b, float f, int i, ob5 ob5Var, Object obj) {
        this.f19656i = b;
        this.f19658k = obj;
        this.f19659l = ob5Var;
        this.f19657j = f;
    }

    public /* synthetic */ C0425lf(float f, ce4 ce4Var, bh1 bh1Var) {
        this.f19656i = (byte) 0;
        this.f19657j = f;
        this.f19658k = ce4Var;
        this.f19659l = bh1Var;
    }

    public /* synthetic */ C0425lf(w73 w73Var, float f, Object obj, int i, byte b) {
        this.f19656i = b;
        this.f19658k = w73Var;
        this.f19657j = f;
        this.f19659l = obj;
    }
}
