package p000;

import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: zd */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0942zd implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43163i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f43164j;

    public /* synthetic */ C0942zd(ef5 ef5Var, byte b) {
        this.f43163i = b;
        this.f43164j = ef5Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        byte b = this.f43163i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f43164j;
        switch (b) {
            case 0:
                C0939za c0939za = (C0939za) obj;
                if (c0939za == null) {
                    fr2.m3615n();
                    return null;
                }
                int i = AbstractC0498ne.f23709c;
                ((n83) ef5Var.getValue()).mo25g(c0939za.f43059a, new Integer(c0939za.f43060b), c0939za.f43061c);
                return dc9Var;
            case 1:
                oo4 oo4Var = gn0.f11502c;
                ((y73) ef5Var.getValue()).mo37c((List) obj);
                return dc9Var;
            case 2:
                List list = em2.f7976c;
                ((y73) ef5Var.getValue()).mo37c((String) obj);
                return dc9Var;
            case 3:
                List list2 = em2.f7976c;
                ((y73) ef5Var.getValue()).mo37c((String) obj);
                return dc9Var;
            case 4:
                ox5 ox5Var = (ox5) obj;
                int iIntValue = ((Number) ox5Var.f26456i).intValue();
                int iIntValue2 = ((Number) ox5Var.f26457j).intValue();
                Set set = xi3.f40358b;
                ((m83) ef5Var.getValue()).mo5o(new Integer(iIntValue), new Integer(iIntValue2));
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                d99 d99Var = (d99) obj;
                int iIntValue3 = ((Number) d99Var.f5746i).intValue();
                boolean zBooleanValue = ((Boolean) d99Var.f5747j).booleanValue();
                boolean zBooleanValue2 = ((Boolean) d99Var.f5748k).booleanValue();
                if (iIntValue3 > 0 && zBooleanValue && zBooleanValue2) {
                    ((w73) ef5Var.getValue()).mo240b();
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                d99 d99Var2 = (d99) obj;
                int iIntValue4 = ((Number) d99Var2.f5746i).intValue();
                boolean zBooleanValue3 = ((Boolean) d99Var2.f5747j).booleanValue();
                boolean zBooleanValue4 = ((Boolean) d99Var2.f5748k).booleanValue();
                if (iIntValue4 > 0 && zBooleanValue3 && zBooleanValue4) {
                    float f = zn5.f43643d;
                    ((w73) ef5Var.getValue()).mo240b();
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((y73) ef5Var.getValue()).mo37c(new Integer(((Number) obj).intValue()));
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                List list3 = zy6.f44102d;
                ((y73) ef5Var.getValue()).mo37c((String) obj);
                return dc9Var;
            case 9:
                int i2 = o67.f24881b;
                ((y73) ef5Var.getValue()).mo37c((List) obj);
                return dc9Var;
            case 10:
                int i3 = o67.f24881b;
                ((y73) ef5Var.getValue()).mo37c((List) obj);
                return dc9Var;
            case 11:
                d99 d99Var3 = (d99) obj;
                int iIntValue5 = ((Number) d99Var3.f5746i).intValue();
                boolean zBooleanValue5 = ((Boolean) d99Var3.f5747j).booleanValue();
                boolean zBooleanValue6 = ((Boolean) d99Var3.f5748k).booleanValue();
                if (iIntValue5 > 0 && zBooleanValue5 && zBooleanValue6) {
                    float f2 = e77.f7283e;
                    ((w73) ef5Var.getValue()).mo240b();
                }
                return dc9Var;
            case 12:
                if (((Boolean) obj).booleanValue()) {
                    int i4 = um7.f35894d;
                    ((w73) ef5Var.getValue()).mo240b();
                }
                return dc9Var;
            case 13:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ef5Var.setValue(bool);
                return dc9Var;
            case 14:
                int i5 = le9.f19655c;
                ((y73) ef5Var.getValue()).mo37c((List) obj);
                return dc9Var;
            default:
                if (((Boolean) obj).booleanValue()) {
                    List list4 = jp9.f16653f;
                    ((w73) ef5Var.getValue()).mo240b();
                }
                return dc9Var;
        }
    }
}
