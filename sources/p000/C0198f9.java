package p000;

import android.view.ActionMode;
import com.skiy.lane.R;

/* JADX INFO: renamed from: f9 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0198f9 implements w92 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f8994a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8995b;

    public /* synthetic */ C0198f9(Object obj, byte b) {
        this.f8994a = b;
        this.f8995b = obj;
    }

    @Override // p000.w92
    /* JADX INFO: renamed from: a */
    public final void mo2278a() {
        xf8 xf8Var;
        byte b = this.f8994a;
        Object obj = this.f8995b;
        switch (b) {
            case 0:
                C0086c9 c0086c9 = ((C0900y8) obj).f41496a;
                if (c0086c9 == null) {
                    fr2.m3619r("Launcher has not been initialized");
                } else {
                    c0086c9.m1629R();
                }
                break;
            case 1:
                r82 r82Var = (r82) obj;
                r82Var.dismiss();
                r82Var.f30122p.m727e();
                break;
            case 2:
                nu6 nu6Var = (nu6) obj;
                nu6Var.m727e();
                nu6Var.setTag(R.id.view_tree_lifecycle_owner, null);
                nu6Var.f24406x.removeViewImmediate(nu6Var);
                break;
            case 3:
                C0178eq c0178eq = (C0178eq) obj;
                he8 he8Var = c0178eq.f8185e;
                C0161e9 c0161e9 = he8Var.f12638h;
                if (c0161e9 != null) {
                    c0161e9.m2865m();
                }
                he8Var.m4492a();
                ActionMode actionMode = c0178eq.f8188h;
                if (actionMode != null) {
                    actionMode.finish();
                }
                c0178eq.f8188h = null;
                break;
            case 4:
                ((C0798vh) ((sq0) obj)).m11027c();
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                rv0 rv0Var = (rv0) ((sv0) obj).f32914c.getValue();
                if (rv0Var != null) {
                    rv0Var.close();
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                pv8 pv8Var = (pv8) obj;
                ls8 ls8Var = pv8Var.f27968d.f8673a;
                if (ls8Var != null && (xf8Var = ls8Var.f20341C) != null) {
                    xf8Var.mo895i(null);
                    ls8Var.f20341C = null;
                }
                pv8Var.f27975k = null;
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                t61 t61Var = ((o09) obj).f24650c;
                if (t61Var != null) {
                    t61Var.mo9633a(null);
                }
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                v11 v11Var = (v11) obj;
                v11Var.f36394k = true;
                p34 p34Var = v11Var.f36393j;
                if (p34Var != null) {
                    p34Var.mo895i(null);
                }
                v11Var.f36393j = null;
                break;
            case 9:
                ((yu8) obj).m12733m();
                break;
            case 10:
                u73 u73Var = (u73) obj;
                u73Var.m10646v(false);
                u73Var.f35236h.m298b();
                break;
            case 11:
                ((u71) obj).mo3252c(null);
                break;
            case 12:
                C0802vl c0802vl = (C0802vl) obj;
                C0913yl c0913yl = c0802vl.f37232a;
                if (c0913yl != null) {
                    c0913yl.m12664a();
                }
                c0802vl.f37232a = null;
                break;
            case 13:
                ((y73) ((ef5) obj).getValue()).mo37c(Boolean.FALSE);
                break;
            case 14:
                t42 t42Var = (t42) obj;
                t42Var.f33336b = null;
                t42Var.f33337c = null;
                t42Var.f33338d = 0;
                break;
            case 15:
                ((hh4) obj).f12804d = null;
                break;
            case 16:
                xh4 xh4Var = (xh4) obj;
                d92 d92Var = xh4Var.f40300c;
                if (d92Var != null) {
                    d92Var.f5693a = false;
                }
                xh4Var.f40300c = null;
                break;
            case 17:
                th4 th4Var = (th4) obj;
                th4Var.f33954f = true;
                th4Var.f33952d = 0;
                th4Var.f33950b.f35670i.remove(th4Var);
                th4 th4Var2 = th4Var.f33953e;
                if (th4Var2 != null) {
                    th4Var2.m10306b();
                }
                th4Var.f33953e = null;
                break;
            case 18:
                ((hu3) obj).m4711v();
                break;
            case 19:
                bb5 bb5Var = (bb5) obj;
                bb5Var.dismiss();
                bb5Var.f2422q.m727e();
                break;
            case 20:
                ((md6) obj).m7163v();
                break;
            case 21:
                al6 al6Var = (al6) obj;
                al6Var.f1033k = true;
                al6Var.f1032j++;
                xf8 xf8Var2 = al6Var.f1031i;
                if (xf8Var2 != null) {
                    xf8Var2.mo895i(null);
                }
                al6Var.f1031i = null;
                al6Var.f1030h = null;
                break;
            case 22:
                ((ms6) obj).f22710c.m3626a();
                break;
            case 23:
                ((vx6) obj).m11154v();
                break;
            case 24:
                ((fz6) obj).m3867u();
                break;
            case 25:
                ((zz6) obj).m13194w();
                break;
            case 26:
                ((f17) obj).m3276a();
                break;
            case 27:
                r78 r78Var = (r78) obj;
                if (!r78Var.f30102e) {
                    r78Var.f30102e = true;
                    r78Var.f30101d = false;
                    r78Var.m9205b();
                }
                break;
            case 28:
                c69 c69Var = (c69) obj;
                if (!c69Var.f3781e) {
                    c69Var.f3781e = true;
                    c69Var.f3780d = false;
                    c69Var.m1597b();
                }
                break;
            default:
                s69 s69Var = (s69) obj;
                if (!s69Var.f31708h) {
                    s69Var.f31708h = true;
                    s69Var.f31707g = false;
                    s69Var.m9642b();
                }
                break;
        }
    }
}
