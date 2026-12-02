package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nz8 extends CancellationException implements un1 {

    /* JADX INFO: renamed from: i */
    public final transient oz8 f24612i;

    public nz8(String str, oz8 oz8Var) {
        super(str);
        this.f24612i = oz8Var;
    }

    @Override // p000.un1
    /* JADX INFO: renamed from: a */
    public final Throwable mo7678a() {
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        nz8 nz8Var = new nz8(message, this.f24612i);
        nz8Var.initCause(this);
        return nz8Var;
    }
}
