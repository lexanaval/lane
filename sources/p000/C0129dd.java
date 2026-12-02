package p000;

/* JADX INFO: renamed from: dd */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0129dd implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5871i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ob5 f5872j;

    public /* synthetic */ C0129dd(ob5 ob5Var, int i, byte b) {
        this.f5871i = b;
        this.f5872j = ob5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f5871i;
        dc9 dc9Var = dc9.f5870a;
        ob5 ob5Var = this.f5872j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                AbstractC0498ne.m7475e(ob5Var, k93Var, i15.m4828F(1));
                break;
            case 1:
                wa0.m11433b(ob5Var, k93Var, i15.m4828F(1));
                break;
            case 2:
                q43.m8647e(ob5Var, k93Var, i15.m4828F(7));
                break;
            case 3:
                iz1.m5360g(ob5Var, k93Var, i15.m4828F(1));
                break;
            case 4:
                gc6.m4002e(ob5Var, k93Var, i15.m4828F(1));
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                i15.m4832b(ob5Var, k93Var, i15.m4828F(7));
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                hq6.m4674f(ob5Var, k93Var, i15.m4828F(1));
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                mw6.m7356f(ob5Var, k93Var, i15.m4828F(1));
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ax6.m698a(ob5Var, k93Var, i15.m4828F(1));
                break;
            case 9:
                vz6.m11216d(ob5Var, k93Var, i15.m4828F(7));
                break;
            case 10:
                i47.m4872d(ob5Var, k93Var, i15.m4828F(7));
                break;
            case 11:
                c18.m1433o(ob5Var, k93Var, i15.m4828F(1));
                break;
            default:
                v68.m10960a(ob5Var, k93Var, i15.m4828F(1));
                break;
        }
        return dc9Var;
    }
}
