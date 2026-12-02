package p000;

import android.content.Context;
import com.skiy.lane.activity.ActivityDatabase;
import com.skiy.lane.data.local.PlaylistMetadataDatabase;
import com.skiy.lane.player.PersonalWaveDatabase;
import com.skiy.lane.player.PlaybackDatabase;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xs5 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f40838i;

    public /* synthetic */ xs5(byte b) {
        this.f40838i = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f40838i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                InterfaceC0180es interfaceC0180es = (InterfaceC0180es) obj;
                interfaceC0180es.getClass();
                int i = ((Number) interfaceC0180es.mo6383d()).intValue() <= ((Number) interfaceC0180es.mo6382b()).intValue() ? -1 : 1;
                return iz1.m5348R(op2.m8102g(x11.m11780Q(300, 0, qc4.f28607a, 2), new xz2(i, (byte) 6)).m10355a(op2.m8099d(x11.m11780Q(300, 0, null, 6), 2)), op2.m8104i(x11.m11780Q(200, 0, qc4.f28608b, 2), new xz2(i, (byte) 7)).m6384a(op2.m8100e(x11.m11780Q(200, 0, null, 6), 2)));
            case 1:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 2:
                return dc9Var;
            case 3:
                ij1 ij1Var = (ij1) obj;
                int i2 = AbstractC0580pm.f27483a;
                Context context = (Context) ij1Var.mo524v0(AbstractC0097ck.f4513b);
                e42 e42Var = (e42) ij1Var.mo524v0(oj1.f25525h);
                uv5 uv5Var = (uv5) ij1Var.mo524v0(vv5.f37617a);
                if (uv5Var != null) {
                    return new C0137dl(context, e42Var, uv5Var.f36186a, uv5Var.f36187b);
                }
                return null;
            case 4:
                te4 te4Var = (te4) obj;
                if (te4Var.m10213K()) {
                    te4.m10199W(te4Var, false, 7);
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                te4 te4Var2 = (te4) obj;
                if (te4Var2.m10213K()) {
                    te4.m10200Y(te4Var2, false, 7);
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                te4 te4Var3 = (te4) obj;
                if (te4Var3.m10213K()) {
                    te4Var3.m10211I();
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                te4 te4Var4 = (te4) obj;
                if (te4Var4.m10213K()) {
                    te4Var4.m10225X(false);
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                te4 te4Var5 = (te4) obj;
                if (te4Var5.m10213K()) {
                    te4Var5.m10225X(false);
                }
                return dc9Var;
            case 9:
                te4 te4Var6 = (te4) obj;
                if (te4Var6.m10213K()) {
                    te4Var6.m10224V(false);
                }
                return dc9Var;
            case 10:
                te4 te4Var7 = (te4) obj;
                if (te4Var7.m10213K()) {
                    te4Var7.m10224V(false);
                }
                return dc9Var;
            case 11:
                obj.getClass();
                return Boolean.valueOf(!((aw5) obj).mo669z());
            case 12:
                return dc9Var;
            case 13:
                py5 py5Var = (py5) obj;
                py5Var.getClass();
                StringBuilder sb = new StringBuilder("position ");
                sb.append(py5Var.f28132a);
                sb.append(": '");
                return tc5.m10172o(sb, (String) py5Var.f28133b.mo240b(), '\'');
            case 14:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7089g(o38Var, jd4.m5641b(mc4.f21217Ad, new Object[0]));
                return dc9Var;
            case 15:
                re9 re9Var = (re9) obj;
                re9Var.getClass();
                return re9Var.f30389g;
            case 16:
                ((re9) obj).getClass();
                return "user";
            case 17:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7084b(o38Var2);
                return dc9Var;
            case 18:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7089g(o38Var3, jd4.m5641b(mc4.f21469Ra, new Object[0]));
                return dc9Var;
            case 19:
                ((List) obj).getClass();
                return dc9Var;
            case 20:
                return dc9Var;
            case 21:
                ub5 ub5Var = (ub5) obj;
                ub5Var.getClass();
                yi5 yi5Var = new yi5((byte) 17);
                cl8 cl8Var = s58.f31633p;
                p91 p91VarM3566a = fk7.m3566a(z44.class);
                z74 z74Var = z74.f42983i;
                ub5Var.m10670a(new ta8(new ax0(cl8Var, p91VarM3566a, null, yi5Var, z74Var)));
                ub5Var.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(gv1.class), null, new yi5((byte) 7), z74Var)));
                ub5Var.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(a16.class), null, new yi5((byte) 12), z74Var)));
                ub5Var.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(PlaylistMetadataDatabase.class), null, new yi5((byte) 13), z74Var)));
                ub5Var.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(ActivityDatabase.class), null, new yi5((byte) 14), z74Var)));
                ub5Var.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(PersonalWaveDatabase.class), null, new yi5((byte) 15), z74Var)));
                ub5Var.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(PlaybackDatabase.class), null, new yi5((byte) 16), z74Var)));
                ub5Var.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(C0169eh.class), null, new yi5((byte) 18), z74Var)));
                ub5Var.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(C0316ih.class), null, new yi5((byte) 19), z74Var)));
                ub5Var.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(C0249gn.class), null, new yi5((byte) 20), z74Var)));
                ub5Var.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(C0133dh.class), null, new yi5((byte) 21), z74Var)));
                ub5Var.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(p46.class), null, new yi5((byte) 22), z74Var)));
                ub5Var.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(C0432lm.class), null, new yi5((byte) 23), z74Var)));
                ub5Var.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(dg5.class), null, new yi5((byte) 24), z74Var)));
                ub5Var.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(C0433ln.class), null, new yi5((byte) 25), z74Var)));
                ub5Var.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(wh5.class), null, new yi5((byte) 26), z74Var)));
                ub5Var.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(bi2.class), null, new yi5((byte) 8), z74Var)));
                ub5Var.m10670a(new ys2(new ax0(cl8Var, fk7.m3566a(wh2.class), null, new yi5((byte) 9), z74.f42984j)));
                ub5Var.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(p86.class), null, new yi5((byte) 10), z74Var)));
                ub5Var.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(l90.class), null, new yi5((byte) 11), z74Var)));
                return dc9Var;
            case 22:
                k44 k44Var = (k44) obj;
                k44Var.getClass();
                k44Var.f17273c = true;
                return dc9Var;
            case 23:
                ((o38) obj).getClass();
                return dc9Var;
            case 24:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7093k(o38Var4, 0);
                return dc9Var;
            case 25:
                ((o38) obj).getClass();
                return dc9Var;
            case 26:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m569k(-4.0f);
                ar7Var.m564e(ar7Var.f1547B.mo184b() * 34.0f);
                ar7Var.m577z(yy4.m12756i(0.5f, 1.0f));
                return dc9Var;
            case 27:
                o38 o38Var5 = (o38) obj;
                o38Var5.getClass();
                m38.m7084b(o38Var5);
                return dc9Var;
            case 28:
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                ox5 ox5Var = new ox5(Float.valueOf(0.58f), new bc1(bc1.f2454h));
                Float fValueOf = Float.valueOf(0.78f);
                long j = bc1.f2448b;
                return u41Var.m10604c(new i30(C0958zt.m13108E(new ox5[]{ox5Var, new ox5(fValueOf, new bc1(bc1.m1005c(0.42f, j))), new ox5(Float.valueOf(1.0f), new bc1(j))}, 0.0f, 14), (byte) 4));
            default:
                ((o38) obj).getClass();
                return dc9Var;
        }
    }
}
