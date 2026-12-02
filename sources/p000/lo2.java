package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lo2 implements kg8 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f20129i;

    /* JADX INFO: renamed from: j */
    public final kg8 f20130j;

    public lo2(kg8 kg8Var, byte b) {
        this.f20129i = b;
        kg8Var.getClass();
        switch (b) {
            case 1:
                this.f20130j = kg8Var;
                break;
            case 2:
                this.f20130j = kg8Var;
                break;
            default:
                this.f20130j = kg8Var;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // p000.ex2
    /* JADX INFO: renamed from: a */
    public final Object mo418a(fx2 fx2Var, nn1 nn1Var) {
        jo2 jo2Var;
        u96 u96Var;
        j28 j28Var;
        byte b = this.f20129i;
        kg8 kg8Var = this.f20130j;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                if (nn1Var instanceof jo2) {
                    jo2Var = (jo2) nn1Var;
                    int i = jo2Var.f16510n;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        jo2Var.f16510n = i - Integer.MIN_VALUE;
                    } else {
                        jo2Var = new jo2(this, nn1Var);
                    }
                } else {
                    jo2Var = new jo2(this, nn1Var);
                }
                Object obj = jo2Var.f16508l;
                int i2 = jo2Var.f16510n;
                if (i2 != 0) {
                    if (i2 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        yy4.m12769w(obj);
                    }
                    return null;
                }
                ko2 ko2Var = new ko2(ml1.m7217e(obj), fx2Var, (byte) 0);
                jo2Var.f16510n = 1;
                if (kg8Var.mo418a(ko2Var, jo2Var) == ap1Var) {
                    return ap1Var;
                }
                fr2.m3617p();
                return null;
            case 1:
                if (nn1Var instanceof u96) {
                    u96Var = (u96) nn1Var;
                    int i3 = u96Var.f35310n;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        u96Var.f35310n = i3 - Integer.MIN_VALUE;
                    } else {
                        u96Var = new u96(this, nn1Var);
                    }
                } else {
                    u96Var = new u96(this, nn1Var);
                }
                Object obj2 = u96Var.f35308l;
                int i4 = u96Var.f35310n;
                if (i4 != 0) {
                    if (i4 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        yy4.m12769w(obj2);
                    }
                    return null;
                }
                ko2 ko2Var2 = new ko2(ml1.m7217e(obj2), fx2Var, (byte) 2);
                u96Var.f35310n = 1;
                if (kg8Var.mo418a(ko2Var2, u96Var) == ap1Var) {
                    return ap1Var;
                }
                fr2.m3617p();
                return null;
            default:
                if (nn1Var instanceof j28) {
                    j28Var = (j28) nn1Var;
                    int i5 = j28Var.f15620n;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        j28Var.f15620n = i5 - Integer.MIN_VALUE;
                    } else {
                        j28Var = new j28(this, nn1Var);
                    }
                } else {
                    j28Var = new j28(this, nn1Var);
                }
                Object obj3 = j28Var.f15618l;
                int i6 = j28Var.f15620n;
                if (i6 != 0) {
                    if (i6 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        yy4.m12769w(obj3);
                    }
                    return null;
                }
                yy4.m12769w(obj3);
                C0166ee c0166ee = new C0166ee((Object) new xj7(), new ck7(), fx2Var, (byte) 13);
                j28Var.f15620n = 1;
                if (kg8Var.mo418a(c0166ee, j28Var) == ap1Var) {
                    return ap1Var;
                }
                fr2.m3617p();
                return null;
        }
    }

    @Override // p000.kg8
    public final Object getValue() {
        byte b = this.f20129i;
        kg8 kg8Var = this.f20130j;
        switch (b) {
            case 0:
                return ((mo2) kg8Var.getValue()).m7262a();
            case 1:
                return Long.valueOf(((mo2) kg8Var.getValue()).f22548f);
            default:
                return ((mo2) kg8Var.getValue()).m7263c();
        }
    }
}
