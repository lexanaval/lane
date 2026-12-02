package p000;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: renamed from: uq */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0770uq implements sd9 {

    /* JADX INFO: renamed from: a */
    public final Context f35995a;

    public C0770uq(Context context) {
        this.f35995a = context;
    }

    @Override // p000.sd9
    /* JADX INFO: renamed from: a */
    public final void mo8697a(String str) {
        try {
            this.f35995a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException e) {
            throw new IllegalArgumentException(ml1.m7224l("Can't open ", str, "."), e);
        }
    }
}
