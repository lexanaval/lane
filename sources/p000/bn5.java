package p000;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bn5 {

    /* JADX INFO: renamed from: a */
    public final Bundle f2963a;

    /* JADX INFO: renamed from: b */
    public IconCompat f2964b;

    /* JADX INFO: renamed from: c */
    public final boolean f2965c;

    /* JADX INFO: renamed from: d */
    public final boolean f2966d;

    /* JADX INFO: renamed from: e */
    public final int f2967e;

    /* JADX INFO: renamed from: f */
    public final CharSequence f2968f;

    /* JADX INFO: renamed from: g */
    public final PendingIntent f2969g;

    public bn5(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
        Bundle bundle = new Bundle();
        this.f2966d = true;
        this.f2964b = iconCompat;
        if (iconCompat != null && iconCompat.m479c() == 2) {
            this.f2967e = iconCompat.m478b();
        }
        this.f2968f = fn5.m3587b(charSequence);
        this.f2969g = pendingIntent;
        this.f2963a = bundle;
        this.f2965c = true;
        this.f2966d = true;
    }
}
