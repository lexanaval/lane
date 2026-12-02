package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gy5 extends tg8 implements Parcelable, xd8, jg8, ef5 {
    public static final Parcelable.Creator<gy5> CREATOR = new b65((byte) 3);

    /* JADX INFO: renamed from: j */
    public ud8 f11941j;

    public gy5(float f) {
        nd8 nd8VarM9761h = sd8.m9761h();
        ud8 ud8Var = new ud8(nd8VarM9761h.mo2857g(), f);
        if (!(nd8VarM9761h instanceof wb3)) {
            ud8Var.f35653b = new ud8(1L, f);
        }
        this.f11941j = ud8Var;
    }

    @Override // p000.sg8
    /* JADX INFO: renamed from: a */
    public final ug8 mo2374a() {
        return this.f11941j;
    }

    @Override // p000.sg8
    /* JADX INFO: renamed from: c */
    public final ug8 mo4299c(ug8 ug8Var, ug8 ug8Var2, ug8 ug8Var3) {
        if (((ud8) ug8Var2).f35518c == ((ud8) ug8Var3).f35518c) {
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
        this.f11941j = (ud8) ug8Var;
    }

    @Override // p000.jg8
    public final Object getValue() {
        return Float.valueOf(m4324h());
    }

    /* JADX INFO: renamed from: h */
    public final float m4324h() {
        return ((ud8) sd8.m9772s(this.f11941j, this)).f35518c;
    }

    /* JADX INFO: renamed from: i */
    public final void m4325i(float f) {
        nd8 nd8VarM9761h;
        ud8 ud8Var = (ud8) sd8.m9759f(this.f11941j);
        if (ud8Var.f35518c == f) {
            return;
        }
        ud8 ud8Var2 = this.f11941j;
        synchronized (sd8.f32154c) {
            nd8VarM9761h = sd8.m9761h();
            ((ud8) sd8.m9767n(ud8Var2, this, nd8VarM9761h, ud8Var)).f35518c = f;
        }
        sd8.m9765l(nd8VarM9761h, this);
    }

    @Override // p000.ef5
    public final void setValue(Object obj) {
        m4325i(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((ud8) sd8.m9759f(this.f11941j)).f35518c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(m4324h());
    }
}
