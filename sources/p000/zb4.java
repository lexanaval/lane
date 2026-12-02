package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zb4 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43111i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f43112j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f43113k;

    public /* synthetic */ zb4(int i, Object obj, byte b) {
        this.f43111i = b;
        this.f43112j = i;
        this.f43113k = obj;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f43111i;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f43113k;
        int i = this.f43112j;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                kx5 kx5Var = (kx5) ((cc4) obj2).f4067b.m2762b(kx5.Companion.serializer(h46.Companion.serializer()), str);
                int i2 = kx5Var.f18782c;
                List list = kx5Var.f18780a;
                if (i2 != i || kx5Var.f18783d != 50 || kx5Var.f18781b < 0 || kx5Var.f18784e < 0) {
                    fr2.m3618q("Failed requirement.");
                    return null;
                }
                if (list.size() <= 50) {
                    if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (!nl8.m7654p0(((h46) it.next()).f12164a)) {
                            }
                        }
                    }
                    return kx5Var;
                }
                fr2.m3618q("Failed requirement.");
                return null;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                y43 y43Var = (y43) ((ad4) obj2).f567d.m2762b(y43.Companion.serializer(), str2);
                if (y43Var.f41285c == i && y43Var.f41286d == 50 && y43Var.f41284b >= 0 && y43Var.f41287e >= 0) {
                    return y43Var;
                }
                fr2.m3618q("Failed requirement.");
                return null;
            case 2:
                vh4 vh4Var = (vh4) obj;
                c12 c12Var = ((mg4) obj2).f22179a;
                nd8 nd8VarM4155c = gm7.m4155c();
                gm7.m4158f(nd8VarM4155c, gm7.m4156d(nd8VarM4155c), nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null);
                c12Var.getClass();
                int i3 = vh4Var.f37089a;
                if (i3 == -1) {
                    i3 = 2;
                }
                for (int i4 = 0; i4 < i3; i4++) {
                    vh4Var.m11031a(i + i4);
                }
                return dc9Var;
            case 3:
                by3 by3Var = (by3) obj2;
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                float f = i;
                ar7Var.m559B(ar7Var.f1547B.mo184b() * 5.0f * ((float) Math.cos((1.1f * f) + ((Number) by3Var.f3435k.getValue()).floatValue())));
                ar7Var.m560D(ar7Var.f1547B.mo184b() * 10.0f * ((float) Math.sin((f * 1.3f) + ((Number) by3Var.f3435k.getValue()).floatValue())));
                return dc9Var;
            case 4:
                ((m83) ((ef5) obj2).getValue()).mo5o(Integer.valueOf(i), Float.valueOf(nv4.m7751j(((Float) obj).floatValue(), -12.0f, 12.0f)));
                return Boolean.TRUE;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                l12 l12Var = (l12) obj2;
                ar7 ar7Var2 = (ar7) obj;
                ar7Var2.getClass();
                float fM7751j = nv4.m7751j(Math.abs(l12Var.m2600l() + (l12Var.m2599k() - i)), 0.0f, 1.0f);
                ar7Var2.m562c(1.0f - (fM7751j * fM7751j));
                ar7Var2.m560D(ar7Var2.f1547B.mo184b() * 8.0f * fM7751j);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                be4 be4Var = (be4) obj;
                be4Var.getClass();
                ((fe8) obj2).put(Integer.valueOf(i), C0863x8.m11930E(be4Var).mo635N(be4Var, true));
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7098p(o38Var, ((hy5) obj2).m4727h() == i);
                return dc9Var;
            default:
                return Boolean.valueOf(((List) obj).addAll(i, (Collection) obj2));
        }
    }

    public /* synthetic */ zb4(Object obj, int i, byte b) {
        this.f43111i = b;
        this.f43113k = obj;
        this.f43112j = i;
    }
}
