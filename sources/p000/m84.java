package p000;

import android.content.Context;
import com.skiy.lane.LaneApp;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m84 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f21009i;

    public /* synthetic */ m84(byte b) {
        this.f21009i = b;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f21009i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                qx7 qx7Var = (qx7) obj;
                return new ya2((zo1) qx7Var.m9028e(fk7.m3566a(zo1.class), null, m94.f21063a), (z02) qx7Var.m9028e(fk7.m3566a(z02.class), null, null), ((id0) qx7Var.m9028e(fk7.m3566a(id0.class), null, null)).f14322p, new w52(1, (ig9) ml1.m7219g(qx7Var, (by5) obj2, ig9.class, null, null), vv6.class, "premiumAccess", "premiumAccess(Lcom/skiy/lane/data/repository/UserRepository;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1, (byte) 27));
            case 1:
                qx7 qx7Var2 = (qx7) obj;
                zg5 zg5Var = (zg5) ml1.m7219g(qx7Var2, (by5) obj2, zg5.class, null, null);
                id0 id0Var = (id0) qx7Var2.m9028e(fk7.m3566a(id0.class), null, null);
                ya2 ya2Var = (ya2) qx7Var2.m9028e(fk7.m3566a(ya2.class), null, null);
                Context context = (Context) qx7Var2.m9028e(fk7.m3566a(Context.class), null, null);
                kg8 kg8Var = (kg8) qx7Var2.m9028e(fk7.m3566a(kg8.class), null, m94.f21066d);
                return new r39(new d54(2, zg5Var, zg5.class, "isDownloaded", "isDownloaded(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 9), new C0404kv(zg5Var, (fa0) qx7Var2.m9028e(fk7.m3566a(fa0.class), null, null), null, (byte) 3), new d54(2, zg5Var, zg5.class, "removeDownload", "removeDownload(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 10), (zo1) qx7Var2.m9028e(fk7.m3566a(zo1.class), null, m94.f21063a), id0Var.f14322p, new g84(id0Var, (byte) 5), new f84(qx7Var2, (byte) 13), (is7) qx7Var2.m9028e(fk7.m3566a(is7.class), null, null), new w52(1, ya2Var, ya2.class, "authorizeDownload", "authorizeDownload(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 28), new vi3(0, ya2Var, ya2.class, "show", "show()V", 0, (byte) 8), new u84(context, kg8Var, null, (byte) 0));
            case 2:
                qx7 qx7Var3 = (qx7) obj;
                zg5 zg5Var2 = (zg5) ml1.m7219g(qx7Var3, (by5) obj2, zg5.class, null, null);
                id0 id0Var2 = (id0) qx7Var3.m9028e(fk7.m3566a(id0.class), null, null);
                ya2 ya2Var2 = (ya2) qx7Var3.m9028e(fk7.m3566a(ya2.class), null, null);
                Context context2 = (Context) qx7Var3.m9028e(fk7.m3566a(Context.class), null, null);
                kg8 kg8Var2 = (kg8) qx7Var3.m9028e(fk7.m3566a(kg8.class), null, m94.f21066d);
                return new bj6(new d54(2, zg5Var2, zg5.class, "isDownloaded", "isDownloaded(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 11), new v22(zg5Var2, (fa0) qx7Var3.m9028e(fk7.m3566a(fa0.class), null, null), null), new d54(2, zg5Var2, zg5.class, "removeDownload", "removeDownload(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 12), (ts7) qx7Var3.m9028e(fk7.m3566a(ts7.class), null, null), (zo1) qx7Var3.m9028e(fk7.m3566a(zo1.class), null, m94.f21063a), id0Var2.f14322p, new g84(id0Var2, (byte) 0), new f84(qx7Var3, (byte) 1), new w52(1, ya2Var2, ya2.class, "authorizeDownload", "authorizeDownload(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 29), new vi3(0, ya2Var2, ya2.class, "show", "show()V", 0, (byte) 9), new u84(context2, kg8Var2, null, (byte) 1), new f84(qx7Var3, (byte) 2));
            case 3:
                qx7 qx7Var4 = (qx7) obj;
                id0 id0Var3 = (id0) ml1.m7219g(qx7Var4, (by5) obj2, id0.class, null, null);
                fa0 fa0Var = (fa0) qx7Var4.m9028e(fk7.m3566a(fa0.class), null, null);
                tx9 tx9Var = (tx9) qx7Var4.m9028e(fk7.m3566a(tx9.class), null, null);
                kg8 kg8Var3 = (kg8) qx7Var4.m9028e(fk7.m3566a(kg8.class), null, m94.f21065c);
                zg5 zg5Var3 = (zg5) qx7Var4.m9028e(fk7.m3566a(zg5.class), null, null);
                v84 v84Var = new v84(1, id0Var3, ld0.class, "authorizationForSession", "authorizationForSession(Lcom/skiy/lane/data/repository/AuthRepository;Ljava/lang/String;)Ljava/lang/String;", 1, (byte) 0);
                return new l58(tx9Var, kg8Var3, new f84(qx7Var4, (byte) 11), new g84(id0Var3, (byte) 4), zg5Var3, new f84(qx7Var4, (byte) 12), fa0Var.f9062g, new v84(1, fa0Var, fa0.class, "loadForPlayback", "loadForPlayback(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 1), ((C0552ov) qx7Var4.m9028e(fk7.m3566a(C0552ov.class), null, null)).f26301A, v84Var);
            case 4:
                qx7 qx7Var5 = (qx7) obj;
                qx7Var5.getClass();
                ((by5) obj2).getClass();
                zo1 zo1Var = (zo1) qx7Var5.m9028e(fk7.m3566a(zo1.class), null, m94.f21063a);
                id0 id0Var4 = (id0) qx7Var5.m9028e(fk7.m3566a(id0.class), null, null);
                rm6 rm6Var = new rm6(zo1Var, new C0389kg((l58) qx7Var5.m9028e(fk7.m3566a(l58.class), null, null), null, (byte) 4), new fc0(id0Var4, (byte) 5));
                e65.m2776G(zo1Var, null, null, new tw3(id0Var4, rm6Var, null, (byte) 5), 3);
                return rm6Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                qx7 qx7Var6 = (qx7) obj;
                ig9 ig9Var = (ig9) ml1.m7219g(qx7Var6, (by5) obj2, ig9.class, null, null);
                return new dw6((zo1) qx7Var6.m9028e(fk7.m3566a(zo1.class), null, m94.f21063a), ((id0) qx7Var6.m9028e(fk7.m3566a(id0.class), null, null)).f14322p, new w52(1, ig9Var, ig9.class, "getCachedCurrentUser", "getCachedCurrentUser(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 25), new w52(1, ig9Var, ig9.class, "syncCurrentAccount", "syncCurrentAccount$Lane_shared(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 26), (jx1) qx7Var6.m9028e(fk7.m3566a(jx1.class), null, null), new v44((byte) 15));
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                qx7 qx7Var7 = (qx7) obj;
                qx7Var7.getClass();
                ((by5) obj2).getClass();
                return new pn7((wo6) qx7Var7.m9028e(fk7.m3566a(wo6.class), null, null), (C0866xb) qx7Var7.m9028e(fk7.m3566a(C0866xb.class), null, null));
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                qx7 qx7Var8 = (qx7) obj;
                qx7Var8.getClass();
                ((by5) obj2).getClass();
                return new a62(new bm3((km3) qx7Var8.m9028e(fk7.m3566a(km3.class), null, m94.f21064b)), new f84(qx7Var8, (byte) 3));
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                qx7 qx7Var9 = (qx7) obj;
                ja6 ja6Var = (ja6) ml1.m7219g(qx7Var9, (by5) obj2, ja6.class, null, null);
                xh7 xh7Var = (xh7) qx7Var9.m9028e(fk7.m3566a(xh7.class), null, null);
                fh3 fh3Var = (fh3) qx7Var9.m9028e(fk7.m3566a(fh3.class), null, null);
                xq2 xq2Var = (xq2) qx7Var9.m9028e(fk7.m3566a(xq2.class), null, null);
                f11 f11VarM3814c = fy5.m3814c(-1, 6, null);
                cl8 cl8Var = m94.f21063a;
                zo1 zo1Var2 = (zo1) qx7Var9.m9028e(fk7.m3566a(zo1.class), null, cl8Var);
                l86 l86Var = new l86((l58) qx7Var9.m9028e(fk7.m3566a(l58.class), null, null), (p86) qx7Var9.m9028e(fk7.m3566a(p86.class), null, null), (kg8) qx7Var9.m9028e(fk7.m3566a(kg8.class), null, m94.f21065c), (zo1) qx7Var9.m9028e(fk7.m3566a(zo1.class), null, cl8Var), (C0715t8) qx7Var9.m9028e(fk7.m3566a(C0715t8.class), null, null), (os7) qx7Var9.m9028e(fk7.m3566a(os7.class), null, null), (qs7) qx7Var9.m9028e(fk7.m3566a(qs7.class), null, null), (pn7) qx7Var9.m9028e(fk7.m3566a(pn7.class), null, null), (c82) qx7Var9.m9028e(fk7.m3566a(c82.class), null, null), new s60(xh7Var, null, (byte) 2), new C0934z5(fh3Var, null, (byte) 5), new pt3(f11VarM3814c, (byte) 5), (kg8) qx7Var9.m9028e(fk7.m3566a(kg8.class), null, m94.f21066d));
                e65.m2776G(zo1Var2, null, null, new tw3(ja6Var, l86Var, null, (byte) 6), 3);
                e65.m2776G(zo1Var2, null, null, new zs0((Object) xq2Var, (Object) f11VarM3814c, (Object) l86Var, (nn1) null, (byte) 6, false), 3);
                return l86Var;
            case 9:
                qx7 qx7Var10 = (qx7) obj;
                qx7Var10.getClass();
                ((by5) obj2).getClass();
                return new it7((id0) qx7Var10.m9028e(fk7.m3566a(id0.class), null, null), (ig9) qx7Var10.m9028e(fk7.m3566a(ig9.class), null, null), (gs1) qx7Var10.m9028e(fk7.m3566a(gs1.class), null, null), (t17) qx7Var10.m9028e(fk7.m3566a(t17.class), null, null), (i17) qx7Var10.m9028e(fk7.m3566a(i17.class), null, null), (l86) qx7Var10.m9028e(fk7.m3566a(l86.class), null, null), (C0715t8) qx7Var10.m9028e(fk7.m3566a(C0715t8.class), null, null), (pg7) qx7Var10.m9028e(fk7.m3566a(pg7.class), null, null), ((C0331ix) qx7Var10.m9028e(fk7.m3566a(C0331ix.class), null, null)).f15326b ? (C0552ov) qx7Var10.m9028e(fk7.m3566a(C0552ov.class), null, null) : null, (dw6) qx7Var10.m9028e(fk7.m3566a(dw6.class), null, null), (ly6) qx7Var10.m9028e(fk7.m3566a(ly6.class), null, null), (ck0) qx7Var10.m9028e(fk7.m3566a(ck0.class), null, null), (C0408kz) qx7Var10.m9028e(fk7.m3566a(C0408kz.class), null, null));
            case 10:
                qx7 qx7Var11 = (qx7) obj;
                qx7Var11.getClass();
                ((by5) obj2).getClass();
                return new uz4((ig9) qx7Var11.m9028e(fk7.m3566a(ig9.class), null, null), (id0) qx7Var11.m9028e(fk7.m3566a(id0.class), null, null), (l86) qx7Var11.m9028e(fk7.m3566a(l86.class), null, null), (t17) qx7Var11.m9028e(fk7.m3566a(t17.class), null, null), (fh3) qx7Var11.m9028e(fk7.m3566a(fh3.class), null, null), (rn5) qx7Var11.m9028e(fk7.m3566a(rn5.class), null, null), (r69) qx7Var11.m9028e(fk7.m3566a(r69.class), null, null), (kg8) qx7Var11.m9028e(fk7.m3566a(kg8.class), null, m94.f21066d), (dw6) qx7Var11.m9028e(fk7.m3566a(dw6.class), null, null), (l57) qx7Var11.m9028e(fk7.m3566a(l57.class), null, null));
            case 11:
                qx7 qx7Var12 = (qx7) obj;
                qx7Var12.getClass();
                ((by5) obj2).getClass();
                C0625qu c0625qu = (C0625qu) qx7Var12.m9028e(fk7.m3566a(C0625qu.class), null, null);
                se7 se7Var = ((id0) qx7Var12.m9028e(fk7.m3566a(id0.class), null, null)).f14322p;
                kg8 kg8Var4 = (kg8) qx7Var12.m9028e(fk7.m3566a(kg8.class), null, m94.f21066d);
                rg2 rg2Var = new rg2((gv1) qx7Var12.m9028e(fk7.m3566a(gv1.class), null, null), (byte) 7);
                zi2 zi2Var = (zi2) qx7Var12.m9028e(fk7.m3566a(zi2.class), null, null);
                lo2 lo2Var = ((C0552ov) qx7Var12.m9028e(fk7.m3566a(C0552ov.class), null, null)).f26301A;
                v44 v44Var = new v44((byte) 12);
                eo1 eo1Var = new eo1((Context) qx7Var12.m9028e(fk7.m3566a(Context.class), null, null), (nn1) null, (byte) 12);
                tn2 tn2Var = tn2.f34412i;
                v01 v01Var = v01.f36342i;
                b61 b61Var = new b61(eo1Var, tn2Var, -2, v01Var);
                hg2 hg2Var = new hg2(new td2((byte) 8), new e60(0, ya1.f41589i, ya1.class, "now", "now()Lkotlin/time/Instant;", 0, (byte) 25), null);
                int i = cy2.f5261a;
                return new el2(c0625qu, se7Var, kg8Var4, rg2Var, zi2Var, lo2Var, v44Var, iz1.m5373w(new d81(hg2Var, b61Var, tn2Var, -2, v01Var)), (c82) qx7Var12.m9028e(fk7.m3566a(c82.class), null, null));
            case 12:
                qx7 qx7Var13 = (qx7) obj;
                return new dg2(new C0731to((Context) ml1.m7219g(qx7Var13, (by5) obj2, Context.class, null, null), (byte) 1), ((C0663ru) xb1.m12058i0(((C0331ix) qx7Var13.m9028e(fk7.m3566a(C0331ix.class), null, null)).f15325a)).f31136a);
            case 13:
                qx7 qx7Var14 = (qx7) obj;
                zg5 zg5Var4 = (zg5) ml1.m7219g(qx7Var14, (by5) obj2, zg5.class, null, null);
                id0 id0Var5 = (id0) qx7Var14.m9028e(fk7.m3566a(id0.class), null, null);
                kg8 kg8Var5 = (kg8) qx7Var14.m9028e(fk7.m3566a(kg8.class), null, m94.f21066d);
                lo2 lo2Var2 = ((C0552ov) qx7Var14.m9028e(fk7.m3566a(C0552ov.class), null, null)).f26301A;
                Context context3 = (Context) qx7Var14.m9028e(fk7.m3566a(Context.class), null, null);
                dg2 dg2Var = (dg2) qx7Var14.m9028e(fk7.m3566a(dg2.class), null, null);
                return new zi2(iz1.m5358e(((zo1) qx7Var14.m9028e(fk7.m3566a(zo1.class), null, m94.f21063a)).mo672f().mo88J(p92.f26968a.mo818b0(1))), new C0618qn(kg8Var5, id0Var5, lo2Var2, (byte) 17), new r60(4, zg5Var4, zg5.class, "echoSoundtrack", "echoSoundtrack(ILcom/skiy/lane/presence/PresenceAuthIdentity;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 3), new n84(zg5Var4, null, (byte) 0), new gm2(5, zg5Var4, zg5.class, "cacheEchoTrack", "cacheEchoTrack(Ljava/lang/String;Lcom/skiy/lane/data/model/TrackStreamingResult;Lcom/skiy/lane/presence/PresenceAuthIdentity;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 1), new r60(4, zg5Var4, zg5.class, "pruneEchoTracks", "pruneEchoTracks(Ljava/util/List;Lcom/skiy/lane/presence/PresenceAuthIdentity;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 4), new tw3(context3, null, (byte) 3), new fc0(id0Var5, (byte) 4), new o84(dg2Var, zg5Var4, null), new gm2(5, dg2Var, dg2.class, "write", "write(Lcom/skiy/lane/presence/PresenceAuthIdentity;Lcom/skiy/lane/data/model/EchoReport;Lcom/skiy/lane/ui/screens/echo/PreparedEchoSoundtrack;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 2));
            case 14:
                qx7 qx7Var15 = (qx7) obj;
                return new dj2(new f84(qx7Var15, (byte) 16), new fc0((id0) ml1.m7219g(qx7Var15, (by5) obj2, id0.class, null, null), (byte) 6));
            case 15:
                qx7 qx7Var16 = (qx7) obj;
                return new cb0((fa0) qx7Var16.m9028e(fk7.m3566a(fa0.class), null, null), new w52(1, (ig9) ml1.m7219g(qx7Var16, (by5) obj2, ig9.class, null, null), vv6.class, "premiumAccess", "premiumAccess(Lcom/skiy/lane/data/repository/UserRepository;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1, (byte) 16), ((id0) qx7Var16.m9028e(fk7.m3566a(id0.class), null, null)).f14322p);
            case 16:
                qx7 qx7Var17 = (qx7) obj;
                qx7Var17.getClass();
                ((by5) obj2).getClass();
                return new z02((tx9) qx7Var17.m9028e(fk7.m3566a(tx9.class), null, null), (id0) qx7Var17.m9028e(fk7.m3566a(id0.class), null, null));
            case 17:
                qx7 qx7Var18 = (qx7) obj;
                qx7Var18.getClass();
                ((by5) obj2).getClass();
                return new p12((tx9) qx7Var18.m9028e(fk7.m3566a(tx9.class), null, null), (id0) qx7Var18.m9028e(fk7.m3566a(id0.class), null, null));
            case 18:
                qx7 qx7Var19 = (qx7) obj;
                qx7Var19.getClass();
                ((by5) obj2).getClass();
                gv1 gv1Var = (gv1) qx7Var19.m9028e(fk7.m3566a(gv1.class), null, null);
                return new jv1(gv1Var);
            case 19:
                int i2 = LaneApp.f4863j;
                ((qx7) obj).getClass();
                ((by5) obj2).getClass();
                return new ph0();
            case 20:
                k93 k93Var = (k93) obj;
                ((Integer) obj2).getClass();
                k93Var.m6065c0(-2101075894);
                zy0 zy0Var = zy0.f44072a;
                WeakHashMap weakHashMap = nn9.f24117w;
                do4 do4Var = new do4(s05.m9513l(k93Var).f24129l, 48);
                k93Var.m6090p(false);
                return do4Var;
            case 21:
                ((Integer) obj2).intValue();
                return new pd3(ds7.m2487f(1));
            case 22:
                mg4 mg4Var = (mg4) obj2;
                return zl5.m13005E(Integer.valueOf(mg4Var.f22182d.f9354b.m4727h()), Integer.valueOf(mg4Var.f22182d.f9355c.m4727h()));
            case 23:
                yi4 yi4Var = (yi4) obj2;
                return zl5.m13005E(Integer.valueOf(yi4Var.m12644h()), Integer.valueOf(yi4Var.m12645i()));
            case 24:
                Map mapMo207d = ((cj4) obj2).mo207d();
                if (mapMo207d.isEmpty()) {
                    return null;
                }
                return mapMo207d;
            case 25:
                ((Integer) obj2).getClass();
                return ov6.m8178f(-83025219, (k93) obj, false);
            case 26:
                ((Integer) obj2).getClass();
                rk4.m9313d(i15.m4828F(1), (k93) obj);
                return dc9Var;
            case 27:
                ((Integer) obj2).getClass();
                qm4.m8771b(i15.m4828F(1), (k93) obj);
                return dc9Var;
            case 28:
                ((Integer) obj2).getClass();
                qm4.m8777h(i15.m4828F(1), (k93) obj);
                return dc9Var;
            default:
                ((Integer) obj2).getClass();
                return ov6.m8178f(-1305863921, (k93) obj, false);
        }
    }

    public /* synthetic */ m84(int i, byte b) {
        this.f21009i = b;
    }
}
