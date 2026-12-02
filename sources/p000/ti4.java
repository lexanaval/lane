package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ti4 implements iy7 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f33992a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ iy7 f33993b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ uy7 f33994c;

    public /* synthetic */ ti4(iy7 iy7Var, uy7 uy7Var, byte b) {
        this.f33992a = b;
        this.f33994c = uy7Var;
        this.f33993b = iy7Var;
    }

    @Override // p000.iy7
    /* JADX INFO: renamed from: a */
    public final float mo4360a(float f) {
        switch (this.f33992a) {
            case 0:
                break;
        }
        return this.f33993b.mo4360a(f);
    }

    /* JADX INFO: renamed from: b */
    public final int m10314b(int i) {
        Object obj;
        byte b = this.f33992a;
        uy7 uy7Var = this.f33994c;
        switch (b) {
            case 0:
                yi4 yi4Var = (yi4) uy7Var;
                ri4 ri4VarM12646j = yi4Var.m12646j();
                if (ri4VarM12646j.f30566l.isEmpty()) {
                    return 0;
                }
                int iM12644h = yi4Var.m12644h();
                if (i > m10317e() || iM12644h > i) {
                    return ((i - yi4Var.m12644h()) * e72.m2806A(ri4VarM12646j)) - yi4Var.m12645i();
                }
                List list = ri4VarM12646j.f30566l;
                int size = list.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        obj = list.get(i2);
                        if (((si4) obj).f32344a != i) {
                            i2++;
                        }
                    } else {
                        obj = null;
                    }
                }
                si4 si4Var = (si4) obj;
                if (si4Var != null) {
                    return si4Var.f32358o;
                }
                return 0;
            default:
                dx5 dx5Var = (dx5) uy7Var;
                return (int) (nv4.m7754m(bv4.m1346n(dx5Var) + ((long) j15.m5435C(((dx5Var.m2604p() * (i - dx5Var.m2599k())) - (dx5Var.m2600l() * dx5Var.m2604p())) + 0.0f)), dx5Var.f6844h, dx5Var.f6843g) - bv4.m1346n(dx5Var));
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m10315c() {
        byte b = this.f33992a;
        uy7 uy7Var = this.f33994c;
        switch (b) {
            case 0:
                return ((yi4) uy7Var).m12644h();
            default:
                return ((dx5) uy7Var).f6841e;
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m10316d() {
        byte b = this.f33992a;
        uy7 uy7Var = this.f33994c;
        switch (b) {
            case 0:
                return ((yi4) uy7Var).m12645i();
            default:
                return ((dx5) uy7Var).f6842f;
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m10317e() {
        byte b = this.f33992a;
        uy7 uy7Var = this.f33994c;
        switch (b) {
            case 0:
                si4 si4Var = (si4) xb1.m12068s0(((yi4) uy7Var).m12646j().f30566l);
                if (si4Var != null) {
                    return si4Var.f32344a;
                }
                return 0;
            default:
                return ((w15) xb1.m12067r0(((dx5) uy7Var).m2601m().f34773a)).f37952a;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m10318f(int i, int i2) {
        byte b = this.f33992a;
        uy7 uy7Var = this.f33994c;
        switch (b) {
            case 0:
                ((yi4) uy7Var).m12649n(i, i2, true);
                break;
            default:
                dx5 dx5Var = (dx5) uy7Var;
                float fM2604p = dx5Var.m2604p();
                dx5Var.m2607t(i, fM2604p != 0.0f ? i2 / fM2604p : 0.0f, true);
                break;
        }
    }
}
