package p000;

import android.os.Parcel;
import android.util.SparseIntArray;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gj9 extends fj9 {

    /* JADX INFO: renamed from: d */
    public final SparseIntArray f11304d;

    /* JADX INFO: renamed from: e */
    public final Parcel f11305e;

    /* JADX INFO: renamed from: f */
    public final int f11306f;

    /* JADX INFO: renamed from: g */
    public final int f11307g;

    /* JADX INFO: renamed from: h */
    public final String f11308h;

    /* JADX INFO: renamed from: i */
    public int f11309i;

    /* JADX INFO: renamed from: j */
    public int f11310j;

    /* JADX INFO: renamed from: k */
    public int f11311k;

    public gj9(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new n00(0), new n00(0), new n00(0));
    }

    @Override // p000.fj9
    /* JADX INFO: renamed from: a */
    public final gj9 mo3546a() {
        Parcel parcel = this.f11305e;
        int iDataPosition = parcel.dataPosition();
        int i = this.f11310j;
        if (i == this.f11306f) {
            i = this.f11307g;
        }
        return new gj9(parcel, iDataPosition, i, ov6.m8187o(new StringBuilder(), this.f11308h, "  "), this.f9520a, this.f9521b, this.f9522c);
    }

    @Override // p000.fj9
    /* JADX INFO: renamed from: e */
    public final boolean mo3550e(int i) {
        while (true) {
            int i2 = this.f11310j;
            int i3 = this.f11311k;
            if (i2 >= this.f11307g) {
                return i3 == i;
            }
            if (i3 == i) {
                return true;
            }
            if (String.valueOf(i3).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            int i4 = this.f11310j;
            Parcel parcel = this.f11305e;
            parcel.setDataPosition(i4);
            int i5 = parcel.readInt();
            this.f11311k = parcel.readInt();
            this.f11310j += i5;
        }
    }

    @Override // p000.fj9
    /* JADX INFO: renamed from: i */
    public final void mo3554i(int i) {
        int i2 = this.f11309i;
        SparseIntArray sparseIntArray = this.f11304d;
        Parcel parcel = this.f11305e;
        if (i2 >= 0) {
            int i3 = sparseIntArray.get(i2);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i3);
            parcel.writeInt(iDataPosition - i3);
            parcel.setDataPosition(iDataPosition);
        }
        this.f11309i = i;
        sparseIntArray.put(i, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i);
    }

    public gj9(Parcel parcel, int i, int i2, String str, n00 n00Var, n00 n00Var2, n00 n00Var3) {
        super(n00Var, n00Var2, n00Var3);
        this.f11304d = new SparseIntArray();
        this.f11309i = -1;
        this.f11311k = -1;
        this.f11305e = parcel;
        this.f11306f = i;
        this.f11307g = i2;
        this.f11310j = i;
        this.f11308h = str;
    }
}
