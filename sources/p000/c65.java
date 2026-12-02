package p000;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c65 implements Parcelable {
    public static final Parcelable.Creator<c65> CREATOR = new f0a((byte) 29);

    /* JADX INFO: renamed from: j */
    public final MediaSession.Token f3763j;

    /* JADX INFO: renamed from: k */
    public cq3 f3764k;

    /* JADX INFO: renamed from: i */
    public final Object f3762i = new Object();

    /* JADX INFO: renamed from: l */
    public hj9 f3765l = null;

    public c65(MediaSession.Token token, cq3 cq3Var) {
        this.f3763j = token;
        this.f3764k = cq3Var;
    }

    /* JADX INFO: renamed from: a */
    public final cq3 m1594a() {
        cq3 cq3Var;
        synchronized (this.f3762i) {
            cq3Var = this.f3764k;
        }
        return cq3Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c65) {
            return this.f3763j.equals(((c65) obj).f3763j);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3763j.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f3763j, i);
    }
}
