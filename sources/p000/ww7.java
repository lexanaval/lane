package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ww7 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f39368i;

    public /* synthetic */ ww7(byte b) {
        this.f39368i = b;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        String str;
        String str2;
        String str3;
        byte b = this.f39368i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return Integer.valueOf(((fo4) obj2).f9708a);
            case 1:
                bx8 bx8Var = (bx8) obj2;
                return zl5.m13031j(vw7.m11149a(new ax8(bx8Var.f3421a), mr9.f22686k, (gv7) obj), Boolean.valueOf(bx8Var.f3422b));
            case 2:
                return Integer.valueOf(((ax8) obj2).f1822a);
            case 3:
                return Integer.valueOf(((jy7) obj2).f17010a.m4727h());
            case 4:
                int iIntValue = ((Integer) obj).intValue();
                wb4 wb4Var = (wb4) obj2;
                wb4Var.getClass();
                return "history:" + iIntValue + ":" + wb4Var.m11450a();
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                int iIntValue2 = ((Integer) obj).intValue();
                String str4 = (String) obj2;
                str4.getClass();
                return "hint:" + iIntValue2 + ":" + str4;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                int iIntValue3 = ((Integer) obj).intValue();
                cd8 cd8Var = (cd8) obj2;
                cd8Var.getClass();
                if (cd8Var instanceof xc8) {
                    fb4 fb4Var = ((xc8) cd8Var).f40116a;
                    str = fb4Var.f9152c;
                    str2 = fb4Var.f9151b;
                    str3 = "artist:";
                } else if (cd8Var instanceof bd8) {
                    j39 j39Var = ((bd8) cd8Var).f2533a;
                    str = j39Var.f15652b;
                    str2 = j39Var.f15651a;
                    str3 = "track:";
                } else {
                    if (!(cd8Var instanceof tc8)) {
                        fr2.m3615n();
                        return null;
                    }
                    wa4 wa4Var = ((tc8) cd8Var).f33725a;
                    str = wa4Var.f38439c;
                    str2 = wa4Var.f38438b;
                    str3 = "album:";
                }
                return wv8.m11687f(str3, str, ":", str2) + ":" + iIntValue3;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                Collection collection = (List) obj;
                List list = (List) obj2;
                if (collection == null) {
                    collection = wn2.f38991i;
                }
                return xb1.m12073x0(collection, list);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                List list2 = (List) obj;
                List list3 = (List) obj2;
                if (list2 == null) {
                    return list3;
                }
                ArrayList arrayList = new ArrayList(list2);
                arrayList.addAll(list3);
                return arrayList;
            case 9:
                Float f = (Float) obj;
                ((Float) obj2).getClass();
                return f;
            case 10:
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            case 11:
                throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
            case 12:
                return (tr7) obj;
            case 13:
                return (String) obj;
            case 14:
                return (dc9) obj;
            case 15:
                List list4 = (List) obj;
                List list5 = (List) obj2;
                if (list4 == null) {
                    return list5;
                }
                ArrayList arrayList2 = new ArrayList(list4);
                arrayList2.addAll(list5);
                return arrayList2;
            case 16:
                return (k78) obj;
            case 17:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case 18:
                return (bn1) obj;
            case 19:
                return (C0319ik) obj;
            case 20:
                return (C0210fl) obj;
            case 21:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).getClass();
                return bool;
            case 22:
                if (obj != null || obj2 != null) {
                    px7.m8567c();
                }
                return null;
            case 23:
                return obj == null ? obj2 : obj;
            case 24:
                h38 h38Var = (h38) obj2;
                Object objValueOf = Float.valueOf(0.0f);
                c38 c38Var = ((h38) obj).f12124d;
                n38 n38Var = l38.f19091u;
                Object objM12116g = c38Var.f3627i.m12116g(n38Var);
                if (objM12116g == null) {
                    objM12116g = objValueOf;
                }
                float fFloatValue = ((Number) objM12116g).floatValue();
                Object objM12116g2 = h38Var.f12124d.f3627i.m12116g(n38Var);
                if (objM12116g2 != null) {
                    objValueOf = objM12116g2;
                }
                return Integer.valueOf(Float.compare(fFloatValue, ((Number) objValueOf).floatValue()));
            case 25:
                p91 p91Var = (p91) obj;
                List list6 = (List) obj2;
                p91Var.getClass();
                list6.getClass();
                ArrayList arrayListM11168E = vz4.m11168E(l14.f18903A, list6, true);
                arrayListM11168E.getClass();
                return vz4.m11207u(p91Var, arrayListM11168E, new k12(list6, (byte) 2));
            case 26:
                p91 p91Var2 = (p91) obj;
                List list7 = (List) obj2;
                p91Var2.getClass();
                list7.getClass();
                ArrayList arrayListM11168E2 = vz4.m11168E(l14.f18903A, list7, true);
                arrayListM11168E2.getClass();
                a74 a74VarM11207u = vz4.m11207u(p91Var2, arrayListM11168E2, new k12(list7, (byte) 3));
                if (a74VarM11207u != null) {
                    return fy5.m3837z(a74VarM11207u);
                }
                return null;
            case 27:
                ((Integer) obj2).getClass();
                v68.m10961b(i15.m4828F(1), (k93) obj);
                return dc9Var;
            case 28:
                ((Integer) obj2).getClass();
                v68.m10962c(i15.m4828F(1), (k93) obj);
                return dc9Var;
            default:
                return ((c98) obj2).m1635c();
        }
    }
}
