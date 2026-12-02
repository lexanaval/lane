package p000;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eu2 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8404i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ File f8405j;

    public /* synthetic */ eu2(File file, byte b) {
        this.f8404i = b;
        this.f8405j = file;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f8404i;
        File file = this.f8405j;
        switch (b) {
            case 0:
                synchronized (fu2.f10018d) {
                    fu2.f10017c.remove(file.getAbsolutePath());
                }
                return dc9.f5870a;
            default:
                file.getClass();
                String absolutePath = tu2.m10405X(file, "pending_link.preferences_pb").getAbsolutePath();
                absolutePath.getClass();
                return absolutePath;
        }
    }
}
