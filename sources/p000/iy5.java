package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class iy5 extends tg8 implements Parcelable, xd8, jg8, ef5 {
    public static final Parcelable.Creator<iy5> CREATOR = new b65((byte) 5);

    /* JADX INFO: renamed from: j */
    public wd8 f15370j;

    public iy5(long j) {
        nd8 nd8VarM9761h = sd8.m9761h();
        wd8 wd8Var = new wd8(nd8VarM9761h.mo2857g(), j);
        if (!(nd8VarM9761h instanceof wb3)) {
            wd8Var.f35653b = new wd8(1L, j);
        }
        this.f15370j = wd8Var;
    }

    @Override // p000.sg8
    /* JADX INFO: renamed from: a */
    public final ug8 mo2374a() {
        return this.f15370j;
    }

    @Override // p000.sg8
    /* JADX INFO: renamed from: c */
    public final ug8 mo4299c(ug8 ug8Var, ug8 ug8Var2, ug8 ug8Var3) {
        if (((wd8) ug8Var2).f38600c == ((wd8) ug8Var3).f38600c) {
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
        this.f15370j = (wd8) ug8Var;
    }

    @Override // p000.jg8
    public final Object getValue() {
        return Long.valueOf(m5328h());
    }

    /* JADX INFO: renamed from: h */
    public final long m5328h() {
        return ((wd8) sd8.m9772s(this.f15370j, this)).f38600c;
    }

    /* JADX INFO: renamed from: i */
    public final void m5329i(long j) {
        nd8 nd8VarM9761h;
        wd8 wd8Var = (wd8) sd8.m9759f(this.f15370j);
        if (wd8Var.f38600c != j) {
            wd8 wd8Var2 = this.f15370j;
            synchronized (sd8.f32154c) {
                nd8VarM9761h = sd8.m9761h();
                ((wd8) sd8.m9767n(wd8Var2, this, nd8VarM9761h, wd8Var)).f38600c = j;
            }
            sd8.m9765l(nd8VarM9761h, this);
        }
    }

    @Override // p000.ef5
    public final void setValue(Object obj) {
        m5329i(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((wd8) sd8.m9759f(this.f15370j)).f38600c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(m5328h());
    }
}
