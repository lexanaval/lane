package p000;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ss2 {

    /* JADX INFO: renamed from: a */
    public static final List f32799a;

    static {
        try {
            Iterator it = Arrays.asList(new x94()).iterator();
            it.getClass();
            f32799a = d48.m2229J0(d48.m2222C0(it));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
