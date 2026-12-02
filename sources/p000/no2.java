package p000;

import com.google.android.filament.Engine;
import com.google.android.filament.IndirectLight;
import com.google.android.filament.LightManager;
import com.google.android.filament.Texture;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class no2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f24143a;

    /* JADX INFO: renamed from: b */
    public final long f24144b;

    public /* synthetic */ no2(byte b, long j) {
        this.f24143a = b;
        this.f24144b = j;
    }

    public final void finalize() {
        switch (this.f24143a) {
            case 0:
                long j = this.f24144b;
                try {
                    super.finalize();
                    break;
                } catch (Throwable unused) {
                }
                Engine.nDestroyBuilder(j);
                break;
            case 1:
                long j2 = this.f24144b;
                try {
                    super.finalize();
                    break;
                } catch (Throwable unused2) {
                }
                IndirectLight.nDestroyBuilder(j2);
                break;
            case 2:
                long j3 = this.f24144b;
                try {
                    super.finalize();
                    break;
                } catch (Throwable unused3) {
                }
                LightManager.nDestroyBuilder(j3);
                break;
            default:
                long j4 = this.f24144b;
                try {
                    super.finalize();
                    break;
                } catch (Throwable unused4) {
                }
                Texture.nDestroyBuilder(j4);
                break;
        }
    }
}
