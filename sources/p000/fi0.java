package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fi0 implements Parcelable {
    public static final Parcelable.Creator<fi0> CREATOR = new f0a((byte) 2);

    /* JADX INFO: renamed from: i */
    public final int[] f9459i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f9460j;

    /* JADX INFO: renamed from: k */
    public final int[] f9461k;

    /* JADX INFO: renamed from: l */
    public final int[] f9462l;

    /* JADX INFO: renamed from: m */
    public final int f9463m;

    /* JADX INFO: renamed from: n */
    public final String f9464n;

    /* JADX INFO: renamed from: o */
    public final int f9465o;

    /* JADX INFO: renamed from: p */
    public final int f9466p;

    /* JADX INFO: renamed from: q */
    public final CharSequence f9467q;

    /* JADX INFO: renamed from: r */
    public final int f9468r;

    /* JADX INFO: renamed from: s */
    public final CharSequence f9469s;

    /* JADX INFO: renamed from: t */
    public final ArrayList f9470t;

    /* JADX INFO: renamed from: u */
    public final ArrayList f9471u;

    /* JADX INFO: renamed from: v */
    public final boolean f9472v;

    public fi0(ei0 ei0Var) {
        int size = ei0Var.f7707a.size();
        this.f9459i = new int[size * 6];
        if (!ei0Var.f7713g) {
            fr2.m3619r("Not on back stack");
            throw null;
        }
        this.f9460j = new ArrayList(size);
        this.f9461k = new int[size];
        this.f9462l = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            g33 g33Var = (g33) ei0Var.f7707a.get(i2);
            int i3 = i + 1;
            this.f9459i[i] = g33Var.f10433a;
            ArrayList arrayList = this.f9460j;
            j23 j23Var = g33Var.f10434b;
            arrayList.add(j23Var != null ? j23Var.f15593m : null);
            int[] iArr = this.f9459i;
            iArr[i3] = g33Var.f10435c ? 1 : 0;
            iArr[i + 2] = g33Var.f10436d;
            iArr[i + 3] = g33Var.f10437e;
            int i4 = i + 5;
            iArr[i + 4] = g33Var.f10438f;
            i += 6;
            iArr[i4] = g33Var.f10439g;
            this.f9461k[i2] = g33Var.f10440h.ordinal();
            this.f9462l[i2] = g33Var.f10441i.ordinal();
        }
        this.f9463m = ei0Var.f7712f;
        this.f9464n = ei0Var.f7714h;
        this.f9465o = ei0Var.f7725s;
        this.f9466p = ei0Var.f7715i;
        this.f9467q = ei0Var.f7716j;
        this.f9468r = ei0Var.f7717k;
        this.f9469s = ei0Var.f7718l;
        this.f9470t = ei0Var.f7719m;
        this.f9471u = ei0Var.f7720n;
        this.f9472v = ei0Var.f7721o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f9459i);
        parcel.writeStringList(this.f9460j);
        parcel.writeIntArray(this.f9461k);
        parcel.writeIntArray(this.f9462l);
        parcel.writeInt(this.f9463m);
        parcel.writeString(this.f9464n);
        parcel.writeInt(this.f9465o);
        parcel.writeInt(this.f9466p);
        TextUtils.writeToParcel(this.f9467q, parcel, 0);
        parcel.writeInt(this.f9468r);
        TextUtils.writeToParcel(this.f9469s, parcel, 0);
        parcel.writeStringList(this.f9470t);
        parcel.writeStringList(this.f9471u);
        parcel.writeInt(this.f9472v ? 1 : 0);
    }

    public fi0(Parcel parcel) {
        this.f9459i = parcel.createIntArray();
        this.f9460j = parcel.createStringArrayList();
        this.f9461k = parcel.createIntArray();
        this.f9462l = parcel.createIntArray();
        this.f9463m = parcel.readInt();
        this.f9464n = parcel.readString();
        this.f9465o = parcel.readInt();
        this.f9466p = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f9467q = (CharSequence) creator.createFromParcel(parcel);
        this.f9468r = parcel.readInt();
        this.f9469s = (CharSequence) creator.createFromParcel(parcel);
        this.f9470t = parcel.createStringArrayList();
        this.f9471u = parcel.createStringArrayList();
        this.f9472v = parcel.readInt() != 0;
    }
}
