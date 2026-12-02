package p000;

import java.io.Serializable;
import java.security.SecureRandom;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u46 extends AbstractC0374k1 implements Serializable {

    /* JADX INFO: renamed from: k */
    public final SecureRandom f35092k;

    public u46(SecureRandom secureRandom) {
        this.f35092k = secureRandom;
    }

    @Override // p000.AbstractC0374k1
    /* JADX INFO: renamed from: i */
    public final Random mo1317i() {
        return this.f35092k;
    }
}
