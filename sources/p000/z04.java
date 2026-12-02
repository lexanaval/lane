package p000;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z04 implements Parcelable {
    public static final Parcelable.Creator<z04> CREATOR = new f0a((byte) 21);

    /* JADX INFO: renamed from: i */
    public final IntentSender f42566i;

    /* JADX INFO: renamed from: j */
    public final Intent f42567j;

    /* JADX INFO: renamed from: k */
    public final int f42568k;

    /* JADX INFO: renamed from: l */
    public final int f42569l;

    public z04(IntentSender intentSender, Intent intent, int i, int i2) {
        this.f42566i = intentSender;
        this.f42567j = intent;
        this.f42568k = i;
        this.f42569l = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable(this.f42566i, i);
        parcel.writeParcelable(this.f42567j, i);
        parcel.writeInt(this.f42568k);
        parcel.writeInt(this.f42569l);
    }
}
