package p000;

import android.content.Intent;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uy9 extends bz9 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Intent f36298a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ GoogleApiActivity f36299b;

    public uy9(Intent intent, GoogleApiActivity googleApiActivity) {
        this.f36298a = intent;
        this.f36299b = googleApiActivity;
    }

    @Override // p000.bz9
    /* JADX INFO: renamed from: a */
    public final void mo1412a() {
        Intent intent = this.f36298a;
        if (intent != null) {
            this.f36299b.startActivityForResult(intent, 2);
        }
    }
}
