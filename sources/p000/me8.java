package p000;

import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class me8 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22125i;

    public /* synthetic */ me8(byte b) {
        this.f22125i = b;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f22125i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((Float) obj2).floatValue();
                ((md2) obj).getClass();
                return dc9Var;
            case 1:
                ((Integer) obj2).getClass();
                return ov6.m8178f(-1677046049, (k93) obj, false);
            case 2:
                ((Integer) obj2).getClass();
                return ov6.m8178f(1594480123, (k93) obj, false);
            case 3:
                ru8 ru8Var = (ru8) obj2;
                return zl5.m13005E(Float.valueOf(ru8Var.f31163a.m4324h()), Boolean.valueOf(((bv5) ru8Var.f31168f.getValue()) == bv5.f3294i));
            case 4:
                oo1 oo1Var = (oo1) obj2;
                if (!(oo1Var instanceof yx8)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? oo1Var : Integer.valueOf(iIntValue + 1);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                yx8 yx8Var = (yx8) obj;
                oo1 oo1Var2 = (oo1) obj2;
                if (yx8Var != null) {
                    return yx8Var;
                }
                if (oo1Var2 instanceof yx8) {
                    return (yx8) oo1Var2;
                }
                return null;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                dy8 dy8Var = (dy8) obj;
                oo1 oo1Var3 = (oo1) obj2;
                if (oo1Var3 instanceof yx8) {
                    yx8 yx8Var2 = (yx8) oo1Var3;
                    qo1 qo1Var = dy8Var.f6903a;
                    Object objM12745b = yx8Var2.m12745b();
                    Object[] objArr = dy8Var.f6904b;
                    int i = dy8Var.f6906d;
                    objArr[i] = objM12745b;
                    yx8[] yx8VarArr = dy8Var.f6905c;
                    dy8Var.f6906d = i + 1;
                    yx8VarArr[i] = yx8Var2;
                }
                return dy8Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Float) obj2).floatValue();
                ((md2) obj).getClass();
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((Float) obj2).floatValue();
                ((md2) obj).getClass();
                return dc9Var;
            case 9:
                ((Float) obj2).floatValue();
                ((md2) obj).getClass();
                return dc9Var;
            case 10:
                ((Integer) obj2).getClass();
                return ov6.m8178f(1236982729, (k93) obj, false);
            case 11:
                ((Integer) obj2).getClass();
                return ov6.m8178f(1070516927, (k93) obj, false);
            case 12:
                k93 k93Var = (k93) obj;
                ((Integer) obj2).getClass();
                k93Var.m6065c0(1108703090);
                WeakHashMap weakHashMap = nn9.f24117w;
                C0363jr c0363jr = s05.m9513l(k93Var).f24122e;
                k93Var.m6090p(false);
                return c0363jr;
            case 13:
                fv7.f10077H.mo37c(obj);
                return dc9Var;
            default:
                ((Integer) obj2).getClass();
                return ov6.m8178f(998503943, (k93) obj, false);
        }
    }
}
