package p000;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sp3 implements up3, IInterface {

    /* JADX INFO: renamed from: d */
    public final IBinder f32683d;

    public sp3(IBinder iBinder) {
        this.f32683d = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f32683d;
    }
}
