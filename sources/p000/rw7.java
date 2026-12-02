package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rw7 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31250i;

    public /* synthetic */ rw7(byte b) {
        this.f31250i = b;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        EnumC0847wt enumC0847wt;
        Object objM11149a;
        switch (this.f31250i) {
            case 0:
                gv7 gv7Var = (gv7) obj;
                hw8 hw8Var = (hw8) obj2;
                rx8 rx8Var = new rx8(hw8Var.f13419a);
                uw7 uw7Var = vw7.f37738v;
                return zl5.m13031j(vw7.m11149a(rx8Var, uw7Var, gv7Var), vw7.m11149a(new rx8(hw8Var.f13420b), uw7Var, gv7Var));
            case 1:
                return Integer.valueOf(((p13) obj2).f26607i);
            case 2:
                to4 to4Var = (to4) obj2;
                return zl5.m13031j(to4Var.f34441a, vw7.m11149a(to4Var.f34442b, vw7.f37725i, (gv7) obj));
            case 3:
                return Float.valueOf(((kv0) obj2).f18612a);
            case 4:
                gv7 gv7Var2 = (gv7) obj;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(vw7.m11149a((C0662rt) list.get(i), vw7.f37718b, gv7Var2));
                }
                return arrayList;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                dx8 dx8Var = (dx8) obj2;
                return zl5.m13031j(Integer.valueOf((int) (dx8Var.f6870a >> 32)), Integer.valueOf((int) (dx8Var.f6870a & 4294967295L)));
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                gv7 gv7Var3 = (gv7) obj;
                g78 g78Var = (g78) obj2;
                return zl5.m13031j(vw7.m11149a(new bc1(g78Var.f10682a), vw7.f37732p, gv7Var3), vw7.m11149a(new nq5(g78Var.f10683b), vw7.f37740x, gv7Var3), Float.valueOf(g78Var.f10684c));
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return Integer.valueOf(((ir8) obj2).f15078a);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return Integer.valueOf(((qs8) obj2).f29304a);
            case 9:
                return Integer.valueOf(((qp3) obj2).f29183a);
            case 10:
                return Integer.valueOf(((j13) obj2).f15492a);
            case 11:
                return Integer.valueOf(((k13) obj2).f17131a);
            case 12:
                rx8 rx8Var2 = (rx8) obj2;
                return rx8Var2 != null ? rx8.m9444a(rx8Var2.f31291a, rx8.f31290c) : false ? Boolean.FALSE : zl5.m13031j(Float.valueOf(rx8.m9446c(rx8Var2.f31291a)), vw7.m11149a(new sx8(rx8.m9445b(rx8Var2.f31291a)), vw7.f37739w, (gv7) obj));
            case 13:
                so4 so4Var = (so4) obj2;
                return zl5.m13031j(so4Var.f32632a, vw7.m11149a(so4Var.f32633b, vw7.f37725i, (gv7) obj));
            case 14:
                long j = ((sx8) obj2).f33068a;
                if (sx8.m9962a(j, 8589934592L)) {
                    return 0;
                }
                if (sx8.m9962a(j, 4294967296L)) {
                    return 1;
                }
                return Boolean.FALSE;
            case 15:
                nq5 nq5Var = (nq5) obj2;
                return nq5Var != null ? nq5.m7691c(nq5Var.f24231a, 9205357640488583168L) : false ? Boolean.FALSE : zl5.m13031j(Float.valueOf(Float.intBitsToFloat((int) (nq5Var.f24231a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (nq5Var.f24231a & 4294967295L))));
            case 16:
                gv7 gv7Var4 = (gv7) obj;
                C0662rt c0662rt = (C0662rt) obj2;
                Object obj3 = c0662rt.f31100a;
                if (obj3 instanceof xx5) {
                    enumC0847wt = EnumC0847wt.f39250i;
                } else if (obj3 instanceof ff8) {
                    enumC0847wt = EnumC0847wt.f39251j;
                } else if (obj3 instanceof bj9) {
                    enumC0847wt = EnumC0847wt.f39252k;
                } else if (obj3 instanceof wd9) {
                    enumC0847wt = EnumC0847wt.f39253l;
                } else if (obj3 instanceof to4) {
                    enumC0847wt = EnumC0847wt.f39254m;
                } else if (obj3 instanceof so4) {
                    enumC0847wt = EnumC0847wt.f39255n;
                } else {
                    if (!(obj3 instanceof uk8)) {
                        fr2.m3607c();
                        return null;
                    }
                    enumC0847wt = EnumC0847wt.f39256o;
                }
                switch (enumC0847wt.ordinal()) {
                    case 0:
                        obj3.getClass();
                        objM11149a = vw7.m11149a((xx5) obj3, vw7.f37723g, gv7Var4);
                        break;
                    case 1:
                        obj3.getClass();
                        objM11149a = vw7.m11149a((ff8) obj3, vw7.f37724h, gv7Var4);
                        break;
                    case 2:
                        obj3.getClass();
                        objM11149a = vw7.m11149a((bj9) obj3, vw7.f37719c, gv7Var4);
                        break;
                    case 3:
                        obj3.getClass();
                        objM11149a = vw7.m11149a((wd9) obj3, vw7.f37720d, gv7Var4);
                        break;
                    case 4:
                        obj3.getClass();
                        objM11149a = vw7.m11149a((to4) obj3, vw7.f37721e, gv7Var4);
                        break;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        obj3.getClass();
                        objM11149a = vw7.m11149a((so4) obj3, vw7.f37722f, gv7Var4);
                        break;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        obj3.getClass();
                        objM11149a = ((uk8) obj3).f35824a;
                        break;
                    default:
                        fr2.m3615n();
                        return null;
                }
                return zl5.m13031j(enumC0847wt, objM11149a, Integer.valueOf(c0662rt.f31101b), Integer.valueOf(c0662rt.f31102c), c0662rt.f31103d);
            case 17:
                gv7 gv7Var5 = (gv7) obj;
                List list2 = ((bt4) obj2).f3228i;
                ArrayList arrayList2 = new ArrayList(list2.size());
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    arrayList2.add(vw7.m11149a((at4) list2.get(i2), vw7.f37742z, gv7Var5));
                }
                return arrayList2;
            case 18:
                return ((at4) obj2).f1636a.toLanguageTag();
            case 19:
                gv7 gv7Var6 = (gv7) obj;
                lo4 lo4Var = (lo4) obj2;
                return zl5.m13031j(vw7.m11149a(new io4(lo4Var.f20133a), vw7.f37714B, gv7Var6), vw7.m11149a(new ko4(lo4Var.f20134b), vw7.f37715C, gv7Var6), vw7.m11149a(new jo4(lo4Var.f20135c), vw7.f37716D, gv7Var6));
            case 20:
                return Float.valueOf(((io4) obj2).f14937a);
            case 21:
                return Integer.valueOf(((ko4) obj2).f18372a);
            case 22:
                return Integer.valueOf(((jo4) obj2).f16513a);
            case 23:
                return ((bj9) obj2).f2769a;
            case 24:
                gv7 gv7Var7 = (gv7) obj;
                xx5 xx5Var = (xx5) obj2;
                Object objM11149a2 = vw7.m11149a(new ir8(xx5Var.f41016a), vw7.f37733q, gv7Var7);
                Object objM11149a3 = vw7.m11149a(new qs8(xx5Var.f41017b), vw7.f37734r, gv7Var7);
                Object objM11149a4 = vw7.m11149a(new rx8(xx5Var.f41018c), vw7.f37738v, gv7Var7);
                hw8 hw8Var2 = xx5Var.f41019d;
                hw8 hw8Var3 = hw8.f13418c;
                Object objM11149a5 = vw7.m11149a(hw8Var2, vw7.f37728l, gv7Var7);
                Object objM11149a6 = vw7.m11149a(xx5Var.f41020e, mr9.f22682g, gv7Var7);
                lo4 lo4Var2 = xx5Var.f41021f;
                lo4 lo4Var3 = lo4.f20132d;
                return zl5.m13031j(objM11149a2, objM11149a3, objM11149a4, objM11149a5, objM11149a6, vw7.m11149a(lo4Var2, vw7.f37713A, gv7Var7), vw7.m11149a(new fo4(xx5Var.f41022g), mr9.f22684i, gv7Var7), vw7.m11149a(new qp3(xx5Var.f41023h), vw7.f37735s, gv7Var7), vw7.m11149a(xx5Var.f41024i, mr9.f22685j, gv7Var7));
            case 25:
                return ((wd9) obj2).f38601a;
            case 26:
                gv7 gv7Var8 = (gv7) obj;
                ff8 ff8Var = (ff8) obj2;
                bc1 bc1Var = new bc1(ff8Var.f9316a.mo2154b());
                uw7 uw7Var2 = vw7.f37732p;
                Object objM11149a7 = vw7.m11149a(bc1Var, uw7Var2, gv7Var8);
                rx8 rx8Var3 = new rx8(ff8Var.f9317b);
                uw7 uw7Var3 = vw7.f37738v;
                Object objM11149a8 = vw7.m11149a(rx8Var3, uw7Var3, gv7Var8);
                p13 p13Var = ff8Var.f9318c;
                p13 p13Var2 = p13.f26598j;
                Object objM11149a9 = vw7.m11149a(p13Var, vw7.f37729m, gv7Var8);
                Object objM11149a10 = vw7.m11149a(ff8Var.f9319d, vw7.f37736t, gv7Var8);
                Object objM11149a11 = vw7.m11149a(ff8Var.f9320e, vw7.f37737u, gv7Var8);
                String str = ff8Var.f9322g;
                Object objM11149a12 = vw7.m11149a(new rx8(ff8Var.f9323h), uw7Var3, gv7Var8);
                Object objM11149a13 = vw7.m11149a(ff8Var.f9324i, vw7.f37730n, gv7Var8);
                Object objM11149a14 = vw7.m11149a(ff8Var.f9325j, vw7.f37727k, gv7Var8);
                bt4 bt4Var = ff8Var.f9326k;
                bt4 bt4Var2 = bt4.f3227k;
                Object objM11149a15 = vw7.m11149a(bt4Var, vw7.f37741y, gv7Var8);
                Object objM11149a16 = vw7.m11149a(new bc1(ff8Var.f9327l), uw7Var2, gv7Var8);
                Object objM11149a17 = vw7.m11149a(ff8Var.f9328m, vw7.f37726j, gv7Var8);
                g78 g78Var2 = ff8Var.f9329n;
                g78 g78Var3 = g78.f10681d;
                return zl5.m13031j(objM11149a7, objM11149a8, objM11149a9, objM11149a10, objM11149a11, -1, str, objM11149a12, objM11149a13, objM11149a14, objM11149a15, objM11149a16, objM11149a17, vw7.m11149a(g78Var2, vw7.f37731o, gv7Var8));
            case 27:
                gv7 gv7Var9 = (gv7) obj;
                xw8 xw8Var = (xw8) obj2;
                ff8 ff8Var2 = xw8Var.f40996a;
                d65 d65Var = vw7.f37724h;
                return zl5.m13031j(vw7.m11149a(ff8Var2, d65Var, gv7Var9), vw7.m11149a(xw8Var.f40997b, d65Var, gv7Var9), vw7.m11149a(xw8Var.f40998c, d65Var, gv7Var9), vw7.m11149a(xw8Var.f40999d, d65Var, gv7Var9));
            case 28:
                t46 t46Var = (t46) obj2;
                Boolean boolValueOf = Boolean.valueOf(t46Var.f33351a);
                d65 d65Var2 = vw7.f37717a;
                return zl5.m13031j(boolValueOf, vw7.m11149a(new jn2(t46Var.f33352b), mr9.f22683h, (gv7) obj));
            default:
                return Integer.valueOf(((jn2) obj2).f16470a);
        }
    }
}
