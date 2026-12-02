package p000;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: renamed from: br */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0068br extends nb1 {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f3145k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ViewGroup f3146l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0068br(ViewGroup viewGroup, byte b) {
        super(1);
        this.f3145k = b;
        this.f3146l = viewGroup;
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: f */
    public final jn9 mo1308f(jn9 jn9Var, List list) {
        byte b = this.f3145k;
        ViewGroup viewGroup = this.f3146l;
        switch (b) {
            case 0:
                return ((ak9) viewGroup).m3146k(jn9Var);
            default:
                l82 l82Var = (l82) viewGroup;
                if (l82Var.f19296u) {
                    return jn9Var;
                }
                View childAt = l82Var.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, l82Var.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, l82Var.getHeight() - childAt.getBottom());
                return (iMax == 0 && iMax2 == 0 && iMax3 == 0 && iMax4 == 0) ? jn9Var : jn9Var.f16496a.mo1228r(iMax, iMax2, iMax3, iMax4);
        }
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: g */
    public final gm9 mo1309g(pm9 pm9Var, gm9 gm9Var) {
        byte b = this.f3145k;
        ViewGroup viewGroup = this.f3146l;
        switch (b) {
            case 0:
                yy3 yy3Var = (yy3) ((ak9) viewGroup).f8224H.f33828N.f13141d;
                if (!yy3Var.f42525k0.f23514v) {
                    return gm9Var;
                }
                long jM2649d0 = dz0.m2649d0(yy3Var.mo636P(0L));
                int i = (int) (jM2649d0 >> 32);
                if (i < 0) {
                    i = 0;
                }
                int i2 = (int) (jM2649d0 & 4294967295L);
                if (i2 < 0) {
                    i2 = 0;
                }
                long jMo642k = C0863x8.m11930E(yy3Var).mo642k();
                int i3 = (int) (jMo642k >> 32);
                int i4 = (int) (jMo642k & 4294967295L);
                long j = yy3Var.f19045k;
                long jM2649d1 = dz0.m2649d0(yy3Var.mo636P((((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L)));
                int i5 = i3 - ((int) (jM2649d1 >> 32));
                if (i5 < 0) {
                    i5 = 0;
                }
                int i6 = i4 - ((int) (jM2649d1 & 4294967295L));
                int i7 = i6 >= 0 ? i6 : 0;
                return (i == 0 && i2 == 0 && i5 == 0 && i7 == 0) ? gm9Var : new gm9(AbstractC0179er.m3142j((nz3) gm9Var.f11497b, i, i2, i5, i7), AbstractC0179er.m3142j((nz3) gm9Var.f11498c, i, i2, i5, i7));
            default:
                l82 l82Var = (l82) viewGroup;
                if (l82Var.f19296u) {
                    return gm9Var;
                }
                View childAt = l82Var.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, l82Var.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, l82Var.getHeight() - childAt.getBottom());
                if (iMax == 0 && iMax2 == 0 && iMax3 == 0 && iMax4 == 0) {
                    return gm9Var;
                }
                nz3 nz3VarM7781b = nz3.m7781b(iMax, iMax2, iMax3, iMax4);
                int i8 = nz3VarM7781b.f24592a;
                nz3 nz3Var = (nz3) gm9Var.f11497b;
                int i9 = nz3VarM7781b.f24593b;
                int i10 = nz3VarM7781b.f24594c;
                int i11 = nz3VarM7781b.f24595d;
                return new gm9(jn9.m5772a(nz3Var, i8, i9, i10, i11), jn9.m5772a((nz3) gm9Var.f11498c, i8, i9, i10, i11));
        }
    }
}
