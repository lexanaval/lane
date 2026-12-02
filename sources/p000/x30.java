package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x30 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f39654i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f39655j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f39656k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f39657l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f39658m;

    public /* synthetic */ x30(bh1 bh1Var, boolean z, r43 r43Var, r43 r43Var2) {
        this.f39654i = (byte) 3;
        this.f39656k = bh1Var;
        this.f39655j = z;
        this.f39657l = r43Var;
        this.f39658m = r43Var2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f39654i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f39657l;
        Object obj4 = this.f39658m;
        Object obj5 = this.f39656k;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                z30.m12871a((wa4) obj5, (w73) obj3, this.f39655j, (ob5) obj4, (k93) obj, i15.m4828F(3073));
                break;
            case 1:
                ((Integer) obj2).getClass();
                gn0.m4175k((kl0) obj5, (List) obj3, this.f39655j, (f98) obj4, (k93) obj, i15.m4828F(4097));
                break;
            case 2:
                ((Integer) obj2).getClass();
                hz0.m4756N((c43) obj5, (v27) obj4, this.f39655j, (w73) obj3, (k93) obj, i15.m4828F(1));
                break;
            case 3:
                bh1 bh1Var = (bh1) obj5;
                r43 r43Var = (r43) obj3;
                r43 r43Var2 = (r43) obj4;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    bh1Var.mo25g(Boolean.valueOf(this.f39655j && r43Var == r43Var2), k93Var, 0);
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                gd4.m4037a((hd4) obj5, this.f39655j, (w73) obj3, (w73) obj4, (k93) obj, i15.m4828F(1));
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ee5 ee5Var = (ee5) obj5;
                ws8 ws8Var = (ws8) obj3;
                k78 k78Var = (k78) obj4;
                k93 k93Var2 = (k93) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    k93Var2.m6056W();
                } else {
                    ko3.f18342B.m6360d(this.f39655j, ee5Var, null, ws8Var, k78Var, 0.0f, 0.0f, k93Var2, 100663296, 200);
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                te6.m10263a((qe6) obj5, this.f39655j, (w73) obj3, (ob5) obj4, (k93) obj, i15.m4828F(1));
                break;
            default:
                String str = (String) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                str.getClass();
                e65.m2776G((zo1) obj5, null, null, new to9(this.f39655j, (op9) obj4, str, zBooleanValue, (w73) obj3, null), 3);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ x30(byte b, int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.f39654i = b;
        this.f39656k = obj;
        this.f39657l = obj2;
        this.f39655j = z;
        this.f39658m = obj3;
    }

    public /* synthetic */ x30(zo1 zo1Var, boolean z, op9 op9Var, w73 w73Var) {
        this.f39654i = (byte) 7;
        this.f39656k = zo1Var;
        this.f39655j = z;
        this.f39658m = op9Var;
        this.f39657l = w73Var;
    }

    public /* synthetic */ x30(c43 c43Var, v27 v27Var, boolean z, w73 w73Var, int i) {
        this.f39654i = (byte) 2;
        this.f39656k = c43Var;
        this.f39658m = v27Var;
        this.f39655j = z;
        this.f39657l = w73Var;
    }

    public /* synthetic */ x30(Object obj, boolean z, w73 w73Var, Object obj2, int i, byte b) {
        this.f39654i = b;
        this.f39656k = obj;
        this.f39655j = z;
        this.f39657l = w73Var;
        this.f39658m = obj2;
    }

    public /* synthetic */ x30(boolean z, ee5 ee5Var, ws8 ws8Var, k78 k78Var) {
        this.f39654i = (byte) 5;
        this.f39655j = z;
        this.f39656k = ee5Var;
        this.f39657l = ws8Var;
        this.f39658m = k78Var;
    }
}
