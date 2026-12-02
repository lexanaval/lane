package p000;

import com.skiy.lane.activity.ActivityDatabase;
import com.skiy.lane.data.local.PlaylistMetadataDatabase;
import com.skiy.lane.player.PersonalWaveDatabase;
import com.skiy.lane.player.PlaybackDatabase;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k84 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17414i;

    public /* synthetic */ k84(byte b) {
        this.f17414i = b;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        lo2 lo2Var;
        lo2 lo2Var2;
        byte b = this.f17414i;
        byte b2 = 17;
        de7 de7Var = n88.f23434a;
        byte b3 = 9;
        byte b4 = 0;
        byte b5 = 0;
        switch (b) {
            case 0:
                qx7 qx7Var = (qx7) obj;
                qx7Var.getClass();
                ((by5) obj2).getClass();
                return new fa0((pv1) qx7Var.m9028e(fk7.m3566a(pv1.class), null, null), ((C0133dh) qx7Var.m9028e(fk7.m3566a(C0133dh.class), null, null)).f6153c, (zo1) qx7Var.m9028e(fk7.m3566a(zo1.class), null, m94.f21063a));
            case 1:
                qx7 qx7Var2 = (qx7) obj;
                qx7Var2.getClass();
                ((by5) obj2).getClass();
                return new rx1((gv1) qx7Var2.m9028e(fk7.m3566a(gv1.class), null, null));
            case 2:
                qx7 qx7Var3 = (qx7) obj;
                qx7Var3.getClass();
                ((by5) obj2).getClass();
                gv1 gv1Var = (gv1) qx7Var3.m9028e(fk7.m3566a(gv1.class), null, null);
                return new ul5(gv1Var, new w52(1, new ql5((tx9) qx7Var3.m9028e(fk7.m3566a(tx9.class), null, null)), ql5.class, "fetch", "fetch(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 20));
            case 3:
                qx7 qx7Var4 = (qx7) obj;
                id0 id0Var = (id0) ml1.m7219g(qx7Var4, (by5) obj2, id0.class, null, null);
                return new C0625qu((tx9) qx7Var4.m9028e(fk7.m3566a(tx9.class), null, null), new g84(id0Var, (byte) 1), new w52(1, id0Var, ld0.class, "authorizationForSession", "authorizationForSession(Lcom/skiy/lane/data/repository/AuthRepository;Ljava/lang/String;)Ljava/lang/String;", 1, (byte) 21), new q24(b3));
            case 4:
                qx7 qx7Var5 = (qx7) obj;
                id0 id0Var2 = (id0) ml1.m7219g(qx7Var5, (by5) obj2, id0.class, null, null);
                return new C0554ox((tx9) qx7Var5.m9028e(fk7.m3566a(tx9.class), null, null), new g84(id0Var2, (byte) 6), new w52(1, id0Var2, ld0.class, "authorizationForSession", "authorizationForSession(Lcom/skiy/lane/data/repository/AuthRepository;Ljava/lang/String;)Ljava/lang/String;", 1, (byte) 22), new w52(1, qx7Var5.m9028e(fk7.m3566a(ul5.class), null, null), ul5.class, "disableTree", "disableTree(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 23));
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                qx7 qx7Var6 = (qx7) obj;
                qx7Var6.getClass();
                ((by5) obj2).getClass();
                return new nx1((gv1) qx7Var6.m9028e(fk7.m3566a(gv1.class), null, null));
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                qx7 qx7Var7 = (qx7) obj;
                return new c22((tx9) qx7Var7.m9028e(fk7.m3566a(tx9.class), null, null), (id0) qx7Var7.m9028e(fk7.m3566a(id0.class), null, null), (nx1) qx7Var7.m9028e(fk7.m3566a(nx1.class), null, null), new h84((C0249gn) ml1.m7219g(qx7Var7, (by5) obj2, C0249gn.class, null, null), (byte) 0));
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return (op7) ml1.m7219g((qx7) obj, (by5) obj2, c22.class, null, null);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                qx7 qx7Var8 = (qx7) obj;
                nn1 nn1Var = null;
                return new q12((c22) qx7Var8.m9028e(fk7.m3566a(c22.class), null, null), new C0649rg(((C0331ix) qx7Var8.m9028e(fk7.m3566a(C0331ix.class), null, null)).f15326b ? (C0552ov) qx7Var8.m9028e(fk7.m3566a(C0552ov.class), null, null) : null, (r42) ml1.m7219g(qx7Var8, (by5) obj2, r42.class, null, null), (C0249gn) qx7Var8.m9028e(fk7.m3566a(C0249gn.class), null, null), nn1Var, (byte) 6));
            case 9:
                ((qx7) obj).getClass();
                ((by5) obj2).getClass();
                f22 f22Var = p92.f26968a;
                return b12.f1947k;
            case 10:
                qx7 qx7Var9 = (qx7) obj;
                qx7Var9.getClass();
                ((by5) obj2).getClass();
                return new xs7((PlaylistMetadataDatabase) qx7Var9.m9028e(fk7.m3566a(PlaylistMetadataDatabase.class), null, null));
            case 11:
                qx7 qx7Var10 = (qx7) obj;
                qx7Var10.getClass();
                ((by5) obj2).getClass();
                return new ts7((PlaylistMetadataDatabase) qx7Var10.m9028e(fk7.m3566a(PlaylistMetadataDatabase.class), null, null));
            case 12:
                return new C0331ix(zl5.m13005E(new C0663ru(nl8.m7640M0("https://beta.laneapi.com/", '/'), r00.m9108q0(new String[]{"development", "staging", "test"}), false), new C0663ru("https://rubeta.laneapi.com", r00.m9108q0(new String[]{"development", "staging", "test"}), true)), true);
            case 13:
                qx7 qx7Var11 = (qx7) obj;
                qx7Var11.getClass();
                ((by5) obj2).getClass();
                return new fs7((PlaylistMetadataDatabase) qx7Var11.m9028e(fk7.m3566a(PlaylistMetadataDatabase.class), null, null));
            case 14:
                qx7 qx7Var12 = (qx7) obj;
                qx7Var12.getClass();
                ((by5) obj2).getClass();
                return new oc3(new d54(2, qx7Var12.m9028e(fk7.m3566a(qv2.class), null, null), qv2.class, "exchange", "exchange(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 4), new d54(2, qx7Var12.m9028e(fk7.m3566a(id0.class), null, null), id0.class, "loginWithFirebaseToken", "loginWithFirebaseToken(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 5));
            case 15:
                qx7 qx7Var13 = (qx7) obj;
                C0552ov c0552ov = ((C0331ix) ml1.m7219g(qx7Var13, (by5) obj2, C0331ix.class, null, null)).f15326b ? (C0552ov) qx7Var13.m9028e(fk7.m3566a(C0552ov.class), null, null) : null;
                return ni0.m7553i0((c0552ov == null || (lo2Var2 = c0552ov.f26302B) == null) ? new iw1(iz1.m5375y(((C0133dh) qx7Var13.m9028e(fk7.m3566a(C0133dh.class), null, null)).f6153c), b3) : new f94(lo2Var2, (byte) 0), (zo1) qx7Var13.m9028e(fk7.m3566a(zo1.class), null, m94.f21063a), de7Var, Boolean.valueOf((c0552ov == null || (lo2Var = c0552ov.f26302B) == null || !((C0440lu) lo2Var.getValue()).m6992a()) ? false : true));
            case 16:
                qx7 qx7Var14 = (qx7) obj;
                return new is7((PlaylistMetadataDatabase) qx7Var14.m9028e(fk7.m3566a(PlaylistMetadataDatabase.class), null, null), new C0455m8((id0) ml1.m7219g(qx7Var14, (by5) obj2, id0.class, null, null), qx7Var14, b4 == true ? 1 : 0, (byte) 6));
            case 17:
                qx7 qx7Var15 = (qx7) obj;
                id0 id0Var3 = (id0) ml1.m7219g(qx7Var15, (by5) obj2, id0.class, null, null);
                return new rp5((is7) qx7Var15.m9028e(fk7.m3566a(is7.class), null, null), (ts7) qx7Var15.m9028e(fk7.m3566a(ts7.class), null, null), new d54(2, qx7Var15.m9028e(fk7.m3566a(zg5.class), null, null), zg5.class, "isDownloaded", "isDownloaded(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 6), id0Var3.f14322p, new g84(id0Var3, (byte) 7));
            case 18:
                qx7 qx7Var16 = (qx7) obj;
                qx7Var16.getClass();
                ((by5) obj2).getClass();
                return new vr7((ActivityDatabase) qx7Var16.m9028e(fk7.m3566a(ActivityDatabase.class), null, null));
            case 19:
                qx7 qx7Var17 = (qx7) obj;
                qx7Var17.getClass();
                ((by5) obj2).getClass();
                return new os7((PersonalWaveDatabase) qx7Var17.m9028e(fk7.m3566a(PersonalWaveDatabase.class), null, null));
            case 20:
                qx7 qx7Var18 = (qx7) obj;
                qx7Var18.getClass();
                ((by5) obj2).getClass();
                return new qs7((PlaybackDatabase) qx7Var18.m9028e(fk7.m3566a(PlaybackDatabase.class), null, null));
            case 21:
                qx7 qx7Var19 = (qx7) obj;
                return new id0((tx9) qx7Var19.m9028e(fk7.m3566a(tx9.class), null, null), (gv1) qx7Var19.m9028e(fk7.m3566a(gv1.class), null, null), (aw1) qx7Var19.m9028e(fk7.m3566a(aw1.class), null, null), (rx1) qx7Var19.m9028e(fk7.m3566a(rx1.class), null, null), (vr7) qx7Var19.m9028e(fk7.m3566a(vr7.class), null, null), (C0316ih) qx7Var19.m9028e(fk7.m3566a(C0316ih.class), null, null), new h84((C0249gn) ml1.m7219g(qx7Var19, (by5) obj2, C0249gn.class, null, null), (byte) 1), (zo1) qx7Var19.m9028e(fk7.m3566a(zo1.class), null, m94.f21063a), new f84(qx7Var19, b2), new p84(qx7Var19, b5 == true ? 1 : 0, (byte) 2));
            case 22:
                qx7 qx7Var20 = (qx7) obj;
                qx7Var20.getClass();
                ((by5) obj2).getClass();
                return new td0((tx9) qx7Var20.m9028e(fk7.m3566a(tx9.class), null, null), (id0) qx7Var20.m9028e(fk7.m3566a(id0.class), null, null));
            case 23:
                qx7 qx7Var21 = (qx7) obj;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                km3 km3Var = (km3) qx7Var21.m9028e(fk7.m3566a(km3.class), null, null);
                if (!ul8.m10754R("https://beta.laneapi.com/", "/", false)) {
                    fr2.m3619r("Base URL needs to end with /");
                    return null;
                }
                if (ul8.m10761Y("https://beta.laneapi.com/", "http", false) || ul8.m10761Y("https://beta.laneapi.com/", "https", false)) {
                    return new ia4(km3Var, xb1.m12073x0(xb1.m12040T0(linkedHashSet), zl5.m13004D(new n22())));
                }
                fr2.m3619r("Expected URL scheme 'http' or 'https' was not found");
                return null;
            case 24:
                qx7 qx7Var22 = (qx7) obj;
                qx7Var22.getClass();
                ((by5) obj2).getClass();
                return new rn5((tx9) qx7Var22.m9028e(fk7.m3566a(tx9.class), null, null), (id0) qx7Var22.m9028e(fk7.m3566a(id0.class), null, null));
            case 25:
                qx7 qx7Var23 = (qx7) obj;
                qx7Var23.getClass();
                ((by5) obj2).getClass();
                return new id7((tx9) qx7Var23.m9028e(fk7.m3566a(tx9.class), null, null), (id0) qx7Var23.m9028e(fk7.m3566a(id0.class), null, null));
            case 26:
                ((qx7) obj).getClass();
                ((by5) obj2).getClass();
                co8 co8VarM6133c = ka5.m6133c();
                f22 f22Var2 = p92.f26968a;
                return iz1.m5358e(x11.m11770E(co8VarM6133c, sv4.f32931a.f10964n));
            case 27:
                qx7 qx7Var24 = (qx7) obj;
                qx7Var24.getClass();
                ((by5) obj2).getClass();
                Class<id7> cls = id7.class;
                return new ad7((zo1) qx7Var24.m9028e(fk7.m3566a(zo1.class), null, m94.f21063a), ((id0) qx7Var24.m9028e(fk7.m3566a(id0.class), null, null)).f14322p, new C0056bf(3, qx7Var24.m9028e(fk7.m3566a(id7.class), null, null), cls, "register", "register(Lcom/skiy/lane/presence/PresenceAuthIdentity;Lcom/skiy/lane/push/PushDeviceRegistration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 8), new vi3(0, qx7Var24.m9028e(fk7.m3566a(rn5.class), null, null), rn5.class, "invalidate", "invalidate()V", 0, (byte) 6), new f84(qx7Var24, (byte) 14), new C0056bf(3, qx7Var24.m9028e(fk7.m3566a(id7.class), null, null), cls, "unregister", "unregister(Lcom/skiy/lane/presence/PresenceAuthIdentity;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 9));
            case 28:
                qx7 qx7Var25 = (qx7) obj;
                return new C0408kz((zo1) qx7Var25.m9028e(fk7.m3566a(zo1.class), null, m94.f21063a), new w52(1, qx7Var25.m9028e(fk7.m3566a(id0.class), null, null), id0.class, "loadTokenFromStorage", "loadTokenFromStorage(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 24), new xh2((ad7) ml1.m7219g(qx7Var25, (by5) obj2, ad7.class, null, null), b2));
            default:
                qx7 qx7Var26 = (qx7) obj;
                se7 se7Var = ((id0) ml1.m7219g(qx7Var26, (by5) obj2, id0.class, null, null)).f14322p;
                z90 z90Var = new z90(se7Var, (byte) 9);
                zo1 zo1Var = (zo1) qx7Var26.m9028e(fk7.m3566a(zo1.class), null, m94.f21063a);
                t07 t07Var = (t07) se7Var.f32186i.getValue();
                return ni0.m7553i0(z90Var, zo1Var, de7Var, t07Var != null ? t07Var.f33184a : null);
        }
    }
}
