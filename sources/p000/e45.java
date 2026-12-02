package p000;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e45 implements Parcelable {
    public static final Parcelable.Creator<e45> CREATOR = new f0a((byte) 23);

    /* JADX INFO: renamed from: i */
    public final String f7104i;

    /* JADX INFO: renamed from: j */
    public final CharSequence f7105j;

    /* JADX INFO: renamed from: k */
    public final CharSequence f7106k;

    /* JADX INFO: renamed from: l */
    public final CharSequence f7107l;

    /* JADX INFO: renamed from: m */
    public final Bitmap f7108m;

    /* JADX INFO: renamed from: n */
    public byte[] f7109n;

    /* JADX INFO: renamed from: o */
    public final Uri f7110o;

    /* JADX INFO: renamed from: p */
    public final Bundle f7111p;

    /* JADX INFO: renamed from: q */
    public final Uri f7112q;

    /* JADX INFO: renamed from: r */
    public MediaDescription f7113r;

    public e45(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f7104i = str;
        this.f7105j = charSequence;
        this.f7106k = charSequence2;
        this.f7107l = charSequence3;
        this.f7108m = bitmap;
        this.f7110o = uri;
        this.f7111p = bundle;
        this.f7112q = uri2;
    }

    /* JADX INFO: renamed from: a */
    public final MediaDescription m2766a() {
        MediaDescription mediaDescription = this.f7113r;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builder = new MediaDescription.Builder();
        builder.setMediaId(this.f7104i);
        builder.setTitle(this.f7105j);
        builder.setSubtitle(this.f7106k);
        builder.setDescription(this.f7107l);
        builder.setIconBitmap(this.f7108m);
        builder.setIconUri(this.f7110o);
        builder.setExtras(this.f7111p);
        builder.setMediaUri(this.f7112q);
        MediaDescription mediaDescriptionBuild = builder.build();
        this.f7113r = mediaDescriptionBuild;
        return mediaDescriptionBuild;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f7105j) + ", " + ((Object) this.f7106k) + ", " + ((Object) this.f7107l);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        m2766a().writeToParcel(parcel, i);
    }
}
