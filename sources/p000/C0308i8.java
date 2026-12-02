package p000;

import android.graphics.SurfaceTexture;
import com.skiy.lane.internal.C0103N;

/* JADX INFO: renamed from: i8 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0308i8 extends x83 implements m83 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f14039p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0308i8(u73 u73Var) {
        super(2, u73Var, u73.class, "queueSourceInfo", "queueSourceInfo(Lcom/skiy/lane/player/PlaybackQueueSource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.f14039p = (byte) 21;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        Object value;
        jc7 jc7VarM5560a;
        boolean zM10836b;
        boolean zM10836b2;
        xf7 xf7Var;
        byte b = this.f14039p;
        th4 th4Var = null;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f41330j;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                ((C0715t8) obj3).m10108k(str, (String) obj2);
                return dc9Var;
            case 1:
                return ((v78) obj3).m10973a("track", (String) obj, (nn1) obj2);
            case 2:
                return ((C0866xb) obj3).m12013b((za4) obj, (nn1) obj2);
            case 3:
                int iIntValue = ((Number) obj).intValue();
                int iIntValue2 = ((Number) obj2).intValue();
                ob9 ob9Var = (ob9) obj3;
                ob9Var.f25161a = iIntValue;
                ob9Var.f25162b = iIntValue2;
                nb9 nb9Var = ob9Var.f25166f;
                if (nb9Var != null) {
                    SurfaceTexture surfaceTexture = nb9Var.f23520i.getSurfaceTexture();
                    if (surfaceTexture != null) {
                        surfaceTexture.setDefaultBufferSize(iIntValue, iIntValue2);
                    }
                    ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi = nb9Var.f23522k.f25164d;
                    if (choreographerFrameCallbackC0539oi != null) {
                        choreographerFrameCallbackC0539oi.m8021g(iIntValue, iIntValue2);
                    }
                }
                return dc9Var;
            case 4:
                ((C0103N) obj3).b21(((Number) obj).longValue(), ((Boolean) obj2).booleanValue());
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                long jLongValue = ((Number) obj).longValue();
                nc7 nc7Var = (nc7) obj2;
                ((uc7) obj3).getClass();
                mg8 mg8Var = (mg8) uc7.f35428b.f15462j;
                do {
                    value = mg8Var.getValue();
                    jc7VarM5560a = (jc7) value;
                    Long l = jc7VarM5560a.f16019f;
                    if (l != null && jLongValue == l.longValue()) {
                        long j = jc7VarM5560a.f16015b + 1;
                        jc7VarM5560a = jc7.m5560a(jc7VarM5560a, null, j, 0L, 0L, 0L, null, new bd7(j, jLongValue, nc7Var), null, null, null, null, null, null, null, 0L, 65469);
                    }
                } while (!mg8Var.m7179k(value, jc7VarM5560a));
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                C0039az c0039az = (C0039az) obj3;
                c0039az.getClass();
                return c0039az.m707c((nn1) obj2, new C0889xy((EnumC0218ft) obj, (byte) 0));
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                C0039az c0039az2 = (C0039az) obj3;
                c0039az2.getClass();
                return c0039az2.m707c((nn1) obj2, new m41((EnumC0629qy) obj, (byte) 17));
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((v78) obj3).m10973a("track", (String) obj, (nn1) obj2);
            case 9:
                db0 db0Var = (db0) obj;
                db0Var.getClass();
                ((cb0) obj3).m1656y(db0Var, (r90) obj2);
                return dc9Var;
            case 10:
                return ((un0) obj3).f35913d.m8794k((lo0) obj, (nn1) obj2);
            case 11:
                return ((C0798vh) ((sq0) obj3)).m11029e((fj0) obj, (nn1) obj2);
            case 12:
                zt0 zt0Var = (zt0) obj3;
                zt0Var.getClass();
                return zt0Var.m13139s(new zs0((String) obj, zt0Var, (nn1) null, (byte) 0), (nn1) obj2);
            case 13:
                zt0 zt0Var2 = (zt0) obj3;
                zt0Var2.getClass();
                return zt0Var2.m13139s(new vs0((byte) 1, zt0Var2, null, (String) obj), (nn1) obj2);
            case 14:
                return ((zt0) obj3).m13133j((ij0) obj, (nn1) obj2);
            case 15:
                return ((zt0) obj3).m13128b((String) obj, (nn1) obj2);
            case 16:
                return ((td0) obj3).m10197b((String) obj, (nn1) obj2);
            case 17:
                s62 s62Var = (s62) obj;
                s62Var.getClass();
                ((c82) obj3).m1614n(s62Var, (u62) obj2);
                return dc9Var;
            case 18:
                uz2 uz2Var = (uz2) obj;
                uz2 uz2Var2 = (uz2) obj2;
                wz2 wz2Var = (wz2) obj3;
                if (wz2Var.f23514v && (zM10836b = uz2Var2.m10836b()) != uz2Var.m10836b()) {
                    if (zM10836b) {
                        ck7 ck7Var = new ck7();
                        bz4.m1402p(wz2Var, new ee1(ck7Var, wz2Var, (byte) 13));
                        th4 th4Var2 = (th4) ck7Var.f4584i;
                        if (th4Var2 != null) {
                            th4Var2.m10305a();
                            th4Var = th4Var2;
                        }
                        wz2Var.f39466z = th4Var;
                    } else {
                        th4 th4Var3 = wz2Var.f39466z;
                        if (th4Var3 != null) {
                            th4Var3.m10306b();
                        }
                        wz2Var.f39466z = null;
                    }
                }
                return dc9Var;
            case 19:
                uz2 uz2Var3 = (uz2) obj;
                uz2 uz2Var4 = (uz2) obj2;
                f03 f03Var = (f03) obj3;
                if (f03Var.f23514v && (zM10836b2 = uz2Var4.m10836b()) != uz2Var3.m10836b()) {
                    y73 y73Var = f03Var.f8660z;
                    if (y73Var != null) {
                        y73Var.mo37c(Boolean.valueOf(zM10836b2));
                    }
                    C0958zt c0958zt = g03.f10300w;
                    if (zM10836b2) {
                        e65.m2776G(f03Var.m7465b1(), null, cp1.f4897l, new C0045b4(f03Var, null, (byte) 17), 1);
                        ck7 ck7Var2 = new ck7();
                        bz4.m1402p(f03Var, new ee1(ck7Var2, f03Var, (byte) 15));
                        th4 th4Var4 = (th4) ck7Var2.f4584i;
                        if (th4Var4 != null) {
                            th4Var4.m10305a();
                        } else {
                            th4Var4 = null;
                        }
                        f03Var.f8656B = th4Var4;
                        im5 im5Var = f03Var.f8657C;
                        if (im5Var != null && im5Var.mo5175j1().f23514v && f03Var.f23514v) {
                            vz4.m11200n(f03Var, c0958zt);
                        }
                    } else {
                        th4 th4Var5 = f03Var.f8656B;
                        if (th4Var5 != null) {
                            th4Var5.m10306b();
                        }
                        f03Var.f8656B = null;
                        if (f03Var.f23514v) {
                            vz4.m11200n(f03Var, c0958zt);
                        }
                    }
                    tt4.m10367B(f03Var);
                    ee5 ee5Var = f03Var.f8659y;
                    if (ee5Var != null) {
                        fz2 fz2Var = f03Var.f8655A;
                        if (zM10836b2) {
                            if (fz2Var != null) {
                                f03Var.m3224q1(ee5Var, new gz2(fz2Var));
                                f03Var.f8655A = null;
                            }
                            fz2 fz2Var2 = new fz2();
                            f03Var.m3224q1(ee5Var, fz2Var2);
                            f03Var.f8655A = fz2Var2;
                        } else if (fz2Var != null) {
                            f03Var.m3224q1(ee5Var, new gz2(fz2Var));
                            f03Var.f8655A = null;
                        }
                    }
                }
                return dc9Var;
            case 20:
                return ((v78) obj3).m10973a("track", (String) obj, (nn1) obj2);
            case 21:
                return ((u73) obj3).m10644t((s96) obj, (nn1) obj2);
            case 22:
                return ((ig9) obj3).f14561k.m12133m(dg7.f6137j, (String) obj, (nn1) obj2);
            case 23:
                xf7 xf7Var2 = (xf7) obj;
                w73 w73Var = (w73) obj2;
                xf7Var2.getClass();
                w73Var.getClass();
                nj3 nj3Var = (nj3) obj3;
                nj3Var.getClass();
                ek3 ek3Var = nj3Var.f23903c;
                sa3 sa3Var = new sa3(nj3Var, w73Var, (byte) 6);
                ek3Var.getClass();
                t07 t07Var = (t07) ((se7) ek3Var.f7869b).f32186i.getValue();
                ek3Var.m2977o(t07Var);
                dk3 dk3Var = (dk3) ((se7) ek3Var.f7871d).f32186i.getValue();
                if (t07Var != null && (xf7Var = dk3Var.f6285a) != null && !dk3Var.f6286b && !dk3Var.f6287c) {
                    if (xf7Var == xf7Var2) {
                        w73Var.mo240b();
                    } else {
                        mg8 mg8Var2 = (mg8) ek3Var.f7868a;
                        dk3 dk3VarM2413a = dk3.m2413a(dk3Var, false, 11);
                        mg8Var2.getClass();
                        mg8Var2.m7181m(null, dk3VarM2413a);
                        ek3Var.f7875h = e65.m2776G((db1) ek3Var.f7870c, null, null, new C0280hh(ek3Var, xf7Var2, t07Var, sa3Var, dk3Var, (nn1) null, (byte) 9), 3);
                    }
                }
                return dc9Var;
            case 24:
                return ((fh3) obj3).m3512g(((Boolean) obj).booleanValue(), false, (nn1) obj2);
            case 25:
                return ((fh3) obj3).m3513h((String) obj, (nn1) obj2);
            case 26:
                return ((xh7) obj3).m12164g((nd9) obj, (nn1) obj2);
            case 27:
                return ((rn5) obj3).m9358c((String) obj, (nn1) obj2);
            case 28:
                return ((v78) obj3).m10974b((String) obj, (nn1) obj2);
            default:
                return ((ig9) obj3).m5087l((String) obj, (nn1) obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0308i8(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f14039p = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0308i8(v78 v78Var) {
        super(2, v78Var, v78.class, "createTrackLink", "createTrackLink(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.f14039p = (byte) 20;
    }
}
