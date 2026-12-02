package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bs7 extends x83 implements w73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f3207p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs7(kz7 kz7Var) {
        super(0, kz7Var, kz7.class, "show", "show()V", 0);
        this.f3207p = (byte) 8;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() throws Exception {
        t07 t07Var;
        byte b = this.f3207p;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f41330j;
        switch (b) {
            case 0:
                cs7 cs7Var = (cs7) obj;
                q41 q41Var = cs7Var.f5047a;
                if (q41Var == null) {
                    z14.m12800N("coroutineScope");
                    throw null;
                }
                iz1.m5366m(q41Var, null);
                cs7Var.m2103d();
                au2 au2Var = cs7Var.f5051e;
                if (au2Var == null) {
                    z14.m12800N("connectionManager");
                    throw null;
                }
                ((jk1) au2Var.f1684g).close();
                lo8 lo8Var = (lo8) au2Var.f1685h;
                if (lo8Var != null) {
                    lo8Var.close();
                }
                return dc9Var;
            case 1:
                ((ly6) obj).m7019b();
                return dc9Var;
            case 2:
                dw6 dw6Var = (dw6) obj;
                dw6Var.m2582a();
                mg8 mg8Var = dw6Var.f6792g;
                mg8Var.m7181m(null, wv6.m11681a((wv6) mg8Var.getValue(), null, null, false, null, 30));
                return dc9Var;
            case 3:
                ((dw6) obj).m2584c();
                return dc9Var;
            case 4:
                ((dw6) obj).m2583b();
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((dw6) obj).m2582a();
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ly6 ly6Var = (ly6) obj;
                mg8 mg8Var2 = ly6Var.f20561e;
                lz6 lz6Var = (lz6) mg8Var2.getValue();
                if (lz6Var.f20605b) {
                    ly6Var.m7019b();
                } else {
                    iy6 iy6Var = lz6Var.f20604a;
                    if (iy6Var != null && (t07Var = (t07) ly6Var.f20558b.f32186i.getValue()) != null && !lz6Var.f20606c) {
                        long j = ly6Var.f20565i;
                        mg8Var2.m7181m(null, lz6.m7030a(lz6Var, null, false, true, null, null, null, 51));
                        ly6Var.f20567k = e65.m2776G(ly6Var.f20557a, null, null, new C0572pe(ly6Var, t07Var, j, iy6Var, (nn1) null, (byte) 17), 3);
                    }
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                t17 t17Var = (t17) obj;
                t17Var.f33252y++;
                t17Var.f33251x = false;
                t17Var.f33234g.m7181m(null, z43.m12887a((z43) t17Var.f33235h.f32186i.getValue(), null, null, 15));
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                kz7 kz7Var = (kz7) obj;
                kz7Var.f18866c.setValue(Boolean.FALSE);
                kz7Var.f18867d = 0.0f;
                return dc9Var;
            case 9:
                ((ai8) obj).f873d.m12169e();
                return dc9Var;
            case 10:
                xh8 xh8Var = ((ai8) obj).f873d;
                yh8 yh8Var = (yh8) xh8Var.f40325h.getValue();
                if (!yh8Var.f41888a && !yh8Var.f41892e) {
                    n90 n90Var = yh8Var.f41890c;
                    if ((n90Var != null ? n90Var.f23443a : 0L) > 0) {
                        xh8Var.m12170f(new C0934z5(xh8Var, null, (byte) 12), true);
                    }
                }
                return dc9Var;
            case 11:
                ((zz6) obj).m13196y();
                return dc9Var;
            case 12:
                ((q19) obj).mo1509j();
                return dc9Var;
            case 13:
                ((q19) obj).mo1504e();
                return dc9Var;
            case 14:
                ((q19) obj).mo1506g();
                return dc9Var;
            case 15:
                ((q19) obj).mo1507h();
                return dc9Var;
            case 16:
                mg8 mg8Var3 = ((g39) obj).f10452b.f3658j;
                mg8Var3.m7181m(null, d39.m2214b((d39) mg8Var3.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -1073741825, 15));
                return dc9Var;
            case 17:
                ((q19) obj).mo1500a();
                return dc9Var;
            case 18:
                ((q19) obj).mo1500a();
                return dc9Var;
            case 19:
                ((q19) obj).mo1514o();
                return dc9Var;
            case 20:
                ((q19) obj).mo1502c();
                return dc9Var;
            case 21:
                ((r49) obj).m9203b(null);
                return dc9Var;
            case 22:
                mg8 mg8Var4 = ((c69) obj).f3778b;
                mg8Var4.m7181m(null, d69.m2271a((d69) mg8Var4.getValue(), 1));
                return dc9Var;
            case 23:
                op9 op9Var = (op9) obj;
                if (((kp9) op9Var.f26055h.f32186i.getValue()).f18454o != null) {
                    if (op9Var.f26060m) {
                        op9Var.m8113v();
                    } else if (op9Var.m8110A() != null && !((kp9) op9Var.f26055h.f32186i.getValue()).f18453n) {
                        op9Var.m8115x(false);
                    }
                }
                return dc9Var;
            case 24:
                op9 op9Var2 = (op9) obj;
                se7 se7Var = op9Var2.f26055h;
                if (op9Var2.m8110A() != null) {
                    mg8 mg8Var5 = se7Var.f32186i;
                    if (((kp9) mg8Var5.getValue()).f18444e && op9Var2.f26056i != null && !((kp9) mg8Var5.getValue()).f18446g && !((kp9) mg8Var5.getValue()).f18445f) {
                        op9Var2.m8116y(true);
                    }
                }
                return dc9Var;
            case 25:
                op9 op9Var3 = (op9) obj;
                if (op9Var3.m8110A() != null && !((kp9) op9Var3.f26055h.f32186i.getValue()).f18445f) {
                    op9Var3.m8116y(false);
                }
                return dc9Var;
            default:
                ((op9) obj).m8113v();
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bs7(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f3207p = b;
    }
}
