package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ky5 extends tg8 implements Parcelable, xd8 {
    public static final Parcelable.Creator<ky5> CREATOR = new jy5((byte) 0);

    /* JADX INFO: renamed from: j */
    public final zd8 f18833j;

    /* JADX INFO: renamed from: k */
    public yd8 f18834k;

    public ky5(Object obj, zd8 zd8Var) {
        this.f18833j = zd8Var;
        nd8 nd8VarM9761h = sd8.m9761h();
        yd8 yd8Var = new yd8(nd8VarM9761h.mo2857g(), obj);
        if (!(nd8VarM9761h instanceof wb3)) {
            yd8Var.f35653b = new yd8(1L, obj);
        }
        this.f18834k = yd8Var;
    }

    @Override // p000.sg8
    /* JADX INFO: renamed from: a */
    public final ug8 mo2374a() {
        return this.f18834k;
    }

    @Override // p000.sg8
    /* JADX INFO: renamed from: c */
    public final ug8 mo4299c(ug8 ug8Var, ug8 ug8Var2, ug8 ug8Var3) {
        if (this.f18833j.mo2373h(((yd8) ug8Var2).f41723c, ((yd8) ug8Var3).f41723c)) {
            return ug8Var2;
        }
        return null;
    }

    @Override // p000.xd8
    /* JADX INFO: renamed from: d */
    public final zd8 mo4323d() {
        return this.f18833j;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // p000.sg8
    /* JADX INFO: renamed from: f */
    public final void mo2375f(ug8 ug8Var) {
        this.f18834k = (yd8) ug8Var;
    }

    @Override // p000.jg8
    public final Object getValue() {
        return ((yd8) sd8.m9772s(this.f18834k, this)).f41723c;
    }

    @Override // p000.ef5
    public final void setValue(Object obj) {
        nd8 nd8VarM9761h;
        yd8 yd8Var = (yd8) sd8.m9759f(this.f18834k);
        if (this.f18833j.mo2373h(yd8Var.f41723c, obj)) {
            return;
        }
        yd8 yd8Var2 = this.f18834k;
        synchronized (sd8.f32154c) {
            nd8VarM9761h = sd8.m9761h();
            ((yd8) sd8.m9767n(yd8Var2, this, nd8VarM9761h, yd8Var)).f41723c = obj;
        }
        sd8.m9765l(nd8VarM9761h, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((yd8) sd8.m9759f(this.f18834k)).f41723c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        ko3 ko3Var = ko3.f18341A;
        zd8 zd8Var = this.f18833j;
        if (z14.m12812k(zd8Var, ko3Var)) {
            i2 = 0;
        } else if (z14.m12812k(zd8Var, fv7.f10100e0)) {
            i2 = 1;
        } else {
            if (!z14.m12812k(zd8Var, fv7.f10092W)) {
                fr2.m3619r("Only known types of MutableState's SnapshotMutationPolicy are supported");
                return;
            }
            i2 = 2;
        }
        parcel.writeInt(i2);
    }
}
