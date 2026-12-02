package p000;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.textclassifier.TextClassifier;
import com.skiy.lane.push.LaneFirebaseMessagingService;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tw3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f34764m;

    /* JADX INFO: renamed from: n */
    public boolean f34765n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f34766o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f34767p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tw3(Object obj, Object obj2, boolean z, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f34764m = b;
        this.f34765n = z;
        this.f34766o = obj;
        this.f34767p = obj2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f34764m;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 1:
                return ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                return ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                return ((tw3) mo6u((nn1) obj2, (jj2) obj)).mo7w(dc9Var);
            case 4:
                return ((tw3) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 9:
                ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 10:
                return ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 11:
                ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 12:
                ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 13:
                ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 14:
                return ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 15:
                ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 16:
                return ((tw3) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 17:
                return ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 18:
                ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 19:
                return ((tw3) mo6u((nn1) obj2, (dl5) obj)).mo7w(dc9Var);
            case 20:
                return ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 21:
                return ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 22:
                return ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 23:
                return ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 24:
                return ((tw3) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 25:
                return ((tw3) mo6u((nn1) obj2, (oq9) obj)).mo7w(dc9Var);
            case 26:
                return ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 27:
                return ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 28:
                return ((tw3) mo6u((nn1) obj2, (qs7) obj)).mo7w(dc9Var);
            default:
                return ((tw3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f34764m;
        Object obj2 = this.f34767p;
        switch (b) {
            case 0:
                return new tw3((t17) this.f34766o, (vw3) obj2, nn1Var, (byte) 0);
            case 1:
                return new tw3((l34) this.f34766o, (y73) obj2, nn1Var, (byte) 1);
            case 2:
                return new tw3((z44) this.f34766o, (String) obj2, nn1Var, (byte) 2);
            case 3:
                tw3 tw3Var = new tw3((Context) obj2, nn1Var, (byte) 3);
                tw3Var.f34766o = obj;
                return tw3Var;
            case 4:
                tw3 tw3Var2 = new tw3((qx7) obj2, nn1Var, (byte) 4);
                tw3Var2.f34766o = obj;
                return tw3Var2;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new tw3((id0) this.f34766o, (rm6) obj2, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new tw3((ja6) this.f34766o, (l86) obj2, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new tw3((C0133dh) this.f34766o, (C0552ov) obj2, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new tw3((LaneFirebaseMessagingService) this.f34766o, (hm7) obj2, nn1Var, (byte) 8);
            case 9:
                return new tw3((C0723tg) this.f34766o, (w73) obj2, this.f34765n, nn1Var, (byte) 9);
            case 10:
                return new tw3((rt6) this.f34766o, (l12) obj2, nn1Var, (byte) 10);
            case 11:
                return new tw3((lj4) this.f34766o, (C0314ie) obj2, nn1Var, (byte) 11);
            case 12:
                return new tw3((b89) this.f34766o, (w73) obj2, this.f34765n, nn1Var, (byte) 12);
            case 13:
                return new tw3((an4) this.f34766o, (ef5) obj2, this.f34765n, nn1Var, (byte) 13);
            case 14:
                return new tw3((id4) this.f34766o, (hd4) obj2, nn1Var, (byte) 14);
            case 15:
                return new tw3((ep3) this.f34766o, (uz4) obj2, nn1Var, (byte) 15);
            case 16:
                tw3 tw3Var3 = new tw3((r69) obj2, nn1Var, (byte) 16);
                tw3Var3.f34766o = obj;
                return tw3Var3;
            case 17:
                return new tw3((uz4) this.f34766o, (rn5) obj2, nn1Var, (byte) 17);
            case 18:
                return new tw3((kg8) this.f34766o, (ic5) obj2, nn1Var, (byte) 18);
            case 19:
                tw3 tw3Var4 = new tw3((al5) obj2, nn1Var, (byte) 19);
                tw3Var4.f34766o = obj;
                return tw3Var4;
            case 20:
                return new tw3((ul5) this.f34766o, (vl5) obj2, nn1Var, (byte) 20);
            case 21:
                return new tw3((u55) this.f34766o, (m83) obj2, nn1Var, (byte) 21);
            case 22:
                tw3 tw3Var5 = new tw3((f11) obj2, nn1Var, (byte) 22);
                tw3Var5.f34766o = obj;
                return tw3Var5;
            case 23:
                return new tw3((rn5) this.f34766o, (jo5) obj2, nn1Var, (byte) 23);
            case 24:
                tw3 tw3Var6 = new tw3((jo5) obj2, nn1Var, (byte) 24);
                tw3Var6.f34766o = obj;
                return tw3Var6;
            case 25:
                tw3 tw3Var7 = new tw3((gv5) obj2, nn1Var, (byte) 25);
                tw3Var7.f34766o = obj;
                return tw3Var7;
            case 26:
                return new tw3((m83) this.f34766o, (ez5) obj2, nn1Var, (byte) 26);
            case 27:
                return new tw3((TextClassifier) this.f34766o, (m83) obj2, nn1Var, (byte) 27);
            case 28:
                tw3 tw3Var8 = new tw3((g76) obj2, nn1Var, (byte) 28);
                tw3Var8.f34766o = obj;
                return tw3Var8;
            default:
                return new tw3((l86) this.f34766o, (String) obj2, nn1Var, (byte) 29);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v45, types: [p34] */
    /* JADX WARN: Type inference failed for: r1v47, types: [p34] */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v55 */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objM3733T;
        Object objMo37c;
        Object objM372g;
        Object objM3733T2;
        Object objMo3268s;
        byte b = this.f34764m;
        ?? r1 = 2;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        Object obj2 = this.f34767p;
        switch (b) {
            case 0:
                boolean z = this.f34765n;
                if (z) {
                    if (z) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                qe7 qe7Var = ((t17) this.f34766o).f33239l;
                sw3 sw3Var = new sw3((vw3) obj2, (byte) 1);
                this.f34765n = true;
                qe7Var.f28695i.mo418a(sw3Var, this);
                return ap1Var;
            case 1:
                l34 l34Var = (l34) this.f34766o;
                ThreadLocal threadLocal = l34Var.f19039b;
                boolean z2 = this.f34765n;
                try {
                    if (z2) {
                        if (!z2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                        objM3733T = obj;
                        te5 te5Var = (te5) objM3733T;
                        threadLocal.set(Boolean.FALSE);
                        return te5Var;
                    }
                    yy4.m12769w(obj);
                    Object obj3 = threadLocal.get();
                    Boolean bool = Boolean.TRUE;
                    if (z14.m12812k(obj3, bool)) {
                        fr2.m3619r("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool);
                    ev6 ev6Var = l34Var.f19040c;
                    C0946zh c0946zh = new C0946zh((byte) 3, (nn1) null, (y73) obj2);
                    this.f34765n = true;
                    objM3733T = fy4.m3733T(ev6Var, c0946zh, this);
                    if (objM3733T == ap1Var) {
                        return ap1Var;
                    }
                    te5 te5Var2 = (te5) objM3733T;
                    threadLocal.set(Boolean.FALSE);
                    return te5Var2;
                } catch (Throwable th) {
                    threadLocal.set(Boolean.FALSE);
                    throw th;
                }
            case 2:
                boolean z3 = this.f34765n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ep3 ep3Var = ((z44) this.f34766o).f42843a;
                String strM12889a = z44.m12889a((String) obj2);
                this.f34765n = true;
                Object objM2782O = e65.m2782O((so1) ep3Var.f8167k, new C0653rk(ep3Var, strM12889a, null, (byte) 1), this);
                if (objM2782O != ap1Var) {
                    objM2782O = dc9Var;
                }
                return objM2782O == ap1Var ? ap1Var : dc9Var;
            case 3:
                jj2 jj2Var = (jj2) this.f34766o;
                boolean z4 = this.f34765n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                xh2 xh2Var = new xh2(jj2Var, (byte) 18);
                this.f34766o = null;
                this.f34765n = true;
                Object objM4113b = gj2.m4113b((Context) obj2, jj2Var, xh2Var, this);
                return objM4113b == ap1Var ? ap1Var : objM4113b;
            case 4:
                String str = (String) this.f34766o;
                boolean z5 = this.f34765n;
                if (z5) {
                    if (z5) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                bj6 bj6Var = (bj6) ((qx7) obj2).m9028e(fk7.m3566a(bj6.class), null, null);
                this.f34766o = null;
                this.f34765n = true;
                Object objM2782O2 = e65.m2782O(bj6Var.f2749m, new h86(bj6Var, str, (nn1) null, (byte) 7), this);
                return objM2782O2 == ap1Var ? ap1Var : objM2782O2;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                boolean z6 = this.f34765n;
                if (z6) {
                    if (z6) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                id0 id0Var = (id0) this.f34766o;
                se7 se7Var = id0Var.f14322p;
                s10 s10Var = new s10((rm6) obj2, id0Var, (byte) 11);
                this.f34765n = true;
                se7Var.f32186i.mo418a(s10Var, this);
                return ap1Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                boolean z7 = this.f34765n;
                if (z7) {
                    if (z7) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ex2 ex2VarM5373w = iz1.m5373w(new iw1(new z90(((ja6) this.f34766o).f15964d, (byte) 8), (byte) 8));
                x84 x84Var = new x84((l86) obj2, (byte) 0);
                this.f34765n = true;
                return ex2VarM5373w.mo418a(x84Var, this) == ap1Var ? ap1Var : dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                boolean z8 = this.f34765n;
                if (z8) {
                    if (z8) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                bk7 bk7Var = new bk7();
                iw1 iw1VarM5375y = iz1.m5375y(((C0133dh) this.f34766o).f6153c);
                s10 s10Var2 = new s10(bk7Var, (C0552ov) obj2, (byte) 12);
                this.f34765n = true;
                return iw1VarM5375y.mo418a(s10Var2, this) == ap1Var ? ap1Var : dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                hm7 hm7Var = (hm7) obj2;
                boolean z9 = this.f34765n;
                if (z9) {
                    if (z9) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                C0953zo c0953zo = new C0953zo((LaneFirebaseMessagingService) this.f34766o);
                HashMap mapM4620b = hm7Var.m4620b();
                Bundle bundle = hm7Var.f13016i;
                if (hm7Var.f13018k == null && x45.m11815k(bundle)) {
                    x45 x45Var = new x45(bundle);
                    gm7 gm7Var = new gm7((byte) 0);
                    x45Var.m11825i("gcm.n.title");
                    x45Var.m11822f("gcm.n.title");
                    Object[] objArrM11821e = x45Var.m11821e("gcm.n.title");
                    if (objArrM11821e != null) {
                        String[] strArr = new String[objArrM11821e.length];
                        for (int i = 0; i < objArrM11821e.length; i++) {
                            strArr[i] = String.valueOf(objArrM11821e[i]);
                        }
                    }
                    x45Var.m11825i("gcm.n.body");
                    x45Var.m11822f("gcm.n.body");
                    Object[] objArrM11821e2 = x45Var.m11821e("gcm.n.body");
                    if (objArrM11821e2 != null) {
                        String[] strArr2 = new String[objArrM11821e2.length];
                        for (int i2 = 0; i2 < objArrM11821e2.length; i2++) {
                            strArr2[i2] = String.valueOf(objArrM11821e2[i2]);
                        }
                    }
                    x45Var.m11825i("gcm.n.icon");
                    if (TextUtils.isEmpty(x45Var.m11825i("gcm.n.sound2"))) {
                        x45Var.m11825i("gcm.n.sound");
                    }
                    x45Var.m11825i("gcm.n.tag");
                    x45Var.m11825i("gcm.n.color");
                    x45Var.m11825i("gcm.n.click_action");
                    x45Var.m11825i("gcm.n.android_channel_id");
                    String strM11825i = x45Var.m11825i("gcm.n.link_android");
                    if (TextUtils.isEmpty(strM11825i)) {
                        strM11825i = x45Var.m11825i("gcm.n.link");
                    }
                    if (!TextUtils.isEmpty(strM11825i)) {
                        Uri.parse(strM11825i);
                    }
                    x45Var.m11825i("gcm.n.image");
                    x45Var.m11825i("gcm.n.ticker");
                    x45Var.m11818b("gcm.n.notification_priority");
                    x45Var.m11818b("gcm.n.visibility");
                    x45Var.m11818b("gcm.n.notification_count");
                    x45Var.m11817a("gcm.n.sticky");
                    x45Var.m11817a("gcm.n.local_only");
                    x45Var.m11817a("gcm.n.default_sound");
                    x45Var.m11817a("gcm.n.default_vibrate_timings");
                    x45Var.m11817a("gcm.n.default_light_settings");
                    x45Var.m11823g();
                    x45Var.m11820d();
                    x45Var.m11826j();
                    hm7Var.f13018k = gm7Var;
                }
                boolean z10 = hm7Var.f13018k != null;
                this.f34765n = true;
                return c0953zo.m13084h(mapM4620b, z10, this) == ap1Var ? ap1Var : dc9Var;
            case 9:
                yy4.m12769w(obj);
                if (this.f34765n && ((Boolean) ((C0723tg) this.f34766o).f33906d.getValue()).booleanValue()) {
                    ((w73) obj2).mo240b();
                }
                return dc9Var;
            case 10:
                boolean z11 = this.f34765n;
                if (z11) {
                    if (z11) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                rt6 rt6Var = (rt6) this.f34766o;
                sh4 sh4Var = new sh4((l12) obj2, (nn1) null, (byte) 0);
                this.f34765n = true;
                return z14.m12816o(rt6Var, sh4Var, this) == ap1Var ? ap1Var : dc9Var;
            case 11:
                boolean z12 = this.f34765n;
                if (z12) {
                    if (z12) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f34765n = true;
                h56.m4383a((lj4) this.f34766o, (C0314ie) obj2, this);
                return ap1Var;
            case 12:
                b89 b89Var = (b89) this.f34766o;
                yy4.m12769w(obj);
                if (!this.f34765n && !((Boolean) b89Var.f2274a.mo5295h1()).booleanValue() && !((Boolean) b89Var.f2277d.getValue()).booleanValue()) {
                    ((w73) obj2).mo240b();
                }
                return dc9Var;
            case 13:
                boolean z13 = this.f34765n;
                yy4.m12769w(obj);
                ef5 ef5Var = (ef5) obj2;
                if (((Boolean) ef5Var.getValue()).booleanValue() && !z13) {
                    ((an4) this.f34766o).m427w(true);
                }
                ef5Var.setValue(Boolean.valueOf(z13));
                return dc9Var;
            case 14:
                boolean z14 = this.f34765n;
                if (z14) {
                    if (z14) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                id4 id4Var = (id4) this.f34766o;
                hd4 hd4Var = (hd4) obj2;
                this.f34765n = true;
                d65 d65Var = hd4Var.f12571e;
                if (d65Var == null || !z14.m12812k(hd4Var.f12567a, id4Var.f14371a.mo240b()) || !id4Var.f14372b.m7179k(hd4Var, null) || (objMo37c = ((y73) d65Var.f5581k).mo37c(this)) != ap1Var) {
                    objMo37c = dc9Var;
                }
                return objMo37c == ap1Var ? ap1Var : dc9Var;
            case 15:
                boolean z15 = this.f34765n;
                if (z15) {
                    if (z15) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var2 = (se7) ((ep3) this.f34766o).f8167k;
                fz4 fz4Var = new fz4((uz4) obj2, (byte) 0);
                this.f34765n = true;
                se7Var2.f32186i.mo418a(fz4Var, this);
                return ap1Var;
            case 16:
                String str2 = (String) this.f34766o;
                boolean z16 = this.f34765n;
                if (z16) {
                    if (z16) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f34766o = null;
                this.f34765n = true;
                Object objM8662b = ((r69) obj2).f30067a.m8662b(str2, false, this);
                return objM8662b == ap1Var ? ap1Var : objM8662b;
            case 17:
                rn5 rn5Var = (rn5) obj2;
                uz4 uz4Var = (uz4) this.f34766o;
                id0 id0Var2 = uz4Var.f36311c;
                boolean z17 = this.f34765n;
                if (z17) {
                    if (z17) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ck7 ck7VarM7217e = ml1.m7217e(obj);
                ck7VarM7217e.f4584i = id0Var2.f14322p.f32186i.getValue();
                C0203fe c0203fe = new C0203fe(id0Var2.f14322p, rn5Var.f30827g, new C0085c8(3, (nn1) null, (byte) 3), (byte) 2);
                zs0 zs0Var = new zs0(ck7VarM7217e, uz4Var, rn5Var, (nn1) null, (byte) 7);
                this.f34765n = true;
                return jo7.m5810q(c0203fe, zs0Var, this) == ap1Var ? ap1Var : dc9Var;
            case 18:
                boolean z18 = this.f34765n;
                if (z18) {
                    if (!z18) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        yy4.m12769w(obj);
                    }
                    return null;
                }
                yy4.m12769w(obj);
                kg8 kg8Var = (kg8) this.f34766o;
                C0005a4 c0005a4 = new C0005a4((ic5) obj2, (byte) 22);
                this.f34765n = true;
                if (kg8Var.mo418a(c0005a4, this) == ap1Var) {
                    return ap1Var;
                }
                fr2.m3617p();
                return null;
            case 19:
                al5 al5Var = (al5) obj2;
                dl5 dl5Var = (dl5) this.f34766o;
                boolean z19 = this.f34765n;
                if (z19) {
                    if (!z19) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM372g = obj;
                    return new cf8((jr3) objM372g, al5.m366d(al5Var.f1016a, dl5Var.f6338d.m1212a("Content-Type")), cv1.f5138l);
                }
                yy4.m12769w(obj);
                ha4 ha4Var = dl5Var.f6339e;
                if (ha4Var == null) {
                    fr2.m3619r("body == null");
                    return null;
                }
                this.f34766o = dl5Var;
                this.f34765n = true;
                objM372g = al5Var.m372g(ha4Var, this);
                if (objM372g == ap1Var) {
                    return ap1Var;
                }
                return new cf8((jr3) objM372g, al5.m366d(al5Var.f1016a, dl5Var.f6338d.m1212a("Content-Type")), cv1.f5138l);
            case 20:
                boolean z20 = this.f34765n;
                try {
                    if (!z20) {
                        yy4.m12769w(obj);
                        ul5 ul5Var = (ul5) this.f34766o;
                        gv1 gv1Var = ul5Var.f35850a;
                        C0872xh c0872xh = new C0872xh((vl5) obj2, ul5Var, (nn1) null, (byte) 24);
                        this.f34765n = true;
                        objM3733T2 = fy4.m3733T(gv1Var, c0872xh, this);
                        if (objM3733T2 == ap1Var) {
                            objM3733T2 = ap1Var;
                        }
                    } else {
                        if (!z20) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                        objM3733T2 = obj;
                    }
                    return objM3733T2;
                } catch (IOException unused) {
                    return dc9Var;
                }
            case 21:
                boolean z21 = this.f34765n;
                if (!z21) {
                    yy4.m12769w(obj);
                    this.f34765n = true;
                    return ((zy7) ((u55) this.f34766o).f35129b).m13172g(nf5.f23754j, (m83) obj2, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z21) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 22:
                boolean z22 = this.f34765n;
                try {
                    if (!z22) {
                        yy4.m12769w(obj);
                        xf8 xf8VarM2776G = e65.m2776G((zo1) this.f34766o, null, null, new C0768uo(2, (nn1) null, (byte) 6), 3);
                        this.f34766o = xf8VarM2776G;
                        this.f34765n = true;
                        objMo3268s = ((f11) obj2).mo3268s(this);
                        r1 = xf8VarM2776G;
                        if (objMo3268s == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (!z22) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        p34 p34Var = (p34) this.f34766o;
                        yy4.m12769w(obj);
                        objMo3268s = obj;
                        r1 = p34Var;
                    }
                    r1.mo895i(null);
                    return objMo3268s;
                } catch (Throwable th2) {
                    r1.mo895i(null);
                    throw th2;
                }
            case 23:
                boolean z23 = this.f34765n;
                if (z23) {
                    if (z23) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var3 = ((rn5) this.f34766o).f30827g;
                ho5 ho5Var = new ho5((jo5) obj2, (byte) 1);
                this.f34765n = true;
                se7Var3.mo418a(new s10(new ak7(), ho5Var, (byte) 3), this);
                return ap1Var;
            case 24:
                jo5 jo5Var = (jo5) obj2;
                String str3 = (String) this.f34766o;
                boolean z24 = this.f34765n;
                if (z24) {
                    if (z24) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                String strM5004m = jo5Var.f16514b.m5004m();
                long jM5005n = jo5Var.f16514b.m5005n();
                this.f34766o = null;
                this.f34765n = true;
                return jo5Var.m5776u(str3, strM5004m, jM5005n, this) == ap1Var ? ap1Var : dc9Var;
            case 25:
                oq9 oq9Var = (oq9) this.f34766o;
                boolean z25 = this.f34765n;
                if (z25) {
                    if (z25) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                l41 l41Var = oq9Var.f26090i;
                this.f34766o = null;
                this.f34765n = true;
                return ((fv5) ((gv5) obj2)).mo3685d(l41Var, this) == ap1Var ? ap1Var : dc9Var;
            case 26:
                boolean z26 = this.f34765n;
                if (!z26) {
                    yy4.m12769w(obj);
                    this.f34765n = true;
                    Object objMo5o = ((m83) this.f34766o).mo5o((ez5) obj2, this);
                    return objMo5o == ap1Var ? ap1Var : objMo5o;
                }
                if (z26) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 27:
                boolean z27 = this.f34765n;
                if (z27) {
                    if (z27) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                TextClassifier textClassifier = (TextClassifier) this.f34766o;
                if (textClassifier == null) {
                    return null;
                }
                this.f34765n = true;
                Object objMo5o2 = ((m83) obj2).mo5o(textClassifier, this);
                return objMo5o2 == ap1Var ? ap1Var : objMo5o2;
            case 28:
                qs7 qs7Var = (qs7) this.f34766o;
                boolean z28 = this.f34765n;
                if (z28) {
                    if (z28) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                g76 g76Var = (g76) obj2;
                String str4 = g76Var.f10677a;
                String str5 = g76Var.f10678b;
                this.f34766o = null;
                this.f34765n = true;
                Object objM2782O3 = e65.m2782O(qs7Var.f29300a, new cd0(qs7Var, str4, str5, (nn1) null, (byte) 8), this);
                if (objM2782O3 != ap1Var) {
                    objM2782O3 = dc9Var;
                }
                return objM2782O3 == ap1Var ? ap1Var : dc9Var;
            default:
                boolean z29 = this.f34765n;
                if (!z29) {
                    yy4.m12769w(obj);
                    this.f34765n = true;
                    Object objM6555b = ((l86) this.f34766o).f19351a.m6555b((String) obj2, true, this);
                    return objM6555b == ap1Var ? ap1Var : objM6555b;
                }
                if (z29) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tw3(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f34764m = b;
        this.f34766o = obj;
        this.f34767p = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tw3(Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f34764m = b;
        this.f34767p = obj;
    }
}
