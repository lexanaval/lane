package p000;

import io.ktor.client.engine.okhttp.OkHttpEngineContainer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ym3 {

    /* JADX INFO: renamed from: a */
    public static final cr5 f42059a;

    static {
        try {
            Iterator it = Arrays.asList(new OkHttpEngineContainer()).iterator();
            it.getClass();
            Iterator it2 = ((ll1) d48.m2222C0(it)).iterator();
            if (((wm3) (!it2.hasNext() ? null : it2.next())) != null) {
                f42059a = cr5.f4997a;
            } else {
                fr2.m3619r("Failed to find HTTP client engine implementation: consider adding client engine dependency. See https://ktor.io/docs/http-client-engines.html");
            }
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final km3 m12673a(y73 y73Var) {
        f42059a.getClass();
        pm3 pm3Var = new pm3();
        y73Var.mo37c(pm3Var);
        fr5 fr5Var = new fr5();
        fr5Var.f9855a = new wl5((byte) 23);
        fr5Var.f9856b = (byte) 10;
        pm3Var.f27498d.mo37c(fr5Var);
        return new km3(new ir5(fr5Var), pm3Var);
    }
}
