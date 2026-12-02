package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p000.c45;
import p000.d45;
import p000.f0a;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new f0a((byte) 24);

    /* JADX INFO: renamed from: i */
    public final String f1117i;

    /* JADX INFO: renamed from: j */
    public final CharSequence f1118j;

    /* JADX INFO: renamed from: k */
    public final CharSequence f1119k;

    /* JADX INFO: renamed from: l */
    public final CharSequence f1120l;

    /* JADX INFO: renamed from: m */
    public final Bitmap f1121m;

    /* JADX INFO: renamed from: n */
    public final Uri f1122n;

    /* JADX INFO: renamed from: o */
    public final Bundle f1123o;

    /* JADX INFO: renamed from: p */
    public final Uri f1124p;

    /* JADX INFO: renamed from: q */
    public MediaDescription f1125q;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f1117i = str;
        this.f1118j = charSequence;
        this.f1119k = charSequence2;
        this.f1120l = charSequence3;
        this.f1121m = bitmap;
        this.f1122n = uri;
        this.f1123o = bundle;
        this.f1124p = uri2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f1118j) + ", " + ((Object) this.f1119k) + ", " + ((Object) this.f1120l);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        MediaDescription mediaDescriptionM1553a = this.f1125q;
        if (mediaDescriptionM1553a == null) {
            MediaDescription.Builder builderM1554b = c45.m1554b();
            c45.m1566n(builderM1554b, this.f1117i);
            c45.m1568p(builderM1554b, this.f1118j);
            c45.m1567o(builderM1554b, this.f1119k);
            c45.m1562j(builderM1554b, this.f1120l);
            c45.m1564l(builderM1554b, this.f1121m);
            c45.m1565m(builderM1554b, this.f1122n);
            c45.m1563k(builderM1554b, this.f1123o);
            d45.m2221b(builderM1554b, this.f1124p);
            mediaDescriptionM1553a = c45.m1553a(builderM1554b);
            this.f1125q = mediaDescriptionM1553a;
        }
        mediaDescriptionM1553a.writeToParcel(parcel, i);
    }
}
