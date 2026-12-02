package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r60 extends x83 implements o83 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f30046p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r60(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f30046p = b;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.f30046p;
        Object obj5 = this.f41330j;
        switch (b) {
            case 0:
                return ((xh7) obj5).m12163f((EnumC0527o6) obj, (String) obj2, (nh7) obj3, (nn1) obj4);
            case 1:
                return ((ji6) obj5).m5712a((String) obj, (String) obj2, (fi6) obj3, (nn1) obj4);
            case 2:
                return ((xh7) obj5).m12163f((EnumC0527o6) obj, (String) obj2, (nh7) obj3, (nn1) obj4);
            case 3:
                return ((zg5) obj5).m12948f(((Number) obj).intValue(), (t07) obj2, (Long) obj3, (nn1) obj4);
            case 4:
                return ((zg5) obj5).m12952j((List) obj, (t07) obj2, ((Number) obj3).longValue(), (nn1) obj4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((wo6) obj5).m11657n((String) obj, (String) obj2, ((Number) obj3).longValue(), (nn1) obj4);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((ig9) obj5).m5089n((String) obj, ((Boolean) obj2).booleanValue(), ((Number) obj3).intValue(), (nn1) obj4);
            default:
                String str = (String) obj;
                wo6 wo6Var = (wo6) obj5;
                id0 id0Var = wo6Var.f39054b;
                return wo6Var.m11646a0(str, new lo6(wo6Var, id0Var.m5004m(), id0Var.m5005n(), (ul6) obj2, (List) obj3, str, null), (nn1) obj4);
        }
    }
}
