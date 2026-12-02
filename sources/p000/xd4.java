package p000;

import android.media.ImageReader;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xd4 implements ImageReader.OnImageAvailableListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ t61 f40149a;

    public xd4(t61 t61Var) {
        this.f40149a = t61Var;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        this.f40149a.mo913k(imageReader.acquireLatestImage());
    }
}
