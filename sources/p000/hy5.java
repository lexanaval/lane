package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hy5 extends tg8 implements Parcelable, xd8, jg8, ef5 {
    public static final Parcelable.Creator<hy5> CREATOR = new b65((byte) 4);

    /* JADX INFO: renamed from: j */
    public vd8 f13492j;

    public hy5(int i) {
        nd8 nd8VarM9761h = sd8.m9761h();
        vd8 vd8Var = new vd8(nd8VarM9761h.mo2857g(), i);
        if (!(nd8VarM9761h instanceof wb3)) {
            vd8Var.f35653b = new vd8(1L, i);
        }
        this.f13492j = vd8Var;
    }

    @Override // p000.sg8
    /* JADX INFO: renamed from: a */
    public final ug8 mo2374a() {
        return this.f13492j;
    }

    @Override // p000.sg8
    /* JADX INFO: renamed from: c */
    public final ug8 mo4299c(ug8 ug8Var, ug8 ug8Var2, ug8 ug8Var3) {
        if (((vd8) ug8Var2).f36918c == ((vd8) ug8Var3).f36918c) {
            return ug8Var2;
        }
        return null;
    }

    @Override // p000.xd8
    /* JADX INFO: renamed from: d */
    public final zd8 mo4323d() {
        return fv7.f10100e0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // p000.sg8
    /* JADX INFO: renamed from: f */
    public final void mo2375f(ug8 ug8Var) {
        this.f13492j = (vd8) ug8Var;
    }

    @Override // p000.jg8
    public final Object getValue() {
        return Integer.valueOf(m4727h());
    }

    /* JADX INFO: renamed from: h */
    public final int m4727h() {
        return ((vd8) sd8.m9772s(this.f13492j, this)).f36918c;
    }

    /* JADX INFO: renamed from: i */
    public final void m4728i(int i) {
        nd8 nd8VarM9761h;
        vd8 vd8Var = (vd8) sd8.m9759f(this.f13492j);
        if (vd8Var.f36918c != i) {
            vd8 vd8Var2 = this.f13492j;
            synchronized (sd8.f32154c) {
                nd8VarM9761h = sd8.m9761h();
                ((vd8) sd8.m9767n(vd8Var2, this, nd8VarM9761h, vd8Var)).f36918c = i;
            }
            sd8.m9765l(nd8VarM9761h, this);
        }
    }

    @Override // p000.ef5
    public final void setValue(Object obj) {
        m4728i(((Number) obj).intValue());
    }

    public final String toString() {
        return tc5.m10167j(((vd8) sd8.m9759f(this.f13492j)).f36918c, hashCode(), "MutableIntState(value=", ")@");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(m4727h());
    }
}
