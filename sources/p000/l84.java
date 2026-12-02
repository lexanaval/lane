package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l84 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f19299i;

    public /* synthetic */ l84(byte b) {
        this.f19299i = b;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f19299i;
        cp1 cp1Var = cp1.f4897l;
        byte b2 = 10;
        byte b3 = 1;
        nn1 nn1Var = null;
        switch (b) {
            case 0:
                qx7 qx7Var = (qx7) obj;
                id0 id0Var = (id0) ml1.m7219g(qx7Var, (by5) obj2, id0.class, null, null);
                String strM7640M0 = nl8.m7640M0("https://beta.laneapi.com/", '/');
                return new C0715t8(new C0953zo((tx9) qx7Var.m9028e(fk7.m3566a(tx9.class), null, null), new g84(id0Var, (byte) 2), new v44((byte) 14), strM7640M0, new g84(id0Var, (byte) 3), (c82) qx7Var.m9028e(fk7.m3566a(c82.class), null, null)), (vr7) qx7Var.m9028e(fk7.m3566a(vr7.class), null, null), (kg8) qx7Var.m9028e(fk7.m3566a(kg8.class), null, m94.f21065c), id0Var.f14322p, (kg8) qx7Var.m9028e(fk7.m3566a(kg8.class), null, m94.f21066d), strM7640M0);
            case 1:
                qx7 qx7Var2 = (qx7) obj;
                qx7Var2.getClass();
                ((by5) obj2).getClass();
                return new pg7((C0715t8) qx7Var2.m9028e(fk7.m3566a(C0715t8.class), null, null));
            case 2:
                qx7 qx7Var3 = (qx7) obj;
                qx7Var3.getClass();
                ((by5) obj2).getClass();
                return new xh7((tx9) qx7Var3.m9028e(fk7.m3566a(tx9.class), null, null), (id0) qx7Var3.m9028e(fk7.m3566a(id0.class), null, null), new f84(qx7Var3, (byte) 6));
            case 3:
                qx7 qx7Var4 = (qx7) obj;
                id0 id0Var2 = (id0) ml1.m7219g(qx7Var4, (by5) obj2, id0.class, null, null);
                fh3 fh3Var = new fh3((tx9) qx7Var4.m9028e(fk7.m3566a(tx9.class), null, null), id0Var2, new f84(qx7Var4, (byte) 4), new p84(qx7Var4, nn1Var, (byte) 3), new f84(qx7Var4, (byte) 5));
                id0Var2.f14324r = new vi3(0, fh3Var, fh3.class, "clear", "clear()V", 0, (byte) 7);
                return fh3Var;
            case 4:
                ia4 ia4Var = (ia4) ml1.m7219g((qx7) obj, (by5) obj2, ia4.class, null, null);
                return new tx9(ia4Var.f14132a, new ct7((Object) ia4Var, (byte) 12));
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                qx7 qx7Var5 = (qx7) obj;
                qx7Var5.getClass();
                ((by5) obj2).getClass();
                return new c02((tx9) qx7Var5.m9028e(fk7.m3566a(tx9.class), null, null), (id0) qx7Var5.m9028e(fk7.m3566a(id0.class), null, null));
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                qx7 qx7Var6 = (qx7) obj;
                qx7Var6.getClass();
                ((by5) obj2).getClass();
                zt0 zt0Var = new zt0((tx9) qx7Var6.m9028e(fk7.m3566a(tx9.class), null, null), (id0) qx7Var6.m9028e(fk7.m3566a(id0.class), null, null));
                zo1 zo1Var = (zo1) qx7Var6.m9028e(fk7.m3566a(zo1.class), null, m94.f21063a);
                qe7 qe7Var = ((t17) qx7Var6.m9028e(fk7.m3566a(t17.class), null, null)).f33239l;
                xf8 xf8Var = zt0Var.f43896v;
                if (xf8Var == null || !xf8Var.mo892g()) {
                    zt0Var.f43896v = e65.m2776G(zo1Var, null, null, new C0045b4(zt0Var, nn1Var, (byte) 9), 3);
                }
                xf8 xf8Var2 = zt0Var.f43897w;
                if (xf8Var2 == null || !xf8Var2.mo892g()) {
                    zt0Var.f43897w = e65.m2776G(zo1Var, null, cp1Var, new C0520o(qe7Var, zt0Var, nn1Var, (byte) 17), 1);
                }
                return zt0Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                qx7 qx7Var7 = (qx7) obj;
                qx7Var7.getClass();
                ((by5) obj2).getClass();
                l57 l57Var = new l57((tx9) qx7Var7.m9028e(fk7.m3566a(tx9.class), null, null), (id0) qx7Var7.m9028e(fk7.m3566a(id0.class), null, null), new p84(qx7Var7, nn1Var, (byte) 4));
                zo1 zo1Var2 = (zo1) qx7Var7.m9028e(fk7.m3566a(zo1.class), null, m94.f21063a);
                xf8 xf8Var3 = l57Var.f19166l;
                if (xf8Var3 == null || !xf8Var3.mo892g()) {
                    l57Var.f19166l = e65.m2776G(zo1Var2, null, cp1Var, new w05(l57Var, nn1Var, (byte) 13), 1);
                }
                return l57Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                qx7 qx7Var8 = (qx7) obj;
                qx7Var8.getClass();
                ((by5) obj2).getClass();
                return new C0866xb((tx9) qx7Var8.m9028e(fk7.m3566a(tx9.class), null, null), (id0) qx7Var8.m9028e(fk7.m3566a(id0.class), null, null), (ig9) qx7Var8.m9028e(fk7.m3566a(ig9.class), null, null), new tw3(qx7Var8, nn1Var, (byte) 4), new f84(qx7Var8, (byte) 9), new i84(qx7Var8, (byte) 0));
            case 9:
                qx7 qx7Var9 = (qx7) obj;
                qx7Var9.getClass();
                ((by5) obj2).getClass();
                return new wo6((tx9) qx7Var9.m9028e(fk7.m3566a(tx9.class), null, null), (id0) qx7Var9.m9028e(fk7.m3566a(id0.class), null, null), (ig9) qx7Var9.m9028e(fk7.m3566a(ig9.class), null, null), (xs7) qx7Var9.m9028e(fk7.m3566a(xs7.class), null, null), new C0389kg(qx7Var9, nn1Var, (byte) 3), new f84(qx7Var9, (byte) 7), new d54(2, qx7Var9.m9028e(fk7.m3566a(zg5.class), null, null), zg5.class, "isDownloaded", "isDownloaded(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 7), new n84(qx7Var9, nn1Var, b3), new s84(qx7Var9, null));
            case 10:
                qx7 qx7Var10 = (qx7) obj;
                qx7Var10.getClass();
                ((by5) obj2).getClass();
                return new sh6((tx9) qx7Var10.m9028e(fk7.m3566a(tx9.class), null, null), (id0) qx7Var10.m9028e(fk7.m3566a(id0.class), null, null), (wo6) qx7Var10.m9028e(fk7.m3566a(wo6.class), null, null));
            case 11:
                qx7 qx7Var11 = (qx7) obj;
                qx7Var11.getClass();
                ((by5) obj2).getClass();
                return new ww1((gv1) qx7Var11.m9028e(fk7.m3566a(gv1.class), null, null));
            case 12:
                qx7 qx7Var12 = (qx7) obj;
                qx7Var12.getClass();
                ((by5) obj2).getClass();
                return new cc4((tx9) qx7Var12.m9028e(fk7.m3566a(tx9.class), null, null));
            case 13:
                qx7 qx7Var13 = (qx7) obj;
                qx7Var13.getClass();
                ((by5) obj2).getClass();
                return new b46((cc4) qx7Var13.m9028e(fk7.m3566a(cc4.class), null, null), (id0) qx7Var13.m9028e(fk7.m3566a(id0.class), null, null), (wo6) qx7Var13.m9028e(fk7.m3566a(wo6.class), null, null));
            case 14:
                qx7 qx7Var14 = (qx7) obj;
                qx7Var14.getClass();
                ((by5) obj2).getClass();
                return new ig9((tx9) qx7Var14.m9028e(fk7.m3566a(tx9.class), null, null), (id0) qx7Var14.m9028e(fk7.m3566a(id0.class), null, null), (aw1) qx7Var14.m9028e(fk7.m3566a(aw1.class), null, null), (C0249gn) qx7Var14.m9028e(fk7.m3566a(C0249gn.class), null, null), new i84(qx7Var14, (byte) 1), (fs7) qx7Var14.m9028e(fk7.m3566a(fs7.class), null, null), new f84(qx7Var14, (byte) 15));
            case 15:
                List list = ((C0331ix) ml1.m7219g((qx7) obj, (by5) obj2, C0331ix.class, null, null)).f15325a;
                ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C0663ru) it.next()).f31136a);
                }
                return new C0813vw(arrayList);
            case 16:
                qx7 qx7Var15 = (qx7) obj;
                qx7Var15.getClass();
                ((by5) obj2).getClass();
                return new ad4((tx9) qx7Var15.m9028e(fk7.m3566a(tx9.class), null, null), (p46) qx7Var15.m9028e(fk7.m3566a(p46.class), null, null));
            case 17:
                qx7 qx7Var16 = (qx7) obj;
                qx7Var16.getClass();
                ((by5) obj2).getClass();
                return new t17((i17) qx7Var16.m9028e(fk7.m3566a(i17.class), null, null));
            case 18:
                qx7 qx7Var17 = (qx7) obj;
                qx7Var17.getClass();
                ((by5) obj2).getClass();
                return new aw1((gv1) qx7Var17.m9028e(fk7.m3566a(gv1.class), null, null));
            case 19:
                qx7 qx7Var18 = (qx7) obj;
                qx7Var18.getClass();
                ((by5) obj2).getClass();
                return new l08((tx9) qx7Var18.m9028e(fk7.m3566a(tx9.class), null, null), (id0) qx7Var18.m9028e(fk7.m3566a(id0.class), null, null), (rx1) qx7Var18.m9028e(fk7.m3566a(rx1.class), null, null), (C0715t8) qx7Var18.m9028e(fk7.m3566a(C0715t8.class), null, null));
            case 20:
                qx7 qx7Var19 = (qx7) obj;
                qx7Var19.getClass();
                ((by5) obj2).getClass();
                return new a29((tx9) qx7Var19.m9028e(fk7.m3566a(tx9.class), null, null), (id0) qx7Var19.m9028e(fk7.m3566a(id0.class), null, null), (ig9) qx7Var19.m9028e(fk7.m3566a(ig9.class), null, null));
            case 21:
                return (t29) ml1.m7219g((qx7) obj, (by5) obj2, a29.class, null, null);
            case 22:
                qx7 qx7Var20 = (qx7) obj;
                qx7Var20.getClass();
                ((by5) obj2).getClass();
                return new l49((tx9) qx7Var20.m9028e(fk7.m3566a(tx9.class), null, null), (id0) qx7Var20.m9028e(fk7.m3566a(id0.class), null, null));
            case 23:
                qx7 qx7Var21 = (qx7) obj;
                qx7Var21.getClass();
                ((by5) obj2).getClass();
                return new nq4((tx9) qx7Var21.m9028e(fk7.m3566a(tx9.class), null, null), (id0) qx7Var21.m9028e(fk7.m3566a(id0.class), null, null));
            case 24:
                qx7 qx7Var22 = (qx7) obj;
                C0331ix c0331ix = (C0331ix) ml1.m7219g(qx7Var22, (by5) obj2, C0331ix.class, null, null);
                dg5 dg5Var = (dg5) qx7Var22.m9028e(fk7.m3566a(dg5.class), null, null);
                id0 id0Var3 = (id0) qx7Var22.m9028e(fk7.m3566a(id0.class), null, null);
                C0249gn c0249gn = (C0249gn) qx7Var22.m9028e(fk7.m3566a(C0249gn.class), null, null);
                String str = ((C0663ru) xb1.m12058i0(c0331ix.f15325a)).f31136a;
                C0552ov c0552ov = c0331ix.f15326b ? (C0552ov) qx7Var22.m9028e(fk7.m3566a(C0552ov.class), null, null) : null;
                f22 f22Var = p92.f26968a;
                zg5 zg5Var = new zg5(dg5Var, id0Var3, c0249gn, str, c0552ov, b12.f1947k, new p84(qx7Var22, nn1Var, (byte) 5), new f84(qx7Var22, (byte) 8), (c82) qx7Var22.m9028e(fk7.m3566a(c82.class), null, null));
                zo1 zo1Var3 = (zo1) qx7Var22.m9028e(fk7.m3566a(zo1.class), null, m94.f21063a);
                if (!((Boolean) zg5Var.f43364o.getValue()).booleanValue() && zg5Var.f43363n == null) {
                    zg5Var.f43363n = e65.m2776G(zo1Var3, null, null, new w05(zg5Var, nn1Var, (byte) 3), 3);
                }
                return zg5Var;
            case 25:
                qx7 qx7Var23 = (qx7) obj;
                nn1 nn1Var2 = null;
                z44 z44Var = (z44) ml1.m7219g(qx7Var23, (by5) obj2, z44.class, null, null);
                km3 km3Var = (km3) qx7Var23.m9028e(fk7.m3566a(km3.class), null, null);
                id0 id0Var4 = (id0) qx7Var23.m9028e(fk7.m3566a(id0.class), null, null);
                C0249gn c0249gn2 = (C0249gn) qx7Var23.m9028e(fk7.m3566a(C0249gn.class), null, null);
                return new c82(z44Var, new in3(km3Var, new pd0(id0Var4, nn1Var2, b3), new fc0(id0Var4, (byte) 3)), new e60(0, id0Var4, e72.class, "diagnosticOwner", "diagnosticOwner(Lcom/skiy/lane/data/repository/AuthRepository;)Lcom/skiy/lane/diagnostics/DiagnosticOwner;", 1, (byte) 22), new C0649rg(id0Var4, c0249gn2, new rp8(new f84(qx7Var23, b2)), nn1Var2, (byte) 3), new C0083c6((C0133dh) qx7Var23.m9028e(fk7.m3566a(C0133dh.class), null, null), (byte) 26), p92.f26968a);
            case 26:
                qx7 qx7Var24 = (qx7) obj;
                List list2 = ((C0331ix) ml1.m7219g(qx7Var24, (by5) obj2, C0331ix.class, null, null)).f15325a;
                ArrayList arrayList2 = new ArrayList(yb1.m12566V(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((C0663ru) it2.next()).f31136a);
                }
                return ym3.m12673a(new j84(arrayList2, (ph0) qx7Var24.m9028e(fk7.m3566a(ph0.class), null, null), (l94) qx7Var24.m9028e(fk7.m3566a(l94.class), null, null), (byte) 0));
            case 27:
                qx7 qx7Var25 = (qx7) obj;
                dg5 dg5Var2 = (dg5) ml1.m7219g(qx7Var25, (by5) obj2, dg5.class, null, null);
                return new hh5((c82) qx7Var25.m9028e(fk7.m3566a(c82.class), null, null), new d54(2, dg5Var2, dg5.class, "setDiagnosticCollection", "setDiagnosticCollection(JJ)Z", 0, (byte) 8), new C0121d5(dg5Var2, null));
            case 28:
                qx7 qx7Var26 = (qx7) obj;
                qx7Var26.getClass();
                ((by5) obj2).getClass();
                return new jx1((gv1) qx7Var26.m9028e(fk7.m3566a(gv1.class), null, null));
            default:
                qx7 qx7Var27 = (qx7) obj;
                qx7Var27.getClass();
                ((by5) obj2).getClass();
                return new t62((zo1) qx7Var27.m9028e(fk7.m3566a(zo1.class), null, m94.f21063a), (c82) qx7Var27.m9028e(fk7.m3566a(c82.class), null, null), (hh5) qx7Var27.m9028e(fk7.m3566a(hh5.class), null, null));
        }
    }
}
