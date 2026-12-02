package p000;

import android.content.SharedPreferences;
import android.os.Build;
import com.skiy.lane.MainActivity;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vi3 extends x83 implements w73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f37128p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi3(bj6 bj6Var, byte b) {
        super(0, bj6Var, bj6.class, "selectAll", "selectAll()V", 0);
        this.f37128p = b;
        switch (b) {
            case 26:
                super(0, bj6Var, bj6.class, "start", "start()V", 0);
                break;
            case 27:
                super(0, bj6Var, bj6.class, "cancel", "cancel()V", 0);
                break;
            case 28:
                super(0, bj6Var, bj6.class, "dismiss", "dismiss()V", 0);
                break;
            default:
                break;
        }
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        Object value;
        Object value2;
        pv3 pv3Var;
        t07 t07Var;
        pv3 pv3Var2;
        String str;
        bu3 bu3Var;
        byte b = this.f37128p;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f41330j;
        switch (b) {
            case 0:
                nj3 nj3Var = (nj3) obj;
                nj3Var.f23902b.m3510e();
                nj3Var.f23907g.m2951j(true);
                return dc9Var;
            case 1:
                return ((fh3) obj).m3506a();
            case 2:
                return Long.valueOf(((fh3) obj).m3515j());
            case 3:
                return Long.valueOf(((Number) ((fh3) obj).f9429f.mo240b()).longValue());
            case 4:
                return (String) ((fh3) obj).f9430g.mo240b();
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((C0715t8) obj).m10105h();
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((rn5) obj).m9357b();
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                fh3 fh3Var = (fh3) obj;
                fh3Var.f9438o++;
                fh3Var.f9439p++;
                fh3Var.f9440q = 0L;
                fh3Var.f9441r = 0L;
                fh3Var.f9435l.m7180l(null);
                p34 p34Var = fh3Var.f9442s;
                if (p34Var != null) {
                    p34Var.mo895i(null);
                }
                p34 p34Var2 = fh3Var.f9443t;
                if (p34Var2 != null) {
                    p34Var2.mo895i(null);
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((ya2) obj).m12558d();
                return dc9Var;
            case 9:
                ((ya2) obj).m12558d();
                return dc9Var;
            case 10:
                ((an4) obj).m427w(true);
                return dc9Var;
            case 11:
                er4 er4Var = ((ir4) obj).f15051c;
                mg8 mg8Var = er4Var.f8269e;
                if (!((fr4) mg8Var.getValue()).f9847b && !((fr4) mg8Var.getValue()).f9848c) {
                    er4Var.m3158g(false);
                }
                return dc9Var;
            case 12:
                ((ir4) obj).f15051c.m3156e();
                return dc9Var;
            case 13:
                er4 er4Var2 = ((ir4) obj).f15051c;
                mg8 mg8Var2 = er4Var2.f8269e;
                if (!er4Var2.f8273i && er4Var2.f8272h) {
                    fr4 fr4Var = (fr4) mg8Var2.getValue();
                    if (!fr4Var.f9847b && !fr4Var.f9848c && !fr4Var.f9849d) {
                        if (fr4Var.f9853h == null || fr4Var.f9852g != null) {
                            er4Var2.m3158g(false);
                        } else {
                            er4Var2.f8278n = 0;
                            do {
                                value = mg8Var2.getValue();
                            } while (!mg8Var2.m7179k(value, fr4.m3620a((fr4) value, null, false, false, false, false, null, null, null, 0L, 383)));
                            er4Var2.m3156e();
                        }
                    }
                }
                return dc9Var;
            case 14:
                wd0 wd0Var = (wd0) obj;
                wd0Var.f38574f.m1002b(new C0434lo(wd0Var, null, (byte) 1));
                return dc9Var;
            case 15:
                ((wd0) obj).m11462t();
                return dc9Var;
            case 16:
                C0140dp c0140dp = (C0140dp) obj;
                SharedPreferences sharedPreferences = c0140dp.f6472b;
                MainActivity mainActivity = c0140dp.f6471a;
                if (Build.VERSION.SDK_INT >= 33 && !mainActivity.isFinishing() && !mainActivity.isDestroyed() && r00.m9091i(mainActivity, "android.permission.POST_NOTIFICATIONS") != 0 && !sharedPreferences.getBoolean("permission_requested", false) && sharedPreferences.edit().putBoolean("permission_requested", true).commit()) {
                    c0140dp.f6473c.m1628Q("android.permission.POST_NOTIFICATIONS");
                }
                return dc9Var;
            case 17:
                aw3 aw3Var = (aw3) obj;
                Integer num = ((pv3) aw3Var.f1756l.f32186i.getValue()).f27929k;
                if (num != null) {
                    aw3Var.m654B(num.intValue(), false);
                }
                return dc9Var;
            case 18:
                aw3 aw3Var2 = (aw3) obj;
                mg8 mg8Var3 = aw3Var2.f1756l.f32186i;
                if (((pv3) mg8Var3.getValue()).m8514c() && !((pv3) mg8Var3.getValue()).f27924f && !((pv3) mg8Var3.getValue()).f27938t) {
                    hi8 hi8Var = aw3Var2.f1765u;
                    if ((hi8Var != null ? hi8Var.f12864h : null) == null) {
                        aw3Var2.f1743A++;
                        xf8 xf8Var = aw3Var2.f1768x;
                        if (xf8Var != null) {
                            xf8Var.mo895i(null);
                        }
                        aw3Var2.f1768x = null;
                        mg8 mg8Var4 = aw3Var2.f1755k;
                        do {
                            value2 = mg8Var4.getValue();
                            pv3Var = (pv3) value2;
                        } while (!mg8Var4.m7179k(value2, pv3.m8512a(pv3Var, null, null, null, false, false, null, wn2.f38991i, 0L, 0, null, 0, false, null, false, !pv3Var.f27934p, null, false, null, false, null, null, null, false, 16728959)));
                        hi8 hi8Var2 = aw3Var2.f1765u;
                        aw3Var2.f1765u = hi8Var2 != null ? hi8.m4539a(hi8Var2, null, ((pv3) mg8Var3.getValue()).f27934p, null, null, 223) : null;
                        t07 t07Var2 = (t07) aw3Var2.f1748d.f32186i.getValue();
                        if (t07Var2 != null) {
                            aw3Var2.m668z(t07Var2, new uv3(aw3Var2, t07Var2, null, (byte) 1));
                        }
                        aw3Var2.m653A();
                    }
                }
                return dc9Var;
            case 19:
                ((hu3) obj).m4711v();
                return dc9Var;
            case 20:
                hu3 hu3Var = (hu3) obj;
                bu3 bu3Var2 = ((xt3) hu3Var.f13335f.getValue()).f40873b;
                if (bu3Var2 != null && (t07Var = (t07) hu3Var.f13332c.f32186i.getValue()) != null && t07Var.equals(hu3Var.f13339j) && !bu3Var2.f3248f && hu3Var.f13344o == null && (pv3Var2 = hu3Var.f13342m) != null && (str = pv3Var2.f27919a) != null) {
                    vt3 vt3Var = new vt3(t07Var, str, hu3Var.f13343n);
                    hu3Var.f13344o = vt3Var;
                    if (hu3Var.f13337h.mo3253d(vt3Var) instanceof f81) {
                        hu3Var.f13344o = null;
                    }
                }
                return dc9Var;
            case 21:
                hu3 hu3Var2 = (hu3) obj;
                mg8 mg8Var5 = hu3Var2.f13335f;
                if (((xt3) mg8Var5.getValue()).f40873b != null && ((bu3Var = ((xt3) mg8Var5.getValue()).f40873b) == null || !bu3Var.f3248f)) {
                    hu3Var2.m4709t(15);
                }
                return dc9Var;
            case 22:
                hu3 hu3Var3 = (hu3) obj;
                mg8 mg8Var6 = hu3Var3.f13335f;
                bu3 bu3Var3 = ((xt3) mg8Var6.getValue()).f40873b;
                if (bu3Var3 != null && !bu3Var3.f3248f && !bu3Var3.f3247e) {
                    mg8Var6.m7181m(null, xt3.m12316a((xt3) mg8Var6.getValue(), bu3.m1320a(bu3Var3, null, null, true, false, null, 215)));
                    hu3Var3.m4712w(new gu3(hu3Var3, null, (byte) 0));
                }
                return dc9Var;
            case 23:
                ((uz4) obj).m10843t();
                return dc9Var;
            case 24:
                uz4 uz4Var = (uz4) obj;
                uz4Var.m10843t();
                e65.m2776G(r00.m9066R(uz4Var), null, null, new jz4(uz4Var, null, (byte) 3), 3);
                return dc9Var;
            case 25:
                bj6 bj6Var = (bj6) obj;
                e65.m2776G(bj6Var.f2751o, null, null, new C0794vd(bj6Var, null, (byte) 4), 3);
                return dc9Var;
            case 26:
                bj6 bj6Var2 = (bj6) obj;
                e65.m2776G(bj6Var2.f2751o, null, null, new nz4(bj6Var2, null), 3);
                return dc9Var;
            case 27:
                bj6 bj6Var3 = (bj6) obj;
                e65.m2776G(bj6Var3.f2751o, null, null, new C0794vd(bj6Var3, null, (byte) 1), 3);
                return dc9Var;
            case 28:
                bj6 bj6Var4 = (bj6) obj;
                e65.m2776G(bj6Var4.f2751o, null, null, new C0794vd(bj6Var4, null, (byte) 2), 3);
                return dc9Var;
            default:
                uz4 uz4Var2 = (uz4) obj;
                uz4Var2.getClass();
                uz4Var2.m10843t();
                uz4Var2.f36312d.m6667x0();
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi3(uz4 uz4Var) {
        super(0, uz4Var, uz4.class, "togglePlayback", "togglePlayback()V", 0);
        this.f37128p = (byte) 29;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vi3(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f37128p = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi3(Object obj) {
        super(0, obj, uz4.class, "logout", "logout()V", 0);
        this.f37128p = (byte) 24;
    }
}
