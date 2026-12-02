package p000;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r13 {

    /* JADX INFO: renamed from: a */
    public final Uri f29723a;

    /* JADX INFO: renamed from: b */
    public final int f29724b;

    /* JADX INFO: renamed from: c */
    public final int f29725c;

    /* JADX INFO: renamed from: d */
    public final boolean f29726d;

    /* JADX INFO: renamed from: e */
    public final String f29727e;

    /* JADX INFO: renamed from: f */
    public final int f29728f;

    public r13(String str, String str2) {
        this.f29723a = new Uri.Builder().scheme("systemfont").authority(str).build();
        this.f29724b = 0;
        this.f29725c = 400;
        this.f29726d = false;
        this.f29727e = str2;
        this.f29728f = 0;
    }

    public r13(Uri uri, int i, int i2, boolean z, String str, int i3) {
        uri.getClass();
        this.f29723a = uri;
        this.f29724b = i;
        this.f29725c = i2;
        this.f29726d = z;
        this.f29727e = str;
        this.f29728f = i3;
    }
}
