package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: x9 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0864x9 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f39974i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f39975j;

    public /* synthetic */ C0864x9(ef5 ef5Var, byte b) {
        this.f39974i = b;
        this.f39975j = ef5Var;
    }

    /* JADX WARN: Code duplicated, block: B:94:0x01cf  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f39974i;
        boolean z = false;
        d98 d98Var = d98.f5742i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f39975j;
        switch (b) {
            case 0:
                d98 d98Var2 = (d98) obj;
                d98Var2.getClass();
                if (d98Var2 != d98Var || !((Boolean) ef5Var.getValue()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                be4 be4Var = (be4) obj;
                be4Var.getClass();
                ef5Var.setValue(be4Var);
                return dc9Var;
            case 2:
                String str = (String) obj;
                str.getClass();
                ef5Var.setValue(str);
                return dc9Var;
            case 3:
                lx5 lx5Var = (lx5) obj;
                lx5Var.getClass();
                ef5Var.setValue(lx5Var);
                return dc9Var;
            case 4:
                ef5Var.setValue((be4) obj);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                uz2 uz2Var = (uz2) obj;
                uz2Var.getClass();
                ef5Var.setValue(Boolean.valueOf(uz2Var.m10836b()));
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                be4 be4Var2 = (be4) obj;
                be4Var2.getClass();
                ef5Var.setValue(be4Var2);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                j39 j39Var = (j39) obj;
                j39Var.getClass();
                ef5Var.setValue(j39Var.f15651a);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                sw8 sw8Var = (sw8) obj;
                sw8Var.getClass();
                ef5Var.setValue(Boolean.valueOf(sw8Var.m9951d()));
                return dc9Var;
            case 9:
                be4 be4Var3 = (be4) obj;
                be4Var3.getClass();
                ef5Var.setValue(Boolean.valueOf(!C0863x8.m11972s(be4Var3, true).m10736j()));
                return dc9Var;
            case 10:
                be4 be4Var4 = (be4) obj;
                be4Var4.getClass();
                ef5Var.setValue(be4Var4);
                return dc9Var;
            case 11:
                be4 be4Var5 = (be4) obj;
                be4Var5.getClass();
                ef5Var.setValue(be4Var5);
                return dc9Var;
            case 12:
                List list = (List) obj;
                list.getClass();
                long j = i60.f13823g;
                if (!list.isEmpty()) {
                    ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Float.valueOf(jo7.m5780C(((bc1) it.next()).f2457a)));
                    }
                    if (i60.m4888l(arrayList, j) < 4.5f) {
                        j = bc1.f2451e;
                        float fM4888l = i60.m4888l(arrayList, j);
                        long j2 = bc1.f2448b;
                        if (fM4888l < i60.m4888l(arrayList, j2)) {
                            j = j2;
                        }
                    }
                }
                ef5Var.setValue(new bc1(j));
                return dc9Var;
            case 13:
                be4 be4Var6 = (be4) obj;
                be4Var6.getClass();
                ef5Var.setValue(be4Var6);
                return dc9Var;
            case 14:
                m71 m71Var = (m71) obj;
                m71Var.getClass();
                if (((m71) ef5Var.getValue()) == null) {
                    ef5Var.setValue(m71Var);
                }
                return dc9Var;
            case 15:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ef5Var.setValue(bool);
                return dc9Var;
            case 16:
                ((mq0) obj).getClass();
                ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi = (ChoreographerFrameCallbackC0539oi) ef5Var.getValue();
                if (choreographerFrameCallbackC0539oi != null) {
                    choreographerFrameCallbackC0539oi.m8017c();
                }
                ef5Var.setValue(null);
                return dc9Var;
            case 17:
                ((e80) obj).getClass();
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 18:
                g80 g80Var = (g80) obj;
                g80Var.getClass();
                ef5Var.setValue(g80Var.f10690a);
                return dc9Var;
            case 19:
                ef5Var.setValue(Integer.valueOf((int) (((x04) obj).f39501a & 4294967295L)));
                return dc9Var;
            case 20:
                ef5Var.setValue((be4) obj);
                return dc9Var;
            case 21:
                nr8 nr8Var = (nr8) obj;
                ef5Var.setValue(nr8Var.f24282c ? nr8Var.f24281b : nr8Var.f24280a);
                return dc9Var;
            case 22:
                List list2 = (List) obj;
                if (ef5Var != null) {
                    ef5Var.setValue(list2);
                }
                return dc9Var;
            case 23:
                g80 g80Var2 = (g80) obj;
                g80Var2.getClass();
                ef5Var.setValue(g80Var2.f10690a);
                return dc9Var;
            case 24:
                ((e80) obj).getClass();
                ef5Var.setValue(null);
                return dc9Var;
            case 25:
                String str2 = (String) obj;
                str2.getClass();
                ef5Var.setValue(str2);
                return dc9Var;
            case 26:
                d98 d98Var3 = (d98) obj;
                d98Var3.getClass();
                if (d98Var3 != d98Var || !((Boolean) ef5Var.getValue()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 27:
                fs1 fs1Var = (fs1) obj;
                fs1Var.getClass();
                ef5Var.setValue(fs1Var);
                return dc9Var;
            case 28:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            default:
                d98 d98Var4 = (d98) obj;
                d98Var4.getClass();
                if (d98Var4 != d98Var || !((Boolean) ef5Var.getValue()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
