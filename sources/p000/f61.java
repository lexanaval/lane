package p000;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f61 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8877i;

    public f61(ct7 ct7Var, int i) {
        this.f8877i = (byte) 0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8877i) {
            case 0:
                return;
            case 1:
                try {
                    int i = c19.f3539a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (vm2.m11069d()) {
                        vm2.m11068a().m11072e();
                        break;
                    }
                    return;
                } finally {
                    int i2 = c19.f3539a;
                    Trace.endSection();
                }
            default:
                return;
        }
    }

    public /* synthetic */ f61(byte b) {
        this.f8877i = b;
    }

    /* JADX INFO: renamed from: a */
    private final void m3311a() {
    }

    /* JADX INFO: renamed from: b */
    private final void m3312b() {
    }
}
